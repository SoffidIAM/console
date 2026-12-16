package com.soffid.iam.remote;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Proxy;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.rmi.RemoteException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;

import javax.net.ssl.HttpsURLConnection;

import org.apache.commons.logging.LogFactory;

import com.soffid.iam.lang.MessageFactory;
import com.soffid.iam.ssl.ConnectionFactory;
import com.soffid.iam.ssl.HttpInvokerHandler;
import com.soffid.iam.util.Base64;

public class RemoteInvokerFactory {
	int connectionTimeout = 30_000; // 30 seconds to connect
	int readTimeout = 5 * 60_000; // 5 minutes to get response
	
    public int getConnectionTimeout() {
		return connectionTimeout;
	}

	public void setConnectionTimeout(int connectionTimeout) {
		this.connectionTimeout = connectionTimeout;
	}

	public int getReadTimeout() {
		return readTimeout;
	}

	public void setReadTimeout(int readTimeout) {
		this.readTimeout = readTimeout;
	}

	public Object getInvoker(URL url) throws IOException {
        return getInvoker (url, null, null);
    }
    
    public Object getInvoker(URL url, String authToken) throws IOException {
    	return getInvoker(url, null, authToken);
    }
    
    public Object getInvoker(URL url, String tenantName, String authToken) throws IOException {
        // Cambiar la factoria SSL
        try {
        	return AccessController.doPrivileged(new PrivilegedExceptionAction<Object>() {
				@Override
				public Object run() throws Exception {
					int attempt = 0;
					do {
						HttpURLConnection c;
			            c = ConnectionFactory.getConnection(url);
			            if (connectionTimeout > 0)
			            	c.setConnectTimeout(connectionTimeout);
			            if (readTimeout > 0)
			            	c.setReadTimeout(readTimeout);
	
			            c.setDoInput(true);
			            c.setDoOutput(false);
			            c.setAllowUserInteraction(false);
			            if (authToken != null) {
			                String seu = "-seu-"+tenantName+":"+authToken; //$NON-NLS-1$
			                byte bytes[] = seu.getBytes("UTF-8"); //$NON-NLS-1$
			                String tag = "Basic "+ Base64.encodeBytes(bytes, 0, bytes.length, Base64.DONT_BREAK_LINES); //$NON-NLS-1$
			                c.addRequestProperty("Authorization", tag); //$NON-NLS-1$
			            }
			            Locale locale = MessageFactory.getLocale();
			            if (locale != null)
			            	c.addRequestProperty("Accept-Language", locale.toString());
			            try {
			            	c.connect();
			            } catch (IOException e) {
			            	try {
			            		ConnectionFactory.reloadKeys();
			            	} catch (Exception e2) {}
			            	LogFactory.getLog(getClass())
			            		.warn("Error connecting to "+url, e);
			            	if (attempt < 3) {
			            		Thread.sleep(1000);
			            		attempt ++;
			            		continue;
			            	}
			            	else
			            		throw e;
			            }
			            
			            // Consumir el stream
			            InputStream in = c.getInputStream();
			            while (in.read() >= 0);
			            
			            String classes = c.getHeaderField("Classes"); //$NON-NLS-1$
			            if (classes == null)
			                throw new IOException("Invalid response from " + url); //$NON-NLS-1$
			            String[] split = classes.split("[, ]+"); //$NON-NLS-1$
			            Class[] interfaces = new Class[split.length + 1];
			            for (int i = 0; i < split.length; i++) {
			            	try {
				                interfaces[i] = Class.forName(split[i], false, 
				                		RemoteInvokerFactory.class.getClassLoader());
			            	} catch (ClassNotFoundException e) {
				                interfaces[i] = Class.forName(split[i], false, 
				                		Thread.currentThread().getContextClassLoader());
			            	}
			            }
			            interfaces[split.length] = RemoteTimeout.class;
			            HttpInvokerHandler invoker = new HttpInvokerHandler(url, tenantName, authToken);
			            invoker.setHeadersFactory(headersFactory);
			            invoker.setConnectionTimeout(connectionTimeout);
			            invoker.setReadTimeout(readTimeout);
			            
						return Proxy.newProxyInstance(RemoteInvokerFactory.class.getClassLoader(),
			                    interfaces, invoker);
					} while (true);
				}
			});
        } catch (PrivilegedActionException e) {
            throw new RemoteException ("Nested exception", e.getCause()); //$NON-NLS-1$
        } catch (IllegalArgumentException e) {
            throw new RemoteException ("Nested exception", e); //$NON-NLS-1$
        }
    }

    public static List<HeadersFactory> headersFactory = new LinkedList<HeadersFactory>();
    public static void addHeadersFactory(HeadersFactory f)
    {
    	headersFactory.add(f);
    }
    public static final List<HeadersFactory> getHeadersFactory()
    {
    	return headersFactory;
    }
}

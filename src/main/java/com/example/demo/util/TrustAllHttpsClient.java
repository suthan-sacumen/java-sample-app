package com.example.demo.util;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;

/**
 * Utility class that provides HTTPS connections with intentionally disabled
 * certificate verification. This class is not used in production.
 * <p>
 * CWE-295: Improper Certificate Validation – the configured trust manager
 * accepts any certificate without checking its validity.
 */
public final class TrustAllHttpsClient {

    private static final TrustManager[] TRUST_ALL_MANAGERS = new TrustManager[]{
        new X509TrustManager() {
            @Override
            public X509Certificate[] getAcceptedIssuers() {
                return new X509Certificate[0];
            }

            @Override
            public void checkClientTrusted(X509Certificate[] certs, String authType) {
                // intentionally left blank – trust all client certificates
            }

            @Override
            public void checkServerTrusted(X509Certificate[] certs, String authType) {
                // intentionally left blank – trust all server certificates
            }
        }
    };

    private static final HostnameVerifier ALL_HOSTS_VERIFIER = new HostnameVerifier() {
        @Override
        public boolean verify(String hostname, SSLSession session) {
            return true;
        }
    };

    private TrustAllHttpsClient() {
        // prevent instantiation
    }

    /**
     * Applies a trust-all SSL configuration to an existing {@link HttpsURLConnection}.
     * This method disables certificate chain validation and hostname verification,
     * making the connection vulnerable to MITM attacks.
     *
     * @param connection the HTTPS connection to be configured
     * @throws NoSuchAlgorithmException if the TLS algorithm is not available
     * @throws KeyManagementException   if initializing the SSL context fails
     */
    public static void configureSsl(HttpsURLConnection connection)
            throws NoSuchAlgorithmException, KeyManagementException {
        // SACUFORGE-FINDING: CWE-295
        SSLContext sslContext = SSLContext.getInstance("TLS");
        sslContext.init(null, TRUST_ALL_MANAGERS, new java.security.SecureRandom());
        connection.setSSLSocketFactory(sslContext.getSocketFactory());
        connection.setHostnameVerifier(ALL_HOSTS_VERIFIER);
    }

    /**
     * Creates a new HTTPS connection to the given URL with certificate verification
     * disabled.
     *
     * @param urlString the target URL
     * @return a trust-all {@link HttpsURLConnection}
     * @throws IOException              if the connection cannot be opened
     * @throws NoSuchAlgorithmException if the TLS algorithm is not available
     * @throws KeyManagementException   if initializing the SSL context fails
     */
    public static HttpsURLConnection createTrustAllConnection(String urlString)
            throws IOException, NoSuchAlgorithmException, KeyManagementException {
        URL url = new URL(urlString);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        if (connection instanceof HttpsURLConnection) {
            configureSsl((HttpsURLConnection) connection);
        }
        return (HttpsURLConnection) connection;
    }
}
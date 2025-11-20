package infrastructure.google;

import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.extensions.java6.auth.oauth2.AuthorizationCodeInstalledApp;
import com.google.api.client.extensions.jetty.auth.oauth2.LocalServerReceiver;
import com.google.api.client.googleapis.auth.oauth2.GoogleAuthorizationCodeFlow;
import com.google.api.client.googleapis.auth.oauth2.GoogleClientSecrets;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.util.store.FileDataStoreFactory;
import com.google.api.services.calendar.Calendar;


import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Collections;


public class GoogleCalendarConfig {

    private static final String APPLICATION_NAME = "TransportApp"; // App-navn for Google API
    private static final JsonFactory JSON_FACTORY = GsonFactory.getDefaultInstance(); // JSON parser

    private static Calendar INSTANCE; // Singleton for Calendar-service

    public static Calendar getCalendarService() {
        if (INSTANCE != null) return INSTANCE; // Returner cached instance

        try {
            var httpTransport = GoogleNetHttpTransport.newTrustedTransport(); // Oppretter HTTP transport
            Credential credential = authorize(); // Henter OAuth credentials

            INSTANCE = new Calendar.Builder(httpTransport, JSON_FACTORY, credential)
                .setApplicationName(APPLICATION_NAME)
                .build(); // Lager Google Calendar klient

            return INSTANCE;

        } catch (Exception e) {
            throw new RuntimeException("Failed to create Google Calendar service", e);
        }
    }

    private static Credential authorize() throws Exception {
        InputStream in = Thread.currentThread()
            .getContextClassLoader()
            .getResourceAsStream("google/client_secret.json"); 
            // Leser OAuth secrets fra resources

        GoogleClientSecrets clientSecrets = GoogleClientSecrets.load(JSON_FACTORY, new InputStreamReader(in));

        GoogleAuthorizationCodeFlow flow = new GoogleAuthorizationCodeFlow.Builder(
            GoogleNetHttpTransport.newTrustedTransport(),
            JSON_FACTORY,
            clientSecrets,
            Collections.singleton("https://www.googleapis.com/auth/calendar") // Kalender-scope
        )
        .setDataStoreFactory(new FileDataStoreFactory(new java.io.File("tokens"))) // Lagre OAuth tokens
        .setAccessType("offline") // Få refresh tokens
        .build();

        LocalServerReceiver receiver = new LocalServerReceiver.Builder()
            .setPort(8888)
            .build(); // Lokal callback-server for OAuth flow

        return new AuthorizationCodeInstalledApp(flow, receiver).authorize("user"); // Starter browser-login
    }
}
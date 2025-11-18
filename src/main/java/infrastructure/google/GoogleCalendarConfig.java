package infrastructure.google;

import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.extensions.java6.auth.oauth2.AuthorizationCodeInstalledApp;
import com.google.api.client.extensions.jetty.auth.oauth2.LocalServerReceiver;
import com.google.api.client.googleapis.auth.oauth2.GoogleAuthorizationCodeFlow;
import com.google.api.client.googleapis.auth.oauth2.GoogleClientSecrets;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;

import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.api.client.util.store.FileDataStoreFactory;
import com.google.api.services.calendar.Calendar;


import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Collections;


public class GoogleCalendarConfig {

    private static final String APPLICATION_NAME = "TransportApp";
    private static final JsonFactory JSON_FACTORY = JacksonFactory.getDefaultInstance();

    private static Calendar INSTANCE;

    public static Calendar getCalendarService() {
        if (INSTANCE != null) return INSTANCE;

        try {
            var httpTransport = GoogleNetHttpTransport.newTrustedTransport();
            Credential credential = authorize();
            INSTANCE = new Calendar.Builder(httpTransport, JSON_FACTORY, credential)
            .setApplicationName(APPLICATION_NAME)
            .build();
            return INSTANCE;
        } catch (Exception e) {
            throw new RuntimeException("Failed to create Google Calendar service", e);
        }
    }

    private static Credential authorize() throws Exception {
        InputStream in = Thread.currentThread()
        .getContextClassLoader()
        .getResourceAsStream("google/client_secret.json");
        GoogleClientSecrets clientSecrets = GoogleClientSecrets.load(JSON_FACTORY, new InputStreamReader(in));

        GoogleAuthorizationCodeFlow flow = new GoogleAuthorizationCodeFlow.Builder
        (GoogleNetHttpTransport.newTrustedTransport(), 
        JSON_FACTORY,
         clientSecrets,
          Collections.singleton("https://www.googleapis.com/auth/calendar")
          
          )
          .setDataStoreFactory(new FileDataStoreFactory(new java.io.File("tokens")))
          .setAccessType("offline")
          .build();

          LocalServerReceiver receiver = new LocalServerReceiver.Builder().setPort(8888).build();
          return new AuthorizationCodeInstalledApp(flow, receiver).authorize("user");
    }

    
}

package com.gsheets.app.config;
import java.io.FileInputStream;
import java.util.Collections;

import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.SheetsScopes;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.api.client.json.gson.GsonFactory;
import com.google.auth.http.HttpCredentialsAdapter;

public class GoogleSheetsConfig {

    private static Sheets sheetsService;

    public static Sheets getSheetsService() throws Exception {
        if (sheetsService == null) {
            GoogleCredentials credentials = GoogleCredentials
                    .fromStream(new FileInputStream("credentials/credentials.json"))
                    .createScoped(Collections.singleton(SheetsScopes.SPREADSHEETS));

            sheetsService = new Sheets.Builder(
                    GoogleNetHttpTransport.newTrustedTransport(),
                    GsonFactory.getDefaultInstance(),
                    new HttpCredentialsAdapter(credentials))
                    .setApplicationName("Google Sheets Java App")
                    .build();
        }
        return sheetsService;
    }
}

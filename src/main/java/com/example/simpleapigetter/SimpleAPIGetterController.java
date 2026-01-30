package com.example.simpleapigetter;

import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import com.fasterxml.jackson.core.*;

public class SimpleAPIGetterController {
    public TextField apiURL;
    public TextField apiKey;
    public TextArea apiJSON;

    public void initialize() {
        System.out.println("Nothing to do yet");
    }

    public void getJSON() {
        String urlString = apiURL.getText();
        String apiKeyString = apiKey.getText();
        try {
            // URL to JSON String
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            if (apiKeyString != null) {
                conn.setRequestProperty("Authorization", apiKeyString);
            }
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setRequestMethod("GET");
            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String inRead = in.readLine();
            String inTotal = "";
            while (inRead != null) {
                inTotal = inTotal + inRead;
                inRead = in.readLine();
            }
            in.close();

            // JSON String to pretty JSON String
            ObjectMapper objectMapper = new ObjectMapper();
            Object jsonObject = objectMapper.readValue(inTotal, Object.class);
            String prettyJson = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(jsonObject);

            // display the JSON String
            apiJSON.setText(prettyJson);
        } catch (Exception ex) {
            System.out.println("EXCEPTION: " + ex);
        }
    }
}

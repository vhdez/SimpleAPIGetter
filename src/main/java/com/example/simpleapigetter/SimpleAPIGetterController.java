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
            URL url = new URL(urlString);
            // Sending get request
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            if (apiKeyString != null) {
                conn.setRequestProperty("Authorization", apiKeyString);
            }
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String output;
            while ((output = in.readLine()) != null) {
                ObjectMapper objectMapper = new ObjectMapper();
                Object jsonObject = objectMapper.readValue(output, Object.class);
                String prettyJson = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(jsonObject);
                apiJSON.setText(prettyJson);
                //apiJSON.setText(output);
            }
            in.close();
        } catch (Exception ex) {
            apiJSON.setText(ex.toString());
        }

    }


}

package com.kauajava.client;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class CkanClient {

    private final HttpClient client;

    public CkanClient() {
        this.client = HttpClient.newHttpClient();
    }

    public String getPackageShow(String url) throws IOException, InterruptedException {
        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Accept", "application/json")
                .GET()
                .build();

        HttpResponse<String> resp = client.send(req, HttpResponse.BodyHandlers.ofString());
        System.out.println("Response Code : " + resp.statusCode());

        return resp.body();
    }
}

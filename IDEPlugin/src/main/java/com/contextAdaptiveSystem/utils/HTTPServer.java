package com.contextAdaptiveSystem.utils;

import com.contextAdaptiveSystem.domain.HTTPConfig;
import com.contextAdaptiveSystem.domain.OpenAIConfig;
import com.contextAdaptiveSystem.domain.Fixation;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.intellij.openapi.project.Project;
import com.sun.net.httpserver.HttpServer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetSocketAddress;

import static com.contextAdaptiveSystem.utils.Contextualization.IdentifyMethodsUnderlyingFixations;

public class HTTPServer {

    public static void startServer(Project project) {

        try {

            HTTPConfig appSettings = new HTTPConfig();

            HttpServer server = HttpServer.create(new InetSocketAddress(appSettings.getPort()), 0);
            server.createContext(appSettings.getEndPoint(), (exchange -> {

                if ("POST".equals(exchange.getRequestMethod())) {
                    InputStreamReader isr = new InputStreamReader(exchange.getRequestBody(), "utf-8");
                    BufferedReader br = new BufferedReader(isr);

                    // Read all lines into a single string
                    String line;
                    StringBuilder sb = new StringBuilder();
                    while ((line = br.readLine()) != null) {
                        sb.append(line);
                    }

                    String jsonBody = sb.toString();

                    // TODO: CHANGE TO LOGGER
                    System.out.println("JSON Body Received: " + jsonBody);

                    IdentifyMethodsUnderlyingFixations(jsonBody, project);

                    if(jsonBody!=null && !jsonBody.isEmpty()) {
                        exchange.sendResponseHeaders(200, jsonBody.length());
                        OutputStream os = exchange.getResponseBody();
                        os.write(jsonBody.getBytes());
                        os.close();
                    }

                } else {
                    exchange.sendResponseHeaders(405, -1); // Method Not Allowed
                }
            }));

            server.setExecutor(null); // creates a default executor
            server.start();


        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}

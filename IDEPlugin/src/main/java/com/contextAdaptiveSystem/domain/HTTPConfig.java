package com.contextAdaptiveSystem.domain;

import com.contextAdaptiveSystem.constants.HTTP;

public class HTTPConfig {
    private int port;
    private String endPoint;

    public HTTPConfig() {

        this.port = HTTP.PORT;
        this.endPoint = HTTP.END_POINT;

    }

    public int getPort() {
        return port;
    }

    public void setPort(int port) {
        this.port = port;
    }

    public String getEndPoint() {
        return endPoint;
    }

    public void setEndPoint(String endPoint) {
        this.endPoint = endPoint;
    }
}

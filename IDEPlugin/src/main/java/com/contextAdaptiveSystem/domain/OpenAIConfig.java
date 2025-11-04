package com.contextAdaptiveSystem.domain;

import com.contextAdaptiveSystem.constants.OpenAI;

public class OpenAIConfig {
    private String gptKey;
    private String gptModel;
    private int gptMaxTokens;
    private int maxWaitSeconds;
    private double modelTemperature;
    private String explanationQuery;

    public OpenAIConfig() {
        this.gptKey = OpenAI.GPT_KEY;
        this.gptModel = OpenAI.GPT_MODEL;
        this.gptMaxTokens = OpenAI.GPT_MAX_TOKENS;
        this.maxWaitSeconds = OpenAI.MAX_WAIT_SECONDS;
        this.modelTemperature = OpenAI.MODEL_TEMPERATURE;
        this.explanationQuery = OpenAI.EXPLANATION_QUERY;
    }

    // Getters
    public String getGptKey() {
        return gptKey;
    }

    public String getGptModel() {
        return gptModel;
    }

    public int getGptMaxTokens() {
        return gptMaxTokens;
    }

    public int getMaxWaitSeconds() {
        return maxWaitSeconds;
    }

    public double getModelTemperature() {
        return modelTemperature;
    }

    public String getExplanationQuery() {
        return explanationQuery;
    }

    // Setters
    public void setGptKey(String gptKey) {
        this.gptKey = gptKey;
    }

    public void setGptModel(String gptModel) {
        this.gptModel = gptModel;
    }

    public void setGptMaxTokens(int gptMaxTokens) {
        this.gptMaxTokens = gptMaxTokens;
    }

    public void setMaxWaitSeconds(int maxWaitSeconds) {
        this.maxWaitSeconds = maxWaitSeconds;
    }

    public void setModelTemperature(double modelTemperature) {
        this.modelTemperature = modelTemperature;
    }

    public void setExplanationQuery(String explanationQuery) {
        this.explanationQuery = explanationQuery;
    }
}

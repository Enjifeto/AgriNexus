package com.agrinexus.desktop;

import com.agrinexus.desktop.DesktopModels.AnalysisReportDto;
import com.agrinexus.desktop.DesktopModels.AnalysisRequestDto;
import com.agrinexus.desktop.DesktopModels.CropDto;
import com.agrinexus.desktop.DesktopModels.HistoryDto;
import com.agrinexus.desktop.DesktopModels.RuleCreateDto;
import com.agrinexus.desktop.DesktopModels.RuleDto;
import com.agrinexus.desktop.DesktopModels.SymptomDto;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;
import java.util.Map;

public class AgriNexusApiClient {

    private final HttpClient httpClient;
    private final ObjectMapper mapper;
    private volatile String baseUrl;

    public AgriNexusApiClient(String baseUrl) {
        this.baseUrl = normalizeBaseUrl(baseUrl);
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(5))
                .build();
        this.mapper = new ObjectMapper().registerModule(new JavaTimeModule());
    }

    public void setBaseUrl(String baseUrl) {
        this.baseUrl = normalizeBaseUrl(baseUrl);
    }

    public String getBaseUrl() {
        return baseUrl;
    }

    public boolean checkHealth() {
        try {
            HttpRequest request = HttpRequest.newBuilder(URI.create(baseUrl + "/api/v1/health"))
                    .timeout(Duration.ofSeconds(4))
                    .GET()
                    .build();
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            return response.statusCode() >= 200 && response.statusCode() < 300;
        } catch (Exception ex) {
            return false;
        }
    }

    public List<CropDto> fetchCrops() throws IOException, InterruptedException {
        return sendGet("/api/v1/crops", new TypeReference<>() {});
    }

    public List<SymptomDto> fetchSymptoms() throws IOException, InterruptedException {
        return sendGet("/api/v1/symptoms", new TypeReference<>() {});
    }

    public List<RuleDto> fetchRules(String category) throws IOException, InterruptedException {
        String path = "/api/v1/rules";
        if (category != null && !category.isBlank() && !"ALL".equals(category)) {
            path += "?category=" + URLEncoder.encode(category, StandardCharsets.UTF_8);
        }
        return sendGet(path, new TypeReference<>() {});
    }

    public AnalysisReportDto analyze(AnalysisRequestDto req) throws IOException, InterruptedException {
        String body = mapper.writeValueAsString(req);
        HttpRequest request = HttpRequest.newBuilder(URI.create(baseUrl + "/api/v1/analysis"))
                .timeout(Duration.ofSeconds(10))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();
        return send(request, new TypeReference<>() {});
    }

    public RuleDto createRule(RuleCreateDto dto) throws IOException, InterruptedException {
        String body = mapper.writeValueAsString(dto);
        HttpRequest request = HttpRequest.newBuilder(URI.create(baseUrl + "/api/v1/rules"))
                .timeout(Duration.ofSeconds(10))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();
        return send(request, new TypeReference<>() {});
    }

    public RuleDto toggleRuleActive(String code, boolean active) throws IOException, InterruptedException {
        String body = mapper.writeValueAsString(Map.of("active", active));
        String encoded = URLEncoder.encode(code, StandardCharsets.UTF_8);
        HttpRequest request = HttpRequest.newBuilder(URI.create(baseUrl + "/api/v1/rules/" + encoded + "/active"))
                .timeout(Duration.ofSeconds(10))
                .header("Content-Type", "application/json")
                .method("PATCH", HttpRequest.BodyPublishers.ofString(body))
                .build();
        return send(request, new TypeReference<>() {});
    }

    public void deleteRule(String code) throws IOException, InterruptedException {
        String encoded = URLEncoder.encode(code, StandardCharsets.UTF_8);
        HttpRequest request = HttpRequest.newBuilder(URI.create(baseUrl + "/api/v1/rules/" + encoded))
                .timeout(Duration.ofSeconds(10))
                .DELETE()
                .build();
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            throw new IOException(extractErrorMessage(response.statusCode(), response.body()));
        }
    }

    public List<HistoryDto> fetchHistory(int limit) throws IOException, InterruptedException {
        return sendGet("/api/v1/analysis/history?limit=" + limit, new TypeReference<>() {});
    }

    private <T> T sendGet(String path, TypeReference<T> type) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder(URI.create(baseUrl + path))
                .timeout(Duration.ofSeconds(10))
                .GET()
                .build();
        return send(request, type);
    }

    private <T> T send(HttpRequest request, TypeReference<T> type) throws IOException, InterruptedException {
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            throw new IOException(extractErrorMessage(response.statusCode(), response.body()));
        }
        return mapper.readValue(response.body(), type);
    }

    private String extractErrorMessage(int status, String body) {
        try {
            JsonNode node = mapper.readTree(body);
            if (node.hasNonNull("message")) {
                String msg = node.get("message").asText();
                if (node.has("details") && node.get("details").isArray() && !node.get("details").isEmpty()) {
                    StringBuilder sb = new StringBuilder(msg).append(" (");
                    for (int i = 0; i < node.get("details").size(); i++) {
                        if (i > 0) sb.append("; ");
                        sb.append(node.get("details").get(i).asText());
                    }
                    sb.append(")");
                    return sb.toString();
                }
                return msg;
            }
        } catch (Exception ignored) {
        }
        return "Server returned HTTP " + status;
    }

    private String normalizeBaseUrl(String raw) {
        String trimmed = raw == null || raw.isBlank() ? "http://localhost:8080" : raw.trim();
        return trimmed.endsWith("/") ? trimmed.substring(0, trimmed.length() - 1) : trimmed;
    }
}

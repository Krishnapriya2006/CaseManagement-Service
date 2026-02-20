package com.kce.casemangamentservices.common.clients;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class VirtualCourtClient {

    @Value("${virtual.service.url}")
    private String baseUrl;

    private final RestTemplate restTemplate;

    public VirtualCourtClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String scheduleZoomMeeting(String clerkEmail, String caseCnr, String caseTitle, String scheduledAtIso) {

        String url = baseUrl + "/api/virtual-court/hearings";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        // VirtualCourt uses these headers instead of JWT
        headers.set("X-User-Email", clerkEmail);
        headers.set("X-User-Role", "CLERK");

        Map<String, Object> body = new HashMap<>();
        body.put("caseNumber", caseCnr);
        body.put("caseTitle", caseTitle);
        body.put("scheduledAt", scheduledAtIso);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);

        ResponseEntity<Map> resp = restTemplate.exchange(url, HttpMethod.POST, entity, Map.class);

        Map responseBody = resp.getBody();
        if (responseBody == null || responseBody.get("joinUrl") == null) {
            throw new RuntimeException("VirtualCourt did not return joinUrl");
        }

        return String.valueOf(responseBody.get("joinUrl"));
    }
}

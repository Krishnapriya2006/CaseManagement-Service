package com.kce.casemangamentservices.common.clients;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.RestTemplate;

@Component
public class DocumentServiceClient {

    private final RestTemplate restTemplate;

    @Value("${document.service.url}")
    private String docBaseUrl;

    public DocumentServiceClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // Calls Document Service: GET /api/documents/cases/{caseNo}
    public boolean isDocumentBelongsToCase(String caseNo, String documentId, String bearerHeader) {

        String url = docBaseUrl + "/api/documents/cases/" + caseNo;

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", bearerHeader);

        try {
            ResponseEntity<DocumentResponse[]> resp = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    new HttpEntity<>(headers),
                    DocumentResponse[].class
            );

            DocumentResponse[] docs = resp.getBody();
            if (docs == null) return false;

            return Arrays.stream(docs).anyMatch(d -> documentId.equals(d.getId()));
        } catch (RestClientException e) {
            // Document service unreachable OR returned 401/403/500
            return false;
        }
    }

    // Minimal DTO matching DocumentService response
    public static class DocumentResponse {
        private String id;
        private String caseNo;

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }

        public String getCaseNo() { return caseNo; }
        public void setCaseNo(String caseNo) { this.caseNo = caseNo; }
    }
}

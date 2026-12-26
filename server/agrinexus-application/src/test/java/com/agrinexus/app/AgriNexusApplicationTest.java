package com.agrinexus.app;

import com.agrinexus.api.dto.AnalysisApiRequest;
import com.agrinexus.domain.model.AnalysisReport;
import com.agrinexus.domain.model.Crop;
import com.agrinexus.domain.model.GrowthStage;
import com.agrinexus.domain.model.SoilTexture;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("dev")
class AgriNexusApplicationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void bootsWithFlywayAndRunsRuleAnalysis() {
        ResponseEntity<Crop[]> cropsResponse = restTemplate.getForEntity("/api/v1/crops", Crop[].class);
        assertEquals(HttpStatus.OK, cropsResponse.getStatusCode());
        assertNotNull(cropsResponse.getBody());
        assertEquals(8, cropsResponse.getBody().length);

        AnalysisApiRequest request = new AnalysisApiRequest(
                "TOMATO",
                GrowthStage.VEGETATIVE,
                Set.of("YELLOWING_LEAVES", "STUNTED_GROWTH"),
                5.8,
                50.0,
                22.0,
                60.0,
                SoilTexture.LOAMY,
                "Integration test"
        );

        ResponseEntity<AnalysisReport> reportResponse =
                restTemplate.postForEntity("/api/v1/analysis", request, AnalysisReport.class);
        assertEquals(HttpStatus.OK, reportResponse.getStatusCode());
        assertNotNull(reportResponse.getBody());
        assertFalse(reportResponse.getBody().matches().isEmpty());
        assertEquals("NUT_NITROGEN_DEF", reportResponse.getBody().matches().get(0).ruleCode());
    }
}

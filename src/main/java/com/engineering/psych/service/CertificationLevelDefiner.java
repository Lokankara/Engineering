package com.engineering.psych.service;

import com.engineering.psych.domain.dto.DesignRequest;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
class CertificationLevelDefiner {

    public Map<String, String> defineCertificationLevels(DesignRequest request) {
        return Map.of(
                "basic", "CERTIFIED",
                "advanced", "REQUIRED",
                "expert", "RECOMMENDED",
                "specialized", "OPTIONAL"
        );
    }
}

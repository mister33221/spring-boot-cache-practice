package com.example.cachelab.support;

import com.example.cachelab.model.LoadProfile;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component
public class SummaryFormatter {
    public String format(String scenarioName, String strategyNames, LoadProfile profile, Map<String, Double> metrics) {
        StringBuilder sb = new StringBuilder();
        sb.append("情境: ").append(scenarioName).append("\n");
        sb.append("策略: ").append(strategyNames).append("\n");
        sb.append("負載: rps=").append(profile.getRps())
                .append(", duration=").append(profile.getDurationSeconds())
                .append("s, concurrency=").append(profile.getConcurrency())
                .append(", hotspotRatio=").append(profile.getHotspotRatio()).append("\n");
        sb.append("指標: hit_rate=").append(metrics.getOrDefault("hit_rate", 0.0))
                .append(", miss_rate=").append(metrics.getOrDefault("miss_rate", 0.0))
                .append(", avg_latency_ms=").append(metrics.getOrDefault("avg_latency_ms", 0.0))
                .append(", error_count=").append(metrics.getOrDefault("error_count", 0.0)).append("\n");
        sb.append("提示: 可用相同負載與策略重跑以驗證差異。\n");
        return sb.toString();
    }
}

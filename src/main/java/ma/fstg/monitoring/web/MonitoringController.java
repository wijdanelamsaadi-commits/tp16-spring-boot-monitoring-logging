package ma.fstg.monitoring.web;

import java.time.Instant;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MonitoringController {

    private static final Logger log = LoggerFactory.getLogger(MonitoringController.class);

    @GetMapping("/")
    public Map<String, String> home() {
        log.info("Home endpoint called");
        return Map.of(
                "application", "tp16-spring-boot-monitoring-logging",
                "message", "Monitoring and logging demo",
                "timestamp", Instant.now().toString()
        );
    }

    @GetMapping("/api/hello")
    public Map<String, String> hello() {
        log.info("Hello endpoint called");
        return Map.of("status", "OK", "message", "Hello from TP16 monitoring app");
    }

    @GetMapping("/api/warn")
    public Map<String, String> warn() {
        log.warn("Warning endpoint called for logging demonstration");
        return Map.of("status", "WARN_LOG_GENERATED");
    }
}

package fish.payara.qube;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class RiddlesManager {

    public static final ConcurrentHashMap<String, RiddleCacheWrapper> RIDDLE_MAP = new ConcurrentHashMap<>();
    private static final Logger LOG = LoggerFactory.getLogger(RiddlesManager.class);

    @Value("${OPEN_API_KEY}")
    private String openAiKey;

    @Value("${api.url:https://api.openai.com/v1/chat/completions}")
    private String apiUrl;

    private final RestTemplate restTemplate;

    public RiddlesManager(final RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @PostConstruct
    void init() {
        LOG.info("RiddlesManager initialized");
    }

    public RiddleResponse fetchRiddles(String userId) {
        RiddleCacheWrapper wrapper = RIDDLE_MAP.get(userId);
        if (wrapper != null) {
            return new RiddleResponse(wrapper.riddles());
        }

        var riddles = Set.copyOf(fetchRiddles());
        RIDDLE_MAP.put(userId, new RiddleCacheWrapper(riddles, Instant.now()));
        return new RiddleResponse(riddles);
    }

    private List<Riddle> fetchRiddles() {
        String requestBody = RiddlesUtil.generateRequestBody();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(openAiKey);

        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        try {
            ResponseEntity<String> response = restTemplate.exchange(
                    apiUrl,
                    HttpMethod.POST,
                    entity,
                    String.class
            );

            if (response.getStatusCode() == HttpStatus.OK) {
                LOG.info("Response status code: {}", response.getStatusCode().value());
                LOG.info("Response body: {}", response.getBody());

                List<Riddle> riddles = RiddlesUtil.processResponse(response.getBody());
                LOG.info("Processed Riddles: {}", riddles.toString());
                return riddles;
            }
        } catch (Exception e) {
            LOG.error("Error sending request to OpenAI", e);
        }

        return List.of();
    }

    @Scheduled(fixedRate = 300000)
    private void cleanUpCache() {
        LOG.info("Cleaning up Riddles: {}", RIDDLE_MAP.size());
        Instant cutoffTime = Instant.now().minus(Duration.ofMinutes(15));
        RIDDLE_MAP.entrySet().removeIf(entry -> {
            RiddleCacheWrapper wrapper = entry.getValue();
            return wrapper.lastUpdated().isBefore(cutoffTime);
        });
    }
}
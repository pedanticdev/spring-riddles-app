package fish.payara.qube;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/riddles")
@Validated
public class RiddleController {

    private static final Logger LOG = LoggerFactory.getLogger(RiddleController.class);

    private final RiddlesManager riddlesManager;

    public RiddleController(final RiddlesManager riddlesManager) {
        this.riddlesManager = riddlesManager;
    }

    @GetMapping(value = "/{userId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public RiddleResponse fetchRiddles(@NotEmpty @PathVariable String userId) {
        LOG.info("Fetching riddles for user: {}", userId);
        return riddlesManager.fetchRiddles(userId);
    }

    @PostMapping(value = "/submit",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public UserAnswerSubmissionResponse submitAnswer(@Valid @RequestBody UserAnswerSubmissionRequest request) {
        //TODO: Save answer to model
        return new UserAnswerSubmissionResponse(false, "");
    }
}
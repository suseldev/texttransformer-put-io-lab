package pl.put.poznan.transformer.rest;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.put.poznan.transformer.logic.TextTransformer;

import javax.servlet.http.HttpServletRequest;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * Handles GET and POST requests and returns the transformed text as JSON.
 */
@RestController
@RequestMapping(produces = MediaType.APPLICATION_JSON_VALUE)
public class TextTransformerController {

    private static final Logger logger = LoggerFactory.getLogger(TextTransformerController.class);

    /**
     * Reads the text from the URL. For example, {@code GET /hello?transforms=upper} returns {@code {"result":"HELLO"}}.
     *
     * @param text text from the URL
     * @param transforms optional transformation names in the order to apply them
     * @param request HTTP request used to read the client address
     * @return a map with the output under the key {@code result}
     */
    @GetMapping("/{text}")
    public Map<String, String> get(@PathVariable("text") String text,
                                   @RequestParam(value = "transforms", required = false) String[] transforms,
                                   HttpServletRequest request) {
        return transformText(text, transforms, request.getRemoteAddr());
    }

    /**
     * Handles {@code POST /api/transform} and {@code POST /{text}}.
     * Text from the URL takes priority over text from the request body.
     *
     * @param pathText text from the URL, if present
     * @param request JSON body with transformation names and optional text
     * @param httpRequest HTTP request used to read the client address
     * @return HTTP 200 with the result, or HTTP 400 if the text or transformation list is missing
     */
    @PostMapping(value = {"/api/transform", "/{text}"}, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Map<String, String>> post(@PathVariable(value = "text", required = false) String pathText,
                                                    @RequestBody TransformationRequest request,
                                                    HttpServletRequest httpRequest) {
        String text = pathText == null ? request.text : pathText;
        if (text == null || request.transformations == null) {
            logger.warn("Rejected POST request from {}: missing {}", httpRequest.getRemoteAddr(),
                    text == null ? "text" : "transformations");
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(transformText(text, request.transformations, httpRequest.getRemoteAddr()));
    }

    /**
     * Applies the transformations and logs the request.
     *
     * @param text input text
     * @param transforms transformation names
     * @param remoteAddr client address
     * @return a map with the transformed text under the key {@code result}
     */
    private Map<String, String> transformText(String text, String[] transforms, String remoteAddr) {
        String names = transforms == null ? "[]" : Arrays.toString(transforms).replace('\r', ' ').replace('\n', ' ');
        logger.debug("Applying transformations {} to {} characters", names, text.length());
        String result = new TextTransformer(transforms).transform(text);
        logger.debug("Output length: {} characters", result.length());
        logger.info("Completed request from {} for transformations {}", remoteAddr, names);
        return Map.of("result", result);
    }

    /**
     * Holds the data from a POST request.
     * The {@code transformations} field accepts a single name or an array of names.
     */
    public static final class TransformationRequest {

        @JsonProperty
        private String text;

        @JsonProperty
        @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
        private String[] transformations;

        /**
         * Reads a JSON array such as {@code ["lower", "capitalize"]} when the URL contains the text.
         *
         * @param transforms transformation names from the array
         * @return a request with the given transformations and no text
         */
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public static TransformationRequest fromArray(List<String> transforms) {
            TransformationRequest request = new TransformationRequest();
            request.transformations = transforms.toArray(new String[0]);
            return request;
        }
    }
}
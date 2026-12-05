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

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(produces = MediaType.APPLICATION_JSON_VALUE)
public class TextTransformerController {

    private static final Logger logger = LoggerFactory.getLogger(TextTransformerController.class);

    @GetMapping("/{text}")
    public Map<String, String> get(@PathVariable("text") String text,
                                   @RequestParam(value = "transforms", required = false) String[] transforms) {
        return transformText(text, transforms);
    }

    @PostMapping(value = {"/api/transform", "/{text}"}, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Map<String, String>> post(@PathVariable(value = "text", required = false) String pathText,
                                                    @RequestBody TransformationRequest request) {
        String text = pathText == null ? request.text : pathText;
        if (text == null || request.transformations == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(transformText(text, request.transformations));
    }

    private Map<String, String> transformText(String text, String[] transforms) {
        logger.debug("Applying transformations {}", Arrays.toString(transforms));
        String result = new TextTransformer(transforms).transform(text);
        return Map.of("result", result);
    }

    public static final class TransformationRequest {

        @JsonProperty
        private String text;

        @JsonProperty
        @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
        private String[] transformations;

        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public static TransformationRequest fromArray(List<String> transforms) {
            TransformationRequest request = new TransformationRequest();
            request.transformations = transforms.toArray(new String[0]);
            return request;
        }
    }
}
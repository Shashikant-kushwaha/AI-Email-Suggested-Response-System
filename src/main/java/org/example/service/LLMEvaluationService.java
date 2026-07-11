package org.example.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.*;
import org.example.util.ConfigUtil;

import java.io.IOException;

public class LLMEvaluationService {

    private static final String API_KEY =
            ConfigUtil.getProperty("openrouter.api.key");

    private static final String MODEL =
            "tencent/hy3:free";

    private static final String URL =
            "https://openrouter.ai/api/v1/chat/completions";

    private final OkHttpClient client = new OkHttpClient();

    public String evaluate(String expectedReply,
                           String generatedReply) {

        try {

            String prompt = """
                    You are evaluating an AI generated email.

                    Compare the Expected Reply and Generated Reply.

                    Score each item from 0 to 100.

                    Return ONLY valid JSON.

                    {
                      "similarity":0,
                      "professionalism":0,
                      "completeness":0,
                      "overall":0,
                      "reason":""
                    }

                    Expected Reply:
                    %s

                    Generated Reply:
                    %s
                    """
                    .formatted(expectedReply, generatedReply);

            String json =
                    "{"
                            + "\"model\":\"" + MODEL + "\","
                            + "\"messages\":[{\"role\":\"user\",\"content\":\""
                            + prompt.replace("\"", "\\\"")
                            + "\"}]"
                            + "}";

            RequestBody body =
                    RequestBody.create(
                            json,
                            MediaType.parse("application/json"));

            Request request =
                    new Request.Builder()
                            .url(URL)
                            .addHeader("Authorization",
                                    "Bearer " + API_KEY)
                            .addHeader("Content-Type",
                                    "application/json")
                            .addHeader("HTTP-Referer",
                                    "http://localhost")
                            .addHeader("X-Title",
                                    "AI Email Evaluator")
                            .post(body)
                            .build();

            Response response =
                    client.newCall(request).execute();

            String responseBody =
                    response.body().string();

            if (!response.isSuccessful()) {

                return responseBody;

            }

            ObjectMapper mapper =
                    new ObjectMapper();

            JsonNode node =
                    mapper.readTree(responseBody);

            return node.get("choices")
                    .get(0)
                    .get("message")
                    .get("content")
                    .asText();

        }

        catch (IOException e) {

            return e.getMessage();

        }

    }

}
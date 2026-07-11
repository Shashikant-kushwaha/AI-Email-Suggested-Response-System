package org.example.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.*;
import org.example.model.EmailPair;
import org.example.util.ConfigUtil;

import java.io.IOException;

public class AIService {

    private static final String API_KEY =
            ConfigUtil.getProperty("openrouter.api.key");

    private static final String URL =
            "https://openrouter.ai/api/v1/chat/completions";

    private final OkHttpClient client = new OkHttpClient();

    public String generateReply(String incomingEmail, EmailPair matchedEmail) {

        try {

            String prompt =
                    "You are an AI email assistant.\n\n"

                            + "Use the previous email and reply only as a reference.\n"

                            + "Do NOT copy the previous reply word-for-word.\n"

                            + "Write a NEW professional email reply with different wording but the same meaning.\n\n"

                            + "Previous Email:\n"
                            + matchedEmail.getEmail()

                            + "\n\nPrevious Reply:\n"
                            + matchedEmail.getReply()

                            + "\n\nIncoming Email:\n"
                            + incomingEmail

                            + "\n\nReturn only the new email reply.";

            String json =
                    "{"
                            + "\"model\":\"tencent/hy3:free\","
                            + "\"messages\":["
                            + "{"
                            + "\"role\":\"user\","
                            + "\"content\":\""
                            + prompt.replace("\"", "\\\"")
                            + "\""
                            + "}"
                            + "]"
                            + "}";

            RequestBody body = RequestBody.create(
                    json,
                    MediaType.parse("application/json")
            );

            Request request = new Request.Builder()
                    .url(URL)
                    .addHeader("Authorization", "Bearer " + API_KEY)
                    .addHeader("Content-Type", "application/json")
                    .addHeader("HTTP-Referer", "http://localhost")
                    .addHeader("X-Title", "AI Email Response System")
                    .post(body)
                    .build();

            Response response = client.newCall(request).execute();

            String responseBody = response.body().string();

            if (!response.isSuccessful()) {

                return "API Error " + response.code() + "\n" + responseBody;

            }

            ObjectMapper mapper = new ObjectMapper();

            JsonNode node = mapper.readTree(responseBody);

            return node.get("choices")
                    .get(0)
                    .get("message")
                    .get("content")
                    .asText();

        } catch (IOException e) {

            return e.getMessage();

        }

    }

}
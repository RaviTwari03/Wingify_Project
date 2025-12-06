package utils;

import okhttp3.*;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;

public class AIValidator {

    private static final String OPENAI_API_KEY = System.getenv("OPENAI_API_KEY");
    private static final String OPENAI_API_URL = "https://api.openai.com/v1/chat/completions";
    private static final OkHttpClient client = new OkHttpClient();

    /**
     * Classifies a dream name into "Good" or "Bad" using OpenAI API
     * @param dreamName The name of the dream to classify
     * @return "Good" or "Bad" classification
     */
    public static String classifyDream(String dreamName) {
        if (OPENAI_API_KEY == null || OPENAI_API_KEY.isEmpty()) {
            System.out.println("OPENAI_API_KEY not set. Skipping AI validation.");
            return null;
        }

        try {
            JSONObject requestBody = new JSONObject();
            requestBody.put("model", "gpt-3.5-turbo");
            
            JSONArray messages = new JSONArray();
            JSONObject systemMessage = new JSONObject();
            systemMessage.put("role", "system");
            systemMessage.put("content", "You are a dream classifier. Classify dreams as either 'Good' or 'Bad'. Good dreams are positive, pleasant, or neutral. Bad dreams are nightmares, scary, stressful, or negative. Respond with only one word: 'Good' or 'Bad'.");
            
            JSONObject userMessage = new JSONObject();
            userMessage.put("role", "user");
            userMessage.put("content", "Classify this dream: " + dreamName);
            
            messages.put(systemMessage);
            messages.put(userMessage);
            requestBody.put("messages", messages);
            requestBody.put("temperature", 0.3);
            requestBody.put("max_tokens", 10);

            RequestBody body = RequestBody.create(
                requestBody.toString(),
                MediaType.parse("application/json")
            );

            Request request = new Request.Builder()
                .url(OPENAI_API_URL)
                .addHeader("Authorization", "Bearer " + OPENAI_API_KEY)
                .addHeader("Content-Type", "application/json")
                .post(body)
                .build();

            try (Response response = client.newCall(request).execute()) {
                if (!response.isSuccessful()) {
                    System.out.println("API call failed: " + response.code());
                    return null;
                }

                String responseBody = response.body().string();
                JSONObject jsonResponse = new JSONObject(responseBody);
                String classification = jsonResponse
                    .getJSONArray("choices")
                    .getJSONObject(0)
                    .getJSONObject("message")
                    .getString("content")
                    .trim();

                // Ensure response is either "Good" or "Bad"
                if (classification.equalsIgnoreCase("Good")) {
                    return "Good";
                } else if (classification.equalsIgnoreCase("Bad")) {
                    return "Bad";
                } else {
                    System.out.println("Unexpected classification: " + classification);
                    return null;
                }
            }
        } catch (IOException e) {
            System.out.println("Error calling OpenAI API: " + e.getMessage());
            return null;
        }
    }

    /**
     * Checks if AI validation is enabled (API key is set)
     * @return true if API key is configured
     */
    public static boolean isAIValidationEnabled() {
        return OPENAI_API_KEY != null && !OPENAI_API_KEY.isEmpty();
    }
}

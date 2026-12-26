package http;

import java.util.Map;

public record Request(
        String method,
        String path,
        Map<String, String> query,
        Map<String, String> headers,
        String body
) {
}

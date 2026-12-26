package http;

import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RequestParserTest {
    @Test
    void parsesRequestFromFile() throws Exception {
        String raw = Files.readString(Path.of("requests/hello.txt"), StandardCharsets.UTF_8);
        Request request = RequestParser.parse(raw);

        assertEquals("GET", request.method());
        assertEquals("/hello", request.path());
        assertEquals("Илья", request.query().get("name"));
        assertEquals("localhost:8080", request.headers().get("host"));
        assertEquals("text/html", request.headers().get("accept"));
        assertEquals("", request.body());
    }

    @Test
    void parsesQueryParameters() {
        String raw = "GET /hello?name=Илья&city=Омск HTTP/1.1\r\n"
                + "Host: localhost\r\n"
                + "\r\n";
        Request request = RequestParser.parse(raw);

        assertEquals("/hello", request.path());
        assertEquals(Map.of("name", "Илья", "city", "Омск"), request.query());
    }

    @Test
    void parsesEmptyQuery() {
        String raw = "GET / HTTP/1.1\r\nHost: localhost\r\n\r\n";
        Request request = RequestParser.parse(raw);

        assertEquals("/", request.path());
        assertTrue(request.query().isEmpty());
    }

    @Test
    void headerNamesAreLowerCaseAndValuesTrimmed() {
        String raw = "GET / HTTP/1.1\r\n"
                + "hOsT: Example.COM\r\n"
                + "X-Test:   some value   \r\n"
                + "\r\n";
        Request request = RequestParser.parse(raw);

        assertEquals("Example.COM", request.headers().get("host"));
        assertEquals("some value", request.headers().get("x-test"));
    }

    @Test
    void parsesPostBodyWithNewlines() {
        String body = "first line\nsecond line\r\nthird line";
        String raw = "POST /echo HTTP/1.1\r\n"
                + "Host: localhost\r\n"
                + "Content-Type: text/plain\r\n"
                + "Content-Length: " + body.getBytes(StandardCharsets.UTF_8).length + "\r\n"
                + "\r\n"
                + body;
        Request request = RequestParser.parse(raw);

        assertEquals("POST", request.method());
        assertEquals("/echo", request.path());
        assertEquals("text/plain", request.headers().get("content-type"));
        assertEquals(body, request.body());
    }

    @Test
    void parsesBodyFromFile() throws Exception {
        String raw = Files.readString(Path.of("requests/echo.txt"), StandardCharsets.UTF_8);
        Request request = RequestParser.parse(raw);

        assertEquals("POST", request.method());
        assertEquals("/echo", request.path());
        assertEquals("hello world", request.body());
    }
}

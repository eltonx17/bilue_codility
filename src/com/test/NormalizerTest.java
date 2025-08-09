package com.test;

import org.junit.Test;

public class NormalizerTest {

    /* Tests the full URL */
    @Test
    public void testFullUrl() {
        String input = "https://example.com:8080/a/b/c";
        String expected = "https://example.com:8080/a/b/c";
        assertEquals(expected, Normalizer.normalize(input));
    }

    /* Tests the only the domain */
    @Test
    public void testOnlyDomain() {
        String input = "example.com";
        String expected = "http://example.com:80/";
        assertEquals(expected, Normalizer.normalize(input));
    }

    /* Tests the empty strings */
    @Test
    public void testEmptyString() {
        String input = "";
        String expected = "http://localhost:80/";
        assertEquals(expected, Normalizer.normalize(input));
    }

    /* Tests the only domain and protocol */
    @Test
    public void testProtocolDomain() {
        String input = "http://example.com";
        String expected = "http://example.com:80/";
        assertEquals(expected, Normalizer.normalize(input));
    }

    /* Tests the protocol, domain and port combination */
    @Test
    public void testProtocolDomainPort() {
        String input = "http://example.com:8080";
        String expected = "http://example.com:8080/";
        assertEquals(expected, Normalizer.normalize(input));
    }

    /* Tests the path only */
    @Test
    public void testPath() {
        String input = "/a/b";
        String expected = "http://localhost:80/a/b";
        assertEquals(expected, Normalizer.normalize(input));
    }

    /* Tests a scenario where there is a trailing slash */
    @Test
    public void testTrail() {
        String input = "example.com/a/b/";
        String expected = "http://example.com:80/a/b/";
        assertEquals(expected, Normalizer.normalize(input));
    }
}

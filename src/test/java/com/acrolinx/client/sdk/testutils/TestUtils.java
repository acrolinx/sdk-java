/* Copyright (c) 2018 Acrolinx GmbH */
package com.acrolinx.client.sdk.testutils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

public final class TestUtils {
  public static String readResource(String resourcePath) throws IOException {
    return new String(readResourceBytes(resourcePath), StandardCharsets.UTF_8);
  }

  public static String readResourceAsBase64(String resourcePath) throws IOException {
    return Base64.getEncoder().encodeToString(readResourceBytes(resourcePath));
  }

  private static byte[] readResourceBytes(String resourcePath) throws IOException {
    try (InputStream inputStream =
        Thread.currentThread().getContextClassLoader().getResourceAsStream(resourcePath)) {
      if (inputStream == null) {
        throw new IllegalArgumentException("Resource not found: " + resourcePath);
      }
      return inputStream.readAllBytes();
    }
  }

  private TestUtils() {
    throw new IllegalStateException();
  }
}

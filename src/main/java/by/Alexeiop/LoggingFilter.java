package by.Alexeiop;


import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.ext.Provider;
import jakarta.ws.rs.ext.ReaderInterceptor;
import jakarta.ws.rs.ext.ReaderInterceptorContext;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

@Provider
public class LoggingFilter implements ReaderInterceptor {

  @Override
  public Object aroundReadFrom(ReaderInterceptorContext context)
      throws IOException, WebApplicationException {

    System.out.println("=== REQUEST ===");
    System.out.println("Content-Type: " + context.getHeaders().getFirst("Content-Type"));

    InputStream originalStream = context.getInputStream();
    byte[] bytes = originalStream.readAllBytes();

    String body = new String(bytes, StandardCharsets.UTF_8);
    System.out.println("Body: " + body);
    System.out.println("=== END REQUEST ===\n");

    context.setInputStream(new ByteArrayInputStream(bytes));

    return context.proceed();
  }
}
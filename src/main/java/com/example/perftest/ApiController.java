package com.example.perftest;

import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiController {

  private final AtomicLong requestSeq = new AtomicLong();

  /** Quick health check — use in Gatling as a trivial GET. */
  @GetMapping("/health")
  public Map<String, String> health() {
    return Map.of("status", "UP");
  }

  /** Simple JSON hello; optional query for cache-busting under load. */
  @GetMapping("/api/hello")
  public Map<String, Object> hello(@RequestParam(defaultValue = "world") String name) {
    return Map.of(
        "message", "Hello, " + name + "!",
        "seq", requestSeq.incrementAndGet());
  }

  /**
   * Tiny CPU-ish work loop for non-trivial latency; {@code iterations} capped for safety (Gatling
   * can hammer this with different values).
   */
  @GetMapping("/api/work")
  public Map<String, Object> work(@RequestParam(defaultValue = "1000") int iterations) {
    int n = Math.min(Math.max(iterations, 1), 2_000_000);
    long acc = fibMod(n);
    return Map.of("iterations", n, "checksum", acc, "seq", requestSeq.incrementAndGet());
  }

  private static long fibMod(int iterations) {
    long a = 0;
    long b = 1;
    for (int i = 0; i < iterations; i++) {
      long t = (a + b) % 1_000_000_007L;
      a = b;
      b = t;
    }
    return b;
  }
}

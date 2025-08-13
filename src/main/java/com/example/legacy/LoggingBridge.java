package com.example.legacy;
import org.slf4j.Logger; import org.slf4j.LoggerFactory;
public class LoggingBridge {
  private static final Logger LOG = LoggerFactory.getLogger(LoggingBridge.class);
  public void info(String m){ LOG.info(m); }
}

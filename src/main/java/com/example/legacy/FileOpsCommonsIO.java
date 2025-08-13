package com.example.legacy;
import org.apache.commons.io.IOUtils;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
public class FileOpsCommonsIO {
  public String readSample(){
    try { return IOUtils.toString(new ByteArrayInputStream("hello".getBytes()), StandardCharsets.UTF_8); }
    catch(Exception e){ throw new RuntimeException(e); }
  }
}

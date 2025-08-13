package com.example.legacy;
import org.junit.Test; import static org.junit.Assert.*;
public class MediumSmokeTest {
  @Test public void ok(){
    GsonDeprecatedParser p = new GsonDeprecatedParser();
    assertTrue(p.parse("{\"x\":1}").has("x"));
    assertTrue(new GuavaOptionalUser().id("a").isPresent());
    assertNotNull(new JaxbMarshaller().write("x"));
  }
}

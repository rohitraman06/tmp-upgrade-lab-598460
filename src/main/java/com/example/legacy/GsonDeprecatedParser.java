package com.example.legacy;
import com.google.gson.*;
public class GsonDeprecatedParser {
  public JsonObject parse(String s){
    JsonParser p = new JsonParser(); // deprecated style
    JsonElement el = p.parse(s);
    char c = new JsonPrimitive("Z").getAsCharacter(); // legacy/deprecated usage
    return el.getAsJsonObject();
  }
}

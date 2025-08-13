package com.example.legacy;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
public class LegacyHttpClient {
  public String get(String url) throws Exception {
    try(CloseableHttpClient c = HttpClients.createDefault()){
      CloseableHttpResponse r = c.execute(new HttpGet(url));
      return EntityUtils.toString(r.getEntity(), "UTF-8");
    }
  }
}

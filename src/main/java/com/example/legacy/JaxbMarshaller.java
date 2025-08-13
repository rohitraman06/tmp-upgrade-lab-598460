package com.example.legacy;

import javax.xml.bind.*;
import javax.xml.namespace.QName;
import java.io.StringWriter;

public class JaxbMarshaller {
  public String write(Object o){
    try{
      Object toMarshal = o;
      JAXBContext ctx;
      if (!o.getClass().isAnnotationPresent(javax.xml.bind.annotation.XmlRootElement.class)) {
        // Marshal as <value>stringified</value>
        JAXBElement<String> elem = new JAXBElement<>(new QName("value"), String.class, String.valueOf(o));
        toMarshal = elem;
        ctx = JAXBContext.newInstance(String.class);
      } else {
        ctx = JAXBContext.newInstance(o.getClass());
      }
      Marshaller m = ctx.createMarshaller();
      m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
      StringWriter sw = new StringWriter();
      m.marshal(toMarshal, sw);
      return sw.toString();
    } catch (Exception e) { throw new RuntimeException(e); }
  }
}

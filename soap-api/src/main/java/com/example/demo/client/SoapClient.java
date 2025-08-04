
package com.example.demo.client;

import org.springframework.stereotype.Component;
import org.springframework.ws.client.core.WebServiceTemplate;

@Component
public class SoapClient {

    private final WebServiceTemplate template = new WebServiceTemplate();

    public Object call(String url, Object request) {
        return template.marshalSendAndReceive(url, request);
    }
}

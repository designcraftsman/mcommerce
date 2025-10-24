package com.clientui.exception;

import feign.codec.ErrorDecoder;

public class CustomErrorDecoder implements ErrorDecoder {


    private final ErrorDecoder defaultErrorDecoder = new Default();

    @Override
    public Exception decode(String invocationId, feign.Response response) {
        if (response.status() == 404) {
            return new ProductBadRequestException("Ressource non trouvée");
        }
        return defaultErrorDecoder.decode(invocationId, response);
    }

}

package com.testfile.demo.exception;

import java.util.Map;

public class ErrorResponse {
    private final String code;
    private final String message;
    private final Map<String, String> fields;

    public ErrorResponse(String code, String message, Map<String, String> fields) {
        this.code = code;
        this.message = message;
        this.fields = fields;
    }

    public String getCode() {
        return code;
    }

    public String getMesaage(){
        return message;
    }

    public Map<String, String> getFields() {
        return fields;
    }
}

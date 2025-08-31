package com.dto;

public class FieldTest {
    String value;
    String id;
    String label;

    public FieldTest(String value, String id,String label) {
        this.value = value;
        this.id = id;
        this.label=label;
    }

    public String getValue() {
        return value;
    }

    public String getId() {
        return id;
    }

    public String getLabel() {
        return label;
    }


}

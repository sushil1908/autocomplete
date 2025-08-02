package com.example.autocomplete.dto;

public class AutocompleteRequest {
    private String prefix;
    private int k = 5;

    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    public int getK() {
        return k;
    }

    public void setK(int k) {
        this.k = k;
    }
}

package com.ecc.table;

public class Cell {
    private String key;
    private String value;

    public Cell(String key, String value) {
        setKey(key);
        setValue(value);
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        if (!isValidAscii(key)) {
            throw new IllegalArgumentException("Key must be exactly 3 ASCII characters.");
        }
        this.key = key;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        if (!isValidAscii(value)) {
            throw new IllegalArgumentException("Value must be exactly 3 ASCII characters.");
        }
        this.value = value;
    }

    public static boolean isValidAscii(String str) {
        if (str == null || str.length() != 3) return false;
        for (char c : str.toCharArray()) {
            if (c < 33 || c > 126) return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return key + "\u21D4" + value; // ⇔
    }
}
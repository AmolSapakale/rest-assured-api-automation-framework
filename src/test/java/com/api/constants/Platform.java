package com.api.constants;

public enum Platform {

    OPS(1),
    FRONT_DESK(2);

    int code;

    private Platform(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}



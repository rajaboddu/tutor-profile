package com.profile.profile.enums;

public enum ProfileType {

    Tutor(0, "Tutor"), Student(1, "Student");

    private int code;

    private String name;

    ProfileType(int i, String name) {
        this.code = i;
        this.name = name;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}

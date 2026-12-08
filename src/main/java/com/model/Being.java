package com.model;
/**
 * Being enum specifies the types of beings that can be rescued
 * @author Fantastic Four
 */
public enum Being {
    CAT("CAT"), DOG("DOG"), PERSON("PERSON");
 
    public String str;  

    private Being(String str) {
        this.str = str;
    }
}

package com.model;
/**
 * UserType enum specifies the types of users in the system
 * @author Fantastic Four
 */
public enum UserType {
   VOLUNTEER("VOLUNTEER"),
   USER("USER");

    public String str;  

    private UserType(String str) {
        this.str = str;
    } 
}

package com.example.easynews.loginpage.model;
public class User {
    private String name;
    private String email;
    private String password;

    public User(){
        //For firestore, comment by Mohamed Ali
    }
    public User(String name, String email, String password){
        this.name = name;
        this.email = email;
        this.password = password;
    }
    public String getName(){ return name; }
    public void setName(String name){ this.name = name; }

}


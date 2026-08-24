package com.mypersonal.projects;

public class Reverser{
    private String text;
    private int number;

   public Reverser(String text, int number){
       this.text= text;
       this.number= number;

    }

    @Override
    public String toString() {
        return "Reverser{" +
                "text='" + text + '\'' +
                "text reversed='" + sbtext  + '\'' +
                ", number=" + number +
                ", sb=" + sb +
                '}';
    }

    public int getNumber() {
        return number;
    }

    public String getText(){
       return text;
    }

    void setText(){
       this.text= "Unathi";
    }

    void setNumber(){
       this.number= 3542;}


    StringBuilder sbtext = new StringBuilder(getText());

   StringBuilder sb  = new StringBuilder(getNumber());

}
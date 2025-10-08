package com.example.labguy;

import java.util.Date;

public class TextNote  {
    public String setTextConten;
    private String textConten;
    String title;
    public String CreatedDare;

    public TextNote(String title, Date createdDate, String content) {
    }

    public TextNote() {

    }

    public String getSetTextConten(){
        return textConten;
    }
    public void setTitle(String newTitle){
        this.title =  newTitle;
    }
    public void setTextConten(String newContent){
        this.textConten= newContent;
    }
    public String getSummary(){
        return title + ";" + textConten +"(" + CreatedDare + ")";
    }

    public String getTextContent() {

        return "";
    }
    //public Void setSetTextConten(String strOContent){
}

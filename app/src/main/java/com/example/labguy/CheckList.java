package com.example.labguy;

import java.util.ArrayList;
import java.util.List;

public class CheckList extends Note{
    @Override
    public String getSummary() {
        return "";
    }

    private List<String> items;
    private List<Boolean> checkState;

    public CheckList(String title){
        super(title);
        this.items = new ArrayList<>();
        this.checkState= new ArrayList<>();
    }
    /*public String getSummary(){
        StringBuilder summary = new StringBuilder();

        for (int 1 = 0;<items.size(); ){
            if (items.size() == checkState.size()){
                summary.append("-[ ").append(checkState.get(i)).append("\n");
            } /*else {
                //continue;
            }*/
        //}
        //return summary.toString();
    }//

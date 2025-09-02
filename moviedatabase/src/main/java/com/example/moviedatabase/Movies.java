package com.example.moviedatabase;

import java.io.Serializable;

public class Movies implements Serializable {
    private String title;
    private int year_of_release;
    private  String genre1,genre2,genre3;
    private  int running_time;
    private String production_company;
    private int budget;
    private int revenue;
    private static final long serialVersionUID = 7526472295622776147L;
    Movies(String title, int year_of_release, String genre1, String genre2, String genre3, int running_time, String production_company, int budget,
           int revenue)
    {
        this.title=title;
        this.year_of_release=year_of_release;
        this.genre1=genre1;
        this.genre2=genre2;
        this.genre3=genre3;
        this.running_time=running_time;
        this.production_company=production_company;
        this.budget=budget;
        this.revenue=revenue;
    }

    public String getTitle() {
        return title;
    }

    public int getYear_of_release() {
        return year_of_release;
    }

    public String getGenre1() {
        return genre1;
    }

    public String getGenre2() {
        return genre2;
    }

    public String getGenre3() {
        return genre3;
    }

    public int getRunning_time() {
        return running_time;
    }

    public String getProduction_company() {
        return production_company;
    }

    public int getBudget() {
        return budget;
    }

    public int getRevenue() {
        return revenue;
    }

    public void setProduction_company(String production_company) {
        this.production_company = production_company;
    }

    public void print()
    {
        System.out.print("Name: "+ title+". Genre: ");
        if(!genre1.equals(""))System.out.print(genre1+",");
        if(!genre2.equals("")) System.out.print(genre2+",");
        if(!genre3.equals("")) System.out.print(genre3+",");
        System.out.println(" Release Year: "+year_of_release+". Running Time: "+running_time+". Production Company: "+production_company+". Budget: "+budget+". Revenue: "+revenue+".");
    }
}

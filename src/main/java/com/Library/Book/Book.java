package com.Library.Book;

public class Book {
    private int Id ;
    private String Title ;
    private  String Author ;
    private int Year ;

    public Book ( int Id , String Title , String Author , int Year ){
        this.Id = Id ;
        this.Title=Title ;
        this.Author=Author ;
        this.Year=Year ;
    }
    public void setId (int Id){
        this.Id = Id ;
    }
    public void setTitle (String Title ){
        this.Title= Title ;
    }
    public void setAuthor (String Author ){
        this.Author= Author ;
    }
    public void setYear (int Year ){
        this.Year=Year;
    }
    public int getId(){
        return this.Id ;
    }
    public String  getTitle (){
        return this.Title ;
    }
    public String getAuthor (){
        return this.Author ;
    }
    public int getYear  (){
        return this.Year ;
    }
}

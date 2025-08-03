package com.restaurant;

public class CuisineFactory {


    private static CuisineFactory c;

    private CuisineFactory() {
    }

    public Cuisine getCusine(String cuisine){

        if (cuisine.equalsIgnoreCase("Chinese")){
            return new ChineseCuisine();
        }else if(cuisine.equalsIgnoreCase("Italian")){
            return new ItalianCuisine();
        }else{
            throw new UnservableCuisineRequestException("");
        }

    }



    public static CuisineFactory getCuisineFactory(){
        if(c==null){
            return new CuisineFactory();
        }else {
            return c;
        }
    }

}

package com.Bakers.Bakery;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.NoSuchElementException;

@Component
public class CakeBaker {

    Map<String, Frosting> frostings;
    Map<String,Syrup> syrups;

    @Autowired
    public CakeBaker(Map<String, Frosting> frostings, Map<String,Syrup> syrups) {
        this.frostings = frostings;
        this.syrups = syrups;
    }

    public void bakeCake(String frostingFlavour, String syrupFlavour) {
        Frosting frosting;
        Syrup syrup;
        if(frostingFlavour.equalsIgnoreCase("Chocolate")){
           frosting =frostings.get("chocolateFrosting");
        }else if(frostingFlavour.equalsIgnoreCase("Strawberry")){
            frosting =frostings.get("strawberryFrosting");
        }else{
            throw  new NoSuchElementException("Frosting flavour not available");
        }

        if(syrupFlavour.equalsIgnoreCase("Chocolate")){
            syrup =syrups.get("chocolateSyrup");
        }else if(syrupFlavour.equalsIgnoreCase("Strawberry")){
            syrup =syrups.get("strawberrySyrup");
        }else{
            throw  new NoSuchElementException("Syrup flavour not availablee");
        }


        System.out.println("Baking Cake with");
        System.out.println("Frosting: "+frosting.getFroatingType());
        System.out.println("Syrup: "+syrup.getSyrupType());
    }
}

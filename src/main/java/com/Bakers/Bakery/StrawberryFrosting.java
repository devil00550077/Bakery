package com.Bakers.Bakery;

import org.springframework.stereotype.Component;

@Component
public class StrawberryFrosting implements Frosting {
    @Override
    public String getFroatingType() {
        return "Strawberry";
    }
}

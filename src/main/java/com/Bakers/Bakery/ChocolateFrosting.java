package com.Bakers.Bakery;

import org.springframework.stereotype.Component;

@Component
public class ChocolateFrosting implements  Frosting {
    @Override
    public String getFroatingType() {
        return "Chocolate";
    }
}

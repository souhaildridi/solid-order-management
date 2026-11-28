package com.entreprise.discount;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RemisePremiumTest {
    @Test
    void doitAppliquerLaRemisePremium() {
        StrategieRemise remise = new RemisePremium();
        BigDecimal resultat = remise.appliquer(new BigDecimal("200.00"));
        assertEquals(0, new BigDecimal("160.00").compareTo(resultat));
    }
}

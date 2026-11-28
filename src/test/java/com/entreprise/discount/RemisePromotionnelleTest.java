package com.entreprise.discount;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RemisePromotionnelleTest {
    @Test
    void doitAppliquerLaRemisePromotionnelle() {
        StrategieRemise remise = new RemisePromotionnelle();
        BigDecimal resultat = remise.appliquer(new BigDecimal("200.00"));
        assertEquals(0, new BigDecimal("170.00").compareTo(resultat));
    }
}

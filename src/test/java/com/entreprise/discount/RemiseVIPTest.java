package com.entreprise.discount;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RemiseVIPTest {
    @Test
    void doitAppliquerLaRemiseVIP() {
        StrategieRemise remise = new RemiseVIP();
        BigDecimal resultat = remise.appliquer(new BigDecimal("200.00"));
        assertEquals(0, new BigDecimal("180.00").compareTo(resultat));
    }
}

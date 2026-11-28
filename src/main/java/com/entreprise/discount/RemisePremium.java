package com.entreprise.discount;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Remise Premium : 20 %. */
public class RemisePremium implements StrategieRemise {
    private static final BigDecimal COEFFICIENT = new BigDecimal("0.80");

    @Override
    public BigDecimal appliquer(BigDecimal montant) {
        return montant.multiply(COEFFICIENT).setScale(2, RoundingMode.HALF_UP);
    }
}

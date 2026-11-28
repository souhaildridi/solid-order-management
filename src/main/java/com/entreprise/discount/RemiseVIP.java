package com.entreprise.discount;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Remise VIP : 10 %. */
public class RemiseVIP implements StrategieRemise {
    private static final BigDecimal COEFFICIENT = new BigDecimal("0.90");

    @Override
    public BigDecimal appliquer(BigDecimal montant) {
        return montant.multiply(COEFFICIENT).setScale(2, RoundingMode.HALF_UP);
    }
}

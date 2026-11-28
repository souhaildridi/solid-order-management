package com.entreprise.discount;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Remise Standard : 0 %. */
public class RemiseStandard implements StrategieRemise {
    private static final BigDecimal COEFFICIENT = new BigDecimal("1.00");

    @Override
    public BigDecimal appliquer(BigDecimal montant) {
        return montant.multiply(COEFFICIENT).setScale(2, RoundingMode.HALF_UP);
    }
}

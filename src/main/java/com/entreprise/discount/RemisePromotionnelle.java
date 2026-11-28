package com.entreprise.discount;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Remise Promotionnelle : 15 %. */
public class RemisePromotionnelle implements StrategieRemise {
    private static final BigDecimal COEFFICIENT = new BigDecimal("0.85");

    @Override
    public BigDecimal appliquer(BigDecimal montant) {
        return montant.multiply(COEFFICIENT).setScale(2, RoundingMode.HALF_UP);
    }
}

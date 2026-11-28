package com.entreprise.discount;

import java.math.BigDecimal;

/** Abstraction OCP : toute nouvelle remise implémente cette interface. */
public interface StrategieRemise {
    /** @return le montant après application de la remise. */
    BigDecimal appliquer(BigDecimal montant);
}

package de.dkfz.esr.kc_dto.trial.teapot.annotation;

/*-
 * #%L
 * Knowledge Worker
 * %%
 * Copyright (C) 2022 - 2023 Deutsches Krebsforschungszentrum and other contributors, https://www.dkfz.de/
 * %%
 * SPDX-FileCopyrightText: 2022 Deutsches Krebsforschungszentrum and other contributors, https://www.dkfz.de/
 * SPDX-License-Identifier: MIT License
 *
 * For more Details see LICENSE.txt
 * #L%
 */

import com.google.gson.annotations.SerializedName;
import de.dkfz.esr.json_library.GsonClass;

import java.util.Objects;

public class TeapotEligibilityCriterion extends GsonClass {

    @SerializedName(value = "type", alternate = "teapot/type")
    private String type;
    @SerializedName(value = "id", alternate = {"oncotree/id", "oncotree/symbol", "hgnc/id",
            "teapot.scores/id"})
    private String id;
    @SerializedName(value = "variant", alternate = "teapot.gene/variant")
    private TeapotVariant geneVariant;
    // score
    @SerializedName(value = "value", alternate = "teapot.scores/value")
    private String scoreValue;

    public String getType() {
        return type;
    }

    public String getId() {
        return id;
    }

    public TeapotVariant getGeneVariant() {
        return geneVariant;
    }

    public String getScoreValue() {
        return scoreValue;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.id, this.geneVariant, this.scoreValue);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TeapotEligibilityCriterion)) {
            return false;
        }
        TeapotEligibilityCriterion criterion = (TeapotEligibilityCriterion) obj;
        return criterion.hashCode() == this.hashCode();
    }
}

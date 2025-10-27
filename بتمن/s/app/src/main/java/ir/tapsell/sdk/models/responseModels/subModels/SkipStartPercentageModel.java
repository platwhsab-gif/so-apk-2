package ir.tapsell.sdk.models.responseModels.subModels;

import e3.c;
import java.io.Serializable;

/* loaded from: classes.dex */
public class SkipStartPercentageModel implements Serializable {
    public static final int TYPE_DISABLE_BACK = 1;

    @c("skipStartPercentage")
    private Integer skipStartPercentage;

    @c("type")
    private Integer type;

    public Integer getSkipStartPercentage() {
        return this.skipStartPercentage;
    }

    public Integer getType() {
        return this.type;
    }

    public void setSkipStartPercentage(Integer num) {
        this.skipStartPercentage = num;
    }

    public void setType(Integer num) {
        this.type = num;
    }
}

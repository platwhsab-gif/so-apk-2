package ir.tapsell.sdk.models.requestModels;

import e3.c;
import ir.tapsell.sdk.models.AdTypeEnum;
import ir.tapsell.sdk.models.StateEnum;
import java.io.Serializable;
import java.util.UUID;

/* loaded from: classes.dex */
public class UpdateSuggestionJsonParams implements Serializable {

    @c("newState")
    private StateEnum newState;
    private transient UUID suggestionId;

    @c("zoneType")
    private AdTypeEnum zoneType;

    public UpdateSuggestionJsonParams(UUID uuid, StateEnum stateEnum, AdTypeEnum adTypeEnum) {
        this.suggestionId = uuid;
        this.newState = stateEnum;
        this.zoneType = adTypeEnum;
    }

    public StateEnum getNewState() {
        return this.newState;
    }

    public UUID getSuggestionId() {
        return this.suggestionId;
    }

    public AdTypeEnum getZoneType() {
        return this.zoneType;
    }
}

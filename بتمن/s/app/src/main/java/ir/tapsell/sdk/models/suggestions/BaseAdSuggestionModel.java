package ir.tapsell.sdk.models.suggestions;

import e3.c;
import ir.tapsell.sdk.models.creatives.BaseCreativeModel;
import ir.tapsell.sdk.models.responseModels.subModels.SuggestionValidationRuleModel;
import java.io.Serializable;
import java.util.UUID;

/* loaded from: classes.dex */
public abstract class BaseAdSuggestionModel<T extends BaseCreativeModel> implements Serializable {

    @c("callToActionId")
    private UUID callToActionId;

    @c("creative")
    private T creative;

    @c("description")
    private String description;

    @c("expirationTimeInMillis")
    private Long expirationTimeInMillis;

    @c("iconUrl")
    private String iconUrl;

    @c("suggestionId")
    private UUID suggestionId;

    @c("suggestionValidationRule")
    private SuggestionValidationRuleModel suggestionValidationRule;

    @c("title")
    private String title;

    @c("filledIsReported")
    private boolean filledIsReported = false;

    @c("doingIsReported")
    private boolean doingIsReported = false;

    @c("doneIsReported")
    private boolean doneIsReported = false;

    @c("clickIsReported")
    private boolean clickIsReported = false;

    public UUID getCallToActionId() {
        return this.callToActionId;
    }

    public T getCreative() {
        return this.creative;
    }

    public String getDescription() {
        return this.description;
    }

    public Long getExpirationTimeInMillis() {
        return this.expirationTimeInMillis;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public UUID getSuggestionId() {
        return this.suggestionId;
    }

    public SuggestionValidationRuleModel getSuggestionValidationRule() {
        return this.suggestionValidationRule;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isClickReported() {
        return this.clickIsReported;
    }

    public boolean isDoingReported() {
        return this.doingIsReported;
    }

    public boolean isDoneReported() {
        return this.doneIsReported;
    }

    public boolean isFilledReported() {
        return this.filledIsReported;
    }

    public void setCallToActionId(UUID uuid) {
        this.callToActionId = uuid;
    }

    public void setClickIsReported(boolean z8) {
        this.clickIsReported = this.clickIsReported;
    }

    public void setCreative(T t8) {
        this.creative = t8;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setDoingIsReported(boolean z8) {
        this.doingIsReported = z8;
    }

    public void setDoneIsReported(boolean z8) {
        this.doneIsReported = z8;
    }

    public void setExpirationTimeInMillis(Long l8) {
        this.expirationTimeInMillis = l8;
    }

    public void setFilledIsReported(boolean z8) {
        this.filledIsReported = z8;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public void setSuggestionId(UUID uuid) {
        this.suggestionId = uuid;
    }

    public void setSuggestionValidationRule(SuggestionValidationRuleModel suggestionValidationRuleModel) {
        this.suggestionValidationRule = suggestionValidationRuleModel;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}

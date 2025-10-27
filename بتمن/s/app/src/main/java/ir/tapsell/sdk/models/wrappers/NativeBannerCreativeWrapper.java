package ir.tapsell.sdk.models.wrappers;

import ir.tapsell.sdk.models.CreativeTypeEnum;
import ir.tapsell.sdk.models.creatives.NativeBannerCreativeModel;

/* loaded from: classes.dex */
public class NativeBannerCreativeWrapper extends NativeBannerCreativeModel {
    @Override // ir.tapsell.sdk.models.creatives.BaseCreativeModel
    public boolean isSupported() {
        return (getIconUrl() == null || getCallToActionText() == null || getCallToActionUrl() == null || getCreativeType() == null || (getCreativeType() != CreativeTypeEnum.CONTENT && (getCreativeType() != CreativeTypeEnum.INSTALL || getRate() == null)) || (getPortraitStaticImageUrl() == null && getLandscapeStaticImageUrl() == null)) ? false : true;
    }

    @Override // ir.tapsell.sdk.models.creatives.BaseCreativeModel
    public boolean isValid() {
        return (getCallToActionUrl() == null || getCallToActionText() == null || !isSupported()) ? false : true;
    }
}

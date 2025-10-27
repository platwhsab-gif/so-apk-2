package com.google.android.gms.ads.internal.overlay;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzakb;

@zzadh
/* loaded from: classes.dex */
public final class zzr extends zzd {
    public zzr(Activity activity) {
        super(activity);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzd, com.google.android.gms.internal.ads.zzaap
    public final void d7(Bundle bundle) {
        zzakb.l("AdOverlayParcel is null or does not contain valid overlay type.");
        this.f5127s = 3;
        this.f5115g.finish();
    }
}

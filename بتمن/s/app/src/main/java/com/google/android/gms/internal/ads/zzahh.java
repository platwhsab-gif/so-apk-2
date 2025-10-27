package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.reward.RewardItem;

@zzadh
/* loaded from: classes.dex */
public final class zzahh implements RewardItem {

    /* renamed from: a, reason: collision with root package name */
    private final zzagu f7846a;

    public zzahh(zzagu zzaguVar) {
        this.f7846a = zzaguVar;
    }

    @Override // com.google.android.gms.ads.reward.RewardItem
    public final int o0() {
        zzagu zzaguVar = this.f7846a;
        if (zzaguVar == null) {
            return 0;
        }
        try {
            return zzaguVar.o0();
        } catch (RemoteException e8) {
            zzane.e("Could not forward getAmount to RewardItem", e8);
            return 0;
        }
    }

    @Override // com.google.android.gms.ads.reward.RewardItem
    public final String x() {
        zzagu zzaguVar = this.f7846a;
        if (zzaguVar == null) {
            return null;
        }
        try {
            return zzaguVar.x();
        } catch (RemoteException e8) {
            zzane.e("Could not forward getType to RewardItem", e8);
            return null;
        }
    }
}

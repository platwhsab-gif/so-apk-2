package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* loaded from: classes.dex */
final class v6 implements com.google.android.gms.ads.internal.gmsg.zzv<zzaqw> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ u6 f7226a;

    v6(u6 u6Var) {
        this.f7226a = u6Var;
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final /* synthetic */ void zza(zzaqw zzaqwVar, Map map) {
        if (map != null) {
            String str = (String) map.get("height");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                int i8 = Integer.parseInt(str);
                synchronized (this.f7226a) {
                    if (this.f7226a.I != i8) {
                        this.f7226a.I = i8;
                        this.f7226a.requestLayout();
                    }
                }
            } catch (Exception e8) {
                zzane.e("Exception occurred while getting webview content height", e8);
            }
        }
    }
}

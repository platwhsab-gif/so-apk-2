package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* loaded from: classes.dex */
final class k6 implements com.google.android.gms.ads.internal.gmsg.zzv<zzaqw> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ j6 f6811a;

    k6(j6 j6Var) {
        this.f6811a = j6Var;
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
                synchronized (this.f6811a) {
                    if (this.f6811a.H != i8) {
                        this.f6811a.H = i8;
                        this.f6811a.requestLayout();
                    }
                }
            } catch (Exception e8) {
                zzane.e("Exception occurred while getting webview content height", e8);
            }
        }
    }
}

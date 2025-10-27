package com.google.android.gms.ads.internal.gmsg;

import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.internal.ads.zzakk;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzaqw;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
final class g implements zzv<zzaqw> {
    g() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final /* synthetic */ void zza(zzaqw zzaqwVar, Map map) {
        zzaqw zzaqwVar2 = zzaqwVar;
        WindowManager windowManager = (WindowManager) zzaqwVar2.getContext().getSystemService("window");
        zzbv.f();
        DisplayMetrics displayMetricsB = zzakk.b(windowManager);
        int i8 = displayMetricsB.widthPixels;
        int i9 = displayMetricsB.heightPixels;
        int[] iArr = new int[2];
        HashMap map2 = new HashMap();
        ((View) zzaqwVar2).getLocationInWindow(iArr);
        map2.put("xInPixels", Integer.valueOf(iArr[0]));
        map2.put("yInPixels", Integer.valueOf(iArr[1]));
        map2.put("windowWidthInPixels", Integer.valueOf(i8));
        map2.put("windowHeightInPixels", Integer.valueOf(i9));
        zzaqwVar2.d("locationReady", map2);
        zzane.i("GET LOCATION COMPILED");
    }
}

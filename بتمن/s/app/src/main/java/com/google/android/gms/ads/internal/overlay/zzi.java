package com.google.android.gms.ads.internal.overlay;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzaqw;

@VisibleForTesting
@zzadh
/* loaded from: classes.dex */
public final class zzi {

    /* renamed from: a, reason: collision with root package name */
    public final int f5135a;

    /* renamed from: b, reason: collision with root package name */
    public final ViewGroup.LayoutParams f5136b;

    /* renamed from: c, reason: collision with root package name */
    public final ViewGroup f5137c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f5138d;

    public zzi(zzaqw zzaqwVar) throws c {
        this.f5136b = zzaqwVar.getLayoutParams();
        ViewParent parent = zzaqwVar.getParent();
        this.f5138d = zzaqwVar.r2();
        if (parent == null || !(parent instanceof ViewGroup)) {
            throw new c("Could not get the parent of the WebView for an overlay.");
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        this.f5137c = viewGroup;
        this.f5135a = viewGroup.indexOfChild(zzaqwVar.getView());
        viewGroup.removeView(zzaqwVar.getView());
        zzaqwVar.t5(true);
    }
}

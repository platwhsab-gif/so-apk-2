package com.google.android.gms.ads.internal.overlay;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzald;

@VisibleForTesting
@zzadh
/* loaded from: classes.dex */
final class d extends RelativeLayout {

    /* renamed from: g, reason: collision with root package name */
    @VisibleForTesting
    private zzald f5097g;

    /* renamed from: h, reason: collision with root package name */
    @VisibleForTesting
    boolean f5098h;

    public d(Context context, String str, String str2) {
        super(context);
        zzald zzaldVar = new zzald(context, str);
        this.f5097g = zzaldVar;
        zzaldVar.h(str2);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f5098h) {
            return false;
        }
        this.f5097g.k(motionEvent);
        return false;
    }
}

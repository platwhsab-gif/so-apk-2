package com.google.android.gms.ads.internal;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.widget.ViewSwitcher;
import com.google.android.gms.internal.ads.zzakb;
import com.google.android.gms.internal.ads.zzald;
import com.google.android.gms.internal.ads.zzamt;
import com.google.android.gms.internal.ads.zzaqw;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class zzbx extends ViewSwitcher {

    /* renamed from: g, reason: collision with root package name */
    private final zzald f5331g;

    /* renamed from: h, reason: collision with root package name */
    private final zzamt f5332h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f5333i;

    public zzbx(Context context, String str, String str2, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener) {
        super(context);
        zzald zzaldVar = new zzald(context);
        this.f5331g = zzaldVar;
        zzaldVar.a(str);
        zzaldVar.h(str2);
        this.f5333i = true;
        if (context instanceof Activity) {
            this.f5332h = new zzamt((Activity) context, this, onGlobalLayoutListener, onScrollChangedListener);
        } else {
            this.f5332h = new zzamt(null, this, onGlobalLayoutListener, onScrollChangedListener);
        }
        this.f5332h.e();
    }

    public final zzald a() {
        return this.f5331g;
    }

    public final void b() {
        zzakb.l("Disable position monitoring on adFrame.");
        zzamt zzamtVar = this.f5332h;
        if (zzamtVar != null) {
            zzamtVar.f();
        }
    }

    public final void c() {
        zzakb.l("Enable debug gesture detector on adFrame.");
        this.f5333i = true;
    }

    public final void d() {
        zzakb.l("Disable debug gesture detector on adFrame.");
        this.f5333i = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onAttachedToWindow() {
        super.onAttachedToWindow();
        zzamt zzamtVar = this.f5332h;
        if (zzamtVar != null) {
            zzamtVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zzamt zzamtVar = this.f5332h;
        if (zzamtVar != null) {
            zzamtVar.b();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f5333i) {
            return false;
        }
        this.f5331g.k(motionEvent);
        return false;
    }

    @Override // android.widget.ViewAnimator, android.view.ViewGroup
    public final void removeAllViews() {
        ArrayList arrayList = new ArrayList();
        int i8 = 0;
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            KeyEvent.Callback childAt = getChildAt(i9);
            if (childAt != null && (childAt instanceof zzaqw)) {
                arrayList.add((zzaqw) childAt);
            }
        }
        super.removeAllViews();
        int size = arrayList.size();
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            ((zzaqw) obj).destroy();
        }
    }
}

package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.PopupWindow;

@TargetApi(19)
@zzadh
/* loaded from: classes.dex */
public final class zzabq extends zzabn {

    /* renamed from: i, reason: collision with root package name */
    private Object f7488i;

    /* renamed from: j, reason: collision with root package name */
    private PopupWindow f7489j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f7490k;

    zzabq(Context context, zzaji zzajiVar, zzaqw zzaqwVar, zzabm zzabmVar) {
        super(context, zzajiVar, zzaqwVar, zzabmVar);
        this.f7488i = new Object();
        this.f7490k = false;
    }

    private final void g() {
        synchronized (this.f7488i) {
            this.f7490k = true;
            Context context = this.f7471b;
            if ((context instanceof Activity) && ((Activity) context).isDestroyed()) {
                this.f7489j = null;
            }
            PopupWindow popupWindow = this.f7489j;
            if (popupWindow != null) {
                if (popupWindow.isShowing()) {
                    this.f7489j.dismiss();
                }
                this.f7489j = null;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzabf, com.google.android.gms.internal.ads.zzalc
    public final void cancel() {
        g();
        super.cancel();
    }

    @Override // com.google.android.gms.internal.ads.zzabf
    protected final void e(int i8) {
        g();
        super.e(i8);
    }

    @Override // com.google.android.gms.internal.ads.zzabn
    protected final void f() {
        Context context = this.f7471b;
        Window window = context instanceof Activity ? ((Activity) context).getWindow() : null;
        if (window == null || window.getDecorView() == null || ((Activity) this.f7471b).isDestroyed()) {
            return;
        }
        FrameLayout frameLayout = new FrameLayout(this.f7471b);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.addView(this.f7472c.getView(), -1, -1);
        synchronized (this.f7488i) {
            if (this.f7490k) {
                return;
            }
            PopupWindow popupWindow = new PopupWindow((View) frameLayout, 1, 1, false);
            this.f7489j = popupWindow;
            popupWindow.setOutsideTouchable(true);
            this.f7489j.setClippingEnabled(false);
            zzane.f("Displaying the 1x1 popup off the screen.");
            try {
                this.f7489j.showAtLocation(window.getDecorView(), 0, -1, -1);
            } catch (Exception unused) {
                this.f7489j = null;
            }
        }
    }
}

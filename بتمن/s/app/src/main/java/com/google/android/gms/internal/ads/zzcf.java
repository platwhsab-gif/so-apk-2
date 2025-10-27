package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes.dex */
public abstract class zzcf implements zzce {

    /* renamed from: z, reason: collision with root package name */
    protected static volatile zzcz f8834z;

    /* renamed from: g, reason: collision with root package name */
    protected MotionEvent f8835g;

    /* renamed from: p, reason: collision with root package name */
    protected double f8844p;

    /* renamed from: q, reason: collision with root package name */
    private double f8845q;

    /* renamed from: r, reason: collision with root package name */
    private double f8846r;

    /* renamed from: s, reason: collision with root package name */
    protected float f8847s;

    /* renamed from: t, reason: collision with root package name */
    protected float f8848t;

    /* renamed from: u, reason: collision with root package name */
    protected float f8849u;

    /* renamed from: v, reason: collision with root package name */
    protected float f8850v;

    /* renamed from: y, reason: collision with root package name */
    protected DisplayMetrics f8853y;

    /* renamed from: h, reason: collision with root package name */
    protected LinkedList<MotionEvent> f8836h = new LinkedList<>();

    /* renamed from: i, reason: collision with root package name */
    protected long f8837i = 0;

    /* renamed from: j, reason: collision with root package name */
    protected long f8838j = 0;

    /* renamed from: k, reason: collision with root package name */
    protected long f8839k = 0;

    /* renamed from: l, reason: collision with root package name */
    protected long f8840l = 0;

    /* renamed from: m, reason: collision with root package name */
    protected long f8841m = 0;

    /* renamed from: n, reason: collision with root package name */
    protected long f8842n = 0;

    /* renamed from: o, reason: collision with root package name */
    protected long f8843o = 0;

    /* renamed from: w, reason: collision with root package name */
    private boolean f8851w = false;

    /* renamed from: x, reason: collision with root package name */
    protected boolean f8852x = false;

    protected zzcf(Context context) {
        try {
            if (((Boolean) zzkb.g().c(zznk.f9589y2)).booleanValue()) {
                kd.g();
            } else {
                oe.a(f8834z);
            }
            this.f8853y = context.getResources().getDisplayMetrics();
        } catch (Throwable unused) {
        }
    }

    private final String j(Context context, String str, boolean z8, View view, Activity activity, byte[] bArr) {
        int i8;
        zzba zzbaVarI;
        try {
            if (z8) {
                zzbaVarI = h(context, view, activity);
                this.f8851w = true;
            } else {
                zzbaVarI = i(context, null);
            }
            if (zzbaVarI != null && zzbaVarI.e() != 0) {
                return kd.a(zzbaVarI, str);
            }
            return Integer.toString(5);
        } catch (UnsupportedEncodingException | GeneralSecurityException unused) {
            i8 = 7;
            return Integer.toString(i8);
        } catch (Throwable unused2) {
            i8 = 3;
            return Integer.toString(i8);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzce
    public final String a(Context context, String str, View view) {
        return f(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.zzce
    public final String b(Context context) {
        if (zzdg.a()) {
            if (((Boolean) zzkb.g().c(zznk.A2)).booleanValue()) {
                throw new IllegalStateException("The caller must not be called from the UI thread.");
            }
        }
        return j(context, null, false, null, null, null);
    }

    @Override // com.google.android.gms.internal.ads.zzce
    public void c(View view) {
    }

    @Override // com.google.android.gms.internal.ads.zzce
    public final void d(int i8, int i9, int i10) {
        MotionEvent motionEventObtain;
        MotionEvent motionEvent = this.f8835g;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        DisplayMetrics displayMetrics = this.f8853y;
        if (displayMetrics != null) {
            float f8 = displayMetrics.density;
            motionEventObtain = MotionEvent.obtain(0L, i10, 1, i8 * f8, i9 * f8, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        } else {
            motionEventObtain = null;
        }
        this.f8835g = motionEventObtain;
        this.f8852x = false;
    }

    @Override // com.google.android.gms.internal.ads.zzce
    public final void e(MotionEvent motionEvent) {
        boolean z8 = false;
        if (this.f8851w) {
            this.f8840l = 0L;
            this.f8839k = 0L;
            this.f8838j = 0L;
            this.f8837i = 0L;
            this.f8841m = 0L;
            this.f8843o = 0L;
            this.f8842n = 0L;
            Iterator<MotionEvent> it = this.f8836h.iterator();
            while (it.hasNext()) {
                it.next().recycle();
            }
            this.f8836h.clear();
            this.f8835g = null;
            this.f8851w = false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f8844p = 0.0d;
            this.f8845q = motionEvent.getRawX();
            this.f8846r = motionEvent.getRawY();
        } else if (action == 1 || action == 2) {
            double rawX = motionEvent.getRawX();
            double rawY = motionEvent.getRawY();
            double d8 = this.f8845q;
            Double.isNaN(rawX);
            double d9 = rawX - d8;
            double d10 = this.f8846r;
            Double.isNaN(rawY);
            double d11 = rawY - d10;
            this.f8844p += Math.sqrt((d9 * d9) + (d11 * d11));
            this.f8845q = rawX;
            this.f8846r = rawY;
        }
        int action2 = motionEvent.getAction();
        if (action2 != 0) {
            try {
                if (action2 == 1) {
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    this.f8835g = motionEventObtain;
                    this.f8836h.add(motionEventObtain);
                    if (this.f8836h.size() > 6) {
                        this.f8836h.remove().recycle();
                    }
                    this.f8839k++;
                    this.f8841m = g(new Throwable().getStackTrace());
                } else if (action2 == 2) {
                    this.f8838j += motionEvent.getHistorySize() + 1;
                    zzdf zzdfVarK = k(motionEvent);
                    if ((zzdfVarK == null || zzdfVarK.f8901e == null || zzdfVarK.f8904h == null) ? false : true) {
                        this.f8842n += zzdfVarK.f8901e.longValue() + zzdfVarK.f8904h.longValue();
                    }
                    if (this.f8853y != null && zzdfVarK != null && zzdfVarK.f8902f != null && zzdfVarK.f8905i != null) {
                        z8 = true;
                    }
                    if (z8) {
                        this.f8843o += zzdfVarK.f8902f.longValue() + zzdfVarK.f8905i.longValue();
                    }
                } else if (action2 == 3) {
                    this.f8840l++;
                }
            } catch (zzcw unused) {
            }
        } else {
            this.f8847s = motionEvent.getX();
            this.f8848t = motionEvent.getY();
            this.f8849u = motionEvent.getRawX();
            this.f8850v = motionEvent.getRawY();
            this.f8837i++;
        }
        this.f8852x = true;
    }

    @Override // com.google.android.gms.internal.ads.zzce
    public final String f(Context context, String str, View view, Activity activity) {
        return j(context, str, true, view, activity, null);
    }

    protected abstract long g(StackTraceElement[] stackTraceElementArr) throws zzcw;

    protected abstract zzba h(Context context, View view, Activity activity);

    protected abstract zzba i(Context context, zzax zzaxVar);

    protected abstract zzdf k(MotionEvent motionEvent) throws zzcw;
}

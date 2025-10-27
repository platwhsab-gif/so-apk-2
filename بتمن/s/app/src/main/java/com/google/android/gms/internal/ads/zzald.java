package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.List;

@zzadh
/* loaded from: classes.dex */
public final class zzald {

    /* renamed from: a, reason: collision with root package name */
    private final Context f8062a;

    /* renamed from: b, reason: collision with root package name */
    private String f8063b;

    /* renamed from: c, reason: collision with root package name */
    private String f8064c;

    /* renamed from: d, reason: collision with root package name */
    private String f8065d;

    /* renamed from: e, reason: collision with root package name */
    private String f8066e;

    /* renamed from: f, reason: collision with root package name */
    private final float f8067f;

    /* renamed from: g, reason: collision with root package name */
    private float f8068g;

    /* renamed from: h, reason: collision with root package name */
    private float f8069h;

    /* renamed from: i, reason: collision with root package name */
    private float f8070i;

    /* renamed from: j, reason: collision with root package name */
    private int f8071j;

    /* renamed from: k, reason: collision with root package name */
    private int f8072k;

    /* renamed from: l, reason: collision with root package name */
    private float f8073l;

    /* renamed from: m, reason: collision with root package name */
    private float f8074m;

    /* renamed from: n, reason: collision with root package name */
    private float f8075n;

    /* renamed from: o, reason: collision with root package name */
    private float f8076o;

    /* renamed from: p, reason: collision with root package name */
    private Handler f8077p;

    /* renamed from: q, reason: collision with root package name */
    private Runnable f8078q;

    public zzald(Context context) {
        this.f8071j = 0;
        this.f8078q = new Runnable(this) { // from class: com.google.android.gms.internal.ads.a3

            /* renamed from: g, reason: collision with root package name */
            private final zzald f6447g;

            {
                this.f6447g = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f6447g.o();
            }
        };
        this.f8062a = context;
        this.f8067f = context.getResources().getDisplayMetrics().density;
        this.f8072k = ViewConfiguration.get(context).getScaledTouchSlop();
        zzbv.u().b();
        this.f8077p = zzbv.u().a();
    }

    public zzald(Context context, String str) {
        this(context);
        this.f8063b = str;
    }

    private static int c(List<String> list, String str, boolean z8) {
        if (!z8) {
            return -1;
        }
        list.add(str);
        return list.size() - 1;
    }

    @VisibleForTesting
    private final void d(int i8, float f8, float f9) {
        if (i8 == 0) {
            this.f8071j = 0;
            this.f8068g = f8;
            this.f8069h = f9;
            this.f8070i = f9;
            return;
        }
        int i9 = this.f8071j;
        if (i9 == -1) {
            return;
        }
        if (i8 != 2) {
            if (i8 == 1 && i9 == 4) {
                b();
                return;
            }
            return;
        }
        if (f9 > this.f8069h) {
            this.f8069h = f9;
        } else if (f9 < this.f8070i) {
            this.f8070i = f9;
        }
        float f10 = this.f8069h - this.f8070i;
        float f11 = this.f8067f;
        if (f10 > 30.0f * f11) {
            this.f8071j = -1;
            return;
        }
        if (i9 == 0 || i9 == 2 ? f8 - this.f8068g >= f11 * 50.0f : !((i9 != 1 && i9 != 3) || f8 - this.f8068g > f11 * (-50.0f))) {
            this.f8068g = f8;
            this.f8071j = i9 + 1;
        }
        int i10 = this.f8071j;
        if (i10 == 1 || i10 == 3) {
            if (f8 > this.f8068g) {
                this.f8068g = f8;
            }
        } else {
            if (i10 != 2 || f8 >= this.f8068g) {
                return;
            }
            this.f8068g = f8;
        }
    }

    private final boolean g(float f8, float f9, float f10, float f11) {
        return Math.abs(this.f8073l - f8) < ((float) this.f8072k) && Math.abs(this.f8074m - f9) < ((float) this.f8072k) && Math.abs(this.f8075n - f10) < ((float) this.f8072k) && Math.abs(this.f8076o - f11) < ((float) this.f8072k);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void l() {
        /*
            r5 = this;
            android.content.Context r0 = r5.f8062a
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 != 0) goto Lc
            java.lang.String r0 = "Can not create dialog without Activity Context"
            com.google.android.gms.internal.ads.zzane.h(r0)
            return
        Lc:
            java.lang.String r0 = r5.f8063b
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L6f
            java.lang.String r1 = "\\+"
            java.lang.String r2 = "%20"
            java.lang.String r0 = r0.replaceAll(r1, r2)
            android.net.Uri$Builder r1 = new android.net.Uri$Builder
            r1.<init>()
            android.net.Uri$Builder r0 = r1.encodedQuery(r0)
            android.net.Uri r0 = r0.build()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            com.google.android.gms.ads.internal.zzbv.f()
            java.util.Map r0 = com.google.android.gms.internal.ads.zzakk.a0(r0)
            java.util.Set r2 = r0.keySet()
            java.util.Iterator r2 = r2.iterator()
        L3d:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L60
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            r1.append(r3)
            java.lang.String r4 = " = "
            r1.append(r4)
            java.lang.Object r3 = r0.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            r1.append(r3)
            java.lang.String r3 = "\n\n"
            r1.append(r3)
            goto L3d
        L60:
            java.lang.String r0 = r1.toString()
            java.lang.String r0 = r0.trim()
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L6f
            goto L71
        L6f:
            java.lang.String r0 = "No debug information"
        L71:
            android.app.AlertDialog$Builder r1 = new android.app.AlertDialog$Builder
            android.content.Context r2 = r5.f8062a
            r1.<init>(r2)
            r1.setMessage(r0)
            java.lang.String r2 = "Ad Information"
            r1.setTitle(r2)
            com.google.android.gms.internal.ads.c3 r2 = new com.google.android.gms.internal.ads.c3
            r2.<init>(r5, r0)
            java.lang.String r0 = "Share"
            r1.setPositiveButton(r0, r2)
            android.content.DialogInterface$OnClickListener r0 = com.google.android.gms.internal.ads.d3.f6544g
            java.lang.String r2 = "Close"
            r1.setNegativeButton(r2, r0)
            android.app.AlertDialog r0 = r1.create()
            r0.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzald.l():void");
    }

    public final void a(String str) {
        this.f8064c = str;
    }

    public final void b() {
        try {
            zzna<Boolean> zznaVar = zznk.f9459c4;
            if (!((Boolean) zzkb.g().c(zznaVar)).booleanValue()) {
                if (!((Boolean) zzkb.g().c(zznk.f9453b4)).booleanValue()) {
                    l();
                    return;
                }
            }
            if (!(this.f8062a instanceof Activity)) {
                zzane.h("Can not create dialog without Activity Context");
                return;
            }
            String str = !TextUtils.isEmpty(zzbv.p().k()) ? "Creative Preview (Enabled)" : "Creative Preview";
            String str2 = zzbv.p().l() ? "Troubleshooting (Enabled)" : "Troubleshooting";
            ArrayList arrayList = new ArrayList();
            final int iC = c(arrayList, "Ad Information", true);
            final int iC2 = c(arrayList, str, ((Boolean) zzkb.g().c(zznk.f9453b4)).booleanValue());
            final int iC3 = c(arrayList, str2, ((Boolean) zzkb.g().c(zznaVar)).booleanValue());
            AlertDialog.Builder builder = new AlertDialog.Builder(this.f8062a, zzbv.h().v());
            builder.setTitle("Select a Debug Mode").setItems((CharSequence[]) arrayList.toArray(new String[0]), new DialogInterface.OnClickListener(this, iC, iC2, iC3) { // from class: com.google.android.gms.internal.ads.b3

                /* renamed from: g, reason: collision with root package name */
                private final zzald f6478g;

                /* renamed from: h, reason: collision with root package name */
                private final int f6479h;

                /* renamed from: i, reason: collision with root package name */
                private final int f6480i;

                /* renamed from: j, reason: collision with root package name */
                private final int f6481j;

                {
                    this.f6478g = this;
                    this.f6479h = iC;
                    this.f6480i = iC2;
                    this.f6481j = iC3;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i8) {
                    this.f6478g.e(this.f6479h, this.f6480i, this.f6481j, dialogInterface, i8);
                }
            });
            builder.create().show();
        } catch (WindowManager.BadTokenException e8) {
            if (zzakb.m()) {
                Log.v("Ads", "", e8);
            }
        }
    }

    final /* synthetic */ void e(int i8, int i9, int i10, DialogInterface dialogInterface, int i11) {
        if (i11 == i8) {
            l();
            return;
        }
        if (i11 == i9) {
            if (((Boolean) zzkb.g().c(zznk.f9453b4)).booleanValue()) {
                zzane.f("Debug mode [Creative Preview] selected.");
                zzaki.b(new Runnable(this) { // from class: com.google.android.gms.internal.ads.e3

                    /* renamed from: g, reason: collision with root package name */
                    private final zzald f6586g;

                    {
                        this.f6586g = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6586g.n();
                    }
                });
                return;
            }
        }
        if (i11 == i10) {
            if (((Boolean) zzkb.g().c(zznk.f9459c4)).booleanValue()) {
                zzane.f("Debug mode [Troubleshooting] selected.");
                zzaki.b(new Runnable(this) { // from class: com.google.android.gms.internal.ads.f3

                    /* renamed from: g, reason: collision with root package name */
                    private final zzald f6609g;

                    {
                        this.f6609g = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6609g.m();
                    }
                });
            }
        }
    }

    final /* synthetic */ void f(String str, DialogInterface dialogInterface, int i8) {
        zzbv.f();
        zzakk.j(this.f8062a, Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", str), "Share via"));
    }

    public final void h(String str) {
        this.f8065d = str;
    }

    public final void i(String str) {
        this.f8063b = str;
    }

    public final void j(String str) {
        this.f8066e = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k(android.view.MotionEvent r11) {
        /*
            r10 = this;
            com.google.android.gms.internal.ads.zzna<java.lang.Boolean> r0 = com.google.android.gms.internal.ads.zznk.f9465d4
            com.google.android.gms.internal.ads.zzni r1 = com.google.android.gms.internal.ads.zzkb.g()
            java.lang.Object r0 = r1.c(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 0
            if (r0 == 0) goto Lac
            int r0 = r11.getActionMasked()
            int r2 = r11.getHistorySize()
            int r3 = r11.getPointerCount()
            if (r0 != 0) goto L30
            r10.f8071j = r1
            float r0 = r11.getX()
            r10.f8073l = r0
            float r11 = r11.getY()
            r10.f8074m = r11
            return
        L30:
            int r4 = r10.f8071j
            r5 = -1
            if (r4 == r5) goto Lab
            r6 = 5
            r7 = 1
            if (r4 != 0) goto L61
            if (r0 != r6) goto L61
            r10.f8071j = r6
            float r0 = r11.getX(r7)
            r10.f8075n = r0
            float r11 = r11.getY(r7)
            r10.f8076o = r11
            android.os.Handler r11 = r10.f8077p
            java.lang.Runnable r0 = r10.f8078q
            com.google.android.gms.internal.ads.zzna<java.lang.Long> r1 = com.google.android.gms.internal.ads.zznk.f9471e4
            com.google.android.gms.internal.ads.zzni r2 = com.google.android.gms.internal.ads.zzkb.g()
            java.lang.Object r1 = r2.c(r1)
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            r11.postDelayed(r0, r1)
            return
        L61:
            if (r4 != r6) goto Lab
            r4 = 2
            if (r3 == r4) goto L68
        L66:
            r1 = 1
            goto La0
        L68:
            if (r0 != r4) goto La0
            r0 = 0
            r3 = 0
        L6c:
            if (r0 >= r2) goto L88
            float r4 = r11.getHistoricalX(r1, r0)
            float r6 = r11.getHistoricalY(r1, r0)
            float r8 = r11.getHistoricalX(r7, r0)
            float r9 = r11.getHistoricalY(r7, r0)
            boolean r4 = r10.g(r4, r6, r8, r9)
            if (r4 != 0) goto L85
            r3 = 1
        L85:
            int r0 = r0 + 1
            goto L6c
        L88:
            float r0 = r11.getX()
            float r1 = r11.getY()
            float r2 = r11.getX(r7)
            float r11 = r11.getY(r7)
            boolean r11 = r10.g(r0, r1, r2, r11)
            if (r11 != 0) goto L9f
            goto L66
        L9f:
            r1 = r3
        La0:
            if (r1 == 0) goto Lab
            r10.f8071j = r5
            android.os.Handler r11 = r10.f8077p
            java.lang.Runnable r0 = r10.f8078q
            r11.removeCallbacks(r0)
        Lab:
            return
        Lac:
            int r0 = r11.getHistorySize()
            r2 = 0
        Lb1:
            if (r2 >= r0) goto Lc5
            int r3 = r11.getActionMasked()
            float r4 = r11.getHistoricalX(r1, r2)
            float r5 = r11.getHistoricalY(r1, r2)
            r10.d(r3, r4, r5)
            int r2 = r2 + 1
            goto Lb1
        Lc5:
            int r0 = r11.getActionMasked()
            float r1 = r11.getX()
            float r11 = r11.getY()
            r10.d(r0, r1, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzald.k(android.view.MotionEvent):void");
    }

    final /* synthetic */ void m() {
        zzbv.p().a(this.f8062a, this.f8064c, this.f8065d, this.f8066e);
    }

    final /* synthetic */ void n() {
        zzbv.p().f(this.f8062a, this.f8064c, this.f8065d);
    }

    final /* synthetic */ void o() {
        this.f8071j = 4;
        b();
    }
}

package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.CollectionUtils;
import java.util.Set;

@zzadh
/* loaded from: classes.dex */
public final class zzaab extends zzaal {

    /* renamed from: u, reason: collision with root package name */
    private static final Set<String> f7417u = CollectionUtils.e("top-left", "top-right", "top-center", "center", "bottom-left", "bottom-right", "bottom-center");

    /* renamed from: c, reason: collision with root package name */
    private String f7418c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f7419d;

    /* renamed from: e, reason: collision with root package name */
    private int f7420e;

    /* renamed from: f, reason: collision with root package name */
    private int f7421f;

    /* renamed from: g, reason: collision with root package name */
    private int f7422g;

    /* renamed from: h, reason: collision with root package name */
    private int f7423h;

    /* renamed from: i, reason: collision with root package name */
    private int f7424i;

    /* renamed from: j, reason: collision with root package name */
    private int f7425j;

    /* renamed from: k, reason: collision with root package name */
    private final Object f7426k;

    /* renamed from: l, reason: collision with root package name */
    private final zzaqw f7427l;

    /* renamed from: m, reason: collision with root package name */
    private final Activity f7428m;

    /* renamed from: n, reason: collision with root package name */
    private zzasi f7429n;

    /* renamed from: o, reason: collision with root package name */
    private ImageView f7430o;

    /* renamed from: p, reason: collision with root package name */
    private LinearLayout f7431p;

    /* renamed from: q, reason: collision with root package name */
    private zzaam f7432q;

    /* renamed from: r, reason: collision with root package name */
    private PopupWindow f7433r;

    /* renamed from: s, reason: collision with root package name */
    private RelativeLayout f7434s;

    /* renamed from: t, reason: collision with root package name */
    private ViewGroup f7435t;

    public zzaab(zzaqw zzaqwVar, zzaam zzaamVar) {
        super(zzaqwVar, "resize");
        this.f7418c = "top-right";
        this.f7419d = true;
        this.f7420e = 0;
        this.f7421f = 0;
        this.f7422g = -1;
        this.f7423h = 0;
        this.f7424i = 0;
        this.f7425j = -1;
        this.f7426k = new Object();
        this.f7427l = zzaqwVar;
        this.f7428m = zzaqwVar.C();
        this.f7432q = zzaamVar;
    }

    private final void g(int i8, int i9) {
        b(i8, i9 - zzbv.f().c0(this.f7428m)[0], this.f7425j, this.f7422g);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int[] l() {
        /*
            Method dump skipped, instructions count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaab.l():int[]");
    }

    public final void h(int i8, int i9, boolean z8) {
        synchronized (this.f7426k) {
            this.f7420e = i8;
            this.f7421f = i9;
            if (this.f7433r != null && z8) {
                int[] iArrL = l();
                if (iArrL != null) {
                    PopupWindow popupWindow = this.f7433r;
                    zzkb.b();
                    int iA = zzamu.a(this.f7428m, iArrL[0]);
                    zzkb.b();
                    popupWindow.update(iA, zzamu.a(this.f7428m, iArrL[1]), this.f7433r.getWidth(), this.f7433r.getHeight());
                    g(iArrL[0], iArrL[1]);
                } else {
                    k(true);
                }
            }
        }
    }

    public final void i(int i8, int i9) {
        this.f7420e = i8;
        this.f7421f = i9;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02ab A[Catch: all -> 0x031e, TryCatch #1 {, blocks: (B:4:0x0007, B:6:0x000b, B:7:0x0010, B:9:0x0012, B:11:0x001a, B:12:0x001f, B:14:0x0021, B:16:0x002d, B:17:0x0032, B:19:0x0034, B:21:0x003c, B:22:0x0041, B:24:0x0043, B:26:0x0051, B:27:0x0062, B:29:0x0070, B:30:0x0081, B:32:0x008f, B:33:0x00a0, B:35:0x00ae, B:36:0x00bf, B:38:0x00cd, B:39:0x00db, B:41:0x00e9, B:42:0x00eb, B:44:0x00f1, B:49:0x00fa, B:50:0x00ff, B:52:0x0101, B:54:0x0109, B:57:0x0111, B:59:0x0117, B:60:0x011c, B:62:0x011e, B:64:0x0140, B:66:0x0144, B:68:0x0154, B:70:0x0184, B:74:0x01b6, B:75:0x01f1, B:105:0x0246, B:106:0x0249, B:114:0x026a, B:115:0x0282, B:116:0x02a3, B:118:0x02ab, B:119:0x02b2, B:120:0x02c8, B:123:0x02cb, B:125:0x02db, B:127:0x02e5, B:129:0x02f7, B:130:0x030e, B:126:0x02e0, B:107:0x024d, B:108:0x0251, B:109:0x0255, B:110:0x0258, B:111:0x025c, B:112:0x0262, B:113:0x0266, B:77:0x01f5, B:80:0x01ff, B:83:0x0209, B:86:0x0213, B:89:0x021d, B:92:0x0227, B:69:0x0181, B:132:0x0310, B:133:0x0315, B:135:0x0317, B:136:0x031c), top: B:145:0x0007, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(java.util.Map<java.lang.String, java.lang.String> r17) {
        /*
            Method dump skipped, instructions count: 830
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaab.j(java.util.Map):void");
    }

    public final void k(boolean z8) {
        synchronized (this.f7426k) {
            PopupWindow popupWindow = this.f7433r;
            if (popupWindow != null) {
                popupWindow.dismiss();
                this.f7434s.removeView(this.f7427l.getView());
                ViewGroup viewGroup = this.f7435t;
                if (viewGroup != null) {
                    viewGroup.removeView(this.f7430o);
                    this.f7435t.addView(this.f7427l.getView());
                    this.f7427l.a1(this.f7429n);
                }
                if (z8) {
                    e("default");
                    zzaam zzaamVar = this.f7432q;
                    if (zzaamVar != null) {
                        zzaamVar.K6();
                    }
                }
                this.f7433r = null;
                this.f7434s = null;
                this.f7435t = null;
                this.f7431p = null;
            }
        }
    }

    public final boolean m() {
        boolean z8;
        synchronized (this.f7426k) {
            z8 = this.f7433r != null;
        }
        return z8;
    }
}

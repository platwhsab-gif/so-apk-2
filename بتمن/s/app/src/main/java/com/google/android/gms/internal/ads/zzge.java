package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;

@zzadh
/* loaded from: classes.dex */
public final class zzge {

    /* renamed from: a, reason: collision with root package name */
    private final int f9050a;

    /* renamed from: b, reason: collision with root package name */
    private final int f9051b;

    /* renamed from: c, reason: collision with root package name */
    private final int f9052c;

    /* renamed from: d, reason: collision with root package name */
    private final zzgr f9053d;

    /* renamed from: e, reason: collision with root package name */
    private final zzha f9054e;

    /* renamed from: m, reason: collision with root package name */
    private int f9062m;

    /* renamed from: f, reason: collision with root package name */
    private final Object f9055f = new Object();

    /* renamed from: g, reason: collision with root package name */
    private ArrayList<String> f9056g = new ArrayList<>();

    /* renamed from: h, reason: collision with root package name */
    private ArrayList<String> f9057h = new ArrayList<>();

    /* renamed from: i, reason: collision with root package name */
    private ArrayList<zzgp> f9058i = new ArrayList<>();

    /* renamed from: j, reason: collision with root package name */
    private int f9059j = 0;

    /* renamed from: k, reason: collision with root package name */
    private int f9060k = 0;

    /* renamed from: l, reason: collision with root package name */
    private int f9061l = 0;

    /* renamed from: n, reason: collision with root package name */
    private String f9063n = "";

    /* renamed from: o, reason: collision with root package name */
    private String f9064o = "";

    /* renamed from: p, reason: collision with root package name */
    private String f9065p = "";

    public zzge(int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        this.f9050a = i8;
        this.f9051b = i9;
        this.f9052c = i10;
        this.f9053d = new zzgr(i11);
        this.f9054e = new zzha(i12, i13, i14);
    }

    private static String c(ArrayList<String> arrayList, int i8) {
        if (arrayList.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            String str = arrayList.get(i9);
            i9++;
            sb.append(str);
            sb.append(' ');
            if (sb.length() > 100) {
                break;
            }
        }
        sb.deleteCharAt(sb.length() - 1);
        String string = sb.toString();
        return string.length() < 100 ? string : string.substring(0, 100);
    }

    private final void f(String str, boolean z8, float f8, float f9, float f10, float f11) {
        if (str == null || str.length() < this.f9052c) {
            return;
        }
        synchronized (this.f9055f) {
            this.f9056g.add(str);
            this.f9059j += str.length();
            if (z8) {
                this.f9057h.add(str);
                this.f9058i.add(new zzgp(f8, f9, f10, f11, this.f9057h.size() - 1));
            }
        }
    }

    public final int a() {
        return this.f9062m;
    }

    public final String b() {
        return this.f9063n;
    }

    public final void d(String str, boolean z8, float f8, float f9, float f10, float f11) {
        f(str, z8, f8, f9, f10, f11);
        synchronized (this.f9055f) {
            if (this.f9061l < 0) {
                zzane.f("ActivityContent: negative number of WebViews.");
            }
            m();
        }
    }

    public final void e(String str, boolean z8, float f8, float f9, float f10, float f11) {
        f(str, z8, f8, f9, f10, f11);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzge)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        String str = ((zzge) obj).f9063n;
        return str != null && str.equals(this.f9063n);
    }

    public final boolean g() {
        boolean z8;
        synchronized (this.f9055f) {
            z8 = this.f9061l == 0;
        }
        return z8;
    }

    public final String h() {
        return this.f9064o;
    }

    public final int hashCode() {
        return this.f9063n.hashCode();
    }

    public final String i() {
        return this.f9065p;
    }

    public final void j() {
        synchronized (this.f9055f) {
            this.f9062m -= 100;
        }
    }

    public final void k() {
        synchronized (this.f9055f) {
            this.f9061l--;
        }
    }

    public final void l() {
        synchronized (this.f9055f) {
            this.f9061l++;
        }
    }

    public final void m() {
        synchronized (this.f9055f) {
            int i8 = (this.f9059j * this.f9050a) + (this.f9060k * this.f9051b);
            if (i8 > this.f9062m) {
                this.f9062m = i8;
                if (((Boolean) zzkb.g().c(zznk.f9539q0)).booleanValue() && !zzbv.j().z().e0()) {
                    this.f9063n = this.f9053d.a(this.f9056g);
                    this.f9064o = this.f9053d.a(this.f9057h);
                }
                if (((Boolean) zzkb.g().c(zznk.f9551s0)).booleanValue() && !zzbv.j().z().g0()) {
                    this.f9065p = this.f9054e.a(this.f9057h, this.f9058i);
                }
            }
        }
    }

    @VisibleForTesting
    final int n() {
        return this.f9059j;
    }

    public final void o(int i8) {
        this.f9060k = i8;
    }

    public final String toString() {
        int i8 = this.f9060k;
        int i9 = this.f9062m;
        int i10 = this.f9059j;
        String strC = c(this.f9056g, 100);
        String strC2 = c(this.f9057h, 100);
        String str = this.f9063n;
        String str2 = this.f9064o;
        String str3 = this.f9065p;
        StringBuilder sb = new StringBuilder(String.valueOf(strC).length() + 165 + String.valueOf(strC2).length() + String.valueOf(str).length() + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append("ActivityContent fetchId: ");
        sb.append(i8);
        sb.append(" score:");
        sb.append(i9);
        sb.append(" total_length:");
        sb.append(i10);
        sb.append("\n text: ");
        sb.append(strC);
        sb.append("\n viewableText");
        sb.append(strC2);
        sb.append("\n signture: ");
        sb.append(str);
        sb.append("\n viewableSignture: ");
        sb.append(str2);
        sb.append("\n viewableSignatureForVertical: ");
        sb.append(str3);
        return sb.toString();
    }
}

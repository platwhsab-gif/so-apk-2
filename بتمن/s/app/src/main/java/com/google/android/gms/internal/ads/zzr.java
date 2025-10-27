package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzaf;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class zzr<T> implements Comparable<zzr<T>> {

    /* renamed from: g, reason: collision with root package name */
    private final zzaf.a f9793g;

    /* renamed from: h, reason: collision with root package name */
    private final int f9794h;

    /* renamed from: i, reason: collision with root package name */
    private final String f9795i;

    /* renamed from: j, reason: collision with root package name */
    private final int f9796j;

    /* renamed from: k, reason: collision with root package name */
    private final Object f9797k;

    /* renamed from: l, reason: collision with root package name */
    private zzy f9798l;

    /* renamed from: m, reason: collision with root package name */
    private Integer f9799m;

    /* renamed from: n, reason: collision with root package name */
    private zzv f9800n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f9801o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f9802p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f9803q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f9804r;

    /* renamed from: s, reason: collision with root package name */
    private zzab f9805s;

    /* renamed from: t, reason: collision with root package name */
    private zzc f9806t;

    /* renamed from: u, reason: collision with root package name */
    private ji f9807u;

    public zzr(int i8, String str, zzy zzyVar) {
        Uri uri;
        String host;
        this.f9793g = zzaf.a.f7673c ? new zzaf.a() : null;
        this.f9797k = new Object();
        this.f9801o = true;
        int iHashCode = 0;
        this.f9802p = false;
        this.f9803q = false;
        this.f9804r = false;
        this.f9806t = null;
        this.f9794h = i8;
        this.f9795i = str;
        this.f9798l = zzyVar;
        this.f9805s = new zzh();
        if (!TextUtils.isEmpty(str) && (uri = Uri.parse(str)) != null && (host = uri.getHost()) != null) {
            iHashCode = host.hashCode();
        }
        this.f9796j = iHashCode;
    }

    public final zzab A() {
        return this.f9805s;
    }

    public final void B() {
        synchronized (this.f9797k) {
            this.f9803q = true;
        }
    }

    public final boolean C() {
        boolean z8;
        synchronized (this.f9797k) {
            z8 = this.f9803q;
        }
        return z8;
    }

    final void D() {
        ji jiVar;
        synchronized (this.f9797k) {
            jiVar = this.f9807u;
        }
        if (jiVar != null) {
            jiVar.a(this);
        }
    }

    public Map<String, String> a() throws zza {
        return Collections.emptyMap();
    }

    public final int c() {
        return this.f9794h;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object obj) {
        zzu zzuVar = zzu.NORMAL;
        return this.f9799m.intValue() - ((zzr) obj).f9799m.intValue();
    }

    public final String f() {
        return this.f9795i;
    }

    public final boolean h() {
        synchronized (this.f9797k) {
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zzr<?> j(int i8) {
        this.f9799m = Integer.valueOf(i8);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zzr<?> k(zzc zzcVar) {
        this.f9806t = zzcVar;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zzr<?> m(zzv zzvVar) {
        this.f9800n = zzvVar;
        return this;
    }

    protected abstract zzx<T> n(zzp zzpVar);

    final void o(ji jiVar) {
        synchronized (this.f9797k) {
            this.f9807u = jiVar;
        }
    }

    final void p(zzx<?> zzxVar) {
        ji jiVar;
        synchronized (this.f9797k) {
            jiVar = this.f9807u;
        }
        if (jiVar != null) {
            jiVar.b(this, zzxVar);
        }
    }

    protected abstract void q(T t8);

    public final void r(zzae zzaeVar) {
        zzy zzyVar;
        synchronized (this.f9797k) {
            zzyVar = this.f9798l;
        }
        if (zzyVar != null) {
            zzyVar.a(zzaeVar);
        }
    }

    public final void s(String str) {
        if (zzaf.a.f7673c) {
            this.f9793g.a(str, Thread.currentThread().getId());
        }
    }

    final void t(String str) {
        zzv zzvVar = this.f9800n;
        if (zzvVar != null) {
            zzvVar.c(this);
        }
        if (zzaf.a.f7673c) {
            long id = Thread.currentThread().getId();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                new Handler(Looper.getMainLooper()).post(new vh(this, str, id));
            } else {
                this.f9793g.a(str, id);
                this.f9793g.b(toString());
            }
        }
    }

    public String toString() {
        String strValueOf = String.valueOf(Integer.toHexString(this.f9796j));
        String strConcat = strValueOf.length() != 0 ? "0x".concat(strValueOf) : new String("0x");
        String str = this.f9795i;
        String strValueOf2 = String.valueOf(zzu.NORMAL);
        String strValueOf3 = String.valueOf(this.f9799m);
        StringBuilder sb = new StringBuilder("[ ] ".length() + 3 + String.valueOf(str).length() + String.valueOf(strConcat).length() + strValueOf2.length() + strValueOf3.length());
        sb.append("[ ] ");
        sb.append(str);
        sb.append(" ");
        sb.append(strConcat);
        sb.append(" ");
        sb.append(strValueOf2);
        sb.append(" ");
        sb.append(strValueOf3);
        return sb.toString();
    }

    public final int v() {
        return this.f9796j;
    }

    public final zzc w() {
        return this.f9806t;
    }

    public byte[] x() throws zza {
        return null;
    }

    public final boolean y() {
        return this.f9801o;
    }

    public final int z() {
        return this.f9805s.v();
    }
}

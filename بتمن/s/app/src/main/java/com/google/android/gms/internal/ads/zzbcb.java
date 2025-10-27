package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public class zzbcb {

    /* renamed from: d, reason: collision with root package name */
    private static final zzbbb f8590d = zzbbb.c();

    /* renamed from: a, reason: collision with root package name */
    private zzbah f8591a;

    /* renamed from: b, reason: collision with root package name */
    private volatile zzbcu f8592b;

    /* renamed from: c, reason: collision with root package name */
    private volatile zzbah f8593c;

    private final zzbcu c(zzbcu zzbcuVar) {
        if (this.f8592b == null) {
            synchronized (this) {
                if (this.f8592b == null) {
                    try {
                        this.f8592b = zzbcuVar;
                        this.f8593c = zzbah.f8521h;
                    } catch (zzbbu unused) {
                        this.f8592b = zzbcuVar;
                        this.f8593c = zzbah.f8521h;
                    }
                }
            }
        }
        return this.f8592b;
    }

    public final zzbah a() {
        if (this.f8593c != null) {
            return this.f8593c;
        }
        synchronized (this) {
            if (this.f8593c != null) {
                return this.f8593c;
            }
            this.f8593c = this.f8592b == null ? zzbah.f8521h : this.f8592b.h();
            return this.f8593c;
        }
    }

    public final int b() {
        if (this.f8593c != null) {
            return this.f8593c.size();
        }
        if (this.f8592b != null) {
            return this.f8592b.c();
        }
        return 0;
    }

    public final zzbcu d(zzbcu zzbcuVar) {
        zzbcu zzbcuVar2 = this.f8592b;
        this.f8591a = null;
        this.f8593c = null;
        this.f8592b = zzbcuVar;
        return zzbcuVar2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbcb)) {
            return false;
        }
        zzbcb zzbcbVar = (zzbcb) obj;
        zzbcu zzbcuVar = this.f8592b;
        zzbcu zzbcuVar2 = zzbcbVar.f8592b;
        return (zzbcuVar == null && zzbcuVar2 == null) ? a().equals(zzbcbVar.a()) : (zzbcuVar == null || zzbcuVar2 == null) ? zzbcuVar != null ? zzbcuVar.equals(zzbcbVar.c(zzbcuVar.j())) : c(zzbcuVar2.j()).equals(zzbcuVar2) : zzbcuVar.equals(zzbcuVar2);
    }

    public int hashCode() {
        return 1;
    }
}

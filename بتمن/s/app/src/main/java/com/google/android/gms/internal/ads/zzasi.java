package com.google.android.gms.internal.ads;

@zzadh
/* loaded from: classes.dex */
public final class zzasi {

    /* renamed from: a, reason: collision with root package name */
    private final int f8327a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8328b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8329c;

    private zzasi(int i8, int i9, int i10) {
        this.f8327a = i8;
        this.f8329c = i9;
        this.f8328b = i10;
    }

    public static zzasi b(zzjn zzjnVar) {
        return zzjnVar.f9318j ? new zzasi(3, 0, 0) : zzjnVar.f9323o ? new zzasi(2, 0, 0) : zzjnVar.f9322n ? d() : c(zzjnVar.f9320l, zzjnVar.f9317i);
    }

    public static zzasi c(int i8, int i9) {
        return new zzasi(1, i8, i9);
    }

    public static zzasi d() {
        return new zzasi(0, 0, 0);
    }

    public static zzasi e() {
        return new zzasi(4, 0, 0);
    }

    public final boolean a() {
        return this.f8327a == 2;
    }

    public final boolean f() {
        return this.f8327a == 3;
    }

    public final boolean g() {
        return this.f8327a == 0;
    }

    public final boolean h() {
        return this.f8327a == 4;
    }
}

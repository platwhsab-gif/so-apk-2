package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class zzx<T> {

    /* renamed from: a, reason: collision with root package name */
    public final T f9938a;

    /* renamed from: b, reason: collision with root package name */
    public final zzc f9939b;

    /* renamed from: c, reason: collision with root package name */
    public final zzae f9940c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f9941d;

    private zzx(zzae zzaeVar) {
        this.f9941d = false;
        this.f9938a = null;
        this.f9939b = null;
        this.f9940c = zzaeVar;
    }

    private zzx(T t8, zzc zzcVar) {
        this.f9941d = false;
        this.f9938a = t8;
        this.f9939b = zzcVar;
        this.f9940c = null;
    }

    public static <T> zzx<T> a(T t8, zzc zzcVar) {
        return new zzx<>(t8, zzcVar);
    }

    public static <T> zzx<T> b(zzae zzaeVar) {
        return new zzx<>(zzaeVar);
    }
}

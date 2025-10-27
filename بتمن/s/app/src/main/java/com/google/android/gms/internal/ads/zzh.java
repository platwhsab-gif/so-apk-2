package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class zzh implements zzab {

    /* renamed from: a, reason: collision with root package name */
    private int f9106a;

    /* renamed from: b, reason: collision with root package name */
    private int f9107b;

    /* renamed from: c, reason: collision with root package name */
    private final int f9108c;

    /* renamed from: d, reason: collision with root package name */
    private final float f9109d;

    public zzh() {
        this(2500, 1, 1.0f);
    }

    private zzh(int i8, int i9, float f8) {
        this.f9106a = 2500;
        this.f9108c = 1;
        this.f9109d = 1.0f;
    }

    @Override // com.google.android.gms.internal.ads.zzab
    public final int P() {
        return this.f9107b;
    }

    @Override // com.google.android.gms.internal.ads.zzab
    public final void a(zzae zzaeVar) throws zzae {
        int i8 = this.f9107b + 1;
        this.f9107b = i8;
        int i9 = this.f9106a;
        this.f9106a = (int) (i9 + (i9 * this.f9109d));
        if (!(i8 <= this.f9108c)) {
            throw zzaeVar;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzab
    public final int v() {
        return this.f9106a;
    }
}

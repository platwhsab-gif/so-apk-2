package com.google.android.gms.internal.ads;

@zzadh
/* loaded from: classes.dex */
public final class zzxa extends zzxu {

    /* renamed from: g, reason: collision with root package name */
    private final Object f9942g = new Object();

    /* renamed from: h, reason: collision with root package name */
    private zzxf f9943h;

    /* renamed from: i, reason: collision with root package name */
    private zzwz f9944i;

    @Override // com.google.android.gms.internal.ads.zzxt
    public final void C0() {
        synchronized (this.f9942g) {
            zzwz zzwzVar = this.f9944i;
            if (zzwzVar != null) {
                zzwzVar.A2();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    public final void D0(int i8) {
        synchronized (this.f9942g) {
            zzxf zzxfVar = this.f9943h;
            if (zzxfVar != null) {
                zzxfVar.b(i8 == 3 ? 1 : 2);
                this.f9943h = null;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    public final void K2(zzxw zzxwVar) {
        synchronized (this.f9942g) {
            zzxf zzxfVar = this.f9943h;
            if (zzxfVar != null) {
                zzxfVar.a(0, zzxwVar);
                this.f9943h = null;
            } else {
                zzwz zzwzVar = this.f9944i;
                if (zzwzVar != null) {
                    zzwzVar.V4();
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    public final void M6(String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    public final void h0() {
        synchronized (this.f9942g) {
            zzwz zzwzVar = this.f9944i;
            if (zzwzVar != null) {
                zzwzVar.a7();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    public final void i() {
        synchronized (this.f9942g) {
            zzwz zzwzVar = this.f9944i;
            if (zzwzVar != null) {
                zzwzVar.v1();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    public final void j0() {
        synchronized (this.f9942g) {
            zzwz zzwzVar = this.f9944i;
            if (zzwzVar != null) {
                zzwzVar.r6();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    public final void l(String str, String str2) {
        synchronized (this.f9942g) {
            zzwz zzwzVar = this.f9944i;
            if (zzwzVar != null) {
                zzwzVar.E6(str, str2);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    public final void m0() {
        synchronized (this.f9942g) {
            zzxf zzxfVar = this.f9943h;
            if (zzxfVar != null) {
                zzxfVar.b(0);
                this.f9943h = null;
            } else {
                zzwz zzwzVar = this.f9944i;
                if (zzwzVar != null) {
                    zzwzVar.V4();
                }
            }
        }
    }

    public final void n7(zzwz zzwzVar) {
        synchronized (this.f9942g) {
            this.f9944i = zzwzVar;
        }
    }

    public final void o7(zzxf zzxfVar) {
        synchronized (this.f9942g) {
            this.f9943h = zzxfVar;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    public final void p0(zzqs zzqsVar, String str) {
        synchronized (this.f9942g) {
            zzwz zzwzVar = this.f9944i;
            if (zzwzVar != null) {
                zzwzVar.c4(zzqsVar, str);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    public final void s0() {
        synchronized (this.f9942g) {
            zzwz zzwzVar = this.f9944i;
            if (zzwzVar != null) {
                zzwzVar.W3();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxt
    public final void v0() {
        synchronized (this.f9942g) {
            zzwz zzwzVar = this.f9944i;
            if (zzwzVar != null) {
                zzwzVar.M5();
            }
        }
    }
}

package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
final class al implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzxa f6470g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzxb f6471h;

    al(zzxb zzxbVar, zzxa zzxaVar) {
        this.f6471h = zzxbVar;
        this.f6470g = zzxaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f6471h.f9953i) {
            if (this.f6471h.f9963s != -2) {
                return;
            }
            zzxb zzxbVar = this.f6471h;
            zzxbVar.f9962r = zzxbVar.t();
            if (this.f6471h.f9962r == null) {
                this.f6471h.b(4);
                return;
            }
            if (!this.f6471h.u() || this.f6471h.w(1)) {
                this.f6470g.o7(this.f6471h);
                this.f6471h.h(this.f6470g);
                return;
            }
            String str = this.f6471h.f9945a;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 56);
            sb.append("Ignoring adapter ");
            sb.append(str);
            sb.append(" as delayed impression is not supported");
            zzane.i(sb.toString());
            this.f6471h.b(2);
        }
    }
}

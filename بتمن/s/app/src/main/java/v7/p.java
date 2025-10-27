package v7;

/* loaded from: classes.dex */
final class p {

    /* renamed from: a, reason: collision with root package name */
    static o f17987a;

    /* renamed from: b, reason: collision with root package name */
    static long f17988b;

    private p() {
    }

    static void a(o oVar) {
        if (oVar.f17985f != null || oVar.f17986g != null) {
            throw new IllegalArgumentException();
        }
        if (oVar.f17983d) {
            return;
        }
        synchronized (p.class) {
            long j8 = f17988b;
            if (j8 + 8192 > 65536) {
                return;
            }
            f17988b = j8 + 8192;
            oVar.f17985f = f17987a;
            oVar.f17982c = 0;
            oVar.f17981b = 0;
            f17987a = oVar;
        }
    }

    static o b() {
        synchronized (p.class) {
            o oVar = f17987a;
            if (oVar == null) {
                return new o();
            }
            f17987a = oVar.f17985f;
            oVar.f17985f = null;
            f17988b -= 8192;
            return oVar;
        }
    }
}

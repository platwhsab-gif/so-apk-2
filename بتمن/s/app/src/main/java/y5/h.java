package y5;

import android.content.Context;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private Context f19166a;

    h(Context context) {
        this.f19166a = context;
    }

    synchronized void a() {
        if (ir.tapsell.sdk.utils.e.e(this.f19166a)) {
            new ir.tapsell.sdk.f.j.b(this.f19166a).a();
        }
        if ((ir.tapsell.sdk.utils.e.e(this.f19166a) || ir.tapsell.sdk.utils.e.f(this.f19166a)) && ir.tapsell.sdk.utils.e.h(this.f19166a) && ir.tapsell.sdk.utils.e.a(this.f19166a) && ir.tapsell.sdk.utils.e.d(this.f19166a)) {
            new a6.d(this.f19166a).g();
        }
        new z5.a(this.f19166a).d();
    }
}

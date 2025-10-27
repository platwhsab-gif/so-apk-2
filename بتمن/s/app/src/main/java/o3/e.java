package o3;

import android.content.Context;
import com.pushpole.sdk.Constants;

/* loaded from: classes.dex */
public final class e implements n3.a {

    /* renamed from: a, reason: collision with root package name */
    private Context f15369a;

    final class a extends b4.b {
        a() {
        }

        @Override // b4.b
        public final void b(Context context) {
            new n(context).a();
        }
    }

    public e(Context context) {
        this.f15369a = context;
    }

    @Override // n3.a
    public final void a(t3.h hVar) {
        com.pushpole.sdk.internal.log.f.m("Delete token downstream request", new Object[0]);
        k3.f.b(this.f15369a);
        k3.f.d(this.f15369a, 0);
        com.pushpole.sdk.internal.log.f.m("Command 23 executed and GCM Token removed, registering again", new Object[0]);
        y3.b.e(this.f15369a).k(Constants.a("vt\u0088\u0086x"), Constants.a("\u0087EFrv\u0080w"));
        b4.e.e(this.f15369a).g(new a());
    }
}

package o3;

import android.content.Context;
import android.util.Log;
import com.pushpole.sdk.a;
import com.pushpole.sdk.a.c.C0088a;
import u3.g;

/* loaded from: classes.dex */
public final class n implements n3.c {

    /* renamed from: a, reason: collision with root package name */
    public Context f15389a;

    final class a extends b4.b {
        a() {
        }

        @Override // b4.b
        public final void b(Context context) {
            for (a.d dVar : a.d.values()) {
                b4.e.e(context).g(a.c.a().new C0088a(dVar));
            }
            new f4.b().a(n.this.f15389a, null);
        }
    }

    final class b extends b4.b {
        b() {
        }

        @Override // b4.b
        public final void b(Context context) {
            for (a.d dVar : a.d.values()) {
                a.c.a();
                a.c.d(context, dVar);
            }
            b4.e.e(context).h(f4.b.class, null, null);
        }
    }

    public n(Context context) {
        this.f15389a = context;
    }

    public final void a() {
        com.pushpole.sdk.internal.log.f.m("Scheduling register task", new Object[0]);
        b4.e.e(this.f15389a).h(f4.a.class, null, null);
    }

    @Override // n3.c
    public final void b(s3.d dVar) {
        if (g.a.REGISTER.equals(dVar.f16453d) && k3.f.b(this.f15389a).f() != 2) {
            int i8 = dVar.f16451b;
            if (i8 == 0) {
                k3.f.b(this.f15389a);
                k3.f.d(this.f15389a, 2);
                Log.i("PushPole", "Successfully registered to pushpole");
                b4.e.e(this.f15389a).g(new a());
                b4.e.e(this.f15389a).g(new b());
                return;
            }
            if (i8 == 1) {
                k3.f.b(this.f15389a);
                k3.f.d(this.f15389a, 1);
                b4.e.e(this.f15389a).h(f4.d.class, null, null);
            }
        }
    }
}

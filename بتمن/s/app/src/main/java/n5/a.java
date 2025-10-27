package n5;

import a5.a;
import android.content.Context;
import android.util.Log;
import i5.c;
import i5.k;
import i5.l;
import i5.s;

/* loaded from: classes.dex */
public class a implements a5.a {

    /* renamed from: g, reason: collision with root package name */
    k f15039g;

    private void a(c cVar, Context context) {
        try {
            this.f15039g = (k) k.class.getConstructor(c.class, String.class, l.class, c.InterfaceC0131c.class).newInstance(cVar, "plugins.flutter.io/device_info", s.f12328b, cVar.getClass().getMethod("makeBackgroundTaskQueue", new Class[0]).invoke(cVar, new Object[0]));
            Log.d("DeviceInfoPlugin", "Use TaskQueues.");
        } catch (Exception unused) {
            this.f15039g = new k(cVar, "plugins.flutter.io/device_info");
            Log.d("DeviceInfoPlugin", "Don't use TaskQueues.");
        }
        this.f15039g.e(new b(context.getContentResolver(), context.getPackageManager()));
    }

    private void b() {
        this.f15039g.e(null);
        this.f15039g = null;
    }

    @Override // a5.a
    public void c(a.b bVar) {
        a(bVar.b(), bVar.a());
    }

    @Override // a5.a
    public void j(a.b bVar) {
        b();
    }
}

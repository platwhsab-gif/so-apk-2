package s0;

import a5.a;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.net.Uri;
import b5.c;
import i5.j;
import i5.k;
import java.util.Map;

/* loaded from: classes.dex */
public class b implements a5.a, b5.a, k.c {

    /* renamed from: g, reason: collision with root package name */
    private Activity f16419g;

    /* renamed from: h, reason: collision with root package name */
    private k f16420h;

    private void e(Map<String, Object> map, k.d dVar) {
        Activity activity = this.f16419g;
        if (activity == null) {
            dVar.b("LAUNCH_ERROR", "Launching a CustomTabs requires a foreground activity.", null);
            return;
        }
        a aVar = new a(activity);
        try {
            Map<String, Object> map2 = (Map) map.get("customTabsOption");
            l0.b.b(activity, aVar.c(map2), Uri.parse(map.get("url").toString()), aVar.b(map2));
            dVar.a(null);
        } catch (ActivityNotFoundException e8) {
            dVar.b("LAUNCH_ERROR", e8.getMessage(), null);
        }
    }

    @Override // i5.k.c
    public void F(j jVar, k.d dVar) {
        if ("launch".equals(jVar.f12313a)) {
            e((Map) jVar.f12314b, dVar);
        } else {
            dVar.c();
        }
    }

    @Override // b5.a
    public void a() {
        b();
    }

    @Override // b5.a
    public void b() {
        this.f16419g = null;
    }

    @Override // a5.a
    public void c(a.b bVar) {
        k kVar = new k(bVar.b(), "plugins.flutter.droibit.github.io/custom_tabs");
        this.f16420h = kVar;
        kVar.e(this);
    }

    @Override // b5.a
    public void d(c cVar) {
        this.f16419g = cVar.e();
    }

    @Override // b5.a
    public void f(c cVar) {
        d(cVar);
    }

    @Override // a5.a
    public void j(a.b bVar) {
        k kVar = this.f16420h;
        if (kVar == null) {
            return;
        }
        kVar.e(null);
    }
}

package h4;

import a5.a;
import i5.j;
import i5.k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class c implements a5.a, k.c {

    /* renamed from: i, reason: collision with root package name */
    private static Map<?, ?> f11977i;

    /* renamed from: j, reason: collision with root package name */
    private static List<c> f11978j = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private k f11979g;

    /* renamed from: h, reason: collision with root package name */
    private b f11980h;

    private void a(String str, Object... objArr) {
        for (c cVar : f11978j) {
            cVar.f11979g.c(str, new ArrayList(Arrays.asList(objArr)));
        }
    }

    @Override // i5.k.c
    public void F(j jVar, k.d dVar) {
        List list = (List) jVar.f12314b;
        String str = jVar.f12313a;
        str.hashCode();
        if (str.equals("setConfiguration")) {
            f11977i = (Map) list.get(0);
            dVar.a(null);
            a("onConfigurationChanged", f11977i);
        } else if (str.equals("getConfiguration")) {
            dVar.a(f11977i);
        } else {
            dVar.c();
        }
    }

    @Override // a5.a
    public void c(a.b bVar) {
        i5.c cVarB = bVar.b();
        k kVar = new k(cVarB, "com.ryanheise.audio_session");
        this.f11979g = kVar;
        kVar.e(this);
        this.f11980h = new b(bVar.a(), cVarB);
        f11978j.add(this);
    }

    @Override // a5.a
    public void j(a.b bVar) {
        this.f11979g.e(null);
        this.f11979g = null;
        this.f11980h.c();
        this.f11980h = null;
        f11978j.remove(this);
    }
}

package j4;

import android.content.Context;
import i5.j;
import i5.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class g implements k.c {

    /* renamed from: g, reason: collision with root package name */
    private final Context f13544g;

    /* renamed from: h, reason: collision with root package name */
    private final i5.c f13545h;

    /* renamed from: i, reason: collision with root package name */
    private final Map<String, d> f13546i = new HashMap();

    public g(Context context, i5.c cVar) {
        this.f13544g = context;
        this.f13545h = cVar;
    }

    @Override // i5.k.c
    public void F(j jVar, k.d dVar) {
        String str = jVar.f12313a;
        str.hashCode();
        if (!str.equals("init")) {
            if (!str.equals("disposePlayer")) {
                dVar.c();
                return;
            }
            String str2 = (String) jVar.a("id");
            d dVar2 = this.f13546i.get(str2);
            if (dVar2 != null) {
                dVar2.y0();
                this.f13546i.remove(str2);
            }
            dVar.a(new HashMap());
            return;
        }
        String str3 = (String) jVar.a("id");
        if (!this.f13546i.containsKey(str3)) {
            this.f13546i.put(str3, new d(this.f13544g, this.f13545h, str3, (Map) jVar.a("audioLoadConfiguration"), (List) jVar.a("androidAudioEffects")));
            dVar.a(null);
        } else {
            dVar.b("Platform player " + str3 + " already exists", null, null);
        }
    }

    void a() {
        Iterator it = new ArrayList(this.f13546i.values()).iterator();
        while (it.hasNext()) {
            ((d) it.next()).y0();
        }
    }
}

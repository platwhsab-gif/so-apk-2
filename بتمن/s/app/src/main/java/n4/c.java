package n4;

import i5.k;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class c extends n4.a {

    /* renamed from: a, reason: collision with root package name */
    final Map<String, Object> f15024a;

    /* renamed from: b, reason: collision with root package name */
    final a f15025b = new a();

    /* renamed from: c, reason: collision with root package name */
    final boolean f15026c;

    public class a implements g {

        /* renamed from: a, reason: collision with root package name */
        Object f15027a;

        /* renamed from: b, reason: collision with root package name */
        String f15028b;

        /* renamed from: c, reason: collision with root package name */
        String f15029c;

        /* renamed from: d, reason: collision with root package name */
        Object f15030d;

        public a() {
        }

        @Override // n4.g
        public void a(Object obj) {
            this.f15027a = obj;
        }

        @Override // n4.g
        public void b(String str, String str2, Object obj) {
            this.f15028b = str;
            this.f15029c = str2;
            this.f15030d = obj;
        }
    }

    public c(Map<String, Object> map, boolean z8) {
        this.f15024a = map;
        this.f15026c = z8;
    }

    @Override // n4.f
    public <T> T c(String str) {
        return (T) this.f15024a.get(str);
    }

    @Override // n4.b, n4.f
    public boolean e() {
        return this.f15026c;
    }

    @Override // n4.a
    public g k() {
        return this.f15025b;
    }

    public String l() {
        return (String) this.f15024a.get("method");
    }

    public Map<String, Object> m() {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put("code", this.f15025b.f15028b);
        map2.put("message", this.f15025b.f15029c);
        map2.put("data", this.f15025b.f15030d);
        map.put("error", map2);
        return map;
    }

    public Map<String, Object> n() {
        HashMap map = new HashMap();
        map.put("result", this.f15025b.f15027a);
        return map;
    }

    public void o(k.d dVar) {
        a aVar = this.f15025b;
        dVar.b(aVar.f15028b, aVar.f15029c, aVar.f15030d);
    }

    public void p(List<Map<String, Object>> list) {
        if (e()) {
            return;
        }
        list.add(m());
    }

    public void q(List<Map<String, Object>> list) {
        if (e()) {
            return;
        }
        list.add(n());
    }
}

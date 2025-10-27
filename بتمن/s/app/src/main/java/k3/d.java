package k3;

import g4.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private String f14006a;

    /* renamed from: b, reason: collision with root package name */
    private String f14007b;

    /* renamed from: c, reason: collision with root package name */
    private String f14008c;

    /* renamed from: d, reason: collision with root package name */
    private String f14009d;

    /* renamed from: e, reason: collision with root package name */
    private String f14010e;

    /* renamed from: f, reason: collision with root package name */
    private String f14011f;

    /* renamed from: g, reason: collision with root package name */
    private String f14012g;

    /* renamed from: h, reason: collision with root package name */
    private String f14013h;

    /* renamed from: i, reason: collision with root package name */
    private List<c> f14014i;

    public d(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List<c> list) {
        this.f14006a = str;
        this.f14007b = str2;
        this.f14008c = str3;
        this.f14009d = str4;
        this.f14010e = str5;
        this.f14011f = str6;
        this.f14012g = str7;
        this.f14013h = str8;
        this.f14014i = list;
    }

    public static d a(j jVar) {
        g4.d dVarQ = jVar.q("buttons");
        ArrayList arrayList = new ArrayList();
        if (dVarQ != null) {
            Iterator<Object> it = dVarQ.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof j) {
                    arrayList.add(c.a((j) next));
                }
            }
        }
        return new d(jVar.h("title", null), jVar.h("content", null), jVar.h("bigTitle", null), jVar.h("bigContent", null), jVar.h("summary", null), jVar.h("imageUrl", null), jVar.h("iconUrl", null), jVar.h("json", null), arrayList);
    }

    public String b() {
        return this.f14009d;
    }

    public String c() {
        return this.f14008c;
    }

    public List<c> d() {
        return this.f14014i;
    }

    public String e() {
        return this.f14007b;
    }

    public String f() {
        return this.f14012g;
    }

    public String g() {
        return this.f14011f;
    }

    public String h() {
        return this.f14010e;
    }

    public String i() {
        return this.f14006a;
    }

    public j j() {
        j jVar = new j();
        jVar.put("title", i());
        jVar.put("content", e());
        jVar.put("bigTitle", c());
        jVar.put("bigContent", b());
        jVar.put("summary", h());
        jVar.put("imageUrl", g());
        jVar.put("iconUrl", f());
        jVar.put("json", this.f14013h);
        g4.d dVar = new g4.d();
        Iterator<c> it = d().iterator();
        while (it.hasNext()) {
            dVar.add(it.next().d());
        }
        jVar.put("buttons", dVar);
        return jVar;
    }

    public String toString() {
        return j().i().toString();
    }
}

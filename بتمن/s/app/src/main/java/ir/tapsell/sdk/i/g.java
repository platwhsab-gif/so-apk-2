package ir.tapsell.sdk.i;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    @e3.c("mSkuMap")
    public Map<String, i> f13280a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    @e3.c("mPurchaseMap")
    public Map<String, h> f13281b = new HashMap();

    g() {
    }

    List<String> a(String str) {
        ArrayList arrayList = new ArrayList();
        for (h hVar : this.f13281b.values()) {
            if (hVar.a().equals(str)) {
                arrayList.add(hVar.b());
            }
        }
        return arrayList;
    }

    void b(h hVar) {
        this.f13281b.put(hVar.b(), hVar);
    }

    void c(i iVar) {
        this.f13280a.put(iVar.a(), iVar);
    }

    public boolean d(String str) {
        return this.f13280a.containsKey(str) && this.f13280a.get(str) != null;
    }

    public boolean e(String str) {
        return this.f13281b.containsKey(str) && this.f13281b.get(str) != null;
    }
}

package e6;

import ir.tapsell.sdk.models.tapsellModel.TapsellAdModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public class d<T extends TapsellAdModel> {

    /* renamed from: a, reason: collision with root package name */
    HashMap<String, T> f11360a = new HashMap<>();

    public T a(String str) {
        return this.f11360a.get(str);
    }

    public ArrayList b() {
        return new ArrayList(this.f11360a.values());
    }

    public void c(T t8) {
        this.f11360a.put(t8.getAdSuggestion().getSuggestionId().toString(), t8);
    }

    public void d(ArrayList<T> arrayList) {
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            T next = it.next();
            this.f11360a.put(next.getAdSuggestion().getSuggestionId().toString(), next);
        }
    }
}

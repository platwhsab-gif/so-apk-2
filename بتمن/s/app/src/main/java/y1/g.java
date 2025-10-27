package y1;

import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f19062a;

    /* renamed from: b, reason: collision with root package name */
    public final long f19063b;

    /* renamed from: c, reason: collision with root package name */
    public final List<a> f19064c;

    /* renamed from: d, reason: collision with root package name */
    public final List<f> f19065d;

    /* renamed from: e, reason: collision with root package name */
    public final e f19066e;

    public g(String str, long j8, List<a> list, List<f> list2) {
        this(str, j8, list, list2, null);
    }

    public g(String str, long j8, List<a> list, List<f> list2, e eVar) {
        this.f19062a = str;
        this.f19063b = j8;
        this.f19064c = Collections.unmodifiableList(list);
        this.f19065d = Collections.unmodifiableList(list2);
        this.f19066e = eVar;
    }

    public int a(int i8) {
        int size = this.f19064c.size();
        for (int i9 = 0; i9 < size; i9++) {
            if (this.f19064c.get(i9).f19018b == i8) {
                return i9;
            }
        }
        return -1;
    }
}

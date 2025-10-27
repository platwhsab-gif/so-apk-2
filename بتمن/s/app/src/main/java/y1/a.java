package y1;

import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f19017a;

    /* renamed from: b, reason: collision with root package name */
    public final int f19018b;

    /* renamed from: c, reason: collision with root package name */
    public final List<j> f19019c;

    /* renamed from: d, reason: collision with root package name */
    public final List<e> f19020d;

    /* renamed from: e, reason: collision with root package name */
    public final List<e> f19021e;

    /* renamed from: f, reason: collision with root package name */
    public final List<e> f19022f;

    public a(int i8, int i9, List<j> list, List<e> list2, List<e> list3, List<e> list4) {
        this.f19017a = i8;
        this.f19018b = i9;
        this.f19019c = Collections.unmodifiableList(list);
        this.f19020d = Collections.unmodifiableList(list2);
        this.f19021e = Collections.unmodifiableList(list3);
        this.f19022f = Collections.unmodifiableList(list4);
    }
}

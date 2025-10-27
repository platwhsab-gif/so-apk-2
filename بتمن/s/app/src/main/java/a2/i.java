package a2;

import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class i implements t1.a<i> {

    /* renamed from: a, reason: collision with root package name */
    public final String f308a;

    /* renamed from: b, reason: collision with root package name */
    public final List<String> f309b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f310c;

    protected i(String str, List<String> list, boolean z8) {
        this.f308a = str;
        this.f309b = Collections.unmodifiableList(list);
        this.f310c = z8;
    }
}

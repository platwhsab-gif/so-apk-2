package x7;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    private final Method f18796a;

    /* renamed from: b, reason: collision with root package name */
    private final List<?> f18797b;

    j(Method method, List<?> list) {
        this.f18796a = method;
        this.f18797b = Collections.unmodifiableList(list);
    }

    public Method a() {
        return this.f18796a;
    }

    public String toString() {
        return String.format("%s.%s() %s", this.f18796a.getDeclaringClass().getName(), this.f18796a.getName(), this.f18797b);
    }
}

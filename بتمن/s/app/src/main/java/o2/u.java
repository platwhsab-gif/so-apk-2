package o2;

import android.content.Context;
import o2.l;

@Deprecated
/* loaded from: classes.dex */
public final class u implements l.a {

    /* renamed from: a, reason: collision with root package name */
    private final Context f15329a;

    /* renamed from: b, reason: collision with root package name */
    private final q0 f15330b;

    /* renamed from: c, reason: collision with root package name */
    private final l.a f15331c;

    public u(Context context, l.a aVar) {
        this(context, null, aVar);
    }

    public u(Context context, q0 q0Var, l.a aVar) {
        this.f15329a = context.getApplicationContext();
        this.f15330b = q0Var;
        this.f15331c = aVar;
    }

    @Override // o2.l.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public t a() {
        t tVar = new t(this.f15329a, this.f15331c.a());
        q0 q0Var = this.f15330b;
        if (q0Var != null) {
            tVar.c(q0Var);
        }
        return tVar;
    }
}

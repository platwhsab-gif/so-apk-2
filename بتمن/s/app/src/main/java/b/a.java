package b;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final Set<b> f2914a = new CopyOnWriteArraySet();

    /* renamed from: b, reason: collision with root package name */
    private volatile Context f2915b;

    public void a(b bVar) {
        if (this.f2915b != null) {
            bVar.a(this.f2915b);
        }
        this.f2914a.add(bVar);
    }

    public void b() {
        this.f2915b = null;
    }

    public void c(Context context) {
        this.f2915b = context;
        Iterator<b> it = this.f2914a.iterator();
        while (it.hasNext()) {
            it.next().a(context);
        }
    }
}

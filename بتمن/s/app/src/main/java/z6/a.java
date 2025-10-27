package z6;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class a<T> implements c<T> {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicReference<c<T>> f19411a;

    public a(c<? extends T> sequence) {
        kotlin.jvm.internal.i.e(sequence, "sequence");
        this.f19411a = new AtomicReference<>(sequence);
    }

    @Override // z6.c
    public Iterator<T> iterator() {
        c<T> andSet = this.f19411a.getAndSet(null);
        if (andSet != null) {
            return andSet.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}

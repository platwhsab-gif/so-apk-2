package z6;

import java.util.Iterator;
import u6.l;

/* loaded from: classes.dex */
public final class j<T, R> implements c<R> {

    /* renamed from: a, reason: collision with root package name */
    private final c<T> f19420a;

    /* renamed from: b, reason: collision with root package name */
    private final l<T, R> f19421b;

    public static final class a implements Iterator<R> {

        /* renamed from: g, reason: collision with root package name */
        private final Iterator<T> f19422g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ j<T, R> f19423h;

        a(j<T, R> jVar) {
            this.f19423h = jVar;
            this.f19422g = ((j) jVar).f19420a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f19422g.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            return (R) ((j) this.f19423h).f19421b.invoke(this.f19422g.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j(c<? extends T> sequence, l<? super T, ? extends R> transformer) {
        kotlin.jvm.internal.i.e(sequence, "sequence");
        kotlin.jvm.internal.i.e(transformer, "transformer");
        this.f19420a = sequence;
        this.f19421b = transformer;
    }

    @Override // z6.c
    public Iterator<R> iterator() {
        return new a(this);
    }
}

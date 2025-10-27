package z6;

import java.util.Iterator;
import java.util.NoSuchElementException;
import u6.l;

/* loaded from: classes.dex */
public final class b<T> implements c<T> {

    /* renamed from: a, reason: collision with root package name */
    private final c<T> f19412a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f19413b;

    /* renamed from: c, reason: collision with root package name */
    private final l<T, Boolean> f19414c;

    public static final class a implements Iterator<T> {

        /* renamed from: g, reason: collision with root package name */
        private final Iterator<T> f19415g;

        /* renamed from: h, reason: collision with root package name */
        private int f19416h = -1;

        /* renamed from: i, reason: collision with root package name */
        private T f19417i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ b<T> f19418j;

        a(b<T> bVar) {
            this.f19418j = bVar;
            this.f19415g = ((b) bVar).f19412a.iterator();
        }

        private final void a() {
            int i8;
            while (true) {
                if (!this.f19415g.hasNext()) {
                    i8 = 0;
                    break;
                }
                T next = this.f19415g.next();
                if (((Boolean) ((b) this.f19418j).f19414c.invoke(next)).booleanValue() == ((b) this.f19418j).f19413b) {
                    this.f19417i = next;
                    i8 = 1;
                    break;
                }
            }
            this.f19416h = i8;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f19416h == -1) {
                a();
            }
            return this.f19416h == 1;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f19416h == -1) {
                a();
            }
            if (this.f19416h == 0) {
                throw new NoSuchElementException();
            }
            T t8 = this.f19417i;
            this.f19417i = null;
            this.f19416h = -1;
            return t8;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(c<? extends T> sequence, boolean z8, l<? super T, Boolean> predicate) {
        kotlin.jvm.internal.i.e(sequence, "sequence");
        kotlin.jvm.internal.i.e(predicate, "predicate");
        this.f19412a = sequence;
        this.f19413b = z8;
        this.f19414c = predicate;
    }

    @Override // z6.c
    public Iterator<T> iterator() {
        return new a(this);
    }
}

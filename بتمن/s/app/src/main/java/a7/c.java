package a7;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
final class c implements z6.c<x6.c> {

    /* renamed from: a, reason: collision with root package name */
    private final CharSequence f359a;

    /* renamed from: b, reason: collision with root package name */
    private final int f360b;

    /* renamed from: c, reason: collision with root package name */
    private final int f361c;

    /* renamed from: d, reason: collision with root package name */
    private final u6.p<CharSequence, Integer, k6.k<Integer, Integer>> f362d;

    public static final class a implements Iterator<x6.c> {

        /* renamed from: g, reason: collision with root package name */
        private int f363g = -1;

        /* renamed from: h, reason: collision with root package name */
        private int f364h;

        /* renamed from: i, reason: collision with root package name */
        private int f365i;

        /* renamed from: j, reason: collision with root package name */
        private x6.c f366j;

        /* renamed from: k, reason: collision with root package name */
        private int f367k;

        a() {
            int iE = x6.f.e(c.this.f360b, 0, c.this.f359a.length());
            this.f364h = iE;
            this.f365i = iE;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private final void a() {
            /*
                r6 = this;
                int r0 = r6.f365i
                r1 = 0
                if (r0 >= 0) goto Lc
                r6.f363g = r1
                r0 = 0
                r6.f366j = r0
                goto L99
            Lc:
                a7.c r0 = a7.c.this
                int r0 = a7.c.c(r0)
                r2 = -1
                r3 = 1
                if (r0 <= 0) goto L23
                int r0 = r6.f367k
                int r0 = r0 + r3
                r6.f367k = r0
                a7.c r4 = a7.c.this
                int r4 = a7.c.c(r4)
                if (r0 >= r4) goto L31
            L23:
                int r0 = r6.f365i
                a7.c r4 = a7.c.this
                java.lang.CharSequence r4 = a7.c.b(r4)
                int r4 = r4.length()
                if (r0 <= r4) goto L47
            L31:
                x6.c r0 = new x6.c
                int r1 = r6.f364h
                a7.c r4 = a7.c.this
                java.lang.CharSequence r4 = a7.c.b(r4)
                int r4 = a7.n.u(r4)
                r0.<init>(r1, r4)
            L42:
                r6.f366j = r0
            L44:
                r6.f365i = r2
                goto L97
            L47:
                a7.c r0 = a7.c.this
                u6.p r0 = a7.c.a(r0)
                a7.c r4 = a7.c.this
                java.lang.CharSequence r4 = a7.c.b(r4)
                int r5 = r6.f365i
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object r0 = r0.invoke(r4, r5)
                k6.k r0 = (k6.k) r0
                if (r0 != 0) goto L73
                x6.c r0 = new x6.c
                int r1 = r6.f364h
                a7.c r4 = a7.c.this
                java.lang.CharSequence r4 = a7.c.b(r4)
                int r4 = a7.n.u(r4)
                r0.<init>(r1, r4)
                goto L42
            L73:
                java.lang.Object r2 = r0.a()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r0 = r0.b()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r4 = r6.f364h
                x6.c r4 = x6.d.g(r4, r2)
                r6.f366j = r4
                int r2 = r2 + r0
                r6.f364h = r2
                if (r0 != 0) goto L95
                r1 = 1
            L95:
                int r2 = r2 + r1
                goto L44
            L97:
                r6.f363g = r3
            L99:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: a7.c.a.a():void");
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public x6.c next() {
            if (this.f363g == -1) {
                a();
            }
            if (this.f363g == 0) {
                throw new NoSuchElementException();
            }
            x6.c cVar = this.f366j;
            if (cVar == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.ranges.IntRange");
            }
            this.f366j = null;
            this.f363g = -1;
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f363g == -1) {
                a();
            }
            return this.f363g == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(CharSequence input, int i8, int i9, u6.p<? super CharSequence, ? super Integer, k6.k<Integer, Integer>> getNextMatch) {
        kotlin.jvm.internal.i.e(input, "input");
        kotlin.jvm.internal.i.e(getNextMatch, "getNextMatch");
        this.f359a = input;
        this.f360b = i8;
        this.f361c = i9;
        this.f362d = getNextMatch;
    }

    @Override // z6.c
    public Iterator<x6.c> iterator() {
        return new a();
    }
}

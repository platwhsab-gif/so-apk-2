package s2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    private final s2.c f16435a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f16436b;

    /* renamed from: c, reason: collision with root package name */
    private final c f16437c;

    /* renamed from: d, reason: collision with root package name */
    private final int f16438d;

    class a implements c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ s2.c f16439a;

        /* renamed from: s2.m$a$a, reason: collision with other inner class name */
        class C0198a extends b {
            C0198a(m mVar, CharSequence charSequence) {
                super(mVar, charSequence);
            }

            @Override // s2.m.b
            int e(int i8) {
                return i8 + 1;
            }

            @Override // s2.m.b
            int f(int i8) {
                return a.this.f16439a.c(this.f16441i, i8);
            }
        }

        a(s2.c cVar) {
            this.f16439a = cVar;
        }

        @Override // s2.m.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a(m mVar, CharSequence charSequence) {
            return new C0198a(mVar, charSequence);
        }
    }

    private static abstract class b extends s2.a<String> {

        /* renamed from: i, reason: collision with root package name */
        final CharSequence f16441i;

        /* renamed from: j, reason: collision with root package name */
        final s2.c f16442j;

        /* renamed from: k, reason: collision with root package name */
        final boolean f16443k;

        /* renamed from: l, reason: collision with root package name */
        int f16444l = 0;

        /* renamed from: m, reason: collision with root package name */
        int f16445m;

        protected b(m mVar, CharSequence charSequence) {
            this.f16442j = mVar.f16435a;
            this.f16443k = mVar.f16436b;
            this.f16445m = mVar.f16438d;
            this.f16441i = charSequence;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
        
            if (r0 >= r1) goto L48;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x003d, code lost:
        
            if (r6.f16442j.e(r6.f16441i.charAt(r0)) == false) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
        
            r0 = r0 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0042, code lost:
        
            if (r1 <= r0) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
        
            if (r6.f16442j.e(r6.f16441i.charAt(r1 - 1)) == false) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0054, code lost:
        
            r1 = r1 - 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0059, code lost:
        
            if (r6.f16443k == false) goto L39;
         */
        @Override // s2.a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.String a() {
            /*
                r6 = this;
            L0:
                int r0 = r6.f16444l
            L2:
                int r1 = r6.f16444l
                r2 = -1
                if (r1 == r2) goto L8e
                int r1 = r6.f(r1)
                if (r1 != r2) goto L16
                java.lang.CharSequence r1 = r6.f16441i
                int r1 = r1.length()
                r6.f16444l = r2
                goto L1c
            L16:
                int r3 = r6.e(r1)
                r6.f16444l = r3
            L1c:
                int r3 = r6.f16444l
                if (r3 != r0) goto L2f
                int r3 = r3 + 1
                r6.f16444l = r3
                java.lang.CharSequence r1 = r6.f16441i
                int r1 = r1.length()
                if (r3 <= r1) goto L2
                r6.f16444l = r2
                goto L2
            L2f:
                if (r0 >= r1) goto L42
                s2.c r3 = r6.f16442j
                java.lang.CharSequence r4 = r6.f16441i
                char r4 = r4.charAt(r0)
                boolean r3 = r3.e(r4)
                if (r3 == 0) goto L42
                int r0 = r0 + 1
                goto L2f
            L42:
                if (r1 <= r0) goto L57
                s2.c r3 = r6.f16442j
                java.lang.CharSequence r4 = r6.f16441i
                int r5 = r1 + (-1)
                char r4 = r4.charAt(r5)
                boolean r3 = r3.e(r4)
                if (r3 == 0) goto L57
                int r1 = r1 + (-1)
                goto L42
            L57:
                boolean r3 = r6.f16443k
                if (r3 == 0) goto L5e
                if (r0 != r1) goto L5e
                goto L0
            L5e:
                int r3 = r6.f16445m
                r4 = 1
                if (r3 != r4) goto L80
                java.lang.CharSequence r1 = r6.f16441i
                int r1 = r1.length()
                r6.f16444l = r2
            L6b:
                if (r1 <= r0) goto L83
                s2.c r2 = r6.f16442j
                java.lang.CharSequence r3 = r6.f16441i
                int r4 = r1 + (-1)
                char r3 = r3.charAt(r4)
                boolean r2 = r2.e(r3)
                if (r2 == 0) goto L83
                int r1 = r1 + (-1)
                goto L6b
            L80:
                int r3 = r3 - r4
                r6.f16445m = r3
            L83:
                java.lang.CharSequence r2 = r6.f16441i
                java.lang.CharSequence r0 = r2.subSequence(r0, r1)
                java.lang.String r0 = r0.toString()
                return r0
            L8e:
                java.lang.Object r0 = r6.b()
                java.lang.String r0 = (java.lang.String) r0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: s2.m.b.a():java.lang.String");
        }

        abstract int e(int i8);

        abstract int f(int i8);
    }

    private interface c {
        Iterator<String> a(m mVar, CharSequence charSequence);
    }

    private m(c cVar) {
        this(cVar, false, s2.c.f(), Integer.MAX_VALUE);
    }

    private m(c cVar, boolean z8, s2.c cVar2, int i8) {
        this.f16437c = cVar;
        this.f16436b = z8;
        this.f16435a = cVar2;
        this.f16438d = i8;
    }

    public static m d(char c8) {
        return e(s2.c.d(c8));
    }

    public static m e(s2.c cVar) {
        j.i(cVar);
        return new m(new a(cVar));
    }

    private Iterator<String> g(CharSequence charSequence) {
        return this.f16437c.a(this, charSequence);
    }

    public List<String> f(CharSequence charSequence) {
        j.i(charSequence);
        Iterator<String> itG = g(charSequence);
        ArrayList arrayList = new ArrayList();
        while (itG.hasNext()) {
            arrayList.add(itG.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}

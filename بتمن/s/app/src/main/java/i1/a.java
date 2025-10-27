package i1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p2.a0;

/* loaded from: classes.dex */
abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f12052a;

    /* renamed from: i1.a$a, reason: collision with other inner class name */
    static final class C0127a extends a {

        /* renamed from: b, reason: collision with root package name */
        public final long f12053b;

        /* renamed from: c, reason: collision with root package name */
        public final List<b> f12054c;

        /* renamed from: d, reason: collision with root package name */
        public final List<C0127a> f12055d;

        public C0127a(int i8, long j8) {
            super(i8);
            this.f12053b = j8;
            this.f12054c = new ArrayList();
            this.f12055d = new ArrayList();
        }

        public void d(C0127a c0127a) {
            this.f12055d.add(c0127a);
        }

        public void e(b bVar) {
            this.f12054c.add(bVar);
        }

        public C0127a f(int i8) {
            int size = this.f12055d.size();
            for (int i9 = 0; i9 < size; i9++) {
                C0127a c0127a = this.f12055d.get(i9);
                if (c0127a.f12052a == i8) {
                    return c0127a;
                }
            }
            return null;
        }

        public b g(int i8) {
            int size = this.f12054c.size();
            for (int i9 = 0; i9 < size; i9++) {
                b bVar = this.f12054c.get(i9);
                if (bVar.f12052a == i8) {
                    return bVar;
                }
            }
            return null;
        }

        @Override // i1.a
        public String toString() {
            return a.a(this.f12052a) + " leaves: " + Arrays.toString(this.f12054c.toArray()) + " containers: " + Arrays.toString(this.f12055d.toArray());
        }
    }

    static final class b extends a {

        /* renamed from: b, reason: collision with root package name */
        public final a0 f12056b;

        public b(int i8, a0 a0Var) {
            super(i8);
            this.f12056b = a0Var;
        }
    }

    public a(int i8) {
        this.f12052a = i8;
    }

    public static String a(int i8) {
        return "" + ((char) ((i8 >> 24) & 255)) + ((char) ((i8 >> 16) & 255)) + ((char) ((i8 >> 8) & 255)) + ((char) (i8 & 255));
    }

    public static int b(int i8) {
        return i8 & 16777215;
    }

    public static int c(int i8) {
        return (i8 >> 24) & 255;
    }

    public String toString() {
        return a(this.f12052a);
    }
}

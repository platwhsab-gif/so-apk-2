package k1;

import android.util.SparseArray;
import java.util.Collections;
import java.util.List;
import v0.m2;

/* loaded from: classes.dex */
public interface i0 {

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f13703a;

        /* renamed from: b, reason: collision with root package name */
        public final int f13704b;

        /* renamed from: c, reason: collision with root package name */
        public final byte[] f13705c;

        public a(String str, int i8, byte[] bArr) {
            this.f13703a = str;
            this.f13704b = i8;
            this.f13705c = bArr;
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f13706a;

        /* renamed from: b, reason: collision with root package name */
        public final String f13707b;

        /* renamed from: c, reason: collision with root package name */
        public final List<a> f13708c;

        /* renamed from: d, reason: collision with root package name */
        public final byte[] f13709d;

        public b(int i8, String str, List<a> list, byte[] bArr) {
            this.f13706a = i8;
            this.f13707b = str;
            this.f13708c = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
            this.f13709d = bArr;
        }
    }

    public interface c {
        i0 a(int i8, b bVar);

        SparseArray<i0> b();
    }

    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        private final String f13710a;

        /* renamed from: b, reason: collision with root package name */
        private final int f13711b;

        /* renamed from: c, reason: collision with root package name */
        private final int f13712c;

        /* renamed from: d, reason: collision with root package name */
        private int f13713d;

        /* renamed from: e, reason: collision with root package name */
        private String f13714e;

        public d(int i8, int i9) {
            this(Integer.MIN_VALUE, i8, i9);
        }

        public d(int i8, int i9, int i10) {
            String str;
            if (i8 != Integer.MIN_VALUE) {
                str = i8 + "/";
            } else {
                str = "";
            }
            this.f13710a = str;
            this.f13711b = i9;
            this.f13712c = i10;
            this.f13713d = Integer.MIN_VALUE;
            this.f13714e = "";
        }

        private void d() {
            if (this.f13713d == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        public void a() {
            int i8 = this.f13713d;
            this.f13713d = i8 == Integer.MIN_VALUE ? this.f13711b : i8 + this.f13712c;
            this.f13714e = this.f13710a + this.f13713d;
        }

        public String b() {
            d();
            return this.f13714e;
        }

        public int c() {
            d();
            return this.f13713d;
        }
    }

    void a(p2.i0 i0Var, a1.n nVar, d dVar);

    void b();

    void c(p2.a0 a0Var, int i8) throws m2;
}

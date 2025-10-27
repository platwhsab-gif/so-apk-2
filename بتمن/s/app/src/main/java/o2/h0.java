package o2;

import java.io.IOException;

/* loaded from: classes.dex */
public interface h0 {

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f15178a;

        /* renamed from: b, reason: collision with root package name */
        public final int f15179b;

        /* renamed from: c, reason: collision with root package name */
        public final int f15180c;

        /* renamed from: d, reason: collision with root package name */
        public final int f15181d;

        public a(int i8, int i9, int i10, int i11) {
            this.f15178a = i8;
            this.f15179b = i9;
            this.f15180c = i10;
            this.f15181d = i11;
        }

        public boolean a(int i8) {
            if (i8 == 1) {
                if (this.f15178a - this.f15179b <= 1) {
                    return false;
                }
            } else if (this.f15180c - this.f15181d <= 1) {
                return false;
            }
            return true;
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f15182a;

        /* renamed from: b, reason: collision with root package name */
        public final long f15183b;

        public b(int i8, long j8) {
            p2.a.a(j8 >= 0);
            this.f15182a = i8;
            this.f15183b = j8;
        }
    }

    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final u1.q f15184a;

        /* renamed from: b, reason: collision with root package name */
        public final u1.t f15185b;

        /* renamed from: c, reason: collision with root package name */
        public final IOException f15186c;

        /* renamed from: d, reason: collision with root package name */
        public final int f15187d;

        public c(u1.q qVar, u1.t tVar, IOException iOException, int i8) {
            this.f15184a = qVar;
            this.f15185b = tVar;
            this.f15186c = iOException;
            this.f15187d = i8;
        }
    }

    long a(c cVar);

    void b(long j8);

    int c(int i8);

    b d(a aVar, c cVar);
}

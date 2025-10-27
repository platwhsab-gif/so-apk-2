package a1;

import java.io.IOException;
import java.util.Arrays;
import v0.r1;

/* loaded from: classes.dex */
public interface e0 {

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f117a;

        /* renamed from: b, reason: collision with root package name */
        public final byte[] f118b;

        /* renamed from: c, reason: collision with root package name */
        public final int f119c;

        /* renamed from: d, reason: collision with root package name */
        public final int f120d;

        public a(int i8, byte[] bArr, int i9, int i10) {
            this.f117a = i8;
            this.f118b = bArr;
            this.f119c = i9;
            this.f120d = i10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f117a == aVar.f117a && this.f119c == aVar.f119c && this.f120d == aVar.f120d && Arrays.equals(this.f118b, aVar.f118b);
        }

        public int hashCode() {
            return (((((this.f117a * 31) + Arrays.hashCode(this.f118b)) * 31) + this.f119c) * 31) + this.f120d;
        }
    }

    void a(p2.a0 a0Var, int i8, int i9);

    void b(r1 r1Var);

    int c(o2.i iVar, int i8, boolean z8) throws IOException;

    void d(p2.a0 a0Var, int i8);

    int e(o2.i iVar, int i8, boolean z8, int i9) throws IOException;

    void f(long j8, int i8, int i9, int i10, a aVar);
}

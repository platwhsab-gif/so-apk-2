package f3;

import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.m;
import com.google.gson.n;
import com.google.gson.p;
import com.google.gson.t;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;

/* loaded from: classes.dex */
public final class k {

    private static final class a extends Writer {

        /* renamed from: g, reason: collision with root package name */
        private final Appendable f11612g;

        /* renamed from: h, reason: collision with root package name */
        private final C0117a f11613h = new C0117a();

        /* renamed from: f3.k$a$a, reason: collision with other inner class name */
        static class C0117a implements CharSequence {

            /* renamed from: g, reason: collision with root package name */
            char[] f11614g;

            C0117a() {
            }

            @Override // java.lang.CharSequence
            public char charAt(int i8) {
                return this.f11614g[i8];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f11614g.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i8, int i9) {
                return new String(this.f11614g, i8, i9 - i8);
            }
        }

        a(Appendable appendable) {
            this.f11612g = appendable;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(int i8) throws IOException {
            this.f11612g.append((char) i8);
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i8, int i9) throws IOException {
            C0117a c0117a = this.f11613h;
            c0117a.f11614g = cArr;
            this.f11612g.append(c0117a, i8, i9 + i8);
        }
    }

    public static com.google.gson.l a(j3.a aVar) throws p {
        boolean z8;
        try {
            try {
                aVar.a0();
                z8 = false;
                try {
                    return TypeAdapters.X.b(aVar);
                } catch (EOFException e8) {
                    e = e8;
                    if (z8) {
                        return n.f10751a;
                    }
                    throw new t(e);
                }
            } catch (j3.d e9) {
                throw new t(e9);
            } catch (IOException e10) {
                throw new m(e10);
            } catch (NumberFormatException e11) {
                throw new t(e11);
            }
        } catch (EOFException e12) {
            e = e12;
            z8 = true;
        }
    }

    public static void b(com.google.gson.l lVar, j3.c cVar) throws IOException {
        TypeAdapters.X.d(cVar, lVar);
    }

    public static Writer c(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new a(appendable);
    }
}

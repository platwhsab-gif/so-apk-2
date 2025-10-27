package okhttp3;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public abstract class c0 implements Closeable {

    /* renamed from: g, reason: collision with root package name */
    private Reader f15513g;

    class a extends c0 {

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ u f15514h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ long f15515i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ v7.e f15516j;

        a(u uVar, long j8, v7.e eVar) {
            this.f15514h = uVar;
            this.f15515i = j8;
            this.f15516j = eVar;
        }

        @Override // okhttp3.c0
        public long f() {
            return this.f15515i;
        }

        @Override // okhttp3.c0
        public u h() {
            return this.f15514h;
        }

        @Override // okhttp3.c0
        public v7.e r() {
            return this.f15516j;
        }
    }

    static final class b extends Reader {

        /* renamed from: g, reason: collision with root package name */
        private final v7.e f15517g;

        /* renamed from: h, reason: collision with root package name */
        private final Charset f15518h;

        /* renamed from: i, reason: collision with root package name */
        private boolean f15519i;

        /* renamed from: j, reason: collision with root package name */
        private Reader f15520j;

        b(v7.e eVar, Charset charset) {
            this.f15517g = eVar;
            this.f15518h = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f15519i = true;
            Reader reader = this.f15520j;
            if (reader != null) {
                reader.close();
            } else {
                this.f15517g.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i8, int i9) throws IOException {
            if (this.f15519i) {
                throw new IOException("Stream closed");
            }
            Reader reader = this.f15520j;
            if (reader == null) {
                InputStreamReader inputStreamReader = new InputStreamReader(this.f15517g.T(), l7.c.c(this.f15517g, this.f15518h));
                this.f15520j = inputStreamReader;
                reader = inputStreamReader;
            }
            return reader.read(cArr, i8, i9);
        }
    }

    private Charset e() {
        u uVarH = h();
        return uVarH != null ? uVarH.a(l7.c.f14414j) : l7.c.f14414j;
    }

    public static c0 l(u uVar, long j8, v7.e eVar) {
        if (eVar != null) {
            return new a(uVar, j8, eVar);
        }
        throw new NullPointerException("source == null");
    }

    public static c0 o(u uVar, byte[] bArr) {
        return l(uVar, bArr.length, new v7.c().H(bArr));
    }

    public final InputStream a() {
        return r().T();
    }

    public final Reader b() {
        Reader reader = this.f15513g;
        if (reader != null) {
            return reader;
        }
        b bVar = new b(r(), e());
        this.f15513g = bVar;
        return bVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        l7.c.f(r());
    }

    public abstract long f();

    public abstract u h();

    public abstract v7.e r();

    public final String t() throws IOException {
        v7.e eVarR = r();
        try {
            return eVarR.w(l7.c.c(eVarR, e()));
        } finally {
            l7.c.f(eVarR);
        }
    }
}

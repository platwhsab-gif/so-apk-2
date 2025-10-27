package v7;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    static final Logger f17967a = Logger.getLogger(l.class.getName());

    final class a implements r {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ t f17968g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ OutputStream f17969h;

        a(t tVar, OutputStream outputStream) {
            this.f17968g = tVar;
            this.f17969h = outputStream;
        }

        @Override // v7.r
        public void B(v7.c cVar, long j8) throws IOException {
            u.b(cVar.f17947h, 0L, j8);
            while (j8 > 0) {
                this.f17968g.f();
                o oVar = cVar.f17946g;
                int iMin = (int) Math.min(j8, oVar.f17982c - oVar.f17981b);
                this.f17969h.write(oVar.f17980a, oVar.f17981b, iMin);
                int i8 = oVar.f17981b + iMin;
                oVar.f17981b = i8;
                long j9 = iMin;
                j8 -= j9;
                cVar.f17947h -= j9;
                if (i8 == oVar.f17982c) {
                    cVar.f17946g = oVar.b();
                    p.a(oVar);
                }
            }
        }

        @Override // v7.r, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f17969h.close();
        }

        @Override // v7.r
        public t d() {
            return this.f17968g;
        }

        @Override // v7.r, java.io.Flushable
        public void flush() throws IOException {
            this.f17969h.flush();
        }

        public String toString() {
            return "sink(" + this.f17969h + ")";
        }
    }

    final class b implements s {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ t f17970g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ InputStream f17971h;

        b(t tVar, InputStream inputStream) {
            this.f17970g = tVar;
            this.f17971h = inputStream;
        }

        @Override // v7.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f17971h.close();
        }

        @Override // v7.s
        public t d() {
            return this.f17970g;
        }

        @Override // v7.s
        public long p(v7.c cVar, long j8) throws IOException {
            if (j8 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j8);
            }
            if (j8 == 0) {
                return 0L;
            }
            try {
                this.f17970g.f();
                o oVarG0 = cVar.g0(1);
                int i8 = this.f17971h.read(oVarG0.f17980a, oVarG0.f17982c, (int) Math.min(j8, 8192 - oVarG0.f17982c));
                if (i8 == -1) {
                    return -1L;
                }
                oVarG0.f17982c += i8;
                long j9 = i8;
                cVar.f17947h += j9;
                return j9;
            } catch (AssertionError e8) {
                if (l.c(e8)) {
                    throw new IOException(e8);
                }
                throw e8;
            }
        }

        public String toString() {
            return "source(" + this.f17971h + ")";
        }
    }

    final class c extends v7.a {

        /* renamed from: k, reason: collision with root package name */
        final /* synthetic */ Socket f17972k;

        c(Socket socket) {
            this.f17972k = socket;
        }

        @Override // v7.a
        protected IOException o(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // v7.a
        protected void t() {
            Level level;
            StringBuilder sb;
            Logger logger;
            Exception exc;
            try {
                this.f17972k.close();
            } catch (AssertionError e8) {
                if (!l.c(e8)) {
                    throw e8;
                }
                Logger logger2 = l.f17967a;
                level = Level.WARNING;
                sb = new StringBuilder();
                exc = e8;
                logger = logger2;
                sb.append("Failed to close timed out socket ");
                sb.append(this.f17972k);
                logger.log(level, sb.toString(), (Throwable) exc);
            } catch (Exception e9) {
                Logger logger3 = l.f17967a;
                level = Level.WARNING;
                sb = new StringBuilder();
                exc = e9;
                logger = logger3;
                sb.append("Failed to close timed out socket ");
                sb.append(this.f17972k);
                logger.log(level, sb.toString(), (Throwable) exc);
            }
        }
    }

    private l() {
    }

    public static d a(r rVar) {
        return new m(rVar);
    }

    public static e b(s sVar) {
        return new n(sVar);
    }

    static boolean c(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static r d(OutputStream outputStream) {
        return e(outputStream, new t());
    }

    private static r e(OutputStream outputStream, t tVar) {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        if (tVar != null) {
            return new a(tVar, outputStream);
        }
        throw new IllegalArgumentException("timeout == null");
    }

    public static r f(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        if (socket.getOutputStream() == null) {
            throw new IOException("socket's output stream == null");
        }
        v7.a aVarJ = j(socket);
        return aVarJ.r(e(socket.getOutputStream(), aVarJ));
    }

    public static s g(InputStream inputStream) {
        return h(inputStream, new t());
    }

    private static s h(InputStream inputStream, t tVar) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (tVar != null) {
            return new b(tVar, inputStream);
        }
        throw new IllegalArgumentException("timeout == null");
    }

    public static s i(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        if (socket.getInputStream() == null) {
            throw new IOException("socket's input stream == null");
        }
        v7.a aVarJ = j(socket);
        return aVarJ.s(h(socket.getInputStream(), aVarJ));
    }

    private static v7.a j(Socket socket) {
        return new c(socket);
    }
}

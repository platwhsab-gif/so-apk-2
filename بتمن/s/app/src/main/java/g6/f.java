package g6;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

/* loaded from: classes.dex */
public class f {

    /* renamed from: i, reason: collision with root package name */
    private static f f11826i;

    /* renamed from: j, reason: collision with root package name */
    private static final Semaphore f11827j = new Semaphore(1);

    /* renamed from: a, reason: collision with root package name */
    private final Object f11828a;

    /* renamed from: b, reason: collision with root package name */
    private final ExecutorService f11829b;

    /* renamed from: c, reason: collision with root package name */
    private final Map<String, g> f11830c;

    /* renamed from: d, reason: collision with root package name */
    private final ServerSocket f11831d;

    /* renamed from: e, reason: collision with root package name */
    private final int f11832e;

    /* renamed from: f, reason: collision with root package name */
    private final Thread f11833f;

    /* renamed from: g, reason: collision with root package name */
    private final g6.c f11834g;

    /* renamed from: h, reason: collision with root package name */
    private final k f11835h;

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private File f11836a;

        /* renamed from: d, reason: collision with root package name */
        private j6.c f11839d;

        /* renamed from: c, reason: collision with root package name */
        private h6.a f11838c = new h6.h(536870912);

        /* renamed from: b, reason: collision with root package name */
        private h6.c f11837b = new h6.f();

        /* renamed from: e, reason: collision with root package name */
        private i6.b f11840e = new i6.a();

        public b(Context context) {
            this.f11839d = j6.d.b(context);
            this.f11836a = r.c(context);
        }

        private g6.c d() {
            return new g6.c(this.f11836a, this.f11837b, this.f11838c, this.f11839d, this.f11840e);
        }

        public b a(int i8) {
            this.f11838c = new h6.g(i8);
            return this;
        }

        public b b(File file) {
            this.f11836a = (File) l.a(file);
            return this;
        }

        public f c() {
            return new f(d());
        }
    }

    private final class c implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        private final Socket f11841g;

        public c(Socket socket) {
            this.f11841g = socket;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.q(this.f11841g);
        }
    }

    private final class d implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        private final CountDownLatch f11843g;

        public d(CountDownLatch countDownLatch) {
            this.f11843g = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11843g.countDown();
            f.this.n();
        }
    }

    private f(g6.c cVar) {
        this.f11828a = new Object();
        this.f11829b = Executors.newFixedThreadPool(8);
        this.f11830c = new ConcurrentHashMap();
        this.f11834g = (g6.c) l.a(cVar);
        try {
            ServerSocket serverSocket = new ServerSocket(0, 8, InetAddress.getByName("127.0.0.1"));
            this.f11831d = serverSocket;
            int localPort = serverSocket.getLocalPort();
            this.f11832e = localPort;
            i.a("127.0.0.1", localPort);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Thread thread = new Thread(new d(countDownLatch));
            this.f11833f = thread;
            thread.start();
            countDownLatch.await();
            this.f11835h = new k("127.0.0.1", localPort);
            b6.b.s(true, "Proxy cache server started. Is it alive? " + l());
        } catch (IOException | InterruptedException e8) {
            this.f11829b.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e8);
        }
    }

    private int a() {
        int iC;
        synchronized (this.f11828a) {
            Iterator<g> it = this.f11830c.values().iterator();
            iC = 0;
            while (it.hasNext()) {
                iC += it.next().c();
            }
        }
        return iC;
    }

    public static f b(Context context) {
        if (f11826i == null) {
            try {
                f11827j.acquire();
            } catch (InterruptedException e8) {
                e8.printStackTrace();
            }
            f11826i = new b(context).a(10).b(new File(context.getFilesDir(), "videos")).c();
            f11827j.release();
        }
        return f11826i;
    }

    private String c(String str) {
        return String.format(Locale.US, "http://%s:%d/%s", "127.0.0.1", Integer.valueOf(this.f11832e), o.f(str));
    }

    private void g(File file) {
        try {
            this.f11834g.f11815c.a(file);
        } catch (IOException e8) {
            b6.b.p("Error touching file " + file);
            e8.printStackTrace();
        }
    }

    private void h(Throwable th) {
        b6.b.p("HttpProxyCacheServer error");
        th.printStackTrace();
    }

    private void i(Socket socket) {
        try {
            if (socket.isClosed()) {
                return;
            }
            socket.close();
        } catch (IOException e8) {
            h(new n("Error closing socket", e8));
        }
    }

    private File j(String str) {
        g6.c cVar = this.f11834g;
        return new File(cVar.f11813a, cVar.f11814b.b(str));
    }

    private void k(Socket socket) {
        try {
            if (socket.isInputShutdown()) {
                return;
            }
            socket.shutdownInput();
        } catch (SocketException unused) {
            b6.b.d("Releasing input stream… Socket is closed by client.");
        } catch (IOException e8) {
            h(new n("Error closing socket input stream", e8));
        }
    }

    private boolean l() {
        return this.f11835h.c(3, 70);
    }

    private g m(String str) {
        g gVar;
        synchronized (this.f11828a) {
            gVar = this.f11830c.get(str);
            if (gVar == null) {
                gVar = new g(str, this.f11834g);
                this.f11830c.put(str, gVar);
            }
        }
        return gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                Socket socketAccept = this.f11831d.accept();
                b6.b.d("Accept new socket " + socketAccept);
                this.f11829b.submit(new c(socketAccept));
            } catch (IOException e8) {
                h(new n("Error during waiting connection", e8));
                return;
            }
        }
    }

    private void o(Socket socket) {
        try {
            if (socket.isOutputShutdown()) {
                return;
            }
            socket.shutdownOutput();
        } catch (IOException e8) {
            b6.b.q("Failed to close socket on proxy side: {}. It seems client have already closed connection.", e8.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(Socket socket) {
        StringBuilder sb;
        try {
            try {
                g6.d dVarB = g6.d.b(socket.getInputStream());
                b6.b.d("Request to cache proxy:" + dVarB);
                String strE = o.e(dVarB.f11820a);
                if (this.f11835h.e(strE)) {
                    this.f11835h.b(socket);
                } else {
                    m(strE).b(dVarB, socket);
                }
                r(socket);
                sb = new StringBuilder();
            } catch (n e8) {
                e = e8;
                h(new n("Error processing request", e));
                r(socket);
                sb = new StringBuilder();
            } catch (SocketException unused) {
                b6.b.d("Closing socket… Socket is closed by client.");
                r(socket);
                sb = new StringBuilder();
            } catch (IOException e9) {
                e = e9;
                h(new n("Error processing request", e));
                r(socket);
                sb = new StringBuilder();
            }
            sb.append("Opened connections: ");
            sb.append(a());
            b6.b.d(sb.toString());
        } catch (Throwable th) {
            r(socket);
            b6.b.d("Opened connections: " + a());
            throw th;
        }
    }

    private void r(Socket socket) {
        k(socket);
        o(socket);
        i(socket);
    }

    public String d(String str, boolean z8) {
        if (!z8 || !s(str)) {
            return l() ? c(str) : str;
        }
        File fileJ = j(str);
        g(fileJ);
        return Uri.fromFile(fileJ).toString();
    }

    public String p(String str) {
        return d(str, true);
    }

    public boolean s(String str) {
        l.b(str, "Url can't be null!");
        return j(str).exists();
    }
}

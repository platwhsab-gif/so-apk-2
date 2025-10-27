package g6;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
class k {

    /* renamed from: a, reason: collision with root package name */
    private final ExecutorService f11862a = Executors.newSingleThreadExecutor();

    /* renamed from: b, reason: collision with root package name */
    private final String f11863b;

    /* renamed from: c, reason: collision with root package name */
    private final int f11864c;

    private class b implements Callable<Boolean> {
        private b() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            return Boolean.valueOf(k.this.g());
        }
    }

    k(String str, int i8) {
        this.f11863b = (String) l.a(str);
        this.f11864c = i8;
    }

    private List<Proxy> a() {
        try {
            return ProxySelector.getDefault().select(new URI(f()));
        } catch (URISyntaxException e8) {
            throw new IllegalStateException(e8);
        }
    }

    private String f() {
        return String.format(Locale.US, "http://%s:%d/%s", this.f11863b, Integer.valueOf(this.f11864c), "ping");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g() {
        h hVar = new h(f());
        try {
            try {
                byte[] bytes = "ping ok".getBytes();
                hVar.b(0L);
                byte[] bArr = new byte[bytes.length];
                hVar.c(bArr);
                boolean zEquals = Arrays.equals(bytes, bArr);
                b6.b.u("Ping response: `" + new String(bArr) + "`, pinged? " + zEquals);
                return zEquals;
            } catch (n e8) {
                b6.b.p("Error reading ping response");
                e8.printStackTrace();
                hVar.close();
                return false;
            }
        } finally {
            hVar.close();
        }
    }

    void b(Socket socket) throws IOException {
        OutputStream outputStream = socket.getOutputStream();
        outputStream.write("HTTP/1.1 200 OK\n\n".getBytes());
        outputStream.write("ping ok".getBytes());
    }

    boolean c(int i8, int i9) {
        l.c(i8 >= 1);
        l.c(i9 > 0);
        int i10 = 0;
        while (i10 < i8) {
            try {
            } catch (InterruptedException e8) {
                e = e8;
                b6.b.p("Error pinging server due to unexpected error");
                e.printStackTrace();
            } catch (ExecutionException e9) {
                e = e9;
                b6.b.p("Error pinging server due to unexpected error");
                e.printStackTrace();
            } catch (TimeoutException unused) {
                b6.b.w("Error pinging server (attempt: " + i10 + ", timeout: " + i9 + "). ");
            }
            if (((Boolean) this.f11862a.submit(new b()).get(i9, TimeUnit.MILLISECONDS)).booleanValue()) {
                return true;
            }
            i10++;
            i9 *= 2;
        }
        String str = String.format(Locale.US, "Error pinging server (attempts: %d, max timeout: %d). If you see this message, please, report at https://github.com/danikula/AndroidVideoCache/issues/134. Default proxies are: %s", Integer.valueOf(i10), Integer.valueOf(i9 / 2), a());
        b6.b.p(str);
        new n(str).printStackTrace();
        return false;
    }

    boolean e(String str) {
        return "ping".equals(str);
    }
}

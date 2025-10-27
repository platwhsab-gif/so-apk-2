package g6;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.io.File;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
final class g {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicInteger f11845a = new AtomicInteger(0);

    /* renamed from: b, reason: collision with root package name */
    private final String f11846b;

    /* renamed from: c, reason: collision with root package name */
    private volatile e f11847c;

    /* renamed from: d, reason: collision with root package name */
    private final List<b> f11848d;

    /* renamed from: e, reason: collision with root package name */
    private final b f11849e;

    /* renamed from: f, reason: collision with root package name */
    private final c f11850f;

    private static final class a extends Handler implements b {

        /* renamed from: g, reason: collision with root package name */
        private final String f11851g;

        /* renamed from: h, reason: collision with root package name */
        private final List<b> f11852h;

        public a(String str, List<b> list) {
            super(Looper.getMainLooper());
            this.f11851g = str;
            this.f11852h = list;
        }

        @Override // g6.b
        public void a(File file, String str, int i8) {
            Message messageObtainMessage = obtainMessage();
            messageObtainMessage.arg1 = i8;
            messageObtainMessage.obj = file;
            sendMessage(messageObtainMessage);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Iterator<b> it = this.f11852h.iterator();
            while (it.hasNext()) {
                it.next().a((File) message.obj, this.f11851g, message.arg1);
            }
        }
    }

    public g(String str, c cVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f11848d = copyOnWriteArrayList;
        this.f11846b = (String) l.a(str);
        this.f11850f = (c) l.a(cVar);
        this.f11849e = new a(str, copyOnWriteArrayList);
    }

    private synchronized void a() {
        if (this.f11845a.decrementAndGet() <= 0) {
            this.f11847c.m();
            this.f11847c = null;
        }
    }

    private e d() {
        String str = this.f11846b;
        c cVar = this.f11850f;
        e eVar = new e(new h(str, cVar.f11816d, cVar.f11817e), new h6.b(this.f11850f.a(this.f11846b), this.f11850f.f11815c));
        eVar.q(this.f11849e);
        return eVar;
    }

    private synchronized void e() {
        this.f11847c = this.f11847c == null ? d() : this.f11847c;
    }

    public void b(d dVar, Socket socket) {
        e();
        try {
            this.f11845a.incrementAndGet();
            this.f11847c.r(dVar, socket);
        } finally {
            a();
        }
    }

    public int c() {
        return this.f11845a.get();
    }
}

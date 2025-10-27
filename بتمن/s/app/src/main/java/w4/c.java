package w4;

import i5.c;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
class c implements i5.c, w4.f {

    /* renamed from: a, reason: collision with root package name */
    private final FlutterJNI f18340a;

    /* renamed from: b, reason: collision with root package name */
    private final Map<String, f> f18341b;

    /* renamed from: c, reason: collision with root package name */
    private Map<String, List<b>> f18342c;

    /* renamed from: d, reason: collision with root package name */
    private final Object f18343d;

    /* renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f18344e;

    /* renamed from: f, reason: collision with root package name */
    private final Map<Integer, c.b> f18345f;

    /* renamed from: g, reason: collision with root package name */
    private int f18346g;

    /* renamed from: h, reason: collision with root package name */
    private final d f18347h;

    /* renamed from: i, reason: collision with root package name */
    private WeakHashMap<c.InterfaceC0131c, d> f18348i;

    /* renamed from: j, reason: collision with root package name */
    private i f18349j;

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        public final ByteBuffer f18350a;

        /* renamed from: b, reason: collision with root package name */
        int f18351b;

        /* renamed from: c, reason: collision with root package name */
        long f18352c;

        b(ByteBuffer byteBuffer, int i8, long j8) {
            this.f18350a = byteBuffer;
            this.f18351b = i8;
            this.f18352c = j8;
        }
    }

    /* renamed from: w4.c$c, reason: collision with other inner class name */
    static class C0219c implements d {

        /* renamed from: a, reason: collision with root package name */
        private final ExecutorService f18353a;

        C0219c(ExecutorService executorService) {
            this.f18353a = executorService;
        }

        @Override // w4.c.d
        public void a(Runnable runnable) {
            this.f18353a.execute(runnable);
        }
    }

    interface d {
        void a(Runnable runnable);
    }

    private static class e implements i {

        /* renamed from: a, reason: collision with root package name */
        ExecutorService f18354a = u4.a.e().b();

        e() {
        }

        @Override // w4.c.i
        public d a(c.d dVar) {
            return dVar.a() ? new h(this.f18354a) : new C0219c(this.f18354a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class f {

        /* renamed from: a, reason: collision with root package name */
        public final c.a f18355a;

        /* renamed from: b, reason: collision with root package name */
        public final d f18356b;

        f(c.a aVar, d dVar) {
            this.f18355a = aVar;
            this.f18356b = dVar;
        }
    }

    static class g implements c.b {

        /* renamed from: a, reason: collision with root package name */
        private final FlutterJNI f18357a;

        /* renamed from: b, reason: collision with root package name */
        private final int f18358b;

        /* renamed from: c, reason: collision with root package name */
        private final AtomicBoolean f18359c = new AtomicBoolean(false);

        g(FlutterJNI flutterJNI, int i8) {
            this.f18357a = flutterJNI;
            this.f18358b = i8;
        }

        @Override // i5.c.b
        public void a(ByteBuffer byteBuffer) {
            if (this.f18359c.getAndSet(true)) {
                throw new IllegalStateException("Reply already submitted");
            }
            if (byteBuffer == null) {
                this.f18357a.invokePlatformMessageEmptyResponseCallback(this.f18358b);
            } else {
                this.f18357a.invokePlatformMessageResponseCallback(this.f18358b, byteBuffer, byteBuffer.position());
            }
        }
    }

    static class h implements d {

        /* renamed from: a, reason: collision with root package name */
        private final ExecutorService f18360a;

        /* renamed from: b, reason: collision with root package name */
        private final ConcurrentLinkedQueue<Runnable> f18361b = new ConcurrentLinkedQueue<>();

        /* renamed from: c, reason: collision with root package name */
        private final AtomicBoolean f18362c = new AtomicBoolean(false);

        h(ExecutorService executorService) {
            this.f18360a = executorService;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public void f() {
            if (this.f18362c.compareAndSet(false, true)) {
                try {
                    Runnable runnablePoll = this.f18361b.poll();
                    if (runnablePoll != null) {
                        runnablePoll.run();
                    }
                } finally {
                    this.f18362c.set(false);
                    if (!this.f18361b.isEmpty()) {
                        this.f18360a.execute(new Runnable() { // from class: w4.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f18364g.f();
                            }
                        });
                    }
                }
            }
        }

        @Override // w4.c.d
        public void a(Runnable runnable) {
            this.f18361b.add(runnable);
            this.f18360a.execute(new Runnable() { // from class: w4.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18363g.e();
                }
            });
        }
    }

    interface i {
        d a(c.d dVar);
    }

    private static class j implements c.InterfaceC0131c {
        private j() {
        }
    }

    c(FlutterJNI flutterJNI) {
        this(flutterJNI, new e());
    }

    c(FlutterJNI flutterJNI, i iVar) {
        this.f18341b = new HashMap();
        this.f18342c = new HashMap();
        this.f18343d = new Object();
        this.f18344e = new AtomicBoolean(false);
        this.f18345f = new HashMap();
        this.f18346g = 1;
        this.f18347h = new w4.g();
        this.f18348i = new WeakHashMap<>();
        this.f18340a = flutterJNI;
        this.f18349j = iVar;
    }

    private void j(final String str, final f fVar, final ByteBuffer byteBuffer, final int i8, final long j8) {
        d dVar = fVar != null ? fVar.f18356b : null;
        Runnable runnable = new Runnable() { // from class: w4.b
            @Override // java.lang.Runnable
            public final void run() throws RuntimeException {
                this.f18334g.m(str, fVar, byteBuffer, i8, j8);
            }
        };
        if (dVar == null) {
            dVar = this.f18347h;
        }
        dVar.a(runnable);
    }

    private static void k(Error error) {
        Thread threadCurrentThread = Thread.currentThread();
        if (threadCurrentThread.getUncaughtExceptionHandler() == null) {
            throw error;
        }
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, error);
    }

    private void l(f fVar, ByteBuffer byteBuffer, int i8) {
        if (fVar != null) {
            try {
                u4.b.e("DartMessenger", "Deferring to registered handler to process message.");
                fVar.f18355a.a(byteBuffer, new g(this.f18340a, i8));
                return;
            } catch (Error e8) {
                k(e8);
                return;
            } catch (Exception e9) {
                u4.b.c("DartMessenger", "Uncaught exception in binary message listener", e9);
            }
        } else {
            u4.b.e("DartMessenger", "No registered handler for message. Responding to Dart with empty reply message.");
        }
        this.f18340a.invokePlatformMessageEmptyResponseCallback(i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(String str, f fVar, ByteBuffer byteBuffer, int i8, long j8) throws RuntimeException {
        u5.d.a("DartMessenger#handleMessageFromDart on " + str);
        try {
            l(fVar, byteBuffer, i8);
            if (byteBuffer != null && byteBuffer.isDirect()) {
                byteBuffer.limit(0);
            }
        } finally {
            this.f18340a.cleanupMessageData(j8);
            u5.d.b();
        }
    }

    @Override // i5.c
    public c.InterfaceC0131c a(c.d dVar) {
        d dVarA = this.f18349j.a(dVar);
        j jVar = new j();
        this.f18348i.put(jVar, dVarA);
        return jVar;
    }

    @Override // i5.c
    public void b(String str, c.a aVar) {
        f(str, aVar, null);
    }

    @Override // i5.c
    public /* synthetic */ c.InterfaceC0131c c() {
        return i5.b.a(this);
    }

    @Override // i5.c
    public void d(String str, ByteBuffer byteBuffer) {
        u4.b.e("DartMessenger", "Sending message over channel '" + str + "'");
        e(str, byteBuffer, null);
    }

    @Override // i5.c
    public void e(String str, ByteBuffer byteBuffer, c.b bVar) {
        u5.d.a("DartMessenger#send on " + str);
        try {
            u4.b.e("DartMessenger", "Sending message with callback over channel '" + str + "'");
            int i8 = this.f18346g;
            this.f18346g = i8 + 1;
            if (bVar != null) {
                this.f18345f.put(Integer.valueOf(i8), bVar);
            }
            if (byteBuffer == null) {
                this.f18340a.dispatchEmptyPlatformMessage(str, i8);
            } else {
                this.f18340a.dispatchPlatformMessage(str, byteBuffer, byteBuffer.position(), i8);
            }
        } finally {
            u5.d.b();
        }
    }

    @Override // i5.c
    public void f(String str, c.a aVar, c.InterfaceC0131c interfaceC0131c) {
        if (aVar == null) {
            u4.b.e("DartMessenger", "Removing handler for channel '" + str + "'");
            synchronized (this.f18343d) {
                this.f18341b.remove(str);
            }
            return;
        }
        d dVar = null;
        if (interfaceC0131c != null && (dVar = this.f18348i.get(interfaceC0131c)) == null) {
            throw new IllegalArgumentException("Unrecognized TaskQueue, use BinaryMessenger to create your TaskQueue (ex makeBackgroundTaskQueue).");
        }
        u4.b.e("DartMessenger", "Setting handler for channel '" + str + "'");
        synchronized (this.f18343d) {
            this.f18341b.put(str, new f(aVar, dVar));
            List<b> listRemove = this.f18342c.remove(str);
            if (listRemove == null) {
                return;
            }
            for (b bVar : listRemove) {
                j(str, this.f18341b.get(str), bVar.f18350a, bVar.f18351b, bVar.f18352c);
            }
        }
    }

    @Override // w4.f
    public void g(int i8, ByteBuffer byteBuffer) {
        u4.b.e("DartMessenger", "Received message reply from Dart.");
        c.b bVarRemove = this.f18345f.remove(Integer.valueOf(i8));
        if (bVarRemove != null) {
            try {
                u4.b.e("DartMessenger", "Invoking registered callback for reply from Dart.");
                bVarRemove.a(byteBuffer);
                if (byteBuffer == null || !byteBuffer.isDirect()) {
                    return;
                }
                byteBuffer.limit(0);
            } catch (Error e8) {
                k(e8);
            } catch (Exception e9) {
                u4.b.c("DartMessenger", "Uncaught exception in binary message reply handler", e9);
            }
        }
    }

    @Override // w4.f
    public void h(String str, ByteBuffer byteBuffer, int i8, long j8) {
        f fVar;
        boolean z8;
        u4.b.e("DartMessenger", "Received message from Dart over channel '" + str + "'");
        synchronized (this.f18343d) {
            fVar = this.f18341b.get(str);
            z8 = this.f18344e.get() && fVar == null;
            if (z8) {
                if (!this.f18342c.containsKey(str)) {
                    this.f18342c.put(str, new LinkedList());
                }
                this.f18342c.get(str).add(new b(byteBuffer, i8, j8));
            }
        }
        if (z8) {
            return;
        }
        j(str, fVar, byteBuffer, i8, j8);
    }
}

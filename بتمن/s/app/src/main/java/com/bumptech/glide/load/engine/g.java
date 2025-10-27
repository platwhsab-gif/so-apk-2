package com.bumptech.glide.load.engine;

import android.os.Build;
import android.util.Log;
import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.engine.DataFetcherGenerator;
import com.bumptech.glide.load.engine.DecodePath;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.GlideTrace;
import com.bumptech.glide.util.pool.StateVerifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
class g<R> implements DataFetcherGenerator.FetcherReadyCallback, Runnable, Comparable<g<?>>, FactoryPools.Poolable {
    private boolean A;
    private Object B;
    private Thread C;
    private Key D;
    private Key E;
    private Object F;
    private DataSource G;
    private DataFetcher<?> H;
    private volatile DataFetcherGenerator I;
    private volatile boolean J;
    private volatile boolean K;
    private boolean L;

    /* renamed from: j, reason: collision with root package name */
    private final e f3624j;

    /* renamed from: k, reason: collision with root package name */
    private final w.e<g<?>> f3625k;

    /* renamed from: n, reason: collision with root package name */
    private GlideContext f3628n;

    /* renamed from: o, reason: collision with root package name */
    private Key f3629o;

    /* renamed from: p, reason: collision with root package name */
    private Priority f3630p;

    /* renamed from: q, reason: collision with root package name */
    private j f3631q;

    /* renamed from: r, reason: collision with root package name */
    private int f3632r;

    /* renamed from: s, reason: collision with root package name */
    private int f3633s;

    /* renamed from: t, reason: collision with root package name */
    private DiskCacheStrategy f3634t;

    /* renamed from: u, reason: collision with root package name */
    private Options f3635u;

    /* renamed from: v, reason: collision with root package name */
    private b<R> f3636v;

    /* renamed from: w, reason: collision with root package name */
    private int f3637w;

    /* renamed from: x, reason: collision with root package name */
    private h f3638x;

    /* renamed from: y, reason: collision with root package name */
    private EnumC0062g f3639y;

    /* renamed from: z, reason: collision with root package name */
    private long f3640z;

    /* renamed from: g, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.f<R> f3621g = new com.bumptech.glide.load.engine.f<>();

    /* renamed from: h, reason: collision with root package name */
    private final List<Throwable> f3622h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    private final StateVerifier f3623i = StateVerifier.a();

    /* renamed from: l, reason: collision with root package name */
    private final d<?> f3626l = new d<>();

    /* renamed from: m, reason: collision with root package name */
    private final f f3627m = new f();

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3641a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f3642b;

        /* renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f3643c;

        static {
            int[] iArr = new int[EncodeStrategy.values().length];
            f3643c = iArr;
            try {
                iArr[EncodeStrategy.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3643c[EncodeStrategy.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[h.values().length];
            f3642b = iArr2;
            try {
                iArr2[h.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3642b[h.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3642b[h.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3642b[h.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3642b[h.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[EnumC0062g.values().length];
            f3641a = iArr3;
            try {
                iArr3[EnumC0062g.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3641a[EnumC0062g.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3641a[EnumC0062g.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    interface b<R> {
        void a(GlideException glideException);

        void c(Resource<R> resource, DataSource dataSource, boolean z8);

        void d(g<?> gVar);
    }

    private final class c<Z> implements DecodePath.a<Z> {

        /* renamed from: a, reason: collision with root package name */
        private final DataSource f3644a;

        c(DataSource dataSource) {
            this.f3644a = dataSource;
        }

        @Override // com.bumptech.glide.load.engine.DecodePath.a
        public Resource<Z> a(Resource<Z> resource) {
            return g.this.B(this.f3644a, resource);
        }
    }

    private static class d<Z> {

        /* renamed from: a, reason: collision with root package name */
        private Key f3646a;

        /* renamed from: b, reason: collision with root package name */
        private ResourceEncoder<Z> f3647b;

        /* renamed from: c, reason: collision with root package name */
        private n<Z> f3648c;

        d() {
        }

        void a() {
            this.f3646a = null;
            this.f3647b = null;
            this.f3648c = null;
        }

        void b(e eVar, Options options) {
            GlideTrace.a("DecodeJob.encode");
            try {
                eVar.a().a(this.f3646a, new com.bumptech.glide.load.engine.e(this.f3647b, this.f3648c, options));
            } finally {
                this.f3648c.g();
                GlideTrace.d();
            }
        }

        boolean c() {
            return this.f3648c != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        <X> void d(Key key, ResourceEncoder<X> resourceEncoder, n<X> nVar) {
            this.f3646a = key;
            this.f3647b = resourceEncoder;
            this.f3648c = nVar;
        }
    }

    interface e {
        DiskCache a();
    }

    private static class f {

        /* renamed from: a, reason: collision with root package name */
        private boolean f3649a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f3650b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f3651c;

        f() {
        }

        private boolean a(boolean z8) {
            return (this.f3651c || z8 || this.f3650b) && this.f3649a;
        }

        synchronized boolean b() {
            this.f3650b = true;
            return a(false);
        }

        synchronized boolean c() {
            this.f3651c = true;
            return a(false);
        }

        synchronized boolean d(boolean z8) {
            this.f3649a = true;
            return a(z8);
        }

        synchronized void e() {
            this.f3650b = false;
            this.f3649a = false;
            this.f3651c = false;
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.g$g, reason: collision with other inner class name */
    private enum EnumC0062g {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    private enum h {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    g(e eVar, w.e<g<?>> eVar2) {
        this.f3624j = eVar;
        this.f3625k = eVar2;
    }

    private void A() {
        if (this.f3627m.c()) {
            D();
        }
    }

    private void D() {
        this.f3627m.e();
        this.f3626l.a();
        this.f3621g.a();
        this.J = false;
        this.f3628n = null;
        this.f3629o = null;
        this.f3635u = null;
        this.f3630p = null;
        this.f3631q = null;
        this.f3636v = null;
        this.f3638x = null;
        this.I = null;
        this.C = null;
        this.D = null;
        this.F = null;
        this.G = null;
        this.H = null;
        this.f3640z = 0L;
        this.K = false;
        this.B = null;
        this.f3622h.clear();
        this.f3625k.a(this);
    }

    private void E() {
        this.C = Thread.currentThread();
        this.f3640z = LogTime.b();
        boolean zB = false;
        while (!this.K && this.I != null && !(zB = this.I.b())) {
            this.f3638x = q(this.f3638x);
            this.I = p();
            if (this.f3638x == h.SOURCE) {
                c();
                return;
            }
        }
        if ((this.f3638x == h.FINISHED || this.K) && !zB) {
            y();
        }
    }

    private <Data, ResourceType> Resource<R> F(Data data, DataSource dataSource, LoadPath<Data, ResourceType, R> loadPath) throws GlideException {
        Options optionsR = r(dataSource);
        DataRewinder<Data> dataRewinderL = this.f3628n.i().l(data);
        try {
            return loadPath.a(dataRewinderL, optionsR, this.f3632r, this.f3633s, new c(dataSource));
        } finally {
            dataRewinderL.b();
        }
    }

    private void G() {
        int i8 = a.f3641a[this.f3639y.ordinal()];
        if (i8 == 1) {
            this.f3638x = q(h.INITIALIZE);
            this.I = p();
        } else if (i8 != 2) {
            if (i8 == 3) {
                o();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.f3639y);
        }
        E();
    }

    private void H() {
        Throwable th;
        this.f3623i.c();
        if (!this.J) {
            this.J = true;
            return;
        }
        if (this.f3622h.isEmpty()) {
            th = null;
        } else {
            List<Throwable> list = this.f3622h;
            th = list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }

    private <Data> Resource<R> m(DataFetcher<?> dataFetcher, Data data, DataSource dataSource) throws GlideException {
        if (data == null) {
            return null;
        }
        try {
            long jB = LogTime.b();
            Resource<R> resourceN = n(data, dataSource);
            if (Log.isLoggable("DecodeJob", 2)) {
                u("Decoded result " + resourceN, jB);
            }
            return resourceN;
        } finally {
            dataFetcher.b();
        }
    }

    private <Data> Resource<R> n(Data data, DataSource dataSource) throws GlideException {
        return F(data, dataSource, this.f3621g.h(data.getClass()));
    }

    private void o() {
        if (Log.isLoggable("DecodeJob", 2)) {
            v("Retrieved data", this.f3640z, "data: " + this.F + ", cache key: " + this.D + ", fetcher: " + this.H);
        }
        Resource<R> resourceM = null;
        try {
            resourceM = m(this.H, this.F, this.G);
        } catch (GlideException e8) {
            e8.i(this.E, this.G);
            this.f3622h.add(e8);
        }
        if (resourceM != null) {
            x(resourceM, this.G, this.L);
        } else {
            E();
        }
    }

    private DataFetcherGenerator p() {
        int i8 = a.f3642b[this.f3638x.ordinal()];
        if (i8 == 1) {
            return new o(this.f3621g, this);
        }
        if (i8 == 2) {
            return new com.bumptech.glide.load.engine.c(this.f3621g, this);
        }
        if (i8 == 3) {
            return new r(this.f3621g, this);
        }
        if (i8 == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.f3638x);
    }

    private h q(h hVar) {
        int i8 = a.f3642b[hVar.ordinal()];
        if (i8 == 1) {
            return this.f3634t.a() ? h.DATA_CACHE : q(h.DATA_CACHE);
        }
        if (i8 == 2) {
            return this.A ? h.FINISHED : h.SOURCE;
        }
        if (i8 == 3 || i8 == 4) {
            return h.FINISHED;
        }
        if (i8 == 5) {
            return this.f3634t.b() ? h.RESOURCE_CACHE : q(h.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + hVar);
    }

    private Options r(DataSource dataSource) {
        Options options = this.f3635u;
        if (Build.VERSION.SDK_INT < 26) {
            return options;
        }
        boolean z8 = dataSource == DataSource.RESOURCE_DISK_CACHE || this.f3621g.w();
        Option<Boolean> option = Downsampler.f3903j;
        Boolean bool = (Boolean) options.c(option);
        if (bool != null && (!bool.booleanValue() || z8)) {
            return options;
        }
        Options options2 = new Options();
        options2.d(this.f3635u);
        options2.e(option, Boolean.valueOf(z8));
        return options2;
    }

    private int s() {
        return this.f3630p.ordinal();
    }

    private void u(String str, long j8) {
        v(str, j8, null);
    }

    private void v(String str, long j8, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(LogTime.a(j8));
        sb.append(", load key: ");
        sb.append(this.f3631q);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb.append(str3);
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sb.toString());
    }

    private void w(Resource<R> resource, DataSource dataSource, boolean z8) {
        H();
        this.f3636v.c(resource, dataSource, z8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void x(Resource<R> resource, DataSource dataSource, boolean z8) {
        if (resource instanceof Initializable) {
            ((Initializable) resource).a();
        }
        n nVar = 0;
        if (this.f3626l.c()) {
            resource = n.e(resource);
            nVar = resource;
        }
        w(resource, dataSource, z8);
        this.f3638x = h.ENCODE;
        try {
            if (this.f3626l.c()) {
                this.f3626l.b(this.f3624j, this.f3635u);
            }
            z();
        } finally {
            if (nVar != 0) {
                nVar.g();
            }
        }
    }

    private void y() {
        H();
        this.f3636v.a(new GlideException("Failed to load resource", new ArrayList(this.f3622h)));
        A();
    }

    private void z() {
        if (this.f3627m.b()) {
            D();
        }
    }

    <Z> Resource<Z> B(DataSource dataSource, Resource<Z> resource) {
        Resource<Z> resourceB;
        Transformation<Z> transformation;
        EncodeStrategy encodeStrategyB;
        Key dVar;
        Class<?> cls = resource.get().getClass();
        ResourceEncoder<Z> resourceEncoderN = null;
        if (dataSource != DataSource.RESOURCE_DISK_CACHE) {
            Transformation<Z> transformationR = this.f3621g.r(cls);
            transformation = transformationR;
            resourceB = transformationR.b(this.f3628n, resource, this.f3632r, this.f3633s);
        } else {
            resourceB = resource;
            transformation = null;
        }
        if (!resource.equals(resourceB)) {
            resource.b();
        }
        if (this.f3621g.v(resourceB)) {
            resourceEncoderN = this.f3621g.n(resourceB);
            encodeStrategyB = resourceEncoderN.b(this.f3635u);
        } else {
            encodeStrategyB = EncodeStrategy.NONE;
        }
        ResourceEncoder resourceEncoder = resourceEncoderN;
        if (!this.f3634t.d(!this.f3621g.x(this.D), dataSource, encodeStrategyB)) {
            return resourceB;
        }
        if (resourceEncoder == null) {
            throw new Registry.NoResultEncoderAvailableException(resourceB.get().getClass());
        }
        int i8 = a.f3643c[encodeStrategyB.ordinal()];
        if (i8 == 1) {
            dVar = new com.bumptech.glide.load.engine.d(this.D, this.f3629o);
        } else {
            if (i8 != 2) {
                throw new IllegalArgumentException("Unknown strategy: " + encodeStrategyB);
            }
            dVar = new p(this.f3621g.b(), this.D, this.f3629o, this.f3632r, this.f3633s, transformation, cls, this.f3635u);
        }
        n nVarE = n.e(resourceB);
        this.f3626l.d(dVar, resourceEncoder, nVarE);
        return nVarE;
    }

    void C(boolean z8) {
        if (this.f3627m.d(z8)) {
            D();
        }
    }

    boolean I() {
        h hVarQ = q(h.INITIALIZE);
        return hVarQ == h.RESOURCE_CACHE || hVarQ == h.DATA_CACHE;
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback
    public void a(Key key, Exception exc, DataFetcher<?> dataFetcher, DataSource dataSource) {
        dataFetcher.b();
        GlideException glideException = new GlideException("Fetching data failed", exc);
        glideException.j(key, dataSource, dataFetcher.a());
        this.f3622h.add(glideException);
        if (Thread.currentThread() == this.C) {
            E();
        } else {
            this.f3639y = EnumC0062g.SWITCH_TO_SOURCE_SERVICE;
            this.f3636v.d(this);
        }
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback
    public void c() {
        this.f3639y = EnumC0062g.SWITCH_TO_SOURCE_SERVICE;
        this.f3636v.d(this);
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback
    public void f(Key key, Object obj, DataFetcher<?> dataFetcher, DataSource dataSource, Key key2) {
        this.D = key;
        this.F = obj;
        this.H = dataFetcher;
        this.G = dataSource;
        this.E = key2;
        this.L = key != this.f3621g.c().get(0);
        if (Thread.currentThread() != this.C) {
            this.f3639y = EnumC0062g.DECODE_DATA;
            this.f3636v.d(this);
        } else {
            GlideTrace.a("DecodeJob.decodeFromRetrievedData");
            try {
                o();
            } finally {
                GlideTrace.d();
            }
        }
    }

    @Override // com.bumptech.glide.util.pool.FactoryPools.Poolable
    public StateVerifier h() {
        return this.f3623i;
    }

    public void j() {
        this.K = true;
        DataFetcherGenerator dataFetcherGenerator = this.I;
        if (dataFetcherGenerator != null) {
            dataFetcherGenerator.cancel();
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public int compareTo(g<?> gVar) {
        int iS = s() - gVar.s();
        return iS == 0 ? this.f3637w - gVar.f3637w : iS;
    }

    @Override // java.lang.Runnable
    public void run() {
        GlideTrace.b("DecodeJob#run(model=%s)", this.B);
        DataFetcher<?> dataFetcher = this.H;
        try {
            try {
                try {
                    if (this.K) {
                        y();
                        if (dataFetcher != null) {
                            dataFetcher.b();
                        }
                        GlideTrace.d();
                        return;
                    }
                    G();
                    if (dataFetcher != null) {
                        dataFetcher.b();
                    }
                    GlideTrace.d();
                } catch (Throwable th) {
                    if (Log.isLoggable("DecodeJob", 3)) {
                        Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.K + ", stage: " + this.f3638x, th);
                    }
                    if (this.f3638x != h.ENCODE) {
                        this.f3622h.add(th);
                        y();
                    }
                    if (!this.K) {
                        throw th;
                    }
                    throw th;
                }
            } catch (com.bumptech.glide.load.engine.b e8) {
                throw e8;
            }
        } catch (Throwable th2) {
            if (dataFetcher != null) {
                dataFetcher.b();
            }
            GlideTrace.d();
            throw th2;
        }
    }

    g<R> t(GlideContext glideContext, Object obj, j jVar, Key key, int i8, int i9, Class<?> cls, Class<R> cls2, Priority priority, DiskCacheStrategy diskCacheStrategy, Map<Class<?>, Transformation<?>> map, boolean z8, boolean z9, boolean z10, Options options, b<R> bVar, int i10) {
        this.f3621g.u(glideContext, obj, key, i8, i9, diskCacheStrategy, cls, cls2, priority, options, map, z8, z9, this.f3624j);
        this.f3628n = glideContext;
        this.f3629o = key;
        this.f3630p = priority;
        this.f3631q = jVar;
        this.f3632r = i8;
        this.f3633s = i9;
        this.f3634t = diskCacheStrategy;
        this.A = z10;
        this.f3635u = options;
        this.f3636v = bVar;
        this.f3637w = i10;
        this.f3639y = EnumC0062g.INITIALIZE;
        this.B = obj;
        return this;
    }
}

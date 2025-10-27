package com.bumptech.glide.load.engine;

import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.engine.g;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.resource.UnitTransformation;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class f<Transcode> {

    /* renamed from: a, reason: collision with root package name */
    private final List<ModelLoader.LoadData<?>> f3603a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final List<Key> f3604b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private GlideContext f3605c;

    /* renamed from: d, reason: collision with root package name */
    private Object f3606d;

    /* renamed from: e, reason: collision with root package name */
    private int f3607e;

    /* renamed from: f, reason: collision with root package name */
    private int f3608f;

    /* renamed from: g, reason: collision with root package name */
    private Class<?> f3609g;

    /* renamed from: h, reason: collision with root package name */
    private g.e f3610h;

    /* renamed from: i, reason: collision with root package name */
    private Options f3611i;

    /* renamed from: j, reason: collision with root package name */
    private Map<Class<?>, Transformation<?>> f3612j;

    /* renamed from: k, reason: collision with root package name */
    private Class<Transcode> f3613k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f3614l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f3615m;

    /* renamed from: n, reason: collision with root package name */
    private Key f3616n;

    /* renamed from: o, reason: collision with root package name */
    private Priority f3617o;

    /* renamed from: p, reason: collision with root package name */
    private DiskCacheStrategy f3618p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f3619q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f3620r;

    f() {
    }

    void a() {
        this.f3605c = null;
        this.f3606d = null;
        this.f3616n = null;
        this.f3609g = null;
        this.f3613k = null;
        this.f3611i = null;
        this.f3617o = null;
        this.f3612j = null;
        this.f3618p = null;
        this.f3603a.clear();
        this.f3614l = false;
        this.f3604b.clear();
        this.f3615m = false;
    }

    ArrayPool b() {
        return this.f3605c.b();
    }

    List<Key> c() {
        if (!this.f3615m) {
            this.f3615m = true;
            this.f3604b.clear();
            List<ModelLoader.LoadData<?>> listG = g();
            int size = listG.size();
            for (int i8 = 0; i8 < size; i8++) {
                ModelLoader.LoadData<?> loadData = listG.get(i8);
                if (!this.f3604b.contains(loadData.f3787a)) {
                    this.f3604b.add(loadData.f3787a);
                }
                for (int i9 = 0; i9 < loadData.f3788b.size(); i9++) {
                    if (!this.f3604b.contains(loadData.f3788b.get(i9))) {
                        this.f3604b.add(loadData.f3788b.get(i9));
                    }
                }
            }
        }
        return this.f3604b;
    }

    DiskCache d() {
        return this.f3610h.a();
    }

    DiskCacheStrategy e() {
        return this.f3618p;
    }

    int f() {
        return this.f3608f;
    }

    List<ModelLoader.LoadData<?>> g() {
        if (!this.f3614l) {
            this.f3614l = true;
            this.f3603a.clear();
            List listI = this.f3605c.i().i(this.f3606d);
            int size = listI.size();
            for (int i8 = 0; i8 < size; i8++) {
                ModelLoader.LoadData<?> loadDataB = ((ModelLoader) listI.get(i8)).b(this.f3606d, this.f3607e, this.f3608f, this.f3611i);
                if (loadDataB != null) {
                    this.f3603a.add(loadDataB);
                }
            }
        }
        return this.f3603a;
    }

    <Data> LoadPath<Data, ?, Transcode> h(Class<Data> cls) {
        return this.f3605c.i().h(cls, this.f3609g, this.f3613k);
    }

    Class<?> i() {
        return this.f3606d.getClass();
    }

    List<ModelLoader<File, ?>> j(File file) throws Registry.NoModelLoaderAvailableException {
        return this.f3605c.i().i(file);
    }

    Options k() {
        return this.f3611i;
    }

    Priority l() {
        return this.f3617o;
    }

    List<Class<?>> m() {
        return this.f3605c.i().j(this.f3606d.getClass(), this.f3609g, this.f3613k);
    }

    <Z> ResourceEncoder<Z> n(Resource<Z> resource) {
        return this.f3605c.i().k(resource);
    }

    Key o() {
        return this.f3616n;
    }

    <X> Encoder<X> p(X x8) throws Registry.NoSourceEncoderAvailableException {
        return this.f3605c.i().m(x8);
    }

    Class<?> q() {
        return this.f3613k;
    }

    <Z> Transformation<Z> r(Class<Z> cls) {
        Transformation<Z> transformation = (Transformation) this.f3612j.get(cls);
        if (transformation == null) {
            Iterator<Map.Entry<Class<?>, Transformation<?>>> it = this.f3612j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, Transformation<?>> next = it.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    transformation = (Transformation) next.getValue();
                    break;
                }
            }
        }
        if (transformation != null) {
            return transformation;
        }
        if (!this.f3612j.isEmpty() || !this.f3619q) {
            return UnitTransformation.c();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    int s() {
        return this.f3607e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    boolean t(Class<?> cls) {
        return h(cls) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    <R> void u(GlideContext glideContext, Object obj, Key key, int i8, int i9, DiskCacheStrategy diskCacheStrategy, Class<?> cls, Class<R> cls2, Priority priority, Options options, Map<Class<?>, Transformation<?>> map, boolean z8, boolean z9, g.e eVar) {
        this.f3605c = glideContext;
        this.f3606d = obj;
        this.f3616n = key;
        this.f3607e = i8;
        this.f3608f = i9;
        this.f3618p = diskCacheStrategy;
        this.f3609g = cls;
        this.f3610h = eVar;
        this.f3613k = cls2;
        this.f3617o = priority;
        this.f3611i = options;
        this.f3612j = map;
        this.f3619q = z8;
        this.f3620r = z9;
    }

    boolean v(Resource<?> resource) {
        return this.f3605c.i().n(resource);
    }

    boolean w() {
        return this.f3620r;
    }

    boolean x(Key key) {
        List<ModelLoader.LoadData<?>> listG = g();
        int size = listG.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (listG.get(i8).f3787a.equals(key)) {
                return true;
            }
        }
        return false;
    }
}

package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.ImageViewTargetFactory;
import com.bumptech.glide.request.target.ViewTarget;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class GlideContext extends ContextWrapper {

    /* renamed from: k, reason: collision with root package name */
    static final TransitionOptions<?, ?> f3219k = new GenericTransitionOptions();

    /* renamed from: a, reason: collision with root package name */
    private final ArrayPool f3220a;

    /* renamed from: b, reason: collision with root package name */
    private final Registry f3221b;

    /* renamed from: c, reason: collision with root package name */
    private final ImageViewTargetFactory f3222c;

    /* renamed from: d, reason: collision with root package name */
    private final Glide.RequestOptionsFactory f3223d;

    /* renamed from: e, reason: collision with root package name */
    private final List<RequestListener<Object>> f3224e;

    /* renamed from: f, reason: collision with root package name */
    private final Map<Class<?>, TransitionOptions<?, ?>> f3225f;

    /* renamed from: g, reason: collision with root package name */
    private final Engine f3226g;

    /* renamed from: h, reason: collision with root package name */
    private final GlideExperiments f3227h;

    /* renamed from: i, reason: collision with root package name */
    private final int f3228i;

    /* renamed from: j, reason: collision with root package name */
    private RequestOptions f3229j;

    public GlideContext(Context context, ArrayPool arrayPool, Registry registry, ImageViewTargetFactory imageViewTargetFactory, Glide.RequestOptionsFactory requestOptionsFactory, Map<Class<?>, TransitionOptions<?, ?>> map, List<RequestListener<Object>> list, Engine engine, GlideExperiments glideExperiments, int i8) {
        super(context.getApplicationContext());
        this.f3220a = arrayPool;
        this.f3221b = registry;
        this.f3222c = imageViewTargetFactory;
        this.f3223d = requestOptionsFactory;
        this.f3224e = list;
        this.f3225f = map;
        this.f3226g = engine;
        this.f3227h = glideExperiments;
        this.f3228i = i8;
    }

    public <X> ViewTarget<ImageView, X> a(ImageView imageView, Class<X> cls) {
        return this.f3222c.a(imageView, cls);
    }

    public ArrayPool b() {
        return this.f3220a;
    }

    public List<RequestListener<Object>> c() {
        return this.f3224e;
    }

    public synchronized RequestOptions d() {
        if (this.f3229j == null) {
            this.f3229j = this.f3223d.a().S();
        }
        return this.f3229j;
    }

    public <T> TransitionOptions<?, T> e(Class<T> cls) {
        TransitionOptions<?, T> transitionOptions = (TransitionOptions) this.f3225f.get(cls);
        if (transitionOptions == null) {
            for (Map.Entry<Class<?>, TransitionOptions<?, ?>> entry : this.f3225f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    transitionOptions = (TransitionOptions) entry.getValue();
                }
            }
        }
        return transitionOptions == null ? (TransitionOptions<?, T>) f3219k : transitionOptions;
    }

    public Engine f() {
        return this.f3226g;
    }

    public GlideExperiments g() {
        return this.f3227h;
    }

    public int h() {
        return this.f3228i;
    }

    public Registry i() {
        return this.f3221b;
    }
}

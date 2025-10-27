package com.bumptech.glide;

import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.data.DataRewinderRegistry;
import com.bumptech.glide.load.engine.DecodePath;
import com.bumptech.glide.load.engine.LoadPath;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.ModelLoaderRegistry;
import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;
import com.bumptech.glide.load.resource.transcode.TranscoderRegistry;
import com.bumptech.glide.provider.EncoderRegistry;
import com.bumptech.glide.provider.ImageHeaderParserRegistry;
import com.bumptech.glide.provider.LoadPathCache;
import com.bumptech.glide.provider.ModelToResourceClassCache;
import com.bumptech.glide.provider.ResourceDecoderRegistry;
import com.bumptech.glide.provider.ResourceEncoderRegistry;
import com.bumptech.glide.util.pool.FactoryPools;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import w.e;

/* loaded from: classes.dex */
public class Registry {

    /* renamed from: a, reason: collision with root package name */
    private final ModelLoaderRegistry f3240a;

    /* renamed from: b, reason: collision with root package name */
    private final EncoderRegistry f3241b;

    /* renamed from: c, reason: collision with root package name */
    private final ResourceDecoderRegistry f3242c;

    /* renamed from: d, reason: collision with root package name */
    private final ResourceEncoderRegistry f3243d;

    /* renamed from: e, reason: collision with root package name */
    private final DataRewinderRegistry f3244e;

    /* renamed from: f, reason: collision with root package name */
    private final TranscoderRegistry f3245f;

    /* renamed from: g, reason: collision with root package name */
    private final ImageHeaderParserRegistry f3246g;

    /* renamed from: h, reason: collision with root package name */
    private final ModelToResourceClassCache f3247h = new ModelToResourceClassCache();

    /* renamed from: i, reason: collision with root package name */
    private final LoadPathCache f3248i = new LoadPathCache();

    /* renamed from: j, reason: collision with root package name */
    private final e<List<Throwable>> f3249j;

    public static class MissingComponentException extends RuntimeException {
        public MissingComponentException(String str) {
            super(str);
        }
    }

    public static final class NoImageHeaderParserException extends MissingComponentException {
        public NoImageHeaderParserException() {
            super("Failed to find image header parser.");
        }
    }

    public static class NoModelLoaderAvailableException extends MissingComponentException {
        public NoModelLoaderAvailableException(Class<?> cls, Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }

        public NoModelLoaderAvailableException(Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> NoModelLoaderAvailableException(M m8, List<ModelLoader<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m8);
        }
    }

    public static class NoResultEncoderAvailableException extends MissingComponentException {
        public NoResultEncoderAvailableException(Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class NoSourceEncoderAvailableException extends MissingComponentException {
        public NoSourceEncoderAvailableException(Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public Registry() {
        e<List<Throwable>> eVarE = FactoryPools.e();
        this.f3249j = eVarE;
        this.f3240a = new ModelLoaderRegistry(eVarE);
        this.f3241b = new EncoderRegistry();
        this.f3242c = new ResourceDecoderRegistry();
        this.f3243d = new ResourceEncoderRegistry();
        this.f3244e = new DataRewinderRegistry();
        this.f3245f = new TranscoderRegistry();
        this.f3246g = new ImageHeaderParserRegistry();
        s(Arrays.asList("Gif", "Bitmap", "BitmapDrawable"));
    }

    private <Data, TResource, Transcode> List<DecodePath<Data, TResource, Transcode>> f(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f3242c.d(cls, cls2)) {
            for (Class cls5 : this.f3245f.b(cls4, cls3)) {
                arrayList.add(new DecodePath(cls, cls4, cls5, this.f3242c.b(cls, cls4), this.f3245f.a(cls4, cls5), this.f3249j));
            }
        }
        return arrayList;
    }

    public <Data> Registry a(Class<Data> cls, Encoder<Data> encoder) {
        this.f3241b.a(cls, encoder);
        return this;
    }

    public <TResource> Registry b(Class<TResource> cls, ResourceEncoder<TResource> resourceEncoder) {
        this.f3243d.a(cls, resourceEncoder);
        return this;
    }

    public <Data, TResource> Registry c(Class<Data> cls, Class<TResource> cls2, ResourceDecoder<Data, TResource> resourceDecoder) {
        e("legacy_append", cls, cls2, resourceDecoder);
        return this;
    }

    public <Model, Data> Registry d(Class<Model> cls, Class<Data> cls2, ModelLoaderFactory<Model, Data> modelLoaderFactory) {
        this.f3240a.a(cls, cls2, modelLoaderFactory);
        return this;
    }

    public <Data, TResource> Registry e(String str, Class<Data> cls, Class<TResource> cls2, ResourceDecoder<Data, TResource> resourceDecoder) {
        this.f3242c.a(str, resourceDecoder, cls, cls2);
        return this;
    }

    public List<ImageHeaderParser> g() {
        List<ImageHeaderParser> listB = this.f3246g.b();
        if (listB.isEmpty()) {
            throw new NoImageHeaderParserException();
        }
        return listB;
    }

    public <Data, TResource, Transcode> LoadPath<Data, TResource, Transcode> h(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        LoadPath<Data, TResource, Transcode> loadPathA = this.f3248i.a(cls, cls2, cls3);
        if (this.f3248i.c(loadPathA)) {
            return null;
        }
        if (loadPathA == null) {
            List<DecodePath<Data, TResource, Transcode>> listF = f(cls, cls2, cls3);
            loadPathA = listF.isEmpty() ? null : new LoadPath<>(cls, cls2, cls3, listF, this.f3249j);
            this.f3248i.d(cls, cls2, cls3, loadPathA);
        }
        return loadPathA;
    }

    public <Model> List<ModelLoader<Model, ?>> i(Model model) {
        return this.f3240a.d(model);
    }

    public <Model, TResource, Transcode> List<Class<?>> j(Class<Model> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        List<Class<?>> listA = this.f3247h.a(cls, cls2, cls3);
        if (listA == null) {
            listA = new ArrayList<>();
            Iterator<Class<?>> it = this.f3240a.c(cls).iterator();
            while (it.hasNext()) {
                for (Class<?> cls4 : this.f3242c.d(it.next(), cls2)) {
                    if (!this.f3245f.b(cls4, cls3).isEmpty() && !listA.contains(cls4)) {
                        listA.add(cls4);
                    }
                }
            }
            this.f3247h.b(cls, cls2, cls3, Collections.unmodifiableList(listA));
        }
        return listA;
    }

    public <X> ResourceEncoder<X> k(Resource<X> resource) throws NoResultEncoderAvailableException {
        ResourceEncoder<X> resourceEncoderB = this.f3243d.b(resource.d());
        if (resourceEncoderB != null) {
            return resourceEncoderB;
        }
        throw new NoResultEncoderAvailableException(resource.d());
    }

    public <X> DataRewinder<X> l(X x8) {
        return this.f3244e.a(x8);
    }

    public <X> Encoder<X> m(X x8) throws NoSourceEncoderAvailableException {
        Encoder<X> encoderB = this.f3241b.b(x8.getClass());
        if (encoderB != null) {
            return encoderB;
        }
        throw new NoSourceEncoderAvailableException(x8.getClass());
    }

    public boolean n(Resource<?> resource) {
        return this.f3243d.b(resource.d()) != null;
    }

    public Registry o(ImageHeaderParser imageHeaderParser) {
        this.f3246g.a(imageHeaderParser);
        return this;
    }

    public Registry p(DataRewinder.Factory<?> factory) {
        this.f3244e.b(factory);
        return this;
    }

    public <TResource, Transcode> Registry q(Class<TResource> cls, Class<Transcode> cls2, ResourceTranscoder<TResource, Transcode> resourceTranscoder) {
        this.f3245f.c(cls, cls2, resourceTranscoder);
        return this;
    }

    public <Model, Data> Registry r(Class<Model> cls, Class<Data> cls2, ModelLoaderFactory<? extends Model, ? extends Data> modelLoaderFactory) {
        this.f3240a.f(cls, cls2, modelLoaderFactory);
        return this;
    }

    public final Registry s(List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        arrayList.add("legacy_append");
        this.f3242c.e(arrayList);
        return this;
    }
}

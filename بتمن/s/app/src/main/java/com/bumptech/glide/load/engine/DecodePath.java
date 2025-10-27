package com.bumptech.glide.load.engine;

import android.util.Log;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;
import com.bumptech.glide.util.Preconditions;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class DecodePath<DataType, ResourceType, Transcode> {

    /* renamed from: a, reason: collision with root package name */
    private final Class<DataType> f3428a;

    /* renamed from: b, reason: collision with root package name */
    private final List<? extends ResourceDecoder<DataType, ResourceType>> f3429b;

    /* renamed from: c, reason: collision with root package name */
    private final ResourceTranscoder<ResourceType, Transcode> f3430c;

    /* renamed from: d, reason: collision with root package name */
    private final w.e<List<Throwable>> f3431d;

    /* renamed from: e, reason: collision with root package name */
    private final String f3432e;

    interface a<ResourceType> {
        Resource<ResourceType> a(Resource<ResourceType> resource);
    }

    public DecodePath(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends ResourceDecoder<DataType, ResourceType>> list, ResourceTranscoder<ResourceType, Transcode> resourceTranscoder, w.e<List<Throwable>> eVar) {
        this.f3428a = cls;
        this.f3429b = list;
        this.f3430c = resourceTranscoder;
        this.f3431d = eVar;
        this.f3432e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private Resource<ResourceType> b(DataRewinder<DataType> dataRewinder, int i8, int i9, Options options) throws GlideException {
        List<Throwable> list = (List) Preconditions.d(this.f3431d.b());
        try {
            return c(dataRewinder, i8, i9, options, list);
        } finally {
            this.f3431d.a(list);
        }
    }

    private Resource<ResourceType> c(DataRewinder<DataType> dataRewinder, int i8, int i9, Options options, List<Throwable> list) throws GlideException {
        int size = this.f3429b.size();
        Resource<ResourceType> resourceB = null;
        for (int i10 = 0; i10 < size; i10++) {
            ResourceDecoder<DataType, ResourceType> resourceDecoder = this.f3429b.get(i10);
            try {
                if (resourceDecoder.a(dataRewinder.a(), options)) {
                    resourceB = resourceDecoder.b(dataRewinder.a(), i8, i9, options);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e8) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + resourceDecoder, e8);
                }
                list.add(e8);
            }
            if (resourceB != null) {
                break;
            }
        }
        if (resourceB != null) {
            return resourceB;
        }
        throw new GlideException(this.f3432e, new ArrayList(list));
    }

    public Resource<Transcode> a(DataRewinder<DataType> dataRewinder, int i8, int i9, Options options, a<ResourceType> aVar) throws GlideException {
        return this.f3430c.a(aVar.a(b(dataRewinder, i8, i9, options)), options);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f3428a + ", decoders=" + this.f3429b + ", transcoder=" + this.f3430c + '}';
    }
}

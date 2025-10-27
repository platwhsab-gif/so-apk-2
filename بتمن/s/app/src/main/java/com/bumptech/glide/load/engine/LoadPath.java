package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.engine.DecodePath;
import com.bumptech.glide.util.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class LoadPath<Data, ResourceType, Transcode> {

    /* renamed from: a, reason: collision with root package name */
    private final Class<Data> f3473a;

    /* renamed from: b, reason: collision with root package name */
    private final w.e<List<Throwable>> f3474b;

    /* renamed from: c, reason: collision with root package name */
    private final List<? extends DecodePath<Data, ResourceType, Transcode>> f3475c;

    /* renamed from: d, reason: collision with root package name */
    private final String f3476d;

    public LoadPath(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<DecodePath<Data, ResourceType, Transcode>> list, w.e<List<Throwable>> eVar) {
        this.f3473a = cls;
        this.f3474b = eVar;
        this.f3475c = (List) Preconditions.c(list);
        this.f3476d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private Resource<Transcode> b(DataRewinder<Data> dataRewinder, Options options, int i8, int i9, DecodePath.a<ResourceType> aVar, List<Throwable> list) throws GlideException {
        int size = this.f3475c.size();
        Resource<Transcode> resourceA = null;
        for (int i10 = 0; i10 < size; i10++) {
            try {
                resourceA = this.f3475c.get(i10).a(dataRewinder, i8, i9, options, aVar);
            } catch (GlideException e8) {
                list.add(e8);
            }
            if (resourceA != null) {
                break;
            }
        }
        if (resourceA != null) {
            return resourceA;
        }
        throw new GlideException(this.f3476d, new ArrayList(list));
    }

    public Resource<Transcode> a(DataRewinder<Data> dataRewinder, Options options, int i8, int i9, DecodePath.a<ResourceType> aVar) throws GlideException {
        List<Throwable> list = (List) Preconditions.d(this.f3474b.b());
        try {
            return b(dataRewinder, options, i8, i9, aVar, list);
        } finally {
            this.f3474b.a(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f3475c.toArray()) + '}';
    }
}

package com.bumptech.glide.load.model.stream;

import android.text.TextUtils;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.Headers;
import com.bumptech.glide.load.model.ModelCache;
import com.bumptech.glide.load.model.ModelLoader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class BaseGlideUrlLoader<Model> implements ModelLoader<Model, InputStream> {

    /* renamed from: a, reason: collision with root package name */
    private final ModelLoader<GlideUrl, InputStream> f3830a;

    /* renamed from: b, reason: collision with root package name */
    private final ModelCache<Model, GlideUrl> f3831b;

    private static List<Key> c(Collection<String> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(new GlideUrl(it.next()));
        }
        return arrayList;
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public ModelLoader.LoadData<InputStream> b(Model model, int i8, int i9, Options options) {
        ModelCache<Model, GlideUrl> modelCache = this.f3831b;
        GlideUrl glideUrlA = modelCache != null ? modelCache.a(model, i8, i9) : null;
        if (glideUrlA == null) {
            String strF = f(model, i8, i9, options);
            if (TextUtils.isEmpty(strF)) {
                return null;
            }
            GlideUrl glideUrl = new GlideUrl(strF, e(model, i8, i9, options));
            ModelCache<Model, GlideUrl> modelCache2 = this.f3831b;
            if (modelCache2 != null) {
                modelCache2.b(model, i8, i9, glideUrl);
            }
            glideUrlA = glideUrl;
        }
        List<String> listD = d(model, i8, i9, options);
        ModelLoader.LoadData<InputStream> loadDataB = this.f3830a.b(glideUrlA, i8, i9, options);
        return (loadDataB == null || listD.isEmpty()) ? loadDataB : new ModelLoader.LoadData<>(loadDataB.f3787a, c(listD), loadDataB.f3789c);
    }

    protected List<String> d(Model model, int i8, int i9, Options options) {
        return Collections.emptyList();
    }

    protected Headers e(Model model, int i8, int i9, Options options) {
        return Headers.f3767b;
    }

    protected abstract String f(Model model, int i8, int i9, Options options);
}

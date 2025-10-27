package com.bumptech.glide.provider;

import com.bumptech.glide.load.ResourceDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class ResourceDecoderRegistry {

    /* renamed from: a, reason: collision with root package name */
    private final List<String> f4096a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final Map<String, List<a<?, ?>>> f4097b = new HashMap();

    private static class a<T, R> {

        /* renamed from: a, reason: collision with root package name */
        private final Class<T> f4098a;

        /* renamed from: b, reason: collision with root package name */
        final Class<R> f4099b;

        /* renamed from: c, reason: collision with root package name */
        final ResourceDecoder<T, R> f4100c;

        public a(Class<T> cls, Class<R> cls2, ResourceDecoder<T, R> resourceDecoder) {
            this.f4098a = cls;
            this.f4099b = cls2;
            this.f4100c = resourceDecoder;
        }

        public boolean a(Class<?> cls, Class<?> cls2) {
            return this.f4098a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f4099b);
        }
    }

    private synchronized List<a<?, ?>> c(String str) {
        List<a<?, ?>> arrayList;
        if (!this.f4096a.contains(str)) {
            this.f4096a.add(str);
        }
        arrayList = this.f4097b.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f4097b.put(str, arrayList);
        }
        return arrayList;
    }

    public synchronized <T, R> void a(String str, ResourceDecoder<T, R> resourceDecoder, Class<T> cls, Class<R> cls2) {
        c(str).add(new a<>(cls, cls2, resourceDecoder));
    }

    public synchronized <T, R> List<ResourceDecoder<T, R>> b(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f4096a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f4097b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2)) {
                        arrayList.add(aVar.f4100c);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized <T, R> List<Class<R>> d(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f4096a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f4097b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f4099b)) {
                        arrayList.add(aVar.f4099b);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized void e(List<String> list) {
        ArrayList<String> arrayList = new ArrayList(this.f4096a);
        this.f4096a.clear();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.f4096a.add(it.next());
        }
        for (String str : arrayList) {
            if (!list.contains(str)) {
                this.f4096a.add(str);
            }
        }
    }
}

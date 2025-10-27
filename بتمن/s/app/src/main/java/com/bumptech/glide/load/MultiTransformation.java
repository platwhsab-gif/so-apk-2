package com.bumptech.glide.load;

import android.content.Context;
import com.bumptech.glide.load.engine.Resource;
import java.security.MessageDigest;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes.dex */
public class MultiTransformation<T> implements Transformation<T> {

    /* renamed from: b, reason: collision with root package name */
    private final Collection<? extends Transformation<T>> f3378b;

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
        Iterator<? extends Transformation<T>> it = this.f3378b.iterator();
        while (it.hasNext()) {
            it.next().a(messageDigest);
        }
    }

    @Override // com.bumptech.glide.load.Transformation
    public Resource<T> b(Context context, Resource<T> resource, int i8, int i9) {
        Iterator<? extends Transformation<T>> it = this.f3378b.iterator();
        Resource<T> resource2 = resource;
        while (it.hasNext()) {
            Resource<T> resourceB = it.next().b(context, resource2, i8, i9);
            if (resource2 != null && !resource2.equals(resource) && !resource2.equals(resourceB)) {
                resource2.b();
            }
            resource2 = resourceB;
        }
        return resource2;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof MultiTransformation) {
            return this.f3378b.equals(((MultiTransformation) obj).f3378b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f3378b.hashCode();
    }
}

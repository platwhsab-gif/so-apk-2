package com.google.android.gms.common.images;

import com.google.android.gms.common.images.ImageManager;
import com.google.android.gms.common.internal.Objects;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class zaf extends zag {

    /* renamed from: b, reason: collision with root package name */
    private final WeakReference<ImageManager.OnImageLoadedListener> f5937b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zaf)) {
            return false;
        }
        zaf zafVar = (zaf) obj;
        ImageManager.OnImageLoadedListener onImageLoadedListener = this.f5937b.get();
        ImageManager.OnImageLoadedListener onImageLoadedListener2 = zafVar.f5937b.get();
        return onImageLoadedListener2 != null && onImageLoadedListener != null && Objects.a(onImageLoadedListener2, onImageLoadedListener) && Objects.a(zafVar.f5938a, this.f5938a);
    }

    public final int hashCode() {
        return Objects.b(this.f5938a);
    }
}

package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@zzadh
/* loaded from: classes.dex */
public final class zzamh {

    /* renamed from: a, reason: collision with root package name */
    private Map<Integer, Bitmap> f8113a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    private AtomicInteger f8114b = new AtomicInteger(0);

    public final Bitmap a(Integer num) {
        return this.f8113a.get(num);
    }

    public final int b(Bitmap bitmap) {
        if (bitmap == null) {
            zzane.f("Bitmap is null. Skipping putting into the Memory Map.");
            return -1;
        }
        int andIncrement = this.f8114b.getAndIncrement();
        this.f8113a.put(Integer.valueOf(andIncrement), bitmap);
        return andIncrement;
    }

    public final void c(Integer num) {
        this.f8113a.remove(num);
    }
}

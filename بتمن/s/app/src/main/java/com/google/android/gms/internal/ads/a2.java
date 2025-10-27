package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;

/* loaded from: classes.dex */
final class a2 implements Runnable {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ Bitmap f6445g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzaii f6446h;

    a2(zzaii zzaiiVar, Bitmap bitmap) {
        this.f6446h = zzaiiVar;
        this.f6445g = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f6445g.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
        synchronized (this.f6446h.f7900j) {
            this.f6446h.f7891a.f8658k = new zzbft();
            this.f6446h.f7891a.f8658k.f8691e = byteArrayOutputStream.toByteArray();
            this.f6446h.f7891a.f8658k.f8690d = "image/png";
            this.f6446h.f7891a.f8658k.f8689c = 1;
        }
    }
}

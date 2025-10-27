package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.signature.ObjectKey;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
class GifFrameLoader {

    /* renamed from: a, reason: collision with root package name */
    private final GifDecoder f4008a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f4009b;

    /* renamed from: c, reason: collision with root package name */
    private final List<FrameCallback> f4010c;

    /* renamed from: d, reason: collision with root package name */
    final RequestManager f4011d;

    /* renamed from: e, reason: collision with root package name */
    private final BitmapPool f4012e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f4013f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f4014g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f4015h;

    /* renamed from: i, reason: collision with root package name */
    private RequestBuilder<Bitmap> f4016i;

    /* renamed from: j, reason: collision with root package name */
    private a f4017j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f4018k;

    /* renamed from: l, reason: collision with root package name */
    private a f4019l;

    /* renamed from: m, reason: collision with root package name */
    private Bitmap f4020m;

    /* renamed from: n, reason: collision with root package name */
    private Transformation<Bitmap> f4021n;

    /* renamed from: o, reason: collision with root package name */
    private a f4022o;

    /* renamed from: p, reason: collision with root package name */
    private c f4023p;

    /* renamed from: q, reason: collision with root package name */
    private int f4024q;

    /* renamed from: r, reason: collision with root package name */
    private int f4025r;

    /* renamed from: s, reason: collision with root package name */
    private int f4026s;

    public interface FrameCallback {
        void a();
    }

    static class a extends CustomTarget<Bitmap> {

        /* renamed from: j, reason: collision with root package name */
        private final Handler f4027j;

        /* renamed from: k, reason: collision with root package name */
        final int f4028k;

        /* renamed from: l, reason: collision with root package name */
        private final long f4029l;

        /* renamed from: m, reason: collision with root package name */
        private Bitmap f4030m;

        a(Handler handler, int i8, long j8) {
            this.f4027j = handler;
            this.f4028k = i8;
            this.f4029l = j8;
        }

        Bitmap d() {
            return this.f4030m;
        }

        @Override // com.bumptech.glide.request.target.Target
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void b(Bitmap bitmap, Transition<? super Bitmap> transition) {
            this.f4030m = bitmap;
            this.f4027j.sendMessageAtTime(this.f4027j.obtainMessage(1, this), this.f4029l);
        }

        @Override // com.bumptech.glide.request.target.Target
        public void j(Drawable drawable) {
            this.f4030m = null;
        }
    }

    private class b implements Handler.Callback {
        b() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i8 = message.what;
            if (i8 == 1) {
                GifFrameLoader.this.m((a) message.obj);
                return true;
            }
            if (i8 != 2) {
                return false;
            }
            GifFrameLoader.this.f4011d.l((a) message.obj);
            return false;
        }
    }

    interface c {
        void a();
    }

    GifFrameLoader(Glide glide, GifDecoder gifDecoder, int i8, int i9, Transformation<Bitmap> transformation, Bitmap bitmap) {
        this(glide.f(), Glide.t(glide.h()), gifDecoder, null, i(Glide.t(glide.h()), i8, i9), transformation, bitmap);
    }

    GifFrameLoader(BitmapPool bitmapPool, RequestManager requestManager, GifDecoder gifDecoder, Handler handler, RequestBuilder<Bitmap> requestBuilder, Transformation<Bitmap> transformation, Bitmap bitmap) {
        this.f4010c = new ArrayList();
        this.f4011d = requestManager;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new b()) : handler;
        this.f4012e = bitmapPool;
        this.f4009b = handler;
        this.f4016i = requestBuilder;
        this.f4008a = gifDecoder;
        o(transformation, bitmap);
    }

    private static Key g() {
        return new ObjectKey(Double.valueOf(Math.random()));
    }

    private static RequestBuilder<Bitmap> i(RequestManager requestManager, int i8, int i9) {
        return requestManager.f().c(RequestOptions.p0(DiskCacheStrategy.f3434b).n0(true).i0(true).Z(i8, i9));
    }

    private void l() {
        if (!this.f4013f || this.f4014g) {
            return;
        }
        if (this.f4015h) {
            Preconditions.a(this.f4022o == null, "Pending target must be null when starting from the first frame");
            this.f4008a.f();
            this.f4015h = false;
        }
        a aVar = this.f4022o;
        if (aVar != null) {
            this.f4022o = null;
            m(aVar);
            return;
        }
        this.f4014g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + this.f4008a.d();
        this.f4008a.b();
        this.f4019l = new a(this.f4009b, this.f4008a.g(), jUptimeMillis);
        this.f4016i.c(RequestOptions.q0(g())).B0(this.f4008a).w0(this.f4019l);
    }

    private void n() {
        Bitmap bitmap = this.f4020m;
        if (bitmap != null) {
            this.f4012e.c(bitmap);
            this.f4020m = null;
        }
    }

    private void p() {
        if (this.f4013f) {
            return;
        }
        this.f4013f = true;
        this.f4018k = false;
        l();
    }

    private void q() {
        this.f4013f = false;
    }

    void a() {
        this.f4010c.clear();
        n();
        q();
        a aVar = this.f4017j;
        if (aVar != null) {
            this.f4011d.l(aVar);
            this.f4017j = null;
        }
        a aVar2 = this.f4019l;
        if (aVar2 != null) {
            this.f4011d.l(aVar2);
            this.f4019l = null;
        }
        a aVar3 = this.f4022o;
        if (aVar3 != null) {
            this.f4011d.l(aVar3);
            this.f4022o = null;
        }
        this.f4008a.clear();
        this.f4018k = true;
    }

    ByteBuffer b() {
        return this.f4008a.getData().asReadOnlyBuffer();
    }

    Bitmap c() {
        a aVar = this.f4017j;
        return aVar != null ? aVar.d() : this.f4020m;
    }

    int d() {
        a aVar = this.f4017j;
        if (aVar != null) {
            return aVar.f4028k;
        }
        return -1;
    }

    Bitmap e() {
        return this.f4020m;
    }

    int f() {
        return this.f4008a.c();
    }

    int h() {
        return this.f4026s;
    }

    int j() {
        return this.f4008a.h() + this.f4024q;
    }

    int k() {
        return this.f4025r;
    }

    void m(a aVar) {
        c cVar = this.f4023p;
        if (cVar != null) {
            cVar.a();
        }
        this.f4014g = false;
        if (this.f4018k) {
            this.f4009b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f4013f) {
            if (this.f4015h) {
                this.f4009b.obtainMessage(2, aVar).sendToTarget();
                return;
            } else {
                this.f4022o = aVar;
                return;
            }
        }
        if (aVar.d() != null) {
            n();
            a aVar2 = this.f4017j;
            this.f4017j = aVar;
            for (int size = this.f4010c.size() - 1; size >= 0; size--) {
                this.f4010c.get(size).a();
            }
            if (aVar2 != null) {
                this.f4009b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        l();
    }

    void o(Transformation<Bitmap> transformation, Bitmap bitmap) {
        this.f4021n = (Transformation) Preconditions.d(transformation);
        this.f4020m = (Bitmap) Preconditions.d(bitmap);
        this.f4016i = this.f4016i.c(new RequestOptions().j0(transformation));
        this.f4024q = Util.h(bitmap);
        this.f4025r = bitmap.getWidth();
        this.f4026s = bitmap.getHeight();
    }

    void r(FrameCallback frameCallback) {
        if (this.f4018k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.f4010c.contains(frameCallback)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.f4010c.isEmpty();
        this.f4010c.add(frameCallback);
        if (zIsEmpty) {
            p();
        }
    }

    void s(FrameCallback frameCallback) {
        this.f4010c.remove(frameCallback);
        if (this.f4010c.isEmpty()) {
            q();
        }
    }
}

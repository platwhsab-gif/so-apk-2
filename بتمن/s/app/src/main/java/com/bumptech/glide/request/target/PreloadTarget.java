package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.transition.Transition;

/* loaded from: classes.dex */
public final class PreloadTarget<Z> extends CustomTarget<Z> {

    /* renamed from: k, reason: collision with root package name */
    private static final Handler f4203k = new Handler(Looper.getMainLooper(), new a());

    /* renamed from: j, reason: collision with root package name */
    private final RequestManager f4204j;

    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((PreloadTarget) message.obj).d();
            return true;
        }
    }

    @Override // com.bumptech.glide.request.target.Target
    public void b(Z z8, Transition<? super Z> transition) {
        f4203k.obtainMessage(1, this).sendToTarget();
    }

    void d() {
        this.f4204j.l(this);
    }

    @Override // com.bumptech.glide.request.target.Target
    public void j(Drawable drawable) {
    }
}

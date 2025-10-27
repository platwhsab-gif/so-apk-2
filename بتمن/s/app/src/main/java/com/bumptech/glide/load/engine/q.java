package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes.dex */
class q {

    /* renamed from: a, reason: collision with root package name */
    private boolean f3726a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f3727b = new Handler(Looper.getMainLooper(), new a());

    private static final class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((Resource) message.obj).b();
            return true;
        }
    }

    q() {
    }

    synchronized void a(Resource<?> resource, boolean z8) {
        if (this.f3726a || z8) {
            this.f3727b.obtainMessage(1, resource).sendToTarget();
        } else {
            this.f3726a = true;
            resource.b();
            this.f3726a = false;
        }
    }
}

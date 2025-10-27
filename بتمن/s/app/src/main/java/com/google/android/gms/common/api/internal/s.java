package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.internal.base.zaq;

/* loaded from: classes.dex */
final class s extends zaq {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ zabi f5729a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    s(zabi zabiVar, Looper looper) {
        super(looper);
        this.f5729a = zabiVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i8 = message.what;
        if (i8 == 1) {
            ((r) message.obj).b(this.f5729a);
        } else {
            if (i8 == 2) {
                throw ((RuntimeException) message.obj);
            }
            StringBuilder sb = new StringBuilder(31);
            sb.append("Unknown message id: ");
            sb.append(i8);
            Log.w("GACStateManager", sb.toString());
        }
    }
}

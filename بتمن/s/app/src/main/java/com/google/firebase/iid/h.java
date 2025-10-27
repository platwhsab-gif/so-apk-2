package com.google.firebase.iid;

import android.os.Looper;
import android.os.Message;
import com.google.android.gms.internal.firebase_messaging.zze;

/* loaded from: classes.dex */
final class h extends zze {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ g f10521a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    h(g gVar, Looper looper) {
        super(looper);
        this.f10521a = gVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        this.f10521a.e(message);
    }
}

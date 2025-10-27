package com.google.android.gms.internal.ads;

import android.database.ContentObserver;
import android.os.Handler;

/* loaded from: classes.dex */
final class ve extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzet f7259a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ve(zzet zzetVar, Handler handler) {
        super(handler);
        this.f7259a = zzetVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z8) {
        super.onChange(z8);
        this.f7259a.p();
    }
}

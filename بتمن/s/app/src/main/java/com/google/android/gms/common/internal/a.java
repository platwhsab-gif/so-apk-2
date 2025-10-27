package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.Intent;

/* loaded from: classes.dex */
final class a extends zag {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ Intent f6045g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ Activity f6046h;

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ int f6047i;

    a(Intent intent, Activity activity, int i8) {
        this.f6045g = intent;
        this.f6046h = activity;
        this.f6047i = i8;
    }

    @Override // com.google.android.gms.common.internal.zag
    public final void a() {
        Intent intent = this.f6045g;
        if (intent != null) {
            this.f6046h.startActivityForResult(intent, this.f6047i);
        }
    }
}

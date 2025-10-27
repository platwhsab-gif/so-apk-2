package com.google.android.gms.common.internal;

import android.content.Intent;
import com.google.android.gms.common.api.internal.LifecycleFragment;

/* loaded from: classes.dex */
final class b extends zag {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ Intent f6048g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ LifecycleFragment f6049h;

    b(Intent intent, LifecycleFragment lifecycleFragment, int i8) {
        this.f6048g = intent;
        this.f6049h = lifecycleFragment;
    }

    @Override // com.google.android.gms.common.internal.zag
    public final void a() {
        Intent intent = this.f6048g;
        if (intent != null) {
            this.f6049h.startActivityForResult(intent, 2);
        }
    }
}

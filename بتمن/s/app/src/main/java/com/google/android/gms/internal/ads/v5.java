package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.webkit.JsResult;

/* loaded from: classes.dex */
final class v5 implements DialogInterface.OnCancelListener {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ JsResult f7225g;

    v5(JsResult jsResult) {
        this.f7225g = jsResult;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f7225g.cancel();
    }
}

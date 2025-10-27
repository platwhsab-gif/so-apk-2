package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.webkit.JsPromptResult;

/* loaded from: classes.dex */
final class y5 implements DialogInterface.OnCancelListener {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ JsPromptResult f7374g;

    y5(JsPromptResult jsPromptResult) {
        this.f7374g = jsPromptResult;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f7374g.cancel();
    }
}

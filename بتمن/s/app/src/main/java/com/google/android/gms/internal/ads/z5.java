package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.webkit.JsPromptResult;

/* loaded from: classes.dex */
final class z5 implements DialogInterface.OnClickListener {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ JsPromptResult f7395g;

    z5(JsPromptResult jsPromptResult) {
        this.f7395g = jsPromptResult;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i8) {
        this.f7395g.cancel();
    }
}

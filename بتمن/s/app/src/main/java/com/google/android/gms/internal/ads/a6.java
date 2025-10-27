package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.webkit.JsPromptResult;
import android.widget.EditText;

/* loaded from: classes.dex */
final class a6 implements DialogInterface.OnClickListener {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ JsPromptResult f6450g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ EditText f6451h;

    a6(JsPromptResult jsPromptResult, EditText editText) {
        this.f6450g = jsPromptResult;
        this.f6451h = editText;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i8) {
        this.f6450g.confirm(this.f6451h.getText().toString());
    }
}

package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.webkit.JsResult;

/* loaded from: classes.dex */
final class x5 implements DialogInterface.OnClickListener {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ JsResult f7317g;

    x5(JsResult jsResult) {
        this.f7317g = jsResult;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i8) {
        this.f7317g.confirm();
    }
}

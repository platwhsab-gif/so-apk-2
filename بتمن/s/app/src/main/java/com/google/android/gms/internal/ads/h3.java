package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.net.Uri;
import com.google.android.gms.ads.internal.zzbv;

/* loaded from: classes.dex */
final class h3 implements DialogInterface.OnClickListener {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ g3 f6679g;

    h3(g3 g3Var) {
        this.f6679g = g3Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i8) {
        zzbv.f();
        zzakk.k(this.f6679g.f6638g, Uri.parse("https://support.google.com/dfp_premium/answer/7160685#push"));
    }
}

package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.content.Intent;
import com.google.android.gms.ads.internal.zzbv;

/* loaded from: classes.dex */
final class nl implements DialogInterface.OnClickListener {

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzzy f6951g;

    nl(zzzy zzzyVar) {
        this.f6951g = zzzyVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i8) {
        Intent intentG = this.f6951g.g();
        zzbv.f();
        zzakk.j(this.f6951g.f10043d, intentG);
    }
}

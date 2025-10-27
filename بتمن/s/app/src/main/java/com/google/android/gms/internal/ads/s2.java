package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import java.util.List;

/* loaded from: classes.dex */
final class s2 implements zzoi {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ List f7091a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ zzoh f7092b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ Context f7093c;

    s2(zzakk zzakkVar, List list, zzoh zzohVar, Context context) {
        this.f7091a = list;
        this.f7092b = zzohVar;
        this.f7093c = context;
    }

    @Override // com.google.android.gms.internal.ads.zzoi
    public final void a() {
        for (String str : this.f7091a) {
            String strValueOf = String.valueOf(str);
            zzane.h(strValueOf.length() != 0 ? "Pinging url: ".concat(strValueOf) : new String("Pinging url: "));
            this.f7092b.c(Uri.parse(str), null, null);
        }
        this.f7092b.e((Activity) this.f7093c);
    }

    @Override // com.google.android.gms.internal.ads.zzoi
    public final void b() {
    }
}

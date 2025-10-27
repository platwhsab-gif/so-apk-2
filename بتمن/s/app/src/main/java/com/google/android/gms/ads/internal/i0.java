package com.google.android.gms.ads.internal;

import android.webkit.CookieManager;
import com.google.android.gms.internal.ads.zzkb;
import com.google.android.gms.internal.ads.zznk;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
final class i0 implements Callable<String> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ zzd f5054a;

    i0(zzd zzdVar) {
        this.f5054a = zzdVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ String call() throws Exception {
        CookieManager cookieManagerM;
        return (!((Boolean) zzkb.g().c(zznk.J3)).booleanValue() || (cookieManagerM = zzbv.h().m(this.f5054a.f5192l.f5313i)) == null) ? "" : cookieManagerM.getCookie("googleads.g.doubleclick.net");
    }
}

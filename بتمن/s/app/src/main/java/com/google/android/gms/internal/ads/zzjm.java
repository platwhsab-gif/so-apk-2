package com.google.android.gms.internal.ads;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.search.SearchAdRequest;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Set;

@zzadh
/* loaded from: classes.dex */
public final class zzjm {

    /* renamed from: a, reason: collision with root package name */
    public static final zzjm f9314a = new zzjm();

    @VisibleForTesting
    protected zzjm() {
    }

    public static zzjj a(Context context, zzlw zzlwVar) {
        Context context2;
        List listUnmodifiableList;
        String strC;
        Date dateA = zzlwVar.a();
        long time = dateA != null ? dateA.getTime() : -1L;
        String strB = zzlwVar.b();
        int iD = zzlwVar.d();
        Set<String> setE = zzlwVar.e();
        if (setE.isEmpty()) {
            context2 = context;
            listUnmodifiableList = null;
        } else {
            listUnmodifiableList = Collections.unmodifiableList(new ArrayList(setE));
            context2 = context;
        }
        boolean zK = zzlwVar.k(context2);
        int iP = zzlwVar.p();
        Location locationF = zzlwVar.f();
        Bundle bundleH = zzlwVar.h(AdMobAdapter.class);
        boolean zG = zzlwVar.g();
        String strI = zzlwVar.i();
        SearchAdRequest searchAdRequestM = zzlwVar.m();
        zzmq zzmqVar = searchAdRequestM != null ? new zzmq(searchAdRequestM) : null;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            String packageName = applicationContext.getPackageName();
            zzkb.b();
            strC = zzamu.c(Thread.currentThread().getStackTrace(), packageName);
        } else {
            strC = null;
        }
        return new zzjj(7, time, bundleH, iD, listUnmodifiableList, zK, iP, zG, strI, zzmqVar, locationF, strB, zzlwVar.o(), zzlwVar.c(), Collections.unmodifiableList(new ArrayList(zzlwVar.q())), zzlwVar.l(), strC, zzlwVar.j());
    }
}

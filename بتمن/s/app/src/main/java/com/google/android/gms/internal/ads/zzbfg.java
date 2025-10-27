package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class zzbfg {

    /* renamed from: a, reason: collision with root package name */
    protected static final Charset f8638a = Charset.forName("UTF-8");

    /* renamed from: b, reason: collision with root package name */
    private static final Charset f8639b = Charset.forName("ISO-8859-1");

    /* renamed from: c, reason: collision with root package name */
    public static final Object f8640c = new Object();

    public static void a(zzbfc zzbfcVar, zzbfc zzbfcVar2) {
        zzbfe zzbfeVar = zzbfcVar.f8631b;
        if (zzbfeVar != null) {
            zzbfcVar2.f8631b = (zzbfe) zzbfeVar.clone();
        }
    }
}

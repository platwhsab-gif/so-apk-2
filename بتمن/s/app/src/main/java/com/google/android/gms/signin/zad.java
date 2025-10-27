package com.google.android.gms.signin;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.signin.internal.SignInClientImpl;

/* loaded from: classes.dex */
public final class zad {

    /* renamed from: a, reason: collision with root package name */
    public static final Api.ClientKey<SignInClientImpl> f10302a;

    /* renamed from: b, reason: collision with root package name */
    @ShowFirstParty
    public static final Api.ClientKey<SignInClientImpl> f10303b;

    /* renamed from: c, reason: collision with root package name */
    public static final Api.AbstractClientBuilder<SignInClientImpl, SignInOptions> f10304c;

    /* renamed from: d, reason: collision with root package name */
    static final Api.AbstractClientBuilder<SignInClientImpl, zac> f10305d;

    /* renamed from: e, reason: collision with root package name */
    public static final Scope f10306e;

    /* renamed from: f, reason: collision with root package name */
    public static final Scope f10307f;

    /* renamed from: g, reason: collision with root package name */
    public static final Api<SignInOptions> f10308g;

    /* renamed from: h, reason: collision with root package name */
    public static final Api<zac> f10309h;

    static {
        Api.ClientKey<SignInClientImpl> clientKey = new Api.ClientKey<>();
        f10302a = clientKey;
        Api.ClientKey<SignInClientImpl> clientKey2 = new Api.ClientKey<>();
        f10303b = clientKey2;
        a aVar = new a();
        f10304c = aVar;
        b bVar = new b();
        f10305d = bVar;
        f10306e = new Scope("profile");
        f10307f = new Scope("email");
        f10308g = new Api<>("SignIn.API", aVar, clientKey);
        f10309h = new Api<>("SignIn.INTERNAL_API", bVar, clientKey2);
    }
}

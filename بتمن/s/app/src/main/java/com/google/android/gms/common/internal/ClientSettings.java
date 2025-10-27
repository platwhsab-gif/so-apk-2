package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.view.View;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.signin.SignInOptions;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

@VisibleForTesting
@KeepForSdk
/* loaded from: classes.dex */
public final class ClientSettings {

    /* renamed from: a, reason: collision with root package name */
    private final Account f5970a;

    /* renamed from: b, reason: collision with root package name */
    private final Set<Scope> f5971b;

    /* renamed from: c, reason: collision with root package name */
    private final Set<Scope> f5972c;

    /* renamed from: d, reason: collision with root package name */
    private final Map<Api<?>, zab> f5973d;

    /* renamed from: e, reason: collision with root package name */
    private final int f5974e;

    /* renamed from: f, reason: collision with root package name */
    private final View f5975f;

    /* renamed from: g, reason: collision with root package name */
    private final String f5976g;

    /* renamed from: h, reason: collision with root package name */
    private final String f5977h;

    /* renamed from: i, reason: collision with root package name */
    private final SignInOptions f5978i;

    /* renamed from: j, reason: collision with root package name */
    private Integer f5979j;

    @KeepForSdk
    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        private Account f5980a;

        /* renamed from: b, reason: collision with root package name */
        private m.b<Scope> f5981b;

        /* renamed from: c, reason: collision with root package name */
        private String f5982c;

        /* renamed from: d, reason: collision with root package name */
        private String f5983d;

        /* renamed from: e, reason: collision with root package name */
        private SignInOptions f5984e = SignInOptions.f10282p;

        @KeepForSdk
        public ClientSettings a() {
            return new ClientSettings(this.f5980a, this.f5981b, null, 0, null, this.f5982c, this.f5983d, this.f5984e, false);
        }

        @KeepForSdk
        public Builder b(String str) {
            this.f5982c = str;
            return this;
        }

        public final Builder c(Collection<Scope> collection) {
            if (this.f5981b == null) {
                this.f5981b = new m.b<>();
            }
            this.f5981b.addAll(collection);
            return this;
        }

        public final Builder d(Account account) {
            this.f5980a = account;
            return this;
        }

        public final Builder e(String str) {
            this.f5983d = str;
            return this;
        }
    }

    public ClientSettings(Account account, Set<Scope> set, Map<Api<?>, zab> map, int i8, View view, String str, String str2, SignInOptions signInOptions, boolean z8) {
        this.f5970a = account;
        Set<Scope> setEmptySet = set == null ? Collections.emptySet() : Collections.unmodifiableSet(set);
        this.f5971b = setEmptySet;
        map = map == null ? Collections.emptyMap() : map;
        this.f5973d = map;
        this.f5975f = view;
        this.f5974e = i8;
        this.f5976g = str;
        this.f5977h = str2;
        this.f5978i = signInOptions == null ? SignInOptions.f10282p : signInOptions;
        HashSet hashSet = new HashSet(setEmptySet);
        Iterator<zab> it = map.values().iterator();
        while (it.hasNext()) {
            hashSet.addAll(it.next().f6081a);
        }
        this.f5972c = Collections.unmodifiableSet(hashSet);
    }

    @KeepForSdk
    public static ClientSettings a(Context context) {
        return new GoogleApiClient.Builder(context).a();
    }

    @KeepForSdk
    public Account b() {
        return this.f5970a;
    }

    @KeepForSdk
    public Account c() {
        Account account = this.f5970a;
        return account != null ? account : new Account("<<default account>>", "com.google");
    }

    @KeepForSdk
    public Set<Scope> d() {
        return this.f5972c;
    }

    @KeepForSdk
    public String e() {
        return this.f5976g;
    }

    @KeepForSdk
    public Set<Scope> f() {
        return this.f5971b;
    }

    public final SignInOptions g() {
        return this.f5978i;
    }

    public final Integer h() {
        return this.f5979j;
    }

    public final String i() {
        return this.f5977h;
    }

    public final Map<Api<?>, zab> j() {
        return this.f5973d;
    }

    public final void k(Integer num) {
        this.f5979j = num;
    }
}

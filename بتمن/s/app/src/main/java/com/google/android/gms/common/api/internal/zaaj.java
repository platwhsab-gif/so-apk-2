package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import android.os.DeadObjectException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class zaaj implements zabf {

    /* renamed from: a, reason: collision with root package name */
    private final zabi f5751a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f5752b = false;

    public zaaj(zabi zabiVar) {
        this.f5751a = zabiVar;
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void a(Bundle bundle) {
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void b() {
        if (this.f5752b) {
            this.f5752b = false;
            this.f5751a.k(new f(this, this));
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void c(ConnectionResult connectionResult, Api<?> api, boolean z8) {
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void d(int i8) {
        this.f5751a.j(null);
        this.f5751a.f5809u.b(i8, this.f5752b);
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void e() {
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final boolean f() {
        if (this.f5752b) {
            return false;
        }
        Set<zada> set = this.f5751a.f5808t.f5793t;
        if (set == null || set.isEmpty()) {
            this.f5751a.j(null);
            return true;
        }
        this.f5752b = true;
        Iterator<zada> it = set.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
        return false;
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T g(T t8) {
        try {
            this.f5751a.f5808t.f5794u.a(t8);
            zabe zabeVar = this.f5751a.f5808t;
            Api.Client client = zabeVar.f5785l.get(t8.r());
            Preconditions.l(client, "Appropriate Api was not requested.");
            if (client.a() || !this.f5751a.f5801m.containsKey(t8.r())) {
                t8.t(client);
            } else {
                t8.v(new Status(17));
            }
        } catch (DeadObjectException unused) {
            this.f5751a.k(new e(this, this));
        }
        return t8;
    }

    final void i() {
        if (this.f5752b) {
            this.f5752b = false;
            this.f5751a.f5808t.f5794u.b();
            f();
        }
    }
}

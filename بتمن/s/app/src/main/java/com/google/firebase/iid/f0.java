package com.google.firebase.iid;

import android.util.Base64;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.util.VisibleForTesting;
import java.security.KeyPair;

/* loaded from: classes.dex */
final class f0 {

    /* renamed from: a, reason: collision with root package name */
    private final KeyPair f10511a;

    /* renamed from: b, reason: collision with root package name */
    private final long f10512b;

    @VisibleForTesting
    f0(KeyPair keyPair, long j8) {
        this.f10511a = keyPair;
        this.f10512b = j8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String e() {
        return Base64.encodeToString(this.f10511a.getPublic().getEncoded(), 11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String f() {
        return Base64.encodeToString(this.f10511a.getPrivate().getEncoded(), 11);
    }

    final KeyPair a() {
        return this.f10511a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return this.f10512b == f0Var.f10512b && this.f10511a.getPublic().equals(f0Var.f10511a.getPublic()) && this.f10511a.getPrivate().equals(f0Var.f10511a.getPrivate());
    }

    public final int hashCode() {
        return Objects.b(this.f10511a.getPublic(), this.f10511a.getPrivate(), Long.valueOf(this.f10512b));
    }
}

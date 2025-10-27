package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;

/* loaded from: classes.dex */
public final class zzn {

    /* renamed from: f, reason: collision with root package name */
    private static final Uri f6128f = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* renamed from: a, reason: collision with root package name */
    private final String f6129a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6130b;

    /* renamed from: c, reason: collision with root package name */
    private final ComponentName f6131c;

    /* renamed from: d, reason: collision with root package name */
    private final int f6132d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f6133e;

    public zzn(String str, String str2, int i8, boolean z8) {
        Preconditions.g(str);
        this.f6129a = str;
        Preconditions.g(str2);
        this.f6130b = str2;
        this.f6131c = null;
        this.f6132d = i8;
        this.f6133e = z8;
    }

    public final int a() {
        return this.f6132d;
    }

    public final ComponentName b() {
        return this.f6131c;
    }

    public final Intent c(Context context) {
        Bundle bundleCall;
        if (this.f6129a == null) {
            return new Intent().setComponent(this.f6131c);
        }
        if (this.f6133e) {
            Bundle bundle = new Bundle();
            bundle.putString("serviceActionBundleKey", this.f6129a);
            try {
                bundleCall = context.getContentResolver().call(f6128f, "serviceIntentCall", (String) null, bundle);
            } catch (IllegalArgumentException e8) {
                Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e8.toString()));
                bundleCall = null;
            }
            intent = bundleCall != null ? (Intent) bundleCall.getParcelable("serviceResponseIntentKey") : null;
            if (intent == null) {
                String strValueOf = String.valueOf(this.f6129a);
                Log.w("ConnectionStatusConfig", strValueOf.length() != 0 ? "Dynamic lookup for intent failed for action: ".concat(strValueOf) : new String("Dynamic lookup for intent failed for action: "));
            }
        }
        return intent != null ? intent : new Intent(this.f6129a).setPackage(this.f6130b);
    }

    public final String d() {
        return this.f6130b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzn)) {
            return false;
        }
        zzn zznVar = (zzn) obj;
        return Objects.a(this.f6129a, zznVar.f6129a) && Objects.a(this.f6130b, zznVar.f6130b) && Objects.a(this.f6131c, zznVar.f6131c) && this.f6132d == zznVar.f6132d && this.f6133e == zznVar.f6133e;
    }

    public final int hashCode() {
        return Objects.b(this.f6129a, this.f6130b, this.f6131c, Integer.valueOf(this.f6132d), Boolean.valueOf(this.f6133e));
    }

    public final String toString() {
        String str = this.f6129a;
        if (str != null) {
            return str;
        }
        Preconditions.k(this.f6131c);
        return this.f6131c.flattenToString();
    }
}

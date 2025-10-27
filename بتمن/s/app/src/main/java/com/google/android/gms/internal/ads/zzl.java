package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* loaded from: classes.dex */
public final class zzl {

    /* renamed from: a, reason: collision with root package name */
    private final String f9351a;

    /* renamed from: b, reason: collision with root package name */
    private final String f9352b;

    public zzl(String str, String str2) {
        this.f9351a = str;
        this.f9352b = str2;
    }

    public final String a() {
        return this.f9351a;
    }

    public final String b() {
        return this.f9352b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzl.class == obj.getClass()) {
            zzl zzlVar = (zzl) obj;
            if (TextUtils.equals(this.f9351a, zzlVar.f9351a) && TextUtils.equals(this.f9352b, zzlVar.f9352b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f9351a.hashCode() * 31) + this.f9352b.hashCode();
    }

    public final String toString() {
        String str = this.f9351a;
        String str2 = this.f9352b;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 20 + String.valueOf(str2).length());
        sb.append("Header[name=");
        sb.append(str);
        sb.append(",value=");
        sb.append(str2);
        sb.append("]");
        return sb.toString();
    }
}

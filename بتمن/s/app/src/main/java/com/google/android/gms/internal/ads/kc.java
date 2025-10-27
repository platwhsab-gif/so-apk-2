package com.google.android.gms.internal.ads;

import java.util.Map;

/* loaded from: classes.dex */
final class kc implements Comparable, Map.Entry {

    /* renamed from: g, reason: collision with root package name */
    private final Comparable f6819g;

    /* renamed from: h, reason: collision with root package name */
    private Object f6820h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ dc f6821i;

    kc(dc dcVar, Comparable comparable, Object obj) {
        this.f6821i = dcVar;
        this.f6819g = comparable;
        this.f6820h = obj;
    }

    kc(dc dcVar, Map.Entry entry) {
        this(dcVar, (Comparable) entry.getKey(), entry.getValue());
    }

    private static boolean a(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return ((Comparable) getKey()).compareTo((Comparable) ((kc) obj).getKey());
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return a(this.f6819g, entry.getKey()) && a(this.f6820h, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f6819g;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f6820h;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f6819g;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f6820h;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f6821i.j();
        Object obj2 = this.f6820h;
        this.f6820h = obj;
        return obj2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f6819g);
        String strValueOf2 = String.valueOf(this.f6820h);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
        sb.append(strValueOf);
        sb.append("=");
        sb.append(strValueOf2);
        return sb.toString();
    }
}

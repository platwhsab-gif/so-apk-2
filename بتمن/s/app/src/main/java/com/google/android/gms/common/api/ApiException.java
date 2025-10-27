package com.google.android.gms.common.api;

/* loaded from: classes.dex */
public class ApiException extends Exception {

    /* renamed from: g, reason: collision with root package name */
    @Deprecated
    protected final Status f5510g;

    public ApiException(Status status) {
        int iT = status.t();
        String strU = status.u() != null ? status.u() : "";
        StringBuilder sb = new StringBuilder(String.valueOf(strU).length() + 13);
        sb.append(iT);
        sb.append(": ");
        sb.append(strU);
        super(sb.toString());
        this.f5510g = status;
    }

    public Status a() {
        return this.f5510g;
    }

    public int b() {
        return this.f5510g.t();
    }
}

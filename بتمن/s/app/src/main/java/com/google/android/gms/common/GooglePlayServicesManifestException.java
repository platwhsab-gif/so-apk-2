package com.google.android.gms.common;

import com.google.android.gms.common.annotation.KeepName;

@KeepName
/* loaded from: classes.dex */
public class GooglePlayServicesManifestException extends IllegalStateException {

    /* renamed from: g, reason: collision with root package name */
    private final int f5489g;

    public GooglePlayServicesManifestException(int i8, String str) {
        super(str);
        this.f5489g = i8;
    }
}

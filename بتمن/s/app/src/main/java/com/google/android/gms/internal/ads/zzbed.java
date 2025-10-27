package com.google.android.gms.internal.ads;

import java.util.List;

/* loaded from: classes.dex */
public final class zzbed extends RuntimeException {

    /* renamed from: g, reason: collision with root package name */
    private final List<String> f8608g;

    public zzbed(zzbcu zzbcuVar) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f8608g = null;
    }

    public final zzbbu a() {
        return new zzbbu(getMessage());
    }
}

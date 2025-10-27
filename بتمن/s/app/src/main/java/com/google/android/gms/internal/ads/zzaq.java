package com.google.android.gms.internal.ads;

import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class zzaq {

    /* renamed from: a, reason: collision with root package name */
    private final int f8265a;

    /* renamed from: b, reason: collision with root package name */
    private final List<zzl> f8266b;

    /* renamed from: c, reason: collision with root package name */
    private final int f8267c;

    /* renamed from: d, reason: collision with root package name */
    private final InputStream f8268d;

    public zzaq(int i8, List<zzl> list) {
        this(i8, list, -1, null);
    }

    public zzaq(int i8, List<zzl> list, int i9, InputStream inputStream) {
        this.f8265a = i8;
        this.f8266b = list;
        this.f8267c = i9;
        this.f8268d = inputStream;
    }

    public final InputStream a() {
        return this.f8268d;
    }

    public final int b() {
        return this.f8267c;
    }

    public final int c() {
        return this.f8265a;
    }

    public final List<zzl> d() {
        return Collections.unmodifiableList(this.f8266b);
    }
}

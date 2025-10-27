package com.google.android.gms.ads;

import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzmu;

@zzadh
/* loaded from: classes.dex */
public final class VideoOptions {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f4907a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f4908b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f4909c;

    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        private boolean f4910a = true;

        /* renamed from: b, reason: collision with root package name */
        private boolean f4911b = false;

        /* renamed from: c, reason: collision with root package name */
        private boolean f4912c = false;
    }

    public VideoOptions(zzmu zzmuVar) {
        this.f4907a = zzmuVar.f9422g;
        this.f4908b = zzmuVar.f9423h;
        this.f4909c = zzmuVar.f9424i;
    }

    public final boolean a() {
        return this.f4909c;
    }

    public final boolean b() {
        return this.f4908b;
    }

    public final boolean c() {
        return this.f4907a;
    }
}

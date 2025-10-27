package com.google.android.gms.signin;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Objects;

/* loaded from: classes.dex */
public final class SignInOptions implements Api.ApiOptions.Optional {

    /* renamed from: p, reason: collision with root package name */
    public static final SignInOptions f10282p = new SignInOptions(false, false, null, false, null, null, false, null, null, null);

    /* renamed from: g, reason: collision with root package name */
    private final boolean f10283g = false;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f10284h = false;

    /* renamed from: i, reason: collision with root package name */
    private final String f10285i = null;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f10286j = false;

    /* renamed from: m, reason: collision with root package name */
    private final boolean f10289m = false;

    /* renamed from: k, reason: collision with root package name */
    private final String f10287k = null;

    /* renamed from: l, reason: collision with root package name */
    private final String f10288l = null;

    /* renamed from: n, reason: collision with root package name */
    private final Long f10290n = null;

    /* renamed from: o, reason: collision with root package name */
    private final Long f10291o = null;

    /* synthetic */ SignInOptions(boolean z8, boolean z9, String str, boolean z10, String str2, String str3, boolean z11, Long l8, Long l9, zaf zafVar) {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SignInOptions)) {
            return false;
        }
        boolean z8 = ((SignInOptions) obj).f10283g;
        return Objects.a(null, null) && Objects.a(null, null) && Objects.a(null, null) && Objects.a(null, null) && Objects.a(null, null);
    }

    public final int hashCode() {
        Boolean bool = Boolean.FALSE;
        return Objects.b(bool, bool, null, bool, bool, null, null, null, null);
    }
}

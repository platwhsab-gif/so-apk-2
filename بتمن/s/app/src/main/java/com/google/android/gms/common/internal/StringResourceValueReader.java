package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.gms.common.R;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* loaded from: classes.dex */
public class StringResourceValueReader {

    /* renamed from: a, reason: collision with root package name */
    private final Resources f6038a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6039b;

    public StringResourceValueReader(Context context) {
        Preconditions.k(context);
        Resources resources = context.getResources();
        this.f6038a = resources;
        this.f6039b = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }

    @KeepForSdk
    public String a(String str) {
        int identifier = this.f6038a.getIdentifier(str, "string", this.f6039b);
        if (identifier == 0) {
            return null;
        }
        return this.f6038a.getString(identifier);
    }
}

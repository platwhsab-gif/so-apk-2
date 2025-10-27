package com.google.android.gms.gcm;

import android.net.Uri;
import android.os.Bundle;
import java.util.List;

/* loaded from: classes.dex */
public class TaskParams {

    /* renamed from: a, reason: collision with root package name */
    private final String f6377a;

    /* renamed from: b, reason: collision with root package name */
    private final Bundle f6378b;

    /* renamed from: c, reason: collision with root package name */
    private final List<Uri> f6379c;

    public TaskParams(String str, Bundle bundle, List<Uri> list) {
        this.f6377a = str;
        this.f6378b = bundle;
        this.f6379c = list;
    }

    public Bundle a() {
        return this.f6378b;
    }

    public String b() {
        return this.f6377a;
    }
}

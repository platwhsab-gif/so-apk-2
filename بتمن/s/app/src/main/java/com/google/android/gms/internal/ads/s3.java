package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.webkit.WebSettings;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
final class s3 implements Callable<String> {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Context f7094a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ Context f7095b;

    s3(zzamn zzamnVar, Context context, Context context2) {
        this.f7094a = context;
        this.f7095b = context2;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ String call() throws Exception {
        SharedPreferences sharedPreferences;
        boolean z8 = false;
        if (this.f7094a != null) {
            zzakb.l("Attempting to read user agent from Google Play Services.");
            sharedPreferences = this.f7094a.getSharedPreferences("admob_user_agent", 0);
        } else {
            zzakb.l("Attempting to read user agent from local cache.");
            sharedPreferences = this.f7095b.getSharedPreferences("admob_user_agent", 0);
            z8 = true;
        }
        String string = sharedPreferences.getString("user_agent", "");
        if (TextUtils.isEmpty(string)) {
            zzakb.l("Reading user agent from WebSettings");
            string = WebSettings.getDefaultUserAgent(this.f7095b);
            if (z8) {
                sharedPreferences.edit().putString("user_agent", string).apply();
                zzakb.l("Persisting user agent.");
            }
        }
        return string;
    }
}

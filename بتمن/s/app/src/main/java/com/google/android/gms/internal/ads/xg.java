package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import org.json.JSONObject;

/* loaded from: classes.dex */
final class xg extends zzna<Long> {
    xg(int i8, String str, Long l8) {
        super(i8, str, l8, null);
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final /* synthetic */ Long i(SharedPreferences sharedPreferences) {
        return Long.valueOf(sharedPreferences.getLong(a(), m().longValue()));
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final /* synthetic */ void j(SharedPreferences.Editor editor, Long l8) {
        editor.putLong(a(), l8.longValue());
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final /* synthetic */ Long l(JSONObject jSONObject) {
        return Long.valueOf(jSONObject.optLong(a(), m().longValue()));
    }
}

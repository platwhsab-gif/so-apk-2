package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import org.json.JSONObject;

/* loaded from: classes.dex */
final class zg extends zzna<String> {
    zg(int i8, String str, String str2) {
        super(i8, str, str2, null);
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final /* synthetic */ String i(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString(a(), m());
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final /* synthetic */ void j(SharedPreferences.Editor editor, String str) {
        editor.putString(a(), str);
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final /* synthetic */ String l(JSONObject jSONObject) {
        return jSONObject.optString(a(), m());
    }
}

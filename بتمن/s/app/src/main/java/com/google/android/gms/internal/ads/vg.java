package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import org.json.JSONObject;

/* loaded from: classes.dex */
final class vg extends zzna<Boolean> {
    vg(int i8, String str, Boolean bool) {
        super(i8, str, bool, null);
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final /* synthetic */ Boolean i(SharedPreferences sharedPreferences) {
        return Boolean.valueOf(sharedPreferences.getBoolean(a(), m().booleanValue()));
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final /* synthetic */ void j(SharedPreferences.Editor editor, Boolean bool) {
        editor.putBoolean(a(), bool.booleanValue());
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final /* synthetic */ Boolean l(JSONObject jSONObject) {
        return Boolean.valueOf(jSONObject.optBoolean(a(), m().booleanValue()));
    }
}

package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import org.json.JSONObject;

/* loaded from: classes.dex */
final class yg extends zzna<Float> {
    yg(int i8, String str, Float f8) {
        super(i8, str, f8, null);
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final /* synthetic */ Float i(SharedPreferences sharedPreferences) {
        return Float.valueOf(sharedPreferences.getFloat(a(), m().floatValue()));
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final /* synthetic */ void j(SharedPreferences.Editor editor, Float f8) {
        editor.putFloat(a(), f8.floatValue());
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final /* synthetic */ Float l(JSONObject jSONObject) {
        return Float.valueOf((float) jSONObject.optDouble(a(), m().floatValue()));
    }
}

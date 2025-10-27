package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import org.json.JSONObject;

/* loaded from: classes.dex */
final class wg extends zzna<Integer> {
    wg(int i8, String str, Integer num) {
        super(i8, str, num, null);
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final /* synthetic */ Integer i(SharedPreferences sharedPreferences) {
        return Integer.valueOf(sharedPreferences.getInt(a(), m().intValue()));
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final /* synthetic */ void j(SharedPreferences.Editor editor, Integer num) {
        editor.putInt(a(), num.intValue());
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final /* synthetic */ Integer l(JSONObject jSONObject) {
        return Integer.valueOf(jSONObject.optInt(a(), m().intValue()));
    }
}

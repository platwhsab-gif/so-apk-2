package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
final class o2 extends q2 {

    /* renamed from: d, reason: collision with root package name */
    private final /* synthetic */ Context f6957d;

    /* renamed from: e, reason: collision with root package name */
    private final /* synthetic */ zzakd f6958e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    o2(zzakd zzakdVar, Context context) {
        super(null);
        this.f6958e = zzakdVar;
        this.f6957d = context;
    }

    @Override // com.google.android.gms.internal.ads.zzajx
    public final void h() {
        SharedPreferences sharedPreferences = this.f6957d.getSharedPreferences("admob", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        synchronized (this.f6958e.f8030a) {
            this.f6958e.f8033d = sharedPreferences;
            zzakd zzakdVar = this.f6958e;
            zzakdVar.f8034e = editorEdit;
            zzakdVar.f8035f = zzakd.a0();
            zzakd zzakdVar2 = this.f6958e;
            zzakdVar2.f8036g = zzakdVar2.f8033d.getBoolean("use_https", this.f6958e.f8036g);
            zzakd zzakdVar3 = this.f6958e;
            zzakdVar3.f8048s = zzakdVar3.f8033d.getBoolean("content_url_opted_out", this.f6958e.f8048s);
            zzakd zzakdVar4 = this.f6958e;
            zzakdVar4.f8037h = zzakdVar4.f8033d.getString("content_url_hashes", this.f6958e.f8037h);
            zzakd zzakdVar5 = this.f6958e;
            zzakdVar5.f8039j = zzakdVar5.f8033d.getBoolean("auto_collect_location", this.f6958e.f8039j);
            zzakd zzakdVar6 = this.f6958e;
            zzakdVar6.f8049t = zzakdVar6.f8033d.getBoolean("content_vertical_opted_out", this.f6958e.f8049t);
            zzakd zzakdVar7 = this.f6958e;
            zzakdVar7.f8038i = zzakdVar7.f8033d.getString("content_vertical_hashes", this.f6958e.f8038i);
            zzakd zzakdVar8 = this.f6958e;
            zzakdVar8.f8045p = zzakdVar8.f8033d.getInt("version_code", this.f6958e.f8045p);
            zzakd zzakdVar9 = this.f6958e;
            zzakdVar9.f8040k = zzakdVar9.f8033d.getString("app_settings_json", this.f6958e.f8040k);
            zzakd zzakdVar10 = this.f6958e;
            zzakdVar10.f8041l = zzakdVar10.f8033d.getLong("app_settings_last_update_ms", this.f6958e.f8041l);
            zzakd zzakdVar11 = this.f6958e;
            zzakdVar11.f8042m = zzakdVar11.f8033d.getLong("app_last_background_time_ms", this.f6958e.f8042m);
            zzakd zzakdVar12 = this.f6958e;
            zzakdVar12.f8044o = zzakdVar12.f8033d.getInt("request_in_session_count", this.f6958e.f8044o);
            zzakd zzakdVar13 = this.f6958e;
            zzakdVar13.f8043n = zzakdVar13.f8033d.getLong("first_ad_req_time_ms", this.f6958e.f8043n);
            zzakd zzakdVar14 = this.f6958e;
            zzakdVar14.f8046q = zzakdVar14.f8033d.getStringSet("never_pool_slots", this.f6958e.f8046q);
            try {
                this.f6958e.f8047r = new JSONObject(this.f6958e.f8033d.getString("native_advanced_settings", "{}"));
            } catch (JSONException e8) {
                zzane.e("Could not convert native advanced settings to json object", e8);
            }
            zzakd zzakdVar15 = this.f6958e;
            zzakdVar15.J(zzakdVar15.c0());
        }
    }
}

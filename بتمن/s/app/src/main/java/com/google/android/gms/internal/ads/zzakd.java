package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.security.NetworkSecurityPolicy;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.PlatformVersion;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzakd {

    /* renamed from: b, reason: collision with root package name */
    private zzanz<?> f8031b;

    /* renamed from: d, reason: collision with root package name */
    private SharedPreferences f8033d;

    /* renamed from: e, reason: collision with root package name */
    SharedPreferences.Editor f8034e;

    /* renamed from: h, reason: collision with root package name */
    private String f8037h;

    /* renamed from: i, reason: collision with root package name */
    private String f8038i;

    /* renamed from: a, reason: collision with root package name */
    private final Object f8030a = new Object();

    /* renamed from: c, reason: collision with root package name */
    private CopyOnWriteArraySet<zzakh> f8032c = new CopyOnWriteArraySet<>();

    /* renamed from: f, reason: collision with root package name */
    private boolean f8035f = false;

    /* renamed from: g, reason: collision with root package name */
    private boolean f8036g = true;

    /* renamed from: j, reason: collision with root package name */
    private boolean f8039j = false;

    /* renamed from: k, reason: collision with root package name */
    private String f8040k = "";

    /* renamed from: l, reason: collision with root package name */
    private long f8041l = 0;

    /* renamed from: m, reason: collision with root package name */
    private long f8042m = 0;

    /* renamed from: n, reason: collision with root package name */
    private long f8043n = 0;

    /* renamed from: o, reason: collision with root package name */
    private int f8044o = -1;

    /* renamed from: p, reason: collision with root package name */
    private int f8045p = 0;

    /* renamed from: q, reason: collision with root package name */
    private Set<String> f8046q = Collections.emptySet();

    /* renamed from: r, reason: collision with root package name */
    private JSONObject f8047r = new JSONObject();

    /* renamed from: s, reason: collision with root package name */
    private boolean f8048s = true;

    /* renamed from: t, reason: collision with root package name */
    private boolean f8049t = true;

    /* JADX INFO: Access modifiers changed from: private */
    public final void J(Bundle bundle) {
        new p2(this, bundle).d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    public static boolean a0() {
        return PlatformVersion.j() && !NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
    }

    private final void b0() {
        zzanz<?> zzanzVar = this.f8031b;
        if (zzanzVar == null || zzanzVar.isDone()) {
            return;
        }
        try {
            this.f8031b.get(1L, TimeUnit.SECONDS);
        } catch (InterruptedException e8) {
            Thread.currentThread().interrupt();
            zzane.e("Interrupted while waiting for preferences loaded.", e8);
        } catch (CancellationException e9) {
            e = e9;
            zzane.d("Fail to initialize AdSharedPreferenceManager.", e);
        } catch (ExecutionException e10) {
            e = e10;
            zzane.d("Fail to initialize AdSharedPreferenceManager.", e);
        } catch (TimeoutException e11) {
            e = e11;
            zzane.d("Fail to initialize AdSharedPreferenceManager.", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle c0() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("listener_registration_bundle", true);
        synchronized (this.f8030a) {
            bundle.putBoolean("use_https", this.f8036g);
            bundle.putBoolean("content_url_opted_out", this.f8048s);
            bundle.putBoolean("content_vertical_opted_out", this.f8049t);
            bundle.putBoolean("auto_collect_location", this.f8039j);
            bundle.putInt("version_code", this.f8045p);
            Set<String> set = this.f8046q;
            bundle.putStringArray("never_pool_slots", (String[]) set.toArray(new String[set.size()]));
            bundle.putString("app_settings_json", this.f8040k);
            bundle.putLong("app_settings_last_update_ms", this.f8041l);
            bundle.putLong("app_last_background_time_ms", this.f8042m);
            bundle.putInt("request_in_session_count", this.f8044o);
            bundle.putLong("first_ad_req_time_ms", this.f8043n);
            bundle.putString("native_advanced_settings", this.f8047r.toString());
            String str = this.f8037h;
            if (str != null) {
                bundle.putString("content_url_hashes", str);
            }
            String str2 = this.f8038i;
            if (str2 != null) {
                bundle.putString("content_vertical_hashes", str2);
            }
        }
        return bundle;
    }

    public final void B(String str) {
        b0();
        synchronized (this.f8030a) {
            if (str != null) {
                if (!str.equals(this.f8037h)) {
                    this.f8037h = str;
                    SharedPreferences.Editor editor = this.f8034e;
                    if (editor != null) {
                        editor.putString("content_url_hashes", str);
                        this.f8034e.apply();
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("content_url_hashes", str);
                    J(bundle);
                }
            }
        }
    }

    public final void C(String str) {
        b0();
        synchronized (this.f8030a) {
            if (str != null) {
                if (!str.equals(this.f8038i)) {
                    this.f8038i = str;
                    SharedPreferences.Editor editor = this.f8034e;
                    if (editor != null) {
                        editor.putString("content_vertical_hashes", str);
                        this.f8034e.apply();
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("content_vertical_hashes", str);
                    J(bundle);
                }
            }
        }
    }

    public final void D(String str) {
        b0();
        synchronized (this.f8030a) {
            if (this.f8046q.contains(str)) {
                return;
            }
            this.f8046q.add(str);
            SharedPreferences.Editor editor = this.f8034e;
            if (editor != null) {
                editor.putStringSet("never_pool_slots", this.f8046q);
                this.f8034e.apply();
            }
            Bundle bundle = new Bundle();
            Set<String> set = this.f8046q;
            bundle.putStringArray("never_pool_slots", (String[]) set.toArray(new String[set.size()]));
            J(bundle);
        }
    }

    public final void E(String str) {
        b0();
        synchronized (this.f8030a) {
            if (this.f8046q.contains(str)) {
                this.f8046q.remove(str);
                SharedPreferences.Editor editor = this.f8034e;
                if (editor != null) {
                    editor.putStringSet("never_pool_slots", this.f8046q);
                    this.f8034e.apply();
                }
                Bundle bundle = new Bundle();
                Set<String> set = this.f8046q;
                bundle.putStringArray("never_pool_slots", (String[]) set.toArray(new String[set.size()]));
                J(bundle);
            }
        }
    }

    public final boolean F(String str) {
        boolean zContains;
        b0();
        synchronized (this.f8030a) {
            zContains = this.f8046q.contains(str);
        }
        return zContains;
    }

    public final void G(String str) {
        b0();
        synchronized (this.f8030a) {
            long jB = zzbv.m().b();
            this.f8041l = jB;
            if (str != null && !str.equals(this.f8040k)) {
                this.f8040k = str;
                SharedPreferences.Editor editor = this.f8034e;
                if (editor != null) {
                    editor.putString("app_settings_json", str);
                    this.f8034e.putLong("app_settings_last_update_ms", jB);
                    this.f8034e.apply();
                }
                Bundle bundle = new Bundle();
                bundle.putString("app_settings_json", str);
                bundle.putLong("app_settings_last_update_ms", jB);
                J(bundle);
            }
        }
    }

    public final void R(long j8) {
        b0();
        synchronized (this.f8030a) {
            if (this.f8042m == j8) {
                return;
            }
            this.f8042m = j8;
            SharedPreferences.Editor editor = this.f8034e;
            if (editor != null) {
                editor.putLong("app_last_background_time_ms", j8);
                this.f8034e.apply();
            }
            Bundle bundle = new Bundle();
            bundle.putLong("app_last_background_time_ms", j8);
            J(bundle);
        }
    }

    public final void T(long j8) {
        b0();
        synchronized (this.f8030a) {
            if (this.f8043n == j8) {
                return;
            }
            this.f8043n = j8;
            SharedPreferences.Editor editor = this.f8034e;
            if (editor != null) {
                editor.putLong("first_ad_req_time_ms", j8);
                this.f8034e.apply();
            }
            Bundle bundle = new Bundle();
            bundle.putLong("first_ad_req_time_ms", j8);
            J(bundle);
        }
    }

    public final void a(Context context) {
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        this.f8031b = (zzanz) new o2(this, context).d();
    }

    public final boolean d0() {
        boolean z8;
        b0();
        synchronized (this.f8030a) {
            z8 = this.f8036g || this.f8035f;
        }
        return z8;
    }

    public final boolean e0() {
        boolean z8;
        b0();
        synchronized (this.f8030a) {
            z8 = this.f8048s;
        }
        return z8;
    }

    public final String f0() {
        String str;
        b0();
        synchronized (this.f8030a) {
            str = this.f8037h;
        }
        return str;
    }

    public final boolean g0() {
        boolean z8;
        b0();
        synchronized (this.f8030a) {
            z8 = this.f8049t;
        }
        return z8;
    }

    public final String h0() {
        String str;
        b0();
        synchronized (this.f8030a) {
            str = this.f8038i;
        }
        return str;
    }

    public final boolean i0() {
        boolean z8;
        b0();
        synchronized (this.f8030a) {
            z8 = this.f8039j;
        }
        return z8;
    }

    public final void j(zzakh zzakhVar) {
        synchronized (this.f8030a) {
            zzanz<?> zzanzVar = this.f8031b;
            if (zzanzVar != null && zzanzVar.isDone()) {
                zzakhVar.a(c0());
            }
            this.f8032c.add(zzakhVar);
        }
    }

    public final int j0() {
        int i8;
        b0();
        synchronized (this.f8030a) {
            i8 = this.f8045p;
        }
        return i8;
    }

    public final void k(String str, String str2, boolean z8) {
        b0();
        synchronized (this.f8030a) {
            JSONArray jSONArrayOptJSONArray = this.f8047r.optJSONArray(str);
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            int length = jSONArrayOptJSONArray.length();
            int i8 = 0;
            while (true) {
                if (i8 < jSONArrayOptJSONArray.length()) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i8);
                    if (jSONObjectOptJSONObject == null) {
                        return;
                    }
                    if (!str2.equals(jSONObjectOptJSONObject.optString("template_id"))) {
                        i8++;
                    } else if (z8 && jSONObjectOptJSONObject.optBoolean("uses_media_view", false) == z8) {
                        return;
                    } else {
                        length = i8;
                    }
                }
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("template_id", str2);
                jSONObject.put("uses_media_view", z8);
                jSONObject.put("timestamp_ms", zzbv.m().b());
                jSONArrayOptJSONArray.put(length, jSONObject);
                this.f8047r.put(str, jSONArrayOptJSONArray);
            } catch (JSONException e8) {
                zzane.e("Could not update native advanced settings", e8);
            }
            SharedPreferences.Editor editor = this.f8034e;
            if (editor != null) {
                editor.putString("native_advanced_settings", this.f8047r.toString());
                this.f8034e.apply();
            }
            Bundle bundle = new Bundle();
            bundle.putString("native_advanced_settings", this.f8047r.toString());
            J(bundle);
        }
    }

    public final zzajl l0() {
        zzajl zzajlVar;
        b0();
        synchronized (this.f8030a) {
            zzajlVar = new zzajl(this.f8040k, this.f8041l);
        }
        return zzajlVar;
    }

    public final void m(boolean z8) {
        b0();
        synchronized (this.f8030a) {
            if (this.f8036g == z8) {
                return;
            }
            this.f8036g = z8;
            SharedPreferences.Editor editor = this.f8034e;
            if (editor != null) {
                editor.putBoolean("use_https", z8);
                this.f8034e.apply();
            }
            if (!this.f8035f) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("use_https", z8);
                J(bundle);
            }
        }
    }

    public final long m0() {
        long j8;
        b0();
        synchronized (this.f8030a) {
            j8 = this.f8042m;
        }
        return j8;
    }

    public final void n(boolean z8) {
        b0();
        synchronized (this.f8030a) {
            if (this.f8048s == z8) {
                return;
            }
            this.f8048s = z8;
            SharedPreferences.Editor editor = this.f8034e;
            if (editor != null) {
                editor.putBoolean("content_url_opted_out", z8);
                this.f8034e.apply();
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("content_url_opted_out", this.f8048s);
            bundle.putBoolean("content_vertical_opted_out", this.f8049t);
            J(bundle);
        }
    }

    public final int n0() {
        int i8;
        b0();
        synchronized (this.f8030a) {
            i8 = this.f8044o;
        }
        return i8;
    }

    public final void o(boolean z8) {
        b0();
        synchronized (this.f8030a) {
            if (this.f8049t == z8) {
                return;
            }
            this.f8049t = z8;
            SharedPreferences.Editor editor = this.f8034e;
            if (editor != null) {
                editor.putBoolean("content_vertical_opted_out", z8);
                this.f8034e.apply();
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("content_url_opted_out", this.f8048s);
            bundle.putBoolean("content_vertical_opted_out", this.f8049t);
            J(bundle);
        }
    }

    public final long o0() {
        long j8;
        b0();
        synchronized (this.f8030a) {
            j8 = this.f8043n;
        }
        return j8;
    }

    public final void p(int i8) {
        b0();
        synchronized (this.f8030a) {
            if (this.f8045p == i8) {
                return;
            }
            this.f8045p = i8;
            SharedPreferences.Editor editor = this.f8034e;
            if (editor != null) {
                editor.putInt("version_code", i8);
                this.f8034e.apply();
            }
            Bundle bundle = new Bundle();
            bundle.putInt("version_code", i8);
            J(bundle);
        }
    }

    public final JSONObject p0() {
        JSONObject jSONObject;
        b0();
        synchronized (this.f8030a) {
            jSONObject = this.f8047r;
        }
        return jSONObject;
    }

    public final void q(boolean z8) {
        b0();
        synchronized (this.f8030a) {
            if (this.f8039j == z8) {
                return;
            }
            this.f8039j = z8;
            SharedPreferences.Editor editor = this.f8034e;
            if (editor != null) {
                editor.putBoolean("auto_collect_location", z8);
                this.f8034e.apply();
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("auto_collect_location", z8);
            J(bundle);
        }
    }

    public final void q0() {
        b0();
        synchronized (this.f8030a) {
            this.f8047r = new JSONObject();
            SharedPreferences.Editor editor = this.f8034e;
            if (editor != null) {
                editor.remove("native_advanced_settings");
                this.f8034e.apply();
            }
            Bundle bundle = new Bundle();
            bundle.putString("native_advanced_settings", "{}");
            J(bundle);
        }
    }

    public final void r(int i8) {
        b0();
        synchronized (this.f8030a) {
            if (this.f8044o == i8) {
                return;
            }
            this.f8044o = i8;
            SharedPreferences.Editor editor = this.f8034e;
            if (editor != null) {
                editor.putInt("request_in_session_count", i8);
                this.f8034e.apply();
            }
            Bundle bundle = new Bundle();
            bundle.putInt("request_in_session_count", i8);
            J(bundle);
        }
    }
}

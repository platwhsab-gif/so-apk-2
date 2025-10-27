package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.ads.internal.zzbv;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzafs {

    /* renamed from: a, reason: collision with root package name */
    private static final SimpleDateFormat f7720a = new SimpleDateFormat("yyyyMMdd", Locale.US);

    /* JADX WARN: Removed duplicated region for block: B:35:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1 A[Catch: JSONException -> 0x0265, TryCatch #0 {JSONException -> 0x0265, blocks: (B:3:0x0007, B:5:0x0029, B:9:0x0032, B:11:0x003a, B:13:0x0042, B:15:0x004a, B:17:0x0052, B:18:0x0056, B:20:0x006a, B:22:0x007b, B:24:0x008a, B:30:0x00a8, B:32:0x00ae, B:34:0x00b4, B:38:0x00e1, B:40:0x00e7, B:45:0x00f5, B:46:0x00fa, B:51:0x0108, B:52:0x010d, B:57:0x011b, B:59:0x0124, B:64:0x0132, B:67:0x013d, B:70:0x0143, B:74:0x014f, B:76:0x015d, B:78:0x0168, B:62:0x012e, B:55:0x0117, B:49:0x0104, B:43:0x00f1, B:26:0x0095, B:28:0x009d), top: B:87:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e7 A[Catch: JSONException -> 0x0265, TryCatch #0 {JSONException -> 0x0265, blocks: (B:3:0x0007, B:5:0x0029, B:9:0x0032, B:11:0x003a, B:13:0x0042, B:15:0x004a, B:17:0x0052, B:18:0x0056, B:20:0x006a, B:22:0x007b, B:24:0x008a, B:30:0x00a8, B:32:0x00ae, B:34:0x00b4, B:38:0x00e1, B:40:0x00e7, B:45:0x00f5, B:46:0x00fa, B:51:0x0108, B:52:0x010d, B:57:0x011b, B:59:0x0124, B:64:0x0132, B:67:0x013d, B:70:0x0143, B:74:0x014f, B:76:0x015d, B:78:0x0168, B:62:0x012e, B:55:0x0117, B:49:0x0104, B:43:0x00f1, B:26:0x0095, B:28:0x009d), top: B:87:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x014d A[PHI: r18
  0x014d: PHI (r18v2 int) = (r18v1 int), (r18v4 int) binds: [B:66:0x013b, B:71:0x0149] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.internal.ads.zzaej a(android.content.Context r54, com.google.android.gms.internal.ads.zzaef r55, java.lang.String r56) {
        /*
            Method dump skipped, instructions count: 650
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzafs.a(android.content.Context, com.google.android.gms.internal.ads.zzaef, java.lang.String):com.google.android.gms.internal.ads.zzaej");
    }

    private static List<String> b(JSONArray jSONArray, List<String> list) throws JSONException {
        if (jSONArray == null) {
            return null;
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        for (int i8 = 0; i8 < jSONArray.length(); i8++) {
            list.add(jSONArray.getString(i8));
        }
        return list;
    }

    public static JSONObject c(Context context, zzafl zzaflVar) {
        Bundle bundle;
        Location location;
        Integer numValueOf;
        String str;
        Object objC;
        int i8;
        boolean z8;
        String strA;
        boolean zB;
        String str2;
        String str3;
        String str4;
        Boolean bool;
        int i9;
        int i10;
        String str5;
        String str6;
        String str7;
        Object obj;
        zzaef zzaefVar = zzaflVar.f7699j;
        Location location2 = zzaflVar.f7693d;
        zzaga zzagaVar = zzaflVar.f7700k;
        Bundle bundle2 = zzaflVar.f7690a;
        JSONObject jSONObject = zzaflVar.f7701l;
        try {
            HashMap map = new HashMap();
            map.put("extra_caps", zzkb.g().c(zznk.K2));
            if (zzaflVar.f7692c.size() > 0) {
                map.put("eid", TextUtils.join(",", zzaflVar.f7692c));
            }
            Bundle bundle3 = zzaefVar.f7585h;
            if (bundle3 != null) {
                map.put("ad_pos", bundle3);
            }
            zzjj zzjjVar = zzaefVar.f7587i;
            String strB = zzajw.b();
            if (strB != null) {
                map.put("abf", strB);
            }
            if (zzjjVar.f9280h != -1) {
                map.put("cust_age", f7720a.format(new Date(zzjjVar.f9280h)));
            }
            Bundle bundle4 = zzjjVar.f9281i;
            if (bundle4 != null) {
                map.put("extras", bundle4);
            }
            int i11 = zzjjVar.f9282j;
            if (i11 != -1) {
                map.put("cust_gender", Integer.valueOf(i11));
            }
            List<String> list = zzjjVar.f9283k;
            if (list != null) {
                map.put("kw", list);
            }
            int i12 = zzjjVar.f9285m;
            if (i12 != -1) {
                map.put("tag_for_child_directed_treatment", Integer.valueOf(i12));
            }
            if (zzjjVar.f9284l) {
                if (((Boolean) zzkb.g().c(zznk.P4)).booleanValue()) {
                    str7 = "test_request";
                    obj = Boolean.TRUE;
                } else {
                    str7 = "adtest";
                    obj = "on";
                }
                map.put(str7, obj);
            }
            if (zzjjVar.f9279g >= 2) {
                if (zzjjVar.f9286n) {
                    map.put("d_imp_hdr", 1);
                }
                if (!TextUtils.isEmpty(zzjjVar.f9287o)) {
                    map.put("ppid", zzjjVar.f9287o);
                }
            }
            if (zzjjVar.f9279g >= 3 && (str6 = zzjjVar.f9290r) != null) {
                map.put("url", str6);
            }
            if (zzjjVar.f9279g >= 5) {
                Bundle bundle5 = zzjjVar.f9292t;
                if (bundle5 != null) {
                    map.put("custom_targeting", bundle5);
                }
                List<String> list2 = zzjjVar.f9293u;
                if (list2 != null) {
                    map.put("category_exclusions", list2);
                }
                String str8 = zzjjVar.f9294v;
                if (str8 != null) {
                    map.put("request_agent", str8);
                }
            }
            if (zzjjVar.f9279g >= 6 && (str5 = zzjjVar.f9295w) != null) {
                map.put("request_pkg", str5);
            }
            if (zzjjVar.f9279g >= 7) {
                map.put("is_designed_for_families", Boolean.valueOf(zzjjVar.f9296x));
            }
            zzjn zzjnVar = zzaefVar.f7589j;
            zzjn[] zzjnVarArr = zzjnVar.f9321m;
            if (zzjnVarArr != null) {
                int length = zzjnVarArr.length;
                int i13 = 0;
                boolean z9 = false;
                boolean z10 = false;
                while (i13 < length) {
                    int i14 = length;
                    zzjn zzjnVar2 = zzjnVarArr[i13];
                    zzjn[] zzjnVarArr2 = zzjnVarArr;
                    if (!zzjnVar2.f9323o && !z9) {
                        map.put("format", zzjnVar2.f9315g);
                        z9 = true;
                    }
                    if (zzjnVar2.f9323o && !z10) {
                        map.put("fluid", "height");
                        z10 = true;
                    }
                    if (z9 && z10) {
                        break;
                    }
                    i13++;
                    length = i14;
                    zzjnVarArr = zzjnVarArr2;
                }
            } else {
                map.put("format", zzjnVar.f9315g);
                if (zzaefVar.f7589j.f9323o) {
                    map.put("fluid", "height");
                }
            }
            if (zzaefVar.f7589j.f9319k == -1) {
                map.put("smart_w", "full");
            }
            if (zzaefVar.f7589j.f9316h == -2) {
                map.put("smart_h", "auto");
            }
            if (zzaefVar.f7589j.f9321m != null) {
                StringBuilder sb = new StringBuilder();
                zzjn[] zzjnVarArr3 = zzaefVar.f7589j.f9321m;
                int length2 = zzjnVarArr3.length;
                boolean z11 = false;
                int i15 = 0;
                while (i15 < length2) {
                    int i16 = length2;
                    zzjn zzjnVar3 = zzjnVarArr3[i15];
                    zzjn[] zzjnVarArr4 = zzjnVarArr3;
                    if (zzjnVar3.f9323o) {
                        z11 = true;
                    } else {
                        if (sb.length() != 0) {
                            sb.append("|");
                        }
                        int i17 = zzjnVar3.f9319k;
                        if (i17 == -1) {
                            i17 = (int) (zzjnVar3.f9320l / zzagaVar.f7784s);
                        }
                        sb.append(i17);
                        sb.append("x");
                        int i18 = zzjnVar3.f9316h;
                        if (i18 == -2) {
                            i18 = (int) (zzjnVar3.f9317i / zzagaVar.f7784s);
                        }
                        sb.append(i18);
                    }
                    i15++;
                    length2 = i16;
                    zzjnVarArr3 = zzjnVarArr4;
                }
                if (z11) {
                    if (sb.length() != 0) {
                        i10 = 0;
                        sb.insert(0, "|");
                    } else {
                        i10 = 0;
                    }
                    sb.insert(i10, "320x50");
                }
                map.put("sz", sb);
            }
            int i19 = zzaefVar.f7598s;
            if (i19 != 0) {
                map.put("native_version", Integer.valueOf(i19));
                map.put("native_templates", zzaefVar.f7599t);
                zzpl zzplVar = zzaefVar.E;
                String str9 = "any";
                if (zzplVar != null && (i9 = zzplVar.f9744i) != 0) {
                    str9 = i9 != 1 ? i9 != 2 ? "not_set" : "landscape" : "portrait";
                }
                map.put("native_image_orientation", str9);
                if (!zzaefVar.F.isEmpty()) {
                    map.put("native_custom_templates", zzaefVar.F);
                }
                if (zzaefVar.f7583g >= 24) {
                    map.put("max_num_ads", Integer.valueOf(zzaefVar.f7581e0));
                }
                if (!TextUtils.isEmpty(zzaefVar.f7579c0)) {
                    try {
                        map.put("native_advanced_settings", new JSONArray(zzaefVar.f7579c0));
                    } catch (JSONException e8) {
                        zzane.e("Problem creating json from native advanced settings", e8);
                    }
                }
            }
            List<Integer> list3 = zzaefVar.f7578b0;
            if (list3 != null && list3.size() > 0) {
                for (Integer num : zzaefVar.f7578b0) {
                    if (num.intValue() == 2) {
                        str4 = "iba";
                        bool = Boolean.TRUE;
                    } else if (num.intValue() == 1) {
                        str4 = "ina";
                        bool = Boolean.TRUE;
                    }
                    map.put(str4, bool);
                }
            }
            if (zzaefVar.f7589j.f9324p) {
                map.put("ene", Boolean.TRUE);
            }
            if (((Boolean) zzkb.g().c(zznk.V0)).booleanValue()) {
                map.put("xsrve", Boolean.TRUE);
            }
            if (zzaefVar.U != null) {
                map.put("is_icon_ad", Boolean.TRUE);
                map.put("icon_ad_expansion_behavior", Integer.valueOf(zzaefVar.U.f9353g));
            }
            map.put("slotname", zzaefVar.f7590k);
            map.put("pn", zzaefVar.f7591l.packageName);
            PackageInfo packageInfo = zzaefVar.f7592m;
            if (packageInfo != null) {
                map.put("vc", Integer.valueOf(packageInfo.versionCode));
            }
            map.put("ms", zzaflVar.f7697h);
            map.put("seq_num", zzaefVar.f7594o);
            map.put("session_id", zzaefVar.f7595p);
            map.put("js", zzaefVar.f7596q.f8152g);
            zzagk zzagkVar = zzaflVar.f7694e;
            Bundle bundle6 = zzaefVar.S;
            Bundle bundle7 = zzaflVar.f7691b;
            map.put("am", Integer.valueOf(zzagaVar.f7766a));
            map.put("cog", g(zzagaVar.f7767b));
            map.put("coh", g(zzagaVar.f7768c));
            if (!TextUtils.isEmpty(zzagaVar.f7769d)) {
                map.put("carrier", zzagaVar.f7769d);
            }
            map.put("gl", zzagaVar.f7770e);
            if (zzagaVar.f7771f) {
                map.put("simulator", 1);
            }
            if (zzagaVar.f7772g) {
                map.put("is_sidewinder", 1);
            }
            map.put("ma", g(zzagaVar.f7773h));
            map.put("sp", g(zzagaVar.f7774i));
            map.put("hl", zzagaVar.f7775j);
            if (!TextUtils.isEmpty(zzagaVar.f7776k)) {
                map.put("mv", zzagaVar.f7776k);
            }
            map.put("muv", Integer.valueOf(zzagaVar.f7778m));
            int i20 = zzagaVar.f7779n;
            if (i20 != -2) {
                map.put("cnt", Integer.valueOf(i20));
            }
            map.put("gnt", Integer.valueOf(zzagaVar.f7780o));
            map.put("pt", Integer.valueOf(zzagaVar.f7781p));
            map.put("rm", Integer.valueOf(zzagaVar.f7782q));
            map.put("riv", Integer.valueOf(zzagaVar.f7783r));
            Bundle bundle8 = new Bundle();
            bundle8.putString("build_build", zzagaVar.f7791z);
            bundle8.putString("build_device", zzagaVar.A);
            Bundle bundle9 = new Bundle();
            bundle9.putBoolean("is_charging", zzagaVar.f7788w);
            bundle9.putDouble("battery_level", zzagaVar.f7787v);
            bundle8.putBundle("battery", bundle9);
            Bundle bundle10 = new Bundle();
            bundle10.putInt("active_network_state", zzagaVar.f7790y);
            bundle10.putBoolean("active_network_metered", zzagaVar.f7789x);
            if (zzagkVar != null) {
                Bundle bundle11 = new Bundle();
                bundle11.putInt("predicted_latency_micros", zzagkVar.f7823a);
                bundle = bundle2;
                bundle11.putLong("predicted_down_throughput_bps", zzagkVar.f7824b);
                bundle11.putLong("predicted_up_throughput_bps", zzagkVar.f7825c);
                bundle10.putBundle("predictions", bundle11);
            } else {
                bundle = bundle2;
            }
            bundle8.putBundle("network", bundle10);
            Bundle bundle12 = new Bundle();
            bundle12.putBoolean("is_browser_custom_tabs_capable", zzagaVar.B);
            bundle8.putBundle("browser", bundle12);
            if (bundle6 != null) {
                Bundle bundle13 = new Bundle();
                bundle13.putString("runtime_free", Long.toString(bundle6.getLong("runtime_free_memory", -1L)));
                bundle13.putString("runtime_max", Long.toString(bundle6.getLong("runtime_max_memory", -1L)));
                bundle13.putString("runtime_total", Long.toString(bundle6.getLong("runtime_total_memory", -1L)));
                bundle13.putString("web_view_count", Integer.toString(bundle6.getInt("web_view_count", 0)));
                Debug.MemoryInfo memoryInfo = (Debug.MemoryInfo) bundle6.getParcelable("debug_memory_info");
                if (memoryInfo != null) {
                    bundle13.putString("debug_info_dalvik_private_dirty", Integer.toString(memoryInfo.dalvikPrivateDirty));
                    bundle13.putString("debug_info_dalvik_pss", Integer.toString(memoryInfo.dalvikPss));
                    bundle13.putString("debug_info_dalvik_shared_dirty", Integer.toString(memoryInfo.dalvikSharedDirty));
                    bundle13.putString("debug_info_native_private_dirty", Integer.toString(memoryInfo.nativePrivateDirty));
                    bundle13.putString("debug_info_native_pss", Integer.toString(memoryInfo.nativePss));
                    bundle13.putString("debug_info_native_shared_dirty", Integer.toString(memoryInfo.nativeSharedDirty));
                    bundle13.putString("debug_info_other_private_dirty", Integer.toString(memoryInfo.otherPrivateDirty));
                    bundle13.putString("debug_info_other_pss", Integer.toString(memoryInfo.otherPss));
                    bundle13.putString("debug_info_other_shared_dirty", Integer.toString(memoryInfo.otherSharedDirty));
                }
                bundle8.putBundle("android_mem_info", bundle13);
            }
            Bundle bundle14 = new Bundle();
            bundle14.putBundle("parental_controls", bundle7);
            if (!TextUtils.isEmpty(zzagaVar.f7777l)) {
                bundle14.putString("package_version", zzagaVar.f7777l);
            }
            bundle8.putBundle("play_store", bundle14);
            map.put("device", bundle8);
            Bundle bundle15 = new Bundle();
            bundle15.putString("doritos", zzaflVar.f7695f);
            bundle15.putString("doritos_v2", zzaflVar.f7696g);
            if (((Boolean) zzkb.g().c(zznk.f9498j1)).booleanValue()) {
                AdvertisingIdClient.Info info = zzaflVar.f7698i;
                if (info != null) {
                    strA = info.a();
                    zB = zzaflVar.f7698i.b();
                } else {
                    strA = null;
                    zB = false;
                }
                if (TextUtils.isEmpty(strA)) {
                    zzkb.b();
                    bundle15.putString("pdid", zzamu.m(context));
                    str2 = "pdidtype";
                    str3 = "ssaid";
                } else {
                    bundle15.putString("rdid", strA);
                    bundle15.putBoolean("is_lat", zB);
                    str2 = "idtype";
                    str3 = "adid";
                }
                bundle15.putString(str2, str3);
            }
            map.put("pii", bundle15);
            map.put("platform", Build.MANUFACTURER);
            map.put("submodel", Build.MODEL);
            if (location2 != null) {
                d(map, location2);
            } else {
                zzjj zzjjVar2 = zzaefVar.f7587i;
                if (zzjjVar2.f9279g >= 2 && (location = zzjjVar2.f9289q) != null) {
                    d(map, location);
                }
            }
            if (zzaefVar.f7583g >= 2) {
                map.put("quality_signals", zzaefVar.f7597r);
            }
            if (zzaefVar.f7583g >= 4 && (z8 = zzaefVar.f7601v)) {
                map.put("forceHttps", Boolean.valueOf(z8));
            }
            if (bundle != null) {
                map.put("content_info", bundle);
            }
            if (zzaefVar.f7583g >= 5) {
                map.put("u_sd", Float.valueOf(zzaefVar.f7604y));
                map.put("sh", Integer.valueOf(zzaefVar.f7603x));
                numValueOf = Integer.valueOf(zzaefVar.f7602w);
            } else {
                map.put("u_sd", Float.valueOf(zzagaVar.f7784s));
                map.put("sh", Integer.valueOf(zzagaVar.f7786u));
                numValueOf = Integer.valueOf(zzagaVar.f7785t);
            }
            map.put("sw", numValueOf);
            if (zzaefVar.f7583g >= 6) {
                if (!TextUtils.isEmpty(zzaefVar.f7605z)) {
                    try {
                        map.put("view_hierarchy", new JSONObject(zzaefVar.f7605z));
                    } catch (JSONException e9) {
                        zzane.e("Problem serializing view hierarchy to JSON", e9);
                    }
                }
                map.put("correlation_id", Long.valueOf(zzaefVar.A));
            }
            if (zzaefVar.f7583g >= 7) {
                map.put("request_id", zzaefVar.B);
            }
            if (zzaefVar.f7583g >= 12 && !TextUtils.isEmpty(zzaefVar.H)) {
                map.put("anchor", zzaefVar.H);
            }
            if (zzaefVar.f7583g >= 13) {
                map.put("android_app_volume", Float.valueOf(zzaefVar.I));
            }
            if (zzaefVar.f7583g >= 18) {
                map.put("android_app_muted", Boolean.valueOf(zzaefVar.O));
            }
            if (zzaefVar.f7583g >= 14 && (i8 = zzaefVar.J) > 0) {
                map.put("target_api", Integer.valueOf(i8));
            }
            if (zzaefVar.f7583g >= 15) {
                int i21 = zzaefVar.K;
                map.put("scroll_index", Integer.valueOf(i21 == -1 ? -1 : i21));
            }
            if (zzaefVar.f7583g >= 16) {
                map.put("_activity_context", Boolean.valueOf(zzaefVar.L));
            }
            if (zzaefVar.f7583g >= 18) {
                if (!TextUtils.isEmpty(zzaefVar.P)) {
                    try {
                        map.put("app_settings", new JSONObject(zzaefVar.P));
                    } catch (JSONException e10) {
                        zzane.e("Problem creating json from app settings", e10);
                    }
                }
                map.put("render_in_browser", Boolean.valueOf(zzaefVar.Q));
            }
            if (zzaefVar.f7583g >= 18) {
                map.put("android_num_video_cache_tasks", Integer.valueOf(zzaefVar.R));
            }
            zzang zzangVar = zzaefVar.f7596q;
            boolean z12 = zzaefVar.f7582f0;
            boolean z13 = zzaflVar.f7702m;
            boolean z14 = zzaefVar.f7586h0;
            Bundle bundle16 = new Bundle();
            Bundle bundle17 = new Bundle();
            bundle17.putString("cl", "193400285");
            bundle17.putString("rapid_rc", "dev");
            bundle17.putString("rapid_rollup", "HEAD");
            bundle16.putBundle("build_meta", bundle17);
            bundle16.putString("mf", Boolean.toString(((Boolean) zzkb.g().c(zznk.M2)).booleanValue()));
            bundle16.putBoolean("instant_app", z12);
            bundle16.putBoolean("lite", zzangVar.f8156k);
            bundle16.putBoolean("local_service", z13);
            bundle16.putBoolean("is_privileged_process", z14);
            map.put("sdk_env", bundle16);
            map.put("cache_state", jSONObject);
            if (zzaefVar.f7583g >= 19) {
                map.put("gct", zzaefVar.T);
            }
            if (zzaefVar.f7583g >= 21 && zzaefVar.V) {
                map.put("de", "1");
            }
            if (((Boolean) zzkb.g().c(zznk.f9588y1)).booleanValue()) {
                String str10 = zzaefVar.f7589j.f9315g;
                boolean z15 = str10.equals("interstitial_mb") || str10.equals("reward_mb");
                Bundle bundle18 = zzaefVar.W;
                boolean z16 = bundle18 != null;
                if (z15 && z16) {
                    Bundle bundle19 = new Bundle();
                    bundle19.putBundle("interstitial_pool", bundle18);
                    map.put("counters", bundle19);
                }
            }
            String str11 = zzaefVar.X;
            if (str11 != null) {
                map.put("gmp_app_id", str11);
            }
            String str12 = zzaefVar.Y;
            if (str12 == null) {
                str = "fbs_aiid";
                objC = "";
            } else if ("TIME_OUT".equals(str12)) {
                str = "sai_timeout";
                objC = zzkb.g().c(zznk.T0);
            } else {
                str = "fbs_aiid";
                objC = zzaefVar.Y;
            }
            map.put(str, objC);
            String str13 = zzaefVar.Z;
            if (str13 != null) {
                map.put("fbs_aeid", str13);
            }
            if (zzaefVar.f7583g >= 24) {
                map.put("disable_ml", Boolean.valueOf(zzaefVar.f7584g0));
            }
            String str14 = (String) zzkb.g().c(zznk.O);
            if (str14 != null && !str14.isEmpty()) {
                if (Build.VERSION.SDK_INT >= ((Integer) zzkb.g().c(zznk.P)).intValue()) {
                    HashMap map2 = new HashMap();
                    for (String str15 : str14.split(",")) {
                        map2.put(str15, zzams.b(str15));
                    }
                    map.put("video_decoders", map2);
                }
            }
            if (((Boolean) zzkb.g().c(zznk.f9561t4)).booleanValue()) {
                map.put("omid_v", zzbv.v().a(context));
            }
            ArrayList<String> arrayList = zzaefVar.f7588i0;
            if (arrayList != null && !arrayList.isEmpty()) {
                map.put("android_permissions", zzaefVar.f7588i0);
            }
            if (zzane.b(2)) {
                String strValueOf = String.valueOf(zzbv.f().g0(map).toString(2));
                zzakb.l(strValueOf.length() != 0 ? "Ad Request JSON: ".concat(strValueOf) : new String("Ad Request JSON: "));
            }
            return zzbv.f().g0(map);
        } catch (JSONException e11) {
            String strValueOf2 = String.valueOf(e11.getMessage());
            zzane.i(strValueOf2.length() != 0 ? "Problem serializing ad request to JSON: ".concat(strValueOf2) : new String("Problem serializing ad request to JSON: "));
            return null;
        }
    }

    private static void d(HashMap<String, Object> map, Location location) {
        HashMap map2 = new HashMap();
        Float fValueOf = Float.valueOf(location.getAccuracy() * 1000.0f);
        Long lValueOf = Long.valueOf(location.getTime() * 1000);
        Long lValueOf2 = Long.valueOf((long) (location.getLatitude() * 1.0E7d));
        Long lValueOf3 = Long.valueOf((long) (location.getLongitude() * 1.0E7d));
        map2.put("radius", fValueOf);
        map2.put("lat", lValueOf2);
        map2.put("long", lValueOf3);
        map2.put("time", lValueOf);
        map.put("uule", map2);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0142  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.json.JSONObject e(com.google.android.gms.internal.ads.zzaej r7) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 383
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzafs.e(com.google.android.gms.internal.ads.zzaej):org.json.JSONObject");
    }

    private static JSONArray f(List<String> list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        return jSONArray;
    }

    private static Integer g(boolean z8) {
        return Integer.valueOf(z8 ? 1 : 0);
    }
}

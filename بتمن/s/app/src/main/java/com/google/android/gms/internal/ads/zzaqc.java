package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzaqc implements com.google.android.gms.ads.internal.gmsg.zzv<zzapw> {

    /* renamed from: a, reason: collision with root package name */
    private boolean f8269a;

    private static int a(Context context, Map<String, String> map, String str, int i8) {
        String str2 = map.get(str);
        if (str2 == null) {
            return i8;
        }
        try {
            zzkb.b();
            return zzamu.a(context, Integer.parseInt(str2));
        } catch (NumberFormatException unused) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 34 + str2.length());
            sb.append("Could not parse ");
            sb.append(str);
            sb.append(" in a video GMSG: ");
            sb.append(str2);
            zzane.i(sb.toString());
            return i8;
        }
    }

    private static void b(zzapi zzapiVar, Map<String, String> map) {
        String str = map.get("minBufferMs");
        String str2 = map.get("maxBufferMs");
        String str3 = map.get("bufferForPlaybackMs");
        String str4 = map.get("bufferForPlaybackAfterRebufferMs");
        if (str != null) {
            try {
                Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                zzane.i(String.format("Could not parse buffer parameters in loadControl video GMSG: (%s, %s)", str, str2));
                return;
            }
        }
        if (str2 != null) {
            Integer.parseInt(str2);
        }
        if (str3 != null) {
            Integer.parseInt(str3);
        }
        if (str4 != null) {
            Integer.parseInt(str4);
        }
    }

    @Override // com.google.android.gms.ads.internal.gmsg.zzv
    public final /* synthetic */ void zza(zzapw zzapwVar, Map map) throws NumberFormatException {
        int iMin;
        int i8;
        zzapw zzapwVar2 = zzapwVar;
        String str = (String) map.get("action");
        if (str == null) {
            zzane.i("Action missing from video GMSG.");
            return;
        }
        if (zzane.b(3)) {
            JSONObject jSONObject = new JSONObject(map);
            jSONObject.remove("google.afma.Notify_dt");
            String string = jSONObject.toString();
            StringBuilder sb = new StringBuilder(str.length() + 13 + String.valueOf(string).length());
            sb.append("Video GMSG: ");
            sb.append(str);
            sb.append(" ");
            sb.append(string);
            zzane.f(sb.toString());
        }
        if ("background".equals(str)) {
            String str2 = (String) map.get("color");
            if (TextUtils.isEmpty(str2)) {
                zzane.i("Color parameter missing from color video GMSG.");
                return;
            }
            try {
                zzapwVar2.setBackgroundColor(Color.parseColor(str2));
                return;
            } catch (IllegalArgumentException unused) {
                zzane.i("Invalid color parameter in video GMSG.");
                return;
            }
        }
        if ("decoderProps".equals(str)) {
            String str3 = (String) map.get("mimeTypes");
            if (str3 == null) {
                zzane.i("No MIME types specified for decoder properties inspection.");
                zzapi.q(zzapwVar2, "missingMimeTypes");
                return;
            }
            if (Build.VERSION.SDK_INT < 16) {
                zzane.i("Video decoder properties available on API versions >= 16.");
                zzapi.q(zzapwVar2, "deficientApiVersion");
                return;
            }
            HashMap map2 = new HashMap();
            for (String str4 : str3.split(",")) {
                map2.put(str4, zzams.b(str4.trim()));
            }
            zzapi.r(zzapwVar2, map2);
            return;
        }
        zzapn zzapnVarX0 = zzapwVar2.x0();
        if (zzapnVarX0 == null) {
            zzane.i("Could not get underlay container for a video GMSG.");
            return;
        }
        boolean zEquals = "new".equals(str);
        boolean zEquals2 = "position".equals(str);
        if (zEquals || zEquals2) {
            Context context = zzapwVar2.getContext();
            int iA = a(context, map, "x", 0);
            int iA2 = a(context, map, "y", 0);
            int iA3 = a(context, map, "w", -1);
            int iA4 = a(context, map, "h", -1);
            if (((Boolean) zzkb.g().c(zznk.f9446a3)).booleanValue()) {
                iA3 = Math.min(iA3, zzapwVar2.z0() - iA);
                iMin = Math.min(iA4, zzapwVar2.A0() - iA2);
            } else {
                iMin = iA4;
            }
            try {
                i8 = Integer.parseInt((String) map.get("player"));
            } catch (NumberFormatException unused2) {
                i8 = 0;
            }
            boolean z8 = Boolean.parseBoolean((String) map.get("spherical"));
            if (!zEquals || zzapnVarX0.e() != null) {
                zzapnVarX0.d(iA, iA2, iA3, iMin);
                return;
            }
            zzapnVarX0.c(iA, iA2, iA3, iMin, i8, z8, new zzapv((String) map.get("flags")));
            zzapi zzapiVarE = zzapnVarX0.e();
            if (zzapiVarE != null) {
                b(zzapiVarE, map);
                return;
            }
            return;
        }
        zzapi zzapiVarE2 = zzapnVarX0.e();
        if (zzapiVarE2 == null) {
            zzapi.p(zzapwVar2);
            return;
        }
        if ("click".equals(str)) {
            Context context2 = zzapwVar2.getContext();
            int iA5 = a(context2, map, "x", 0);
            int iA6 = a(context2, map, "y", 0);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, iA5, iA6, 0);
            zzapiVarE2.v(motionEventObtain);
            motionEventObtain.recycle();
            return;
        }
        if ("currentTime".equals(str)) {
            String str5 = (String) map.get("time");
            if (str5 == null) {
                zzane.i("Time parameter missing from currentTime video GMSG.");
                return;
            }
            try {
                zzapiVarE2.m((int) (Float.parseFloat(str5) * 1000.0f));
                return;
            } catch (NumberFormatException unused3) {
                zzane.i(str5.length() != 0 ? "Could not parse time parameter from currentTime video GMSG: ".concat(str5) : new String("Could not parse time parameter from currentTime video GMSG: "));
                return;
            }
        }
        if ("hide".equals(str)) {
            zzapiVarE2.setVisibility(4);
            return;
        }
        if ("load".equals(str)) {
            zzapiVarE2.w();
            return;
        }
        if ("loadControl".equals(str)) {
            b(zzapiVarE2, map);
            return;
        }
        if ("muted".equals(str)) {
            if (Boolean.parseBoolean((String) map.get("muted"))) {
                zzapiVarE2.x();
                return;
            } else {
                zzapiVarE2.y();
                return;
            }
        }
        if ("pause".equals(str)) {
            zzapiVarE2.k();
            return;
        }
        if ("play".equals(str)) {
            zzapiVarE2.l();
            return;
        }
        if ("show".equals(str)) {
            zzapiVarE2.setVisibility(0);
            return;
        }
        if ("src".equals(str)) {
            zzapiVarE2.u((String) map.get("src"));
            return;
        }
        if ("touchMove".equals(str)) {
            Context context3 = zzapwVar2.getContext();
            zzapiVarE2.n(a(context3, map, "dx", 0), a(context3, map, "dy", 0));
            if (this.f8269a) {
                return;
            }
            zzapwVar2.B0();
            this.f8269a = true;
            return;
        }
        if (!"volume".equals(str)) {
            if ("watermark".equals(str)) {
                zzapiVarE2.z();
                return;
            } else {
                zzane.i(str.length() != 0 ? "Unknown video action: ".concat(str) : new String("Unknown video action: "));
                return;
            }
        }
        String str6 = (String) map.get("volume");
        if (str6 == null) {
            zzane.i("Level parameter missing from volume video GMSG.");
            return;
        }
        try {
            zzapiVarE2.setVolume(Float.parseFloat(str6));
        } catch (NumberFormatException unused4) {
            zzane.i(str6.length() != 0 ? "Could not parse volume parameter from volume video GMSG: ".concat(str6) : new String("Could not parse volume parameter from volume video GMSG: "));
        }
    }
}

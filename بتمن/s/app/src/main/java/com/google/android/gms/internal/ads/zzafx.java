package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.zzbv;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzafx {
    private zzael B;
    private String D;
    private List<String> E;
    private boolean F;
    private String G;
    private zzaiq H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private String M;
    private final zzaef N;

    /* renamed from: a, reason: collision with root package name */
    private String f7729a;

    /* renamed from: b, reason: collision with root package name */
    private String f7730b;

    /* renamed from: c, reason: collision with root package name */
    private String f7731c;

    /* renamed from: d, reason: collision with root package name */
    private List<String> f7732d;

    /* renamed from: e, reason: collision with root package name */
    private String f7733e;

    /* renamed from: f, reason: collision with root package name */
    private String f7734f;

    /* renamed from: g, reason: collision with root package name */
    private String f7735g;

    /* renamed from: h, reason: collision with root package name */
    private List<String> f7736h;

    /* renamed from: i, reason: collision with root package name */
    private List<String> f7737i;

    /* renamed from: m, reason: collision with root package name */
    private List<String> f7741m;

    /* renamed from: x, reason: collision with root package name */
    private zzaig f7752x;

    /* renamed from: y, reason: collision with root package name */
    private List<String> f7753y;

    /* renamed from: z, reason: collision with root package name */
    private List<String> f7754z;

    /* renamed from: j, reason: collision with root package name */
    private long f7738j = -1;

    /* renamed from: k, reason: collision with root package name */
    private boolean f7739k = false;

    /* renamed from: l, reason: collision with root package name */
    private final long f7740l = -1;

    /* renamed from: n, reason: collision with root package name */
    private long f7742n = -1;

    /* renamed from: o, reason: collision with root package name */
    private int f7743o = -1;

    /* renamed from: p, reason: collision with root package name */
    private boolean f7744p = false;

    /* renamed from: q, reason: collision with root package name */
    private boolean f7745q = false;

    /* renamed from: r, reason: collision with root package name */
    private boolean f7746r = false;

    /* renamed from: s, reason: collision with root package name */
    private boolean f7747s = true;

    /* renamed from: t, reason: collision with root package name */
    private boolean f7748t = true;

    /* renamed from: u, reason: collision with root package name */
    private String f7749u = "";

    /* renamed from: v, reason: collision with root package name */
    private boolean f7750v = false;

    /* renamed from: w, reason: collision with root package name */
    private boolean f7751w = false;
    private boolean A = false;
    private boolean C = false;

    public zzafx(zzaef zzaefVar, String str) {
        this.f7730b = str;
        this.N = zzaefVar;
    }

    private static String b(Map<String, List<String>> map, String str) {
        List<String> list = map.get(str);
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    private static long d(Map<String, List<String>> map, String str) {
        List<String> list = map.get(str);
        if (list == null || list.isEmpty()) {
            return -1L;
        }
        String str2 = list.get(0);
        try {
            return (long) (Float.parseFloat(str2) * 1000.0f);
        } catch (NumberFormatException unused) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 36 + String.valueOf(str2).length());
            sb.append("Could not parse float from ");
            sb.append(str);
            sb.append(" header: ");
            sb.append(str2);
            zzane.i(sb.toString());
            return -1L;
        }
    }

    private static List<String> e(Map<String, List<String>> map, String str) {
        String str2;
        List<String> list = map.get(str);
        if (list == null || list.isEmpty() || (str2 = list.get(0)) == null) {
            return null;
        }
        return Arrays.asList(str2.trim().split("\\s+"));
    }

    private static boolean f(Map<String, List<String>> map, String str) {
        List<String> list = map.get(str);
        if (list == null || list.isEmpty()) {
            return false;
        }
        return Boolean.valueOf(list.get(0)).booleanValue();
    }

    public final zzaej a(long j8, boolean z8) {
        String str;
        int i8;
        zzaef zzaefVar = this.N;
        String str2 = this.f7730b;
        String str3 = this.f7731c;
        List<String> list = this.f7732d;
        List<String> list2 = this.f7736h;
        long j9 = this.f7738j;
        boolean z9 = this.f7739k;
        List<String> list3 = this.f7741m;
        long j10 = this.f7742n;
        int i9 = this.f7743o;
        String str4 = this.f7729a;
        String str5 = this.f7734f;
        String str6 = this.f7735g;
        boolean z10 = this.f7744p;
        boolean z11 = this.f7745q;
        boolean z12 = this.f7746r;
        boolean z13 = this.f7747s;
        String str7 = this.f7749u;
        boolean z14 = this.f7750v;
        boolean z15 = this.f7751w;
        zzaig zzaigVar = this.f7752x;
        List<String> list4 = this.f7753y;
        List<String> list5 = this.f7754z;
        boolean z16 = this.A;
        zzael zzaelVar = this.B;
        boolean z17 = this.C;
        String str8 = this.D;
        List<String> list6 = this.E;
        boolean z18 = this.F;
        String str9 = this.G;
        zzaiq zzaiqVar = this.H;
        String str10 = this.f7733e;
        boolean z19 = this.f7748t;
        boolean z20 = this.I;
        boolean z21 = this.J;
        if (z8) {
            str = str4;
            i8 = 2;
        } else {
            str = str4;
            i8 = 1;
        }
        return new zzaej(zzaefVar, str2, str3, list, list2, j9, z9, -1L, list3, j10, i9, str, j8, str5, str6, z10, z11, z12, z13, false, str7, z14, z15, zzaigVar, list4, list5, z16, zzaelVar, z17, str8, list6, z18, str9, zzaiqVar, str10, z19, z20, z21, i8, this.K, this.f7737i, this.L, this.M);
    }

    public final void c(String str, Map<String, List<String>> map, String str2) {
        this.f7731c = str2;
        g(map);
    }

    public final void g(Map<String, List<String>> map) {
        int iQ;
        this.f7729a = b(map, "X-Afma-Ad-Size");
        this.G = b(map, "X-Afma-Ad-Slot-Size");
        List<String> listE = e(map, "X-Afma-Click-Tracking-Urls");
        if (listE != null) {
            this.f7732d = listE;
        }
        this.f7733e = b(map, "X-Afma-Debug-Signals");
        List<String> list = map.get("X-Afma-Debug-Dialog");
        if (list != null && !list.isEmpty()) {
            this.f7734f = list.get(0);
        }
        List<String> listE2 = e(map, "X-Afma-Tracking-Urls");
        if (listE2 != null) {
            this.f7736h = listE2;
        }
        List<String> listE3 = e(map, "X-Afma-Downloaded-Impression-Urls");
        if (listE3 != null) {
            this.f7737i = listE3;
        }
        long jD = d(map, "X-Afma-Interstitial-Timeout");
        if (jD != -1) {
            this.f7738j = jD;
        }
        this.f7739k |= f(map, "X-Afma-Mediation");
        List<String> listE4 = e(map, "X-Afma-Manual-Tracking-Urls");
        if (listE4 != null) {
            this.f7741m = listE4;
        }
        long jD2 = d(map, "X-Afma-Refresh-Rate");
        if (jD2 != -1) {
            this.f7742n = jD2;
        }
        List<String> list2 = map.get("X-Afma-Orientation");
        if (list2 != null && !list2.isEmpty()) {
            String str = list2.get(0);
            if ("portrait".equalsIgnoreCase(str)) {
                iQ = zzbv.h().r();
            } else if ("landscape".equalsIgnoreCase(str)) {
                iQ = zzbv.h().q();
            }
            this.f7743o = iQ;
        }
        this.f7735g = b(map, "X-Afma-ActiveView");
        List<String> list3 = map.get("X-Afma-Use-HTTPS");
        if (list3 != null && !list3.isEmpty()) {
            this.f7746r = Boolean.valueOf(list3.get(0)).booleanValue();
        }
        this.f7744p |= f(map, "X-Afma-Custom-Rendering-Allowed");
        this.f7745q = "native".equals(b(map, "X-Afma-Ad-Format"));
        List<String> list4 = map.get("X-Afma-Content-Url-Opted-Out");
        if (list4 != null && !list4.isEmpty()) {
            this.f7747s = Boolean.valueOf(list4.get(0)).booleanValue();
        }
        List<String> list5 = map.get("X-Afma-Content-Vertical-Opted-Out");
        if (list5 != null && !list5.isEmpty()) {
            this.f7748t = Boolean.valueOf(list5.get(0)).booleanValue();
        }
        List<String> list6 = map.get("X-Afma-Gws-Query-Id");
        if (list6 != null && !list6.isEmpty()) {
            this.f7749u = list6.get(0);
        }
        String strB = b(map, "X-Afma-Fluid");
        if (strB != null && strB.equals("height")) {
            this.f7750v = true;
        }
        this.f7751w = "native_express".equals(b(map, "X-Afma-Ad-Format"));
        this.f7752x = zzaig.t(b(map, "X-Afma-Rewards"));
        if (this.f7753y == null) {
            this.f7753y = e(map, "X-Afma-Reward-Video-Start-Urls");
        }
        if (this.f7754z == null) {
            this.f7754z = e(map, "X-Afma-Reward-Video-Complete-Urls");
        }
        this.A |= f(map, "X-Afma-Use-Displayed-Impression");
        this.C |= f(map, "X-Afma-Auto-Collect-Location");
        this.D = b(map, "Set-Cookie");
        String strB2 = b(map, "X-Afma-Auto-Protection-Configuration");
        if (strB2 == null || TextUtils.isEmpty(strB2)) {
            Uri.Builder builderBuildUpon = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204").buildUpon();
            builderBuildUpon.appendQueryParameter("id", "gmob-apps-blocked-navigation");
            if (!TextUtils.isEmpty(this.f7734f)) {
                builderBuildUpon.appendQueryParameter("debugDialog", this.f7734f);
            }
            boolean zBooleanValue = ((Boolean) zzkb.g().c(zznk.f9514m)).booleanValue();
            String string = builderBuildUpon.toString();
            StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 31);
            sb.append(string);
            sb.append("&navigationURL={NAVIGATION_URL}");
            this.B = new zzael(zBooleanValue, Arrays.asList(sb.toString()));
        } else {
            try {
                this.B = zzael.r(new JSONObject(strB2));
            } catch (JSONException e8) {
                zzane.e("Error parsing configuration JSON", e8);
                this.B = new zzael();
            }
        }
        List<String> listE5 = e(map, "X-Afma-Remote-Ping-Urls");
        if (listE5 != null) {
            this.E = listE5;
        }
        String strB3 = b(map, "X-Afma-Safe-Browsing");
        if (!TextUtils.isEmpty(strB3)) {
            try {
                this.H = zzaiq.r(new JSONObject(strB3));
            } catch (JSONException e9) {
                zzane.e("Error parsing safe browsing header", e9);
            }
        }
        this.F |= f(map, "X-Afma-Render-In-Browser");
        String strB4 = b(map, "X-Afma-Pool");
        if (!TextUtils.isEmpty(strB4)) {
            try {
                this.I = new JSONObject(strB4).getBoolean("never_pool");
            } catch (JSONException e10) {
                zzane.e("Error parsing interstitial pool header", e10);
            }
        }
        this.J = f(map, "X-Afma-Custom-Close-Blocked");
        this.K = f(map, "X-Afma-Enable-Omid");
        this.L = f(map, "X-Afma-Disable-Closable-Area");
        this.M = b(map, "X-Afma-Omid-Settings");
    }
}

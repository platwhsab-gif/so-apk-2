package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Parcel;
import android.util.Base64;
import com.google.android.gms.ads.internal.zzbv;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@zzadh
/* loaded from: classes.dex */
public final class zztw {

    /* renamed from: a, reason: collision with root package name */
    private final Map<gj, hj> f9839a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final LinkedList<gj> f9840b = new LinkedList<>();

    /* renamed from: c, reason: collision with root package name */
    private zzss f9841c;

    private static void c(String str, gj gjVar) {
        if (zzane.b(2)) {
            zzakb.l(String.format(str, gjVar));
        }
    }

    private static String[] d(String str) {
        try {
            String[] strArrSplit = str.split("\u0000");
            for (int i8 = 0; i8 < strArrSplit.length; i8++) {
                strArrSplit[i8] = new String(Base64.decode(strArrSplit[i8], 0), "UTF-8");
            }
            return strArrSplit;
        } catch (UnsupportedEncodingException unused) {
            return new String[0];
        }
    }

    private static boolean e(String str) {
        try {
            return Pattern.matches((String) zzkb.g().c(zznk.F1), str);
        } catch (RuntimeException e8) {
            zzbv.j().g(e8, "InterstitialAdPool.isExcludedAdUnit");
            return false;
        }
    }

    @VisibleForTesting
    private static String f(String str) {
        try {
            Matcher matcher = Pattern.compile("([^/]+/[0-9]+).*").matcher(str);
            return matcher.matches() ? matcher.group(1) : str;
        } catch (RuntimeException unused) {
            return str;
        }
    }

    private static void g(Bundle bundle, String str) {
        while (true) {
            String[] strArrSplit = str.split("/", 2);
            if (strArrSplit.length == 0) {
                return;
            }
            String str2 = strArrSplit[0];
            if (strArrSplit.length == 1) {
                bundle.remove(str2);
                return;
            }
            bundle = bundle.getBundle(str2);
            if (bundle == null) {
                return;
            } else {
                str = strArrSplit[1];
            }
        }
    }

    static Set<String> i(zzjj zzjjVar) {
        HashSet hashSet = new HashSet();
        hashSet.addAll(zzjjVar.f9281i.keySet());
        Bundle bundle = zzjjVar.f9291s.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        if (bundle != null) {
            hashSet.addAll(bundle.keySet());
        }
        return hashSet;
    }

    static zzjj j(zzjj zzjjVar) {
        zzjj zzjjVarL = l(zzjjVar);
        Bundle bundle = zzjjVarL.f9291s.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        if (bundle != null) {
            bundle.putBoolean("_skipMediation", true);
        }
        zzjjVarL.f9281i.putBoolean("_skipMediation", true);
        return zzjjVarL;
    }

    @VisibleForTesting
    private static zzjj k(zzjj zzjjVar) {
        zzjj zzjjVarL = l(zzjjVar);
        for (String str : ((String) zzkb.g().c(zznk.B1)).split(",")) {
            g(zzjjVarL.f9291s, str);
            if (str.startsWith("com.google.ads.mediation.admob.AdMobAdapter/")) {
                g(zzjjVarL.f9281i, str.replaceFirst("com.google.ads.mediation.admob.AdMobAdapter/", ""));
            }
        }
        return zzjjVarL;
    }

    @VisibleForTesting
    private static zzjj l(zzjj zzjjVar) {
        Parcel parcelObtain = Parcel.obtain();
        zzjjVar.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        zzjj zzjjVarCreateFromParcel = zzjj.CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return ((Boolean) zzkb.g().c(zznk.f9528o1)).booleanValue() ? zzjjVarCreateFromParcel.r() : zzjjVarCreateFromParcel;
    }

    private final String n() {
        try {
            StringBuilder sb = new StringBuilder();
            Iterator<gj> it = this.f9840b.iterator();
            while (it.hasNext()) {
                sb.append(Base64.encodeToString(it.next().toString().getBytes("UTF-8"), 0));
                if (it.hasNext()) {
                    sb.append("\u0000");
                }
            }
            return sb.toString();
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    final ij a(zzjj zzjjVar, String str) {
        if (e(str)) {
            return null;
        }
        int i8 = new zzagb(this.f9841c.a()).f().f7779n;
        zzjj zzjjVarK = k(zzjjVar);
        String strF = f(str);
        gj gjVar = new gj(zzjjVarK, strF, i8);
        hj hjVar = this.f9839a.get(gjVar);
        if (hjVar == null) {
            c("Interstitial pool created at %s.", gjVar);
            hjVar = new hj(zzjjVarK, strF, i8);
            this.f9839a.put(gjVar, hjVar);
        }
        this.f9840b.remove(gjVar);
        this.f9840b.add(gjVar);
        hjVar.l();
        while (this.f9840b.size() > ((Integer) zzkb.g().c(zznk.C1)).intValue()) {
            gj gjVarRemove = this.f9840b.remove();
            hj hjVar2 = this.f9839a.get(gjVarRemove);
            c("Evicting interstitial queue for %s.", gjVarRemove);
            while (hjVar2.c() > 0) {
                ij ijVarH = hjVar2.h(null);
                if (ijVarH.f6744e) {
                    zzua.a().c();
                }
                ijVarH.f6740a.d8();
            }
            this.f9839a.remove(gjVarRemove);
        }
        while (hjVar.c() > 0) {
            ij ijVarH2 = hjVar.h(zzjjVarK);
            if (ijVarH2.f6744e) {
                if (zzbv.m().b() - ijVarH2.f6743d > ((Integer) zzkb.g().c(zznk.E1)).intValue() * 1000) {
                    c("Expired interstitial at %s.", gjVar);
                    zzua.a().b();
                }
            }
            String str2 = ijVarH2.f6741b != null ? " (inline) " : " ";
            StringBuilder sb = new StringBuilder(str2.length() + 34);
            sb.append("Pooled interstitial");
            sb.append(str2);
            sb.append("returned at %s.");
            c(sb.toString(), gjVar);
            return ijVarH2;
        }
        return null;
    }

    final void b(zzss zzssVar) {
        if (this.f9841c == null) {
            zzss zzssVarD = zzssVar.d();
            this.f9841c = zzssVarD;
            if (zzssVarD != null) {
                SharedPreferences sharedPreferences = zzssVarD.a().getSharedPreferences("com.google.android.gms.ads.internal.interstitial.InterstitialAdPool", 0);
                while (this.f9840b.size() > 0) {
                    gj gjVarRemove = this.f9840b.remove();
                    hj hjVar = this.f9839a.get(gjVarRemove);
                    c("Flushing interstitial queue for %s.", gjVarRemove);
                    while (hjVar.c() > 0) {
                        hjVar.h(null).f6740a.d8();
                    }
                    this.f9839a.remove(gjVarRemove);
                }
                try {
                    HashMap map = new HashMap();
                    for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                        if (!entry.getKey().equals("PoolKeys")) {
                            jj jjVarA = jj.a((String) entry.getValue());
                            gj gjVar = new gj(jjVarA.f6790a, jjVarA.f6791b, jjVarA.f6792c);
                            if (!this.f9839a.containsKey(gjVar)) {
                                this.f9839a.put(gjVar, new hj(jjVarA.f6790a, jjVarA.f6791b, jjVarA.f6792c));
                                map.put(gjVar.toString(), gjVar);
                                c("Restored interstitial queue for %s.", gjVar);
                            }
                        }
                    }
                    for (String str : d(sharedPreferences.getString("PoolKeys", ""))) {
                        gj gjVar2 = (gj) map.get(str);
                        if (this.f9839a.containsKey(gjVar2)) {
                            this.f9840b.add(gjVar2);
                        }
                    }
                } catch (IOException | RuntimeException e8) {
                    zzbv.j().g(e8, "InterstitialAdPool.restore");
                    zzane.e("Malformed preferences value for InterstitialAdPool.", e8);
                    this.f9839a.clear();
                    this.f9840b.clear();
                }
            }
        }
    }

    final void h(zzjj zzjjVar, String str) {
        zzss zzssVar = this.f9841c;
        if (zzssVar == null) {
            return;
        }
        int i8 = new zzagb(zzssVar.a()).f().f7779n;
        zzjj zzjjVarK = k(zzjjVar);
        String strF = f(str);
        gj gjVar = new gj(zzjjVarK, strF, i8);
        hj hjVar = this.f9839a.get(gjVar);
        if (hjVar == null) {
            c("Interstitial pool created at %s.", gjVar);
            hjVar = new hj(zzjjVarK, strF, i8);
            this.f9839a.put(gjVar, hjVar);
        }
        hjVar.e(this.f9841c, zzjjVar);
        hjVar.l();
        c("Inline entry added to the queue at %s.", gjVar);
    }

    final void m() {
        int iC;
        int iJ;
        if (this.f9841c == null) {
            return;
        }
        for (Map.Entry<gj, hj> entry : this.f9839a.entrySet()) {
            gj key = entry.getKey();
            hj value = entry.getValue();
            if (zzane.b(2) && (iJ = value.j()) < (iC = value.c())) {
                zzakb.l(String.format("Loading %s/%s pooled interstitials for %s.", Integer.valueOf(iC - iJ), Integer.valueOf(iC), key));
            }
            int iK = value.k() + 0;
            while (value.c() < ((Integer) zzkb.g().c(zznk.D1)).intValue()) {
                c("Pooling and loading one new interstitial for %s.", key);
                if (value.g(this.f9841c)) {
                    iK++;
                }
            }
            zzua.a().k(iK);
        }
        zzss zzssVar = this.f9841c;
        if (zzssVar != null) {
            SharedPreferences.Editor editorEdit = zzssVar.a().getSharedPreferences("com.google.android.gms.ads.internal.interstitial.InterstitialAdPool", 0).edit();
            editorEdit.clear();
            for (Map.Entry<gj, hj> entry2 : this.f9839a.entrySet()) {
                gj key2 = entry2.getKey();
                hj value2 = entry2.getValue();
                if (value2.m()) {
                    editorEdit.putString(key2.toString(), new jj(value2).b());
                    c("Saved interstitial queue for %s.", key2);
                }
            }
            editorEdit.putString("PoolKeys", n());
            editorEdit.apply();
        }
    }
}

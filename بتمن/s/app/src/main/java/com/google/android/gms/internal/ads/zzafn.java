package com.google.android.gms.internal.ads;

import android.content.Context;
import android.location.Location;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.ads.internal.zzbv;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

@zzadh
/* loaded from: classes.dex */
public final class zzafn extends zzaeo {

    /* renamed from: j, reason: collision with root package name */
    private static final Object f7715j = new Object();

    /* renamed from: k, reason: collision with root package name */
    private static zzafn f7716k;

    /* renamed from: g, reason: collision with root package name */
    private final Context f7717g;

    /* renamed from: h, reason: collision with root package name */
    private final zzafm f7718h;

    /* renamed from: i, reason: collision with root package name */
    private final ScheduledExecutorService f7719i = Executors.newSingleThreadScheduledExecutor();

    private zzafn(Context context, zzafm zzafmVar) {
        this.f7717g = context;
        this.f7718h = zzafmVar;
    }

    private static zzaej m7(Context context, zzafm zzafmVar, zzaef zzaefVar, ScheduledExecutorService scheduledExecutorService) {
        zznx zznxVar;
        boolean z8;
        Future<zzaga> future;
        zzanz<String> zzanzVar;
        zzanz zzanzVarA;
        Bundle bundle;
        char c8;
        String string;
        zzane.f("Starting ad request from service using: google.afma.request.getAdDictionary");
        zznx zznxVar2 = new zznx(((Boolean) zzkb.g().c(zznk.f9485h0)).booleanValue(), "load_ad", zzaefVar.f7589j.f9315g);
        if (zzaefVar.f7583g > 10) {
            long j8 = zzaefVar.G;
            if (j8 != -1) {
                zznxVar2.b(zznxVar2.e(j8), "cts");
            }
        }
        zznv zznvVarG = zznxVar2.g();
        zzanz<Bundle> zzanzVarA2 = zzafmVar.f7711i.a(context);
        zzna<Long> zznaVar = zznk.F3;
        long jLongValue = ((Long) zzkb.g().c(zznaVar)).longValue();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        zzanz zzanzVarA3 = zzano.a(zzanzVarA2, jLongValue, timeUnit, scheduledExecutorService);
        zzanz zzanzVarA4 = zzano.a(zzafmVar.f7710h.a(context), ((Long) zzkb.g().c(zznk.f9487h2)).longValue(), timeUnit, scheduledExecutorService);
        zzanz<String> zzanzVarA5 = zzafmVar.f7705c.a(zzaefVar.f7592m.packageName);
        zzanz<String> zzanzVarB = zzafmVar.f7705c.b(zzaefVar.f7592m.packageName);
        zzanz<String> zzanzVarA6 = zzafmVar.f7712j.a(zzaefVar.f7593n, zzaefVar.f7592m);
        Future<zzaga> futureB = zzbv.q().b(context);
        zzanz<Location> zzanzVarM = zzano.m(null);
        Bundle bundle2 = zzaefVar.f7587i.f9281i;
        if (bundle2 == null || bundle2.getString("_ad") == null) {
            zznxVar = zznxVar2;
            z8 = false;
        } else {
            zznxVar = zznxVar2;
            z8 = true;
        }
        if (zzaefVar.M && !z8) {
            zzanzVarM = zzafmVar.f7708f.a(zzaefVar.f7591l);
        }
        zzanz zzanzVarA7 = zzano.a(zzanzVarM, ((Long) zzkb.g().c(zznk.f9530o3)).longValue(), timeUnit, scheduledExecutorService);
        m4 m4VarM = zzano.m(null);
        if (((Boolean) zzkb.g().c(zznk.f9498j1)).booleanValue()) {
            future = futureB;
            zzanzVar = zzanzVarB;
            zzanzVarA = zzano.a(zzafmVar.f7712j.b(context), ((Long) zzkb.g().c(zznk.f9504k1)).longValue(), timeUnit, scheduledExecutorService);
        } else {
            future = futureB;
            zzanzVar = zzanzVarB;
            zzanzVarA = m4VarM;
        }
        if (zzaefVar.f7583g < 4 || (bundle = zzaefVar.f7600u) == null) {
            bundle = null;
        }
        zzanz<String> zzanzVar2 = zzanzVar;
        ((Boolean) zzkb.g().c(zznk.f9581x0)).booleanValue();
        zzbv.f();
        if (zzakk.d0(context, "android.permission.ACCESS_NETWORK_STATE") && ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo() == null) {
            zzane.f("Device is offline.");
        }
        String string2 = zzaefVar.f7583g >= 7 ? zzaefVar.B : UUID.randomUUID().toString();
        new zzaft(context, string2, zzaefVar.f7591l.packageName);
        Bundle bundle3 = zzaefVar.f7587i.f9281i;
        if (bundle3 != null && (string = bundle3.getString("_ad")) != null) {
            return zzafs.a(context, zzaefVar, string);
        }
        List<String> listA = zzafmVar.f7706d.a(zzaefVar.C);
        Bundle bundle4 = (Bundle) zzano.f(zzanzVarA3, null, ((Long) zzkb.g().c(zznaVar)).longValue(), timeUnit);
        zzagk zzagkVar = (zzagk) zzano.e(zzanzVarA4, null);
        Location location = (Location) zzano.e(zzanzVarA7, null);
        AdvertisingIdClient.Info info = (AdvertisingIdClient.Info) zzano.e(zzanzVarA, null);
        String str = (String) zzano.e(zzanzVarA6, null);
        String str2 = (String) zzano.e(zzanzVarA5, null);
        String str3 = (String) zzano.e(zzanzVar2, null);
        zzaga zzagaVar = (zzaga) zzano.e(future, null);
        if (zzagaVar == null) {
            zzane.i("Error fetching device info. This is not recoverable.");
            return new zzaej(0);
        }
        zzafl zzaflVar = new zzafl();
        zzaflVar.f7699j = zzaefVar;
        zzaflVar.f7700k = zzagaVar;
        zzaflVar.f7694e = zzagkVar;
        zzaflVar.f7693d = location;
        zzaflVar.f7691b = bundle4;
        zzaflVar.f7697h = str;
        zzaflVar.f7698i = info;
        if (listA == null) {
            zzaflVar.f7692c.clear();
        }
        zzaflVar.f7692c = listA;
        zzaflVar.f7690a = bundle;
        zzaflVar.f7695f = str2;
        zzaflVar.f7696g = str3;
        zzaflVar.f7701l = zzafmVar.f7704b.a(context);
        zzaflVar.f7702m = zzafmVar.f7713k;
        JSONObject jSONObjectC = zzafs.c(context, zzaflVar);
        if (jSONObjectC == null) {
            return new zzaej(0);
        }
        if (zzaefVar.f7583g < 7) {
            try {
                jSONObjectC.put("request_id", string2);
            } catch (JSONException unused) {
            }
        }
        zznx zznxVar3 = zznxVar;
        zznxVar3.b(zznvVarG, "arc");
        zznxVar3.g();
        zzanz zzanzVarA8 = zzano.a(zzano.b(zzafmVar.f7714l.b().a(jSONObjectC), g1.f6635a, scheduledExecutorService), 10L, TimeUnit.SECONDS, scheduledExecutorService);
        zzanz<Void> zzanzVarA9 = zzafmVar.f7707e.a();
        if (zzanzVarA9 != null) {
            zzanm.a(zzanzVarA9, "AdRequestServiceImpl.loadAd.flags");
        }
        zzafz zzafzVar = (zzafz) zzano.e(zzanzVarA8, null);
        if (zzafzVar == null) {
            return new zzaej(0);
        }
        if (zzafzVar.a() != -2) {
            return new zzaej(zzafzVar.a());
        }
        zznxVar3.j();
        zzaej zzaejVarA = !TextUtils.isEmpty(zzafzVar.l()) ? zzafs.a(context, zzaefVar, zzafzVar.l()) : null;
        if (zzaejVarA == null && !TextUtils.isEmpty(zzafzVar.c())) {
            zzaejVarA = n7(zzaefVar, context, zzaefVar.f7596q.f8152g, zzafzVar.c(), str2, str3, zzafzVar, zznxVar3, zzafmVar);
        }
        if (zzaejVarA == null) {
            c8 = 0;
            zzaejVarA = new zzaej(0);
        } else {
            c8 = 0;
        }
        String[] strArr = new String[1];
        strArr[c8] = "tts";
        zznxVar3.b(zznvVarG, strArr);
        zzaejVarA.F = zznxVar3.h();
        return zzaejVarA;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008a A[Catch: all -> 0x01c6, TryCatch #2 {all -> 0x01c6, blocks: (B:14:0x004f, B:16:0x0060, B:18:0x0066, B:20:0x0070, B:22:0x0076, B:25:0x0082, B:27:0x008a, B:28:0x0094, B:30:0x009f, B:33:0x00ba, B:41:0x00c8, B:44:0x00e5, B:47:0x00f9, B:49:0x0107, B:50:0x0112, B:59:0x012a, B:60:0x012d, B:61:0x012e, B:65:0x013c, B:67:0x0148, B:72:0x015e, B:74:0x0177, B:79:0x018d, B:85:0x01a1, B:38:0x00c3, B:39:0x00c6), top: B:106:0x004f, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009f A[Catch: all -> 0x01c6, TRY_LEAVE, TryCatch #2 {all -> 0x01c6, blocks: (B:14:0x004f, B:16:0x0060, B:18:0x0066, B:20:0x0070, B:22:0x0076, B:25:0x0082, B:27:0x008a, B:28:0x0094, B:30:0x009f, B:33:0x00ba, B:41:0x00c8, B:44:0x00e5, B:47:0x00f9, B:49:0x0107, B:50:0x0112, B:59:0x012a, B:60:0x012d, B:61:0x012e, B:65:0x013c, B:67:0x0148, B:72:0x015e, B:74:0x0177, B:79:0x018d, B:85:0x01a1, B:38:0x00c3, B:39:0x00c6), top: B:106:0x004f, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.internal.ads.zzaej n7(com.google.android.gms.internal.ads.zzaef r17, android.content.Context r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, com.google.android.gms.internal.ads.zzafz r23, com.google.android.gms.internal.ads.zznx r24, com.google.android.gms.internal.ads.zzafm r25) {
        /*
            Method dump skipped, instructions count: 503
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzafn.n7(com.google.android.gms.internal.ads.zzaef, android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.google.android.gms.internal.ads.zzafz, com.google.android.gms.internal.ads.zznx, com.google.android.gms.internal.ads.zzafm):com.google.android.gms.internal.ads.zzaej");
    }

    public static zzafn o7(Context context, zzafm zzafmVar) {
        zzafn zzafnVar;
        synchronized (f7715j) {
            if (f7716k == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                zznk.a(context);
                f7716k = new zzafn(context, zzafmVar);
                if (context.getApplicationContext() != null) {
                    zzbv.f().A(context);
                }
                zzajz.a(context);
            }
            zzafnVar = f7716k;
        }
        return zzafnVar;
    }

    private static void p7(String str, Map<String, List<String>> map, String str2, int i8) {
        if (zzane.b(2)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 39);
            sb.append("Http Response: {\n  URL:\n    ");
            sb.append(str);
            sb.append("\n  Headers:");
            zzakb.l(sb.toString());
            if (map != null) {
                for (String str3 : map.keySet()) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 5);
                    sb2.append("    ");
                    sb2.append(str3);
                    sb2.append(":");
                    zzakb.l(sb2.toString());
                    Iterator<String> it = map.get(str3).iterator();
                    while (it.hasNext()) {
                        String strValueOf = String.valueOf(it.next());
                        zzakb.l(strValueOf.length() != 0 ? "      ".concat(strValueOf) : new String("      "));
                    }
                }
            }
            zzakb.l("  Body:");
            if (str2 != null) {
                int i9 = 0;
                while (i9 < Math.min(str2.length(), 100000)) {
                    int i10 = i9 + 1000;
                    zzakb.l(str2.substring(i9, Math.min(str2.length(), i10)));
                    i9 = i10;
                }
            } else {
                zzakb.l("    null");
            }
            StringBuilder sb3 = new StringBuilder(34);
            sb3.append("  Response Code:\n    ");
            sb3.append(i8);
            sb3.append("\n}");
            zzakb.l(sb3.toString());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaen
    public final void L6(zzaey zzaeyVar, zzaet zzaetVar) {
        zzakb.l("Nonagon code path entered in octagon");
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.ads.zzaen
    public final void g6(zzaey zzaeyVar, zzaet zzaetVar) {
        zzakb.l("Nonagon code path entered in octagon");
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.ads.zzaen
    public final void j4(zzaef zzaefVar, zzaeq zzaeqVar) {
        zzbv.j().o(this.f7717g, zzaefVar.f7596q);
        zzanz<?> zzanzVarB = zzaki.b(new h1(this, zzaefVar, zzaeqVar));
        zzbv.u().b();
        zzbv.u().a().postDelayed(new i1(this, zzanzVarB), 60000L);
    }

    @Override // com.google.android.gms.internal.ads.zzaen
    public final zzaej w3(zzaef zzaefVar) {
        return m7(this.f7717g, this.f7718h, zzaefVar, this.f7719i);
    }
}

package o3;

import android.content.Context;
import android.location.Location;
import android.net.wifi.WifiInfo;
import com.pushpole.sdk.Constants;
import g4.f;

/* loaded from: classes.dex */
public final class h implements n3.a {

    /* renamed from: a, reason: collision with root package name */
    private Context f15373a;

    final class a extends b4.b {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ g4.j f15374b;

        a(g4.j jVar) {
            this.f15374b = jVar;
        }

        @Override // b4.b
        public final void b(Context context) {
            new w3.d(context).a(this.f15374b);
        }
    }

    public h(Context context) {
        this.f15373a = context;
    }

    @Override // n3.a
    public final void a(t3.h hVar) {
        com.pushpole.sdk.internal.log.f.m("Floating request downstream message", new Object[0]);
        g4.j jVarB = b();
        g4.d dVar = new g4.d();
        dVar.add(jVarB);
        g4.j jVar = new g4.j();
        jVar.put(Constants.a("\u0087H"), dVar);
        jVar.put(Constants.a("\u0080x\u0086\u0086tzxr|w"), g4.b.b(15));
        b4.e.e(this.f15373a).g(new a(jVar));
    }

    public final g4.j b() {
        synchronized (this) {
            try {
                if ((r3.a.b(this.f15373a).f() || r3.a.b(this.f15373a).g()) && !r3.a.b(this.f15373a).e()) {
                    r3.a.b(this.f15373a).d();
                    wait(5000L);
                }
            } catch (g4.c | InterruptedException unused) {
            }
        }
        Location locationA = null;
        try {
            locationA = r3.a.b(this.f15373a).a();
        } catch (g4.c unused2) {
        }
        g4.j jVar = new g4.j();
        if (locationA != null) {
            jVar.put(Constants.a("\u007ft\u0087"), String.valueOf(locationA.getLatitude()));
            jVar.put(Constants.a("\u007f\u0082\u0081z"), String.valueOf(locationA.getLongitude()));
        } else {
            jVar.put(Constants.a("\u007ft\u0087"), "0");
            jVar.put(Constants.a("\u007f\u0082\u0081z"), "0");
        }
        f.a aVarA = g4.f.a();
        if (aVarA != null) {
            jVar.put(Constants.a("|\u0083"), aVarA.f11804a);
        } else {
            com.pushpole.sdk.internal.log.f.q("Getting public ip info failed", new Object[0]);
        }
        String strD = y3.b.e(this.f15373a).d(Constants.a("\u0080\u0082\u0086\u0087r\u0083\u0085\u0082ur\u0088\u0086x\u0085rtv\u0087|\u0089|\u0087\u008c"), "");
        y3.b.e(this.f15373a).h(Constants.a("\u0080\u0082\u0086\u0087r\u0083\u0085\u0082ur\u0088\u0086x\u0085rtv\u0087|\u0089|\u0087\u008c"));
        String[] strArrSplit = strD.split("_");
        if (strArrSplit.length == 2) {
            jVar.put(Constants.a("\u0088\u0086x\u0085r\u0086\u0087t\u0087\u0088\u0086"), strArrSplit[0]);
            try {
                jVar.n(Constants.a("v\u0082\u0081y"), Integer.valueOf(strArrSplit[1]).intValue());
            } catch (Exception unused3) {
            }
        }
        String strC = "none";
        try {
            strC = g4.f.c(this.f15373a);
        } catch (g4.c unused4) {
        }
        if (Constants.a("\u008a|y|").equals(strC)) {
            jVar.put(Constants.a("\u0087\u008c\u0083x"), Constants.a("\u008a|y|"));
            WifiInfo wifiInfoB = f.b.b(this.f15373a);
            if (wifiInfoB != null) {
                jVar.put(Constants.a("\u0080tv"), wifiInfoB.getBSSID());
                String ssid = wifiInfoB.getSSID();
                if (ssid.startsWith("\"")) {
                    ssid = ssid.substring(1);
                }
                if (ssid.endsWith("\"")) {
                    ssid = ssid.substring(0, ssid.length() - 1);
                }
                jVar.put(Constants.a("\u0086\u0086|w"), ssid);
                jVar.n(Constants.a("\u0086|zr\u007fx\u0089x\u007f"), wifiInfoB.getRssi());
            }
        } else if (!Constants.a("\u0081\u0082\u0081x").equals(strC)) {
            jVar.put(Constants.a("\u0087\u008c\u0083x"), Constants.a("\u0080\u0082u|\u007fx"));
            jVar.put(Constants.a("\u0081x\u0087\u008a\u0082\u0085~"), strC);
        }
        jVar.put(Constants.a("\u0087|\u0080x"), String.valueOf(System.currentTimeMillis()));
        return jVar;
    }
}

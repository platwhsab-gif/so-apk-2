package com.pushpole.sdk.internal.log.handlers;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import com.google.android.gms.common.GoogleApiAvailability;
import com.pushpole.sdk.Constants;
import com.pushpole.sdk.internal.log.d;
import com.pushpole.sdk.internal.log.e;
import com.pushpole.sdk.internal.log.g;
import com.pushpole.sdk.internal.log.h;
import g4.m;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import q3.c;
import q3.f;
import y3.b;

/* loaded from: classes.dex */
public class SentryHandler implements d {
    private boolean isRelatedToPushPole = true;
    private Context mContext;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10935a;

        static {
            int[] iArr = new int[e.values().length];
            f10935a = iArr;
            try {
                iArr[e.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10935a[e.INFO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10935a[e.WARN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10935a[e.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10935a[e.FATAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public SentryHandler(Context context) {
        this.mContext = context.getApplicationContext();
    }

    private g.l getLevel(e eVar) {
        int i8 = a.f10935a[eVar.ordinal()];
        if (i8 == 1) {
            return g.l.DEBUG;
        }
        if (i8 == 2) {
            return g.l.INFO;
        }
        if (i8 == 3) {
            return g.l.WARNING;
        }
        if (i8 != 4 && i8 == 5) {
            return g.l.FATAL;
        }
        return g.l.ERROR;
    }

    private PackageInfo getPackageInfo() {
        try {
            return this.mContext.getPackageManager().getPackageInfo(this.mContext.getPackageName(), 0);
        } catch (Exception unused) {
            return null;
        }
    }

    private Map<String, String> getTags(PackageInfo packageInfo) {
        HashMap map = new HashMap();
        q3.d dVar = new q3.d(this.mContext);
        map.put("platform", f.ANDROID.f16131c);
        map.put("brand", Build.MANUFACTURER);
        map.put("model", Build.MODEL);
        map.put("os version", Build.VERSION.RELEASE);
        map.put("media", dVar.a().toString().toLowerCase());
        map.put("PushPole Version", "1.7.2");
        map.put("PushPole Build Number", "107029");
        map.put("Device ID", new c(this.mContext).a());
        map.put("GooglePlay Service Status", b.e(this.mContext).d(Constants.a("z\u0082\u0082z\u007fxr\u0083\u007ft\u008cr\u0086\u0087t\u0087"), "Code Unavailable"));
        map.put("PushPole Error", String.valueOf(this.isRelatedToPushPole));
        int i8 = GoogleApiAvailability.p().i(this.mContext);
        if (i8 != 1 && i8 != 3 && i8 != 9) {
            map.put("google-play version", com.pushpole.sdk.a.c(this.mContext));
        }
        if (packageInfo != null) {
            map.put("Package Name", packageInfo.packageName);
            map.put("App Version Name", packageInfo.versionName);
            map.put("App Version Code", String.valueOf(packageInfo.versionCode));
        }
        return map;
    }

    private Map<String, String> getUser(PackageInfo packageInfo) {
        HashMap map = new HashMap();
        map.put("Device ID", new c(this.mContext).a());
        map.put("Instance ID", k3.f.b(this.mContext).l());
        map.put("Registration Token", k3.f.b(this.mContext).a());
        try {
            map.put("Sender Id", k3.f.b(this.mContext).i());
        } catch (m e8) {
            map.put("Sender Id", "getSenderId threw exception: " + e8.getLocalizedMessage());
        }
        int iF = k3.f.b(this.mContext).f();
        map.put("Registration State", iF != 0 ? iF != 1 ? iF != 2 ? "Token state is not valid" : "Registration complete" : "Unregistered token" : "No Token");
        if (packageInfo != null) {
            map.put("Package Name", packageInfo.packageName);
        }
        int i8 = GoogleApiAvailability.p().i(this.mContext);
        if (i8 != 1 && i8 != 3 && i8 != 9) {
            map.put("google-play version", com.pushpole.sdk.a.c(this.mContext));
        }
        map.put("PushPole Version", "1.7.2");
        map.put("PushPole Build Number", "107029");
        return map;
    }

    private void populateExtras(Map<String, String> map) {
        map.put("KeyStore Size", String.valueOf(b.e(this.mContext).f19123a.getAll().size()));
        map.put("Sent Mes", String.valueOf(h.c(this.mContext, "$stats_sent_messages")));
        map.put("Recv Mes", String.valueOf(h.c(this.mContext, "$stats_recv_messages")));
        map.put("Send Attmpt", String.valueOf(h.c(this.mContext, "$stats_send_attempts")));
        map.put("Sent Delivs", String.valueOf(h.c(this.mContext, "$stats_sent_deliveries")));
        map.put("Recv Resp", String.valueOf(h.c(this.mContext, "$stats_recv_response")));
        map.put("Recv Ack", String.valueOf(h.c(this.mContext, "$stats_acked_messages")));
        map.put("Crpt Recv", String.valueOf(h.c(this.mContext, "$stats_bad_recv_messages")));
        map.put("Sent Errs", String.valueOf(h.c(this.mContext, "$stats_sent_errors")));
        map.put("Delt Mes", String.valueOf(h.c(this.mContext, "$stats_deleted_messages")));
    }

    @Override // com.pushpole.sdk.internal.log.d
    public void onLog(com.pushpole.sdk.internal.log.b bVar) {
        String strC;
        try {
            g.j jVar = new g.j();
            if (bVar.f10868c == null) {
                String lowerCase = bVar.a().toString().toLowerCase();
                bVar.f10868c = String.format("[%c%s] %s", Character.valueOf(Character.toUpperCase(lowerCase.charAt(0))), lowerCase.substring(1), bVar.e());
            }
            jVar.f(bVar.f10868c).a(bVar.f10872g).b(getLevel(bVar.a())).g("1.7.2");
            this.isRelatedToPushPole = bVar.f10873h;
            if (bVar.c() == null || bVar.c().isEmpty()) {
                strC = "<Empty Log>";
            } else {
                int length = bVar.d().length;
                strC = bVar.c();
            }
            jVar.c(strC);
            PackageInfo packageInfo = getPackageInfo();
            Throwable th = bVar.f10871f;
            if (th != null) {
                jVar.d(th);
            }
            jVar.f10922g.put("tags", new JSONObject(getTags(packageInfo)));
            jVar.f10922g.put("user", new JSONObject(getUser(packageInfo)));
            Map<String, String> mapC = bVar.b().c();
            populateExtras(mapC);
            jVar.f10922g.put("extra", new JSONObject(mapC));
            g gVar = g.i.f10920a;
            jVar.f10922g.put("contexts", gVar.f10894g);
            g.f(jVar, gVar.f10891d);
            jVar.f10922g.put("breadcrumbs", gVar.f10896i.a());
            g.k kVar = gVar.f10893f;
            if (kVar != null && (jVar = kVar.a()) == null) {
                com.pushpole.sdk.internal.log.f.q("CrashReporting: SentryEventBuilder in captureEvent is null", new Object[0]);
                return;
            }
            g.m mVar = new g.m(jVar);
            g.h("Request - " + mVar.f10930g);
            g.g(mVar);
        } catch (Exception unused) {
        }
    }
}

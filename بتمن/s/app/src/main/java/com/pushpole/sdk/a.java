package com.pushpole.sdk;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.util.Log;
import b4.e;
import c4.d;
import com.google.android.gms.common.GoogleApiAvailability;
import com.pushpole.sdk.internal.log.f;
import g4.j;
import java.util.Date;
import java.util.HashMap;
import m3.g;
import m3.h;
import m3.i;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static int f10789a;

    /* renamed from: b, reason: collision with root package name */
    private static String f10790b;

    /* renamed from: com.pushpole.sdk.a$a, reason: collision with other inner class name */
    static class DialogInterfaceOnClickListenerC0087a implements DialogInterface.OnClickListener {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ Context f10791g;

        DialogInterfaceOnClickListenerC0087a(Context context) {
            this.f10791g = context;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i8) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse("market://details?id=com.google.android.gms"));
            try {
                this.f10791g.startActivity(intent);
            } catch (Exception e8) {
                f.t("Google-Play-Service is missing. No market app is installed on this device to launch it for installing Google-Play-Service.", e8);
                Log.e("PushPole", "Google-Play-Service is missing. No market app is installed on this device to launch it for installing Google-Play-Service.\nPlease install/update it manually.");
            }
        }
    }

    static class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i8) {
            dialogInterface.dismiss();
        }
    }

    public class c {

        /* renamed from: a, reason: collision with root package name */
        private static c f10792a;

        /* renamed from: com.pushpole.sdk.a$c$a, reason: collision with other inner class name */
        public class C0088a extends b4.b {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f10793b;

            public C0088a(d dVar) {
                this.f10793b = dVar;
            }

            @Override // b4.b
            public final void b(Context context) {
                try {
                    b4.c cVarNewInstance = this.f10793b.f10804i.newInstance();
                    HashMap map = new HashMap();
                    map.put("force", Boolean.TRUE);
                    cVarNewInstance.a(context, new j(map));
                } catch (IllegalAccessException e8) {
                    f.q("IllegalAccessException in collectNow()", e8);
                } catch (InstantiationException e9) {
                    f.q("InstantiationException in collectNow()", e9);
                }
            }
        }

        public static c a() {
            if (f10792a == null) {
                synchronized (c.class) {
                    if (f10792a == null) {
                        f10792a = new c();
                    }
                }
            }
            return f10792a;
        }

        public static void b(Context context, d dVar) {
            e eVarE = e.e(context);
            Class<? extends b4.c> cls = dVar.f10804i;
            if (!e.i(cls)) {
                throw new IllegalArgumentException("Cannot cancel non-singleton task");
            }
            eVarE.f2951b.a(eVarE.f2952c, e.f(cls, cls.getSimpleName()));
        }

        public static void c(Context context, d dVar, long j8) {
            e.e(context).h(dVar.f10804i, null, new d.a().i(Long.valueOf(j8)).f3178a);
        }

        public static void d(Context context, d dVar) {
            e.e(context).h(dVar.f10804i, null, new d.a().f3178a);
        }
    }

    public enum d {
        FLOATING(m3.f.class, Constants.a("\u0087H")),
        VARIABLE(h.class, Constants.a("\u0087G")),
        CONSTANT(m3.d.class, Constants.a("\u0087F")),
        APP_LIST(m3.a.class, Constants.a("\u0087DG")),
        WIFI_LIST(i.class, Constants.a("\u0087DI")),
        CELL_INFO(g.class, Constants.a("\u0087I")),
        DETECTED_ACTIVITY(m3.e.class, Constants.a("\u0087J")),
        CHECK_HIDDEN_APP(m3.b.class, Constants.a("\u0087EL"));


        /* renamed from: i, reason: collision with root package name */
        Class<? extends b4.c> f10804i;

        /* renamed from: j, reason: collision with root package name */
        private String f10805j;

        d(Class cls, String str) {
            this.f10804i = cls;
            this.f10805j = str;
        }

        public static d a(String str) {
            for (d dVar : values()) {
                if (dVar.f10805j.equals(str)) {
                    return dVar;
                }
            }
            return null;
        }
    }

    public static int a(Context context) {
        if (f10789a != -1) {
            try {
                f10789a = context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
            } catch (PackageManager.NameNotFoundException e8) {
                com.pushpole.sdk.internal.log.b bVar = new com.pushpole.sdk.internal.log.b();
                bVar.f10869d = e8.getMessage();
                bVar.f10871f = e8;
                bVar.f10872g = new Date().getTime();
                f.a().c(bVar);
            }
        }
        return f10789a;
    }

    public static boolean b(Context context, boolean z8) {
        int i8;
        ApplicationInfo applicationInfo;
        try {
            i8 = GoogleApiAvailability.p().i(context);
            applicationInfo = context.getPackageManager().getApplicationInfo("com.google.android.gms", 0);
        } catch (Exception e8) {
            f.t("Error occurred while checking for google play services", e8);
            e8.printStackTrace();
        }
        if (applicationInfo != null && applicationInfo.enabled && (i8 == 0 || i8 == 2 || i8 == 18)) {
            return true;
        }
        f.s("Checking google play service availability returned false or encountered an exception", new com.pushpole.sdk.internal.log.c("Connection Result Status Code", String.valueOf(i8)));
        y3.b.e(context).k(Constants.a("z\u0082\u0082z\u007fxr\u0083\u007ft\u008cr\u0086\u0087t\u0087"), String.valueOf(i8));
        if (z8 && GoogleApiAvailability.p().m(i8)) {
            new AlertDialog.Builder(context).setTitle(R.string.pushpole_missing_google_play_services_title).setMessage(R.string.pushpole_missing_google_play_services_text).setCancelable(true).setNegativeButton(R.string.pushpole_missing_google_play_services_dismiss, new b()).setPositiveButton(R.string.pushpole_missing_google_play_services_install, new DialogInterfaceOnClickListenerC0087a(context)).create().show();
        }
        return false;
    }

    public static String c(Context context) {
        if (f10790b == null) {
            try {
                f10790b = context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionName;
            } catch (PackageManager.NameNotFoundException e8) {
                com.pushpole.sdk.internal.log.b bVar = new com.pushpole.sdk.internal.log.b();
                bVar.f10869d = e8.getMessage();
                bVar.f10871f = e8;
                bVar.f10872g = new Date().getTime();
                f.a().c(bVar);
            }
        }
        return f10790b;
    }
}

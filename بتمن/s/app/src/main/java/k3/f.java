package k3;

import android.content.Context;
import android.content.pm.PackageManager;
import g4.m;

/* loaded from: classes.dex */
public class f {

    /* renamed from: b, reason: collision with root package name */
    private static volatile f f14015b;

    /* renamed from: c, reason: collision with root package name */
    private static com.pushpole.sdk.internal.log.e f14016c;

    /* renamed from: a, reason: collision with root package name */
    public Context f14017a;

    private f(Context context) throws NullPointerException {
        this.f14017a = context;
    }

    public static f b(Context context) {
        if (f14015b == null) {
            synchronized (f.class) {
                if (f14015b == null) {
                    f14015b = new f(context);
                }
            }
        }
        f14015b.f14017a = context.getApplicationContext();
        return f14015b;
    }

    public static void d(Context context, int i8) {
        y3.b.e(context).i("$token_state", i8);
    }

    private static String g(Context context) throws m {
        try {
            String string = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getString("com.pushpole.sdk.token");
            if (string == null) {
                throw new m("provided token is null");
            }
            if (string.isEmpty()) {
                throw new m("provided token is empty");
            }
            try {
                String str = string.contains("_") ? string.split("_")[1] : null;
                if (str == null) {
                    throw new m("provided senderId is null");
                }
                if (str.isEmpty()) {
                    throw new m("provided senderId is empty");
                }
                String strReplaceAll = str.replaceAll("\\s+", "");
                try {
                    Long.parseLong(strReplaceAll);
                    return strReplaceAll;
                } catch (NumberFormatException unused) {
                    throw new m("provided senderId is not a valid integer");
                }
            } catch (Exception e8) {
                throw new m("provided token problem - bad token - " + e8.getLocalizedMessage());
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new m("packageName " + context.getPackageName() + " can not be found");
        }
    }

    private void h(String str) {
        y3.b.e(this.f14017a).k("$sender_id", str);
    }

    private static boolean j(String str) {
        return (str == null || str.isEmpty()) ? false : true;
    }

    public static void k() throws m {
        f14015b.h(g(f14015b.f14017a));
    }

    public final String a() {
        return y3.b.e(this.f14017a).d("$token", null);
    }

    public final void c(int i8) {
        d(this.f14017a, i8);
    }

    public final void e(String str) {
        y3.b.e(this.f14017a).k("$token", str);
    }

    public final int f() {
        return y3.b.e(this.f14017a).a("$token_state", 0);
    }

    public final String i() throws m {
        String strD = y3.b.e(this.f14017a).d("$sender_id", null);
        if (j(strD)) {
            return strD;
        }
        String strG = g(this.f14017a);
        h(strG);
        String strD2 = y3.b.e(this.f14017a).d("$sender_id", null);
        if (j(strD2)) {
            com.pushpole.sdk.internal.log.f.h("senderId successfully retrieved from manifest and sharedPref", new Object[0]);
            return strD2;
        }
        com.pushpole.sdk.internal.log.f.s("Check format of senderId from sharedPref failed - senderId is: " + strD2 + " - set senderId with senderIdFromManifest", new com.pushpole.sdk.internal.log.c("senderIdFromManifest", strG));
        return strG;
    }

    public final String l() {
        return y3.b.e(this.f14017a).d("$instance_id", null);
    }

    public final boolean m() {
        return f() == 2;
    }

    public final com.pushpole.sdk.internal.log.e n() {
        com.pushpole.sdk.internal.log.e eVar;
        try {
            String lowerCase = this.f14017a.getPackageManager().getApplicationInfo(this.f14017a.getPackageName(), 128).metaData.getString("pushpole_log_level", "").toLowerCase();
            if ("debug".equals(lowerCase)) {
                eVar = com.pushpole.sdk.internal.log.e.DEBUG;
            } else if ("info".equals(lowerCase)) {
                eVar = com.pushpole.sdk.internal.log.e.INFO;
            } else if ("warning".equals(lowerCase)) {
                eVar = com.pushpole.sdk.internal.log.e.WARN;
            } else {
                if (!"error".equals(lowerCase)) {
                    if ("fatal".equals(lowerCase)) {
                        eVar = com.pushpole.sdk.internal.log.e.FATAL;
                    }
                    return f14016c;
                }
                eVar = com.pushpole.sdk.internal.log.e.ERROR;
            }
            f14016c = eVar;
            return f14016c;
        } catch (PackageManager.NameNotFoundException e8) {
            e8.printStackTrace();
            return null;
        }
    }
}

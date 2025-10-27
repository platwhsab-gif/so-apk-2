package q3;

import android.content.Context;
import android.telephony.TelephonyManager;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: e, reason: collision with root package name */
    private static g f16133e;

    /* renamed from: a, reason: collision with root package name */
    private String f16134a = "";

    /* renamed from: b, reason: collision with root package name */
    String f16135b = "";

    /* renamed from: c, reason: collision with root package name */
    private boolean f16136c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f16137d;

    static class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    private g() {
    }

    private static String a(Context context, String str, int i8) throws a {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        try {
            Object objInvoke = Class.forName(telephonyManager.getClass().getName()).getMethod(str, Integer.TYPE).invoke(telephonyManager, Integer.valueOf(i8));
            if (objInvoke != null) {
                return objInvoke.toString();
            }
            return null;
        } catch (Exception e8) {
            com.pushpole.sdk.internal.log.f.q(e8.getMessage(), e8);
            throw new a(str);
        }
    }

    public static g b(Context context) {
        if (f16133e == null) {
            f16133e = new g();
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            f16133e.f16134a = telephonyManager.getDeviceId();
            g gVar = f16133e;
            gVar.f16135b = null;
            try {
                try {
                    gVar.f16134a = a(context, "getDeviceIdGemini", 0);
                    f16133e.f16135b = a(context, "getDeviceIdGemini", 1);
                } catch (a unused) {
                    f16133e.f16134a = a(context, "getDeviceId", 0);
                    f16133e.f16135b = a(context, "getDeviceId", 1);
                }
            } catch (a unused2) {
            }
            f16133e.f16136c = telephonyManager.getSimState() == 5;
            g gVar2 = f16133e;
            gVar2.f16137d = false;
            try {
                try {
                    gVar2.f16136c = c(context, "getSimStateGemini", 0);
                    f16133e.f16137d = c(context, "getSimStateGemini", 1);
                } catch (a unused3) {
                    f16133e.f16136c = c(context, "getSimState", 0);
                    f16133e.f16137d = c(context, "getSimState", 1);
                }
            } catch (a unused4) {
            }
        }
        return f16133e;
    }

    private static boolean c(Context context, String str, int i8) throws a {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        try {
            Object objInvoke = Class.forName(telephonyManager.getClass().getName()).getMethod(str, Integer.TYPE).invoke(telephonyManager, Integer.valueOf(i8));
            if (objInvoke != null) {
                if (Integer.parseInt(objInvoke.toString()) == 5) {
                    return true;
                }
            }
            return false;
        } catch (Exception e8) {
            com.pushpole.sdk.internal.log.f.q(e8.getMessage(), e8);
            throw new a(str);
        }
    }
}

package q3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.pushpole.sdk.Constants;
import g4.l;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.UUID;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    private static String f16117b;

    /* renamed from: a, reason: collision with root package name */
    private Context f16118a;

    static class a {

        /* renamed from: a, reason: collision with root package name */
        protected static volatile UUID f16119a;

        @SuppressLint({"MissingPermission"})
        public a(Context context) {
            SharedPreferences.Editor editorPutString;
            String deviceId;
            if (f16119a == null) {
                synchronized (a.class) {
                    if (f16119a == null) {
                        SharedPreferences sharedPreferences = context.getSharedPreferences("device_id.xml", 0);
                        String string = sharedPreferences.getString("device_id", null);
                        if (string != null) {
                            f16119a = UUID.fromString(string);
                        } else if (Build.VERSION.SDK_INT >= 26) {
                            try {
                                String strF = c.f(context);
                                f16119a = (strF == null || strF.isEmpty()) ? UUID.randomUUID() : UUID.nameUUIDFromBytes(strF.getBytes("utf8"));
                            } catch (Exception unused) {
                                f16119a = UUID.randomUUID();
                            }
                            editorPutString = sharedPreferences.edit().putString("device_id", f16119a.toString());
                            editorPutString.apply();
                        } else {
                            String string2 = Settings.Secure.getString(context.getContentResolver(), "android_id");
                            try {
                                UUID uuidRandomUUID = !"9774d56d682e549c".equals(string2) ? UUID.nameUUIDFromBytes(string2.getBytes("utf8")) : (!l.a(context, "android.permission.READ_PHONE_STATE") || (deviceId = ((TelephonyManager) context.getSystemService("phone")).getDeviceId()) == null) ? UUID.randomUUID() : UUID.nameUUIDFromBytes(deviceId.getBytes("utf8"));
                                f16119a = uuidRandomUUID;
                                editorPutString = sharedPreferences.edit().putString("device_id", f16119a.toString());
                                editorPutString.apply();
                            } catch (UnsupportedEncodingException e8) {
                                throw new RuntimeException(e8);
                            }
                        }
                    }
                }
            }
        }

        public static UUID a() {
            return f16119a;
        }
    }

    public c(Context context) {
        this.f16118a = context;
    }

    public static boolean b(Context context) {
        return y3.b.e(context).a(Constants.a("rr\u0083\u0088\u0086{xr\u0088\u0086xr|\u0080x|r\u0086\u0087t\u0087"), -1) == 0;
    }

    public static boolean d(Context context) {
        return y3.b.e(context).a(Constants.a("rr\u0083\u0088\u0086{xr\u0088\u0086xr|\u0080x|r\u0086\u0087t\u0087"), -1) == 1;
    }

    public static String f(Context context) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException, IOException {
        String str = f16117b;
        if (str != null) {
            return str;
        }
        String strA = AdvertisingIdClient.b(context).a();
        f16117b = strA;
        return strA;
    }

    private boolean h() {
        return l.a(this.f16118a, "android.permission.READ_PHONE_STATE");
    }

    private String i() {
        new a(this.f16118a);
        return a.a().toString();
    }

    public final String a() {
        StringBuilder sb;
        int i8;
        String strI = i();
        int i9 = 16;
        if (strI.length() > 16) {
            sb = new StringBuilder("pid_");
            i8 = 4;
        } else {
            sb = new StringBuilder("pid_");
            i8 = 0;
            i9 = 12;
        }
        sb.append(strI.substring(i8, i9));
        return sb.toString();
    }

    @SuppressLint({"MissingPermission"})
    public final String c() {
        return (d(this.f16118a) && h()) ? ((TelephonyManager) this.f16118a.getSystemService("phone")).getDeviceId() : "";
    }

    public final String e() {
        return Settings.Secure.getString(this.f16118a.getContentResolver(), "android_id");
    }

    public final String g() {
        if (d(this.f16118a) && l.a(this.f16118a, "android.permission.READ_PHONE_STATE")) {
            return g.b(this.f16118a).f16135b;
        }
        return null;
    }
}

package ir.adad;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Log;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

/* loaded from: classes.dex */
public enum l {
    INSTANCE;

    private TelephonyManager b;
    private Integer c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private Context j;
    private AdListener k;
    private boolean l;
    private boolean m;
    private boolean n = false;
    private Set o;

    l(String str) {
        a("http://$TOKEN.s.adad.ir/");
        this.o = new HashSet();
    }

    public final Integer a() {
        return this.c;
    }

    public final String a(String str, String str2, String str3) {
        String strA;
        if (p.a(str)) {
            return str;
        }
        String strA2 = p.a(this.i, str);
        this.i = this.i.replace("$TOKEN", str2);
        String strReplace = strA2.replace("$TOKEN", str2);
        if (strReplace.startsWith(this.i)) {
            HashMap map = new HashMap();
            map.put("androidid", this.d);
            map.put("deviceid", this.e);
            map.put("package", this.f);
            map.put("brand", Build.BRAND);
            map.put("model", Build.MODEL);
            map.put("device", Build.DEVICE);
            map.put("token", str2);
            map.put("android", String.valueOf(Build.VERSION.SDK_INT));
            map.put("car", this.b.getNetworkOperator());
            map.put("data", this.b.getDataState() == 2 ? "1" : "0");
            map.put("lang", Locale.getDefault().getLanguage());
            map.put("adadversion", "2.9");
            map.put("l", p.a(this.j));
            map.put("bazaarversion", this.c == null ? "0" : String.valueOf(this.c));
            map.put("digest", p.b(String.valueOf(this.e) + this.d + (str3 != null ? str3 : "")));
            map.put("version", this.g);
            String strB = p.b(this.j);
            if (!p.a(strB)) {
                map.put("j", strB);
            }
            if (this.l) {
                map.put("test", "1");
            }
            if (this.h != null) {
                map.put("library", this.h);
            }
            if (str3 != null) {
                map.put("adid", str3);
            }
            strA = p.a(strReplace, map);
        } else {
            strA = strReplace;
        }
        return strA;
    }

    public final synchronized void a(Context context) {
        if (!this.n) {
            this.c = p.a(context, "com.farsitel.bazaar");
            this.f = context.getPackageName();
            try {
                this.g = String.valueOf(context.getPackageManager().getPackageInfo(this.f, 0).versionCode);
            } catch (PackageManager.NameNotFoundException e) {
                Log.w("Adad Client", "Unable to get package version: ", e);
            }
            this.b = (TelephonyManager) context.getSystemService("phone");
            this.d = Settings.Secure.getString(context.getContentResolver(), "android_id");
            SharedPreferences sharedPreferences = context.getSharedPreferences("ADAD_PREF", 0);
            String string = sharedPreferences.getString("PREF_UUID", "");
            if (string.length() <= 0) {
                string = UUID.randomUUID().toString();
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString("PREF_UUID", string);
                editorEdit.commit();
            }
            this.e = string;
            String strB = p.b(context, "ir.adad.test_mode");
            if (strB != null && strB.equalsIgnoreCase("true")) {
                this.l = true;
            }
            this.n = true;
            this.j = context;
        }
    }

    final void a(AdListener adListener) {
        this.k = adListener;
    }

    public final void a(AdView adView) {
        this.o.add(adView);
    }

    final void a(String str) {
        if (p.a(str)) {
            str = "http://$TOKEN.s.adad.ir/";
        }
        if (!str.endsWith("/")) {
            str = String.valueOf(str) + "/";
        }
        this.i = str;
    }

    final void a(boolean z) {
        this.l = z;
    }

    final String b() {
        return String.valueOf(this.i) + "adview/";
    }

    public final void b(String str) {
        this.h = str;
    }

    public final void b(boolean z) {
        this.m = z;
        try {
            Iterator it = this.o.iterator();
            while (it.hasNext()) {
                ((AdView) it.next()).setVisible(!z);
            }
        } catch (Exception e) {
            Log.w("Adad Client", e);
        }
    }

    final void c() {
        if (this.k != null) {
            this.k.onClick();
        }
    }

    final void d() {
        if (this.k != null) {
            this.k.onAdRequest();
        }
    }

    final void e() {
        Log.d("MEHDI", "OnReceivedAd");
        if (this.k != null) {
            this.k.onReceiveAd();
        }
    }

    final void f() {
        Log.d("MEHDI", "OnFailedToReceivedAd");
        if (this.k != null) {
            this.k.onFailedToReceiveAd();
        }
    }

    public final boolean g() {
        return this.m;
    }
}

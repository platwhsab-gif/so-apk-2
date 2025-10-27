package i4;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private SharedPreferences f12270a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f12271b;

    /* renamed from: c, reason: collision with root package name */
    public String f12272c;

    /* renamed from: d, reason: collision with root package name */
    public String f12273d;

    /* renamed from: e, reason: collision with root package name */
    public String f12274e;

    /* renamed from: f, reason: collision with root package name */
    public int f12275f;

    /* renamed from: g, reason: collision with root package name */
    public String f12276g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f12277h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f12278i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f12279j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f12280k;

    /* renamed from: l, reason: collision with root package name */
    public int f12281l;

    /* renamed from: m, reason: collision with root package name */
    public int f12282m;

    /* renamed from: n, reason: collision with root package name */
    public String f12283n;

    /* renamed from: o, reason: collision with root package name */
    public String f12284o;

    public c(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("audio_service_preferences", 0);
        this.f12270a = sharedPreferences;
        this.f12271b = sharedPreferences.getBoolean("androidResumeOnClick", true);
        this.f12272c = this.f12270a.getString("androidNotificationChannelId", null);
        this.f12273d = this.f12270a.getString("androidNotificationChannelName", null);
        this.f12274e = this.f12270a.getString("androidNotificationChannelDescription", null);
        this.f12275f = this.f12270a.getInt("notificationColor", -1);
        this.f12276g = this.f12270a.getString("androidNotificationIcon", "mipmap/ic_launcher");
        this.f12277h = this.f12270a.getBoolean("androidShowNotificationBadge", false);
        this.f12278i = this.f12270a.getBoolean("androidNotificationClickStartsActivity", true);
        this.f12279j = this.f12270a.getBoolean("androidNotificationOngoing", false);
        this.f12280k = this.f12270a.getBoolean("androidStopForegroundOnPause", true);
        this.f12281l = this.f12270a.getInt("artDownscaleWidth", -1);
        this.f12282m = this.f12270a.getInt("artDownscaleHeight", -1);
        this.f12283n = this.f12270a.getString("activityClassName", null);
        this.f12284o = this.f12270a.getString("androidBrowsableRootExtras", null);
    }

    public Bundle a() {
        if (this.f12284o == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(this.f12284o);
            Bundle bundle = new Bundle();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    try {
                        try {
                            try {
                                bundle.putInt(next, jSONObject.getInt(next));
                            } catch (Exception unused) {
                                bundle.putDouble(next, jSONObject.getDouble(next));
                            }
                        } catch (Exception unused2) {
                            System.out.println("Unsupported extras value for key " + next);
                        }
                    } catch (Exception unused3) {
                        bundle.putBoolean(next, jSONObject.getBoolean(next));
                    }
                } catch (Exception unused4) {
                    bundle.putString(next, jSONObject.getString(next));
                }
            }
            return bundle;
        } catch (Exception e8) {
            e8.printStackTrace();
            return null;
        }
    }

    public void b() {
        this.f12270a.edit().putBoolean("androidResumeOnClick", this.f12271b).putString("androidNotificationChannelId", this.f12272c).putString("androidNotificationChannelName", this.f12273d).putString("androidNotificationChannelDescription", this.f12274e).putInt("notificationColor", this.f12275f).putString("androidNotificationIcon", this.f12276g).putBoolean("androidShowNotificationBadge", this.f12277h).putBoolean("androidNotificationClickStartsActivity", this.f12278i).putBoolean("androidNotificationOngoing", this.f12279j).putBoolean("androidStopForegroundOnPause", this.f12280k).putInt("artDownscaleWidth", this.f12281l).putInt("artDownscaleHeight", this.f12282m).putString("activityClassName", this.f12283n).putString("androidBrowsableRootExtras", this.f12284o).apply();
    }

    public void c(Map<?, ?> map) {
        this.f12284o = map != null ? new JSONObject(map).toString() : null;
    }
}

package androidx.core.app;

import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: c, reason: collision with root package name */
    private static final Object f1727c = new Object();

    /* renamed from: d, reason: collision with root package name */
    private static Set<String> f1728d = new HashSet();

    /* renamed from: e, reason: collision with root package name */
    private static final Object f1729e = new Object();

    /* renamed from: a, reason: collision with root package name */
    private final Context f1730a;

    /* renamed from: b, reason: collision with root package name */
    private final NotificationManager f1731b;

    private m(Context context) {
        this.f1730a = context;
        this.f1731b = (NotificationManager) context.getSystemService("notification");
    }

    public static m b(Context context) {
        return new m(context);
    }

    public boolean a() {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 24) {
            return this.f1731b.areNotificationsEnabled();
        }
        if (i8 < 19) {
            return true;
        }
        AppOpsManager appOpsManager = (AppOpsManager) this.f1730a.getSystemService("appops");
        ApplicationInfo applicationInfo = this.f1730a.getApplicationInfo();
        String packageName = this.f1730a.getApplicationContext().getPackageName();
        int i9 = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class<?> cls2 = Integer.TYPE;
            return ((Integer) cls.getMethod("checkOpNoThrow", cls2, cls2, String.class).invoke(appOpsManager, Integer.valueOf(((Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class)).intValue()), Integer.valueOf(i9), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }
}

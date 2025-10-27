package androidx.core.app;

import android.app.Notification;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import androidx.core.app.j;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.Field;
import java.util.List;

/* loaded from: classes.dex */
class l {

    /* renamed from: b, reason: collision with root package name */
    private static Field f1724b;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f1725c;

    /* renamed from: a, reason: collision with root package name */
    private static final Object f1723a = new Object();

    /* renamed from: d, reason: collision with root package name */
    private static final Object f1726d = new Object();

    public static SparseArray<Bundle> a(List<Bundle> list) {
        int size = list.size();
        SparseArray<Bundle> sparseArray = null;
        for (int i8 = 0; i8 < size; i8++) {
            Bundle bundle = list.get(i8);
            if (bundle != null) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                sparseArray.put(i8, bundle);
            }
        }
        return sparseArray;
    }

    static Bundle b(j.a aVar) {
        Bundle bundle = new Bundle();
        IconCompat iconCompatF = aVar.f();
        bundle.putInt("icon", iconCompatF != null ? iconCompatF.k() : 0);
        bundle.putCharSequence("title", aVar.j());
        bundle.putParcelable("actionIntent", aVar.a());
        Bundle bundle2 = aVar.d() != null ? new Bundle(aVar.d()) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        bundle.putBundle("extras", bundle2);
        bundle.putParcelableArray("remoteInputs", e(aVar.g()));
        bundle.putBoolean("showsUserInterface", aVar.i());
        bundle.putInt("semanticAction", aVar.h());
        return bundle;
    }

    public static Bundle c(Notification notification) {
        String str;
        String str2;
        synchronized (f1723a) {
            if (f1725c) {
                return null;
            }
            try {
                if (f1724b == null) {
                    Field declaredField = Notification.class.getDeclaredField("extras");
                    if (!Bundle.class.isAssignableFrom(declaredField.getType())) {
                        Log.e("NotificationCompat", "Notification.extras field is not of type Bundle");
                        f1725c = true;
                        return null;
                    }
                    declaredField.setAccessible(true);
                    f1724b = declaredField;
                }
                Bundle bundle = (Bundle) f1724b.get(notification);
                if (bundle == null) {
                    bundle = new Bundle();
                    f1724b.set(notification, bundle);
                }
                return bundle;
            } catch (IllegalAccessException e8) {
                e = e8;
                str = "NotificationCompat";
                str2 = "Unable to access notification extras";
                Log.e(str, str2, e);
                f1725c = true;
                return null;
            } catch (NoSuchFieldException e9) {
                e = e9;
                str = "NotificationCompat";
                str2 = "Unable to access notification extras";
                Log.e(str, str2, e);
                f1725c = true;
                return null;
            }
        }
    }

    private static Bundle d(o oVar) {
        new Bundle();
        throw null;
    }

    private static Bundle[] e(o[] oVarArr) {
        if (oVarArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[oVarArr.length];
        for (int i8 = 0; i8 < oVarArr.length; i8++) {
            bundleArr[i8] = d(oVarArr[i8]);
        }
        return bundleArr;
    }

    public static Bundle f(Notification.Builder builder, j.a aVar) {
        IconCompat iconCompatF = aVar.f();
        builder.addAction(iconCompatF != null ? iconCompatF.k() : 0, aVar.j(), aVar.a());
        Bundle bundle = new Bundle(aVar.d());
        if (aVar.g() != null) {
            bundle.putParcelableArray("android.support.remoteInputs", e(aVar.g()));
        }
        if (aVar.c() != null) {
            bundle.putParcelableArray("android.support.dataRemoteInputs", e(aVar.c()));
        }
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        return bundle;
    }
}

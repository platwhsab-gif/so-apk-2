package p2;

import android.os.Bundle;
import android.os.IBinder;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private static Method f15798a;

    public static IBinder a(Bundle bundle, String str) {
        return m0.f15859a >= 18 ? bundle.getBinder(str) : b(bundle, str);
    }

    private static IBinder b(Bundle bundle, String str) throws SecurityException {
        String str2;
        Method method = f15798a;
        if (method != null) {
            return (IBinder) method.invoke(bundle, str);
        }
        try {
            Method method2 = Bundle.class.getMethod("getIBinder", String.class);
            f15798a = method2;
            method2.setAccessible(true);
            method = f15798a;
            try {
                return (IBinder) method.invoke(bundle, str);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e8) {
                e = e8;
                str2 = "Failed to invoke getIBinder via reflection";
            }
        } catch (NoSuchMethodException e9) {
            e = e9;
            str2 = "Failed to retrieve getIBinder method";
        }
        r.g("BundleUtil", str2, e);
        return null;
    }
}

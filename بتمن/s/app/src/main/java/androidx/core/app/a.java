package androidx.core.app;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.Arrays;

/* loaded from: classes.dex */
public class a extends androidx.core.content.a {

    /* renamed from: d, reason: collision with root package name */
    private static d f1609d;

    /* renamed from: androidx.core.app.a$a, reason: collision with other inner class name */
    class RunnableC0022a implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ String[] f1610g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ Activity f1611h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f1612i;

        RunnableC0022a(String[] strArr, Activity activity, int i8) {
            this.f1610g = strArr;
            this.f1611h = activity;
            this.f1612i = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] iArr = new int[this.f1610g.length];
            PackageManager packageManager = this.f1611h.getPackageManager();
            String packageName = this.f1611h.getPackageName();
            int length = this.f1610g.length;
            for (int i8 = 0; i8 < length; i8++) {
                iArr[i8] = packageManager.checkPermission(this.f1610g[i8], packageName);
            }
            ((c) this.f1611h).onRequestPermissionsResult(this.f1612i, this.f1610g, iArr);
        }
    }

    class b implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ Activity f1613g;

        b(Activity activity) {
            this.f1613g = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1613g.isFinishing() || androidx.core.app.c.i(this.f1613g)) {
                return;
            }
            this.f1613g.recreate();
        }
    }

    public interface c {
        void onRequestPermissionsResult(int i8, String[] strArr, int[] iArr);
    }

    public interface d {
        boolean a(Activity activity, String[] strArr, int i8);
    }

    public interface e {
        void a(int i8);
    }

    public static void n(Activity activity) {
        if (Build.VERSION.SDK_INT >= 16) {
            activity.finishAffinity();
        } else {
            activity.finish();
        }
    }

    public static void o(Activity activity) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 28) {
            if (i8 <= 23) {
                new Handler(activity.getMainLooper()).post(new b(activity));
                return;
            } else if (androidx.core.app.c.i(activity)) {
                return;
            }
        }
        activity.recreate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void p(Activity activity, String[] strArr, int i8) {
        d dVar = f1609d;
        if (dVar == null || !dVar.a(activity, strArr, i8)) {
            for (String str : strArr) {
                if (TextUtils.isEmpty(str)) {
                    throw new IllegalArgumentException("Permission request for permissions " + Arrays.toString(strArr) + " must not contain null or empty values");
                }
            }
            if (Build.VERSION.SDK_INT >= 23) {
                if (activity instanceof e) {
                    ((e) activity).a(i8);
                }
                activity.requestPermissions(strArr, i8);
            } else if (activity instanceof c) {
                new Handler(Looper.getMainLooper()).post(new RunnableC0022a(strArr, activity, i8));
            }
        }
    }

    public static void q(Activity activity, Intent intent, int i8, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            activity.startActivityForResult(intent, i8, bundle);
        } else {
            activity.startActivityForResult(intent, i8);
        }
    }

    public static void r(Activity activity, IntentSender intentSender, int i8, Intent intent, int i9, int i10, int i11, Bundle bundle) throws IntentSender.SendIntentException {
        if (Build.VERSION.SDK_INT >= 16) {
            activity.startIntentSenderForResult(intentSender, i8, intent, i9, i10, i11, bundle);
        } else {
            activity.startIntentSenderForResult(intentSender, i8, intent, i9, i10, i11);
        }
    }
}

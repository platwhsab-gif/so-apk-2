package l;

import a.a;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private final a.b f14187a;

    /* renamed from: b, reason: collision with root package name */
    private final ComponentName f14188b;

    /* renamed from: c, reason: collision with root package name */
    private final Context f14189c;

    class a extends a.AbstractBinderC0000a {

        /* renamed from: g, reason: collision with root package name */
        private Handler f14190g = new Handler(Looper.getMainLooper());

        a(b bVar) {
        }

        @Override // a.a
        public void B6(String str, Bundle bundle) throws RemoteException {
        }

        @Override // a.a
        public void H6(Bundle bundle) throws RemoteException {
        }

        @Override // a.a
        public void N6(int i8, Uri uri, boolean z8, Bundle bundle) throws RemoteException {
        }

        @Override // a.a
        public void O5(int i8, Bundle bundle) {
        }

        @Override // a.a
        public Bundle a3(String str, Bundle bundle) throws RemoteException {
            return null;
        }

        @Override // a.a
        public void i5(String str, Bundle bundle) throws RemoteException {
        }
    }

    c(a.b bVar, ComponentName componentName, Context context) {
        this.f14187a = bVar;
        this.f14188b = componentName;
        this.f14189c = context;
    }

    public static boolean a(Context context, String str, e eVar) {
        eVar.b(context.getApplicationContext());
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        return context.bindService(intent, eVar, 33);
    }

    private a.AbstractBinderC0000a b(b bVar) {
        return new a(bVar);
    }

    public static String c(Context context, List<String> list) {
        return d(context, list, false);
    }

    public static String d(Context context, List<String> list, boolean z8) {
        ResolveInfo resolveInfoResolveActivity;
        PackageManager packageManager = context.getPackageManager();
        List<String> arrayList = list == null ? new ArrayList<>() : list;
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://"));
        if (!z8 && (resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0)) != null) {
            String str = resolveInfoResolveActivity.activityInfo.packageName;
            ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
            arrayList2.add(str);
            if (list != null) {
                arrayList2.addAll(list);
            }
            arrayList = arrayList2;
        }
        Intent intent2 = new Intent("android.support.customtabs.action.CustomTabsService");
        for (String str2 : arrayList) {
            intent2.setPackage(str2);
            if (packageManager.resolveService(intent2, 0) != null) {
                return str2;
            }
        }
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        Log.w("CustomTabsClient", "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
        return null;
    }

    private f f(b bVar, PendingIntent pendingIntent) {
        boolean zN3;
        a.AbstractBinderC0000a abstractBinderC0000aB = b(bVar);
        try {
            if (pendingIntent != null) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
                zN3 = this.f14187a.f4(abstractBinderC0000aB, bundle);
            } else {
                zN3 = this.f14187a.n3(abstractBinderC0000aB);
            }
            if (zN3) {
                return new f(this.f14187a, abstractBinderC0000aB, this.f14188b, pendingIntent);
            }
            return null;
        } catch (RemoteException unused) {
            return null;
        }
    }

    public f e(b bVar) {
        return f(bVar, null);
    }

    public boolean g(long j8) {
        try {
            return this.f14187a.Q3(j8);
        } catch (RemoteException unused) {
            return false;
        }
    }
}

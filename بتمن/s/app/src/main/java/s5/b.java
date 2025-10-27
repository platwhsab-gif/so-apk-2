package s5;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import io.flutter.plugins.urllauncher.WebViewActivity;

/* loaded from: classes.dex */
class b {

    /* renamed from: a, reason: collision with root package name */
    private final Context f16476a;

    /* renamed from: b, reason: collision with root package name */
    private Activity f16477b;

    enum a {
        OK,
        NO_ACTIVITY,
        ACTIVITY_NOT_FOUND
    }

    b(Context context, Activity activity) {
        this.f16476a = context;
        this.f16477b = activity;
    }

    boolean a(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        ComponentName componentNameResolveActivity = intent.resolveActivity(this.f16476a.getPackageManager());
        if (componentNameResolveActivity == null) {
            Log.i("UrlLauncher", "component name for " + str + " is null");
            return false;
        }
        Log.i("UrlLauncher", "component name for " + str + " is " + componentNameResolveActivity.toShortString());
        return !"{com.android.fallback/com.android.fallback.Fallback}".equals(componentNameResolveActivity.toShortString());
    }

    void b() {
        this.f16476a.sendBroadcast(new Intent(WebViewActivity.f12711k));
    }

    a c(String str, Bundle bundle, boolean z8, boolean z9, boolean z10) {
        Activity activity = this.f16477b;
        if (activity == null) {
            return a.NO_ACTIVITY;
        }
        try {
            this.f16477b.startActivity(z8 ? WebViewActivity.b(activity, str, z9, z10, bundle) : new Intent("android.intent.action.VIEW").setData(Uri.parse(str)).putExtra("com.android.browser.headers", bundle));
            return a.OK;
        } catch (ActivityNotFoundException unused) {
            return a.ACTIVITY_NOT_FOUND;
        }
    }

    void d(Activity activity) {
        this.f16477b = activity;
    }
}

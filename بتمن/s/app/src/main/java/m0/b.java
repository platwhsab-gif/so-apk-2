package m0;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import java.util.List;
import kotlin.jvm.internal.j;
import l6.i;
import l6.q;
import u6.l;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f14482a = new b();

    /* renamed from: b, reason: collision with root package name */
    private static final List<String> f14483b = i.d("com.android.chrome", "com.chrome.beta", "com.chrome.dev", "com.google.android.apps.chrome");

    static final class a extends j implements l<ResolveInfo, String> {

        /* renamed from: g, reason: collision with root package name */
        public static final a f14484g = new a();

        a() {
            super(1);
        }

        @Override // u6.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(ResolveInfo resolveInfo) {
            return resolveInfo.activityInfo.packageName;
        }
    }

    /* renamed from: m0.b$b, reason: collision with other inner class name */
    static final class C0174b extends j implements l<String, Boolean> {

        /* renamed from: g, reason: collision with root package name */
        public static final C0174b f14485g = new C0174b();

        C0174b() {
            super(1);
        }

        @Override // u6.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(String str) {
            return Boolean.valueOf(!b.f14482a.a().contains(str));
        }
    }

    static final class c extends j implements l<String, Boolean> {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ PackageManager f14486g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(PackageManager packageManager) {
            super(1);
            this.f14486g = packageManager;
        }

        @Override // u6.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(String str) {
            Intent intent = new Intent("android.support.customtabs.action.CustomTabsService").setPackage(str);
            kotlin.jvm.internal.i.d(intent, "Intent(CustomTabsService…          .setPackage(it)");
            return Boolean.valueOf(this.f14486g.resolveService(intent, 0) != null);
        }
    }

    private b() {
    }

    public final List<String> a() {
        return f14483b;
    }

    public final List<String> b(Context context) {
        kotlin.jvm.internal.i.e(context, "context");
        Intent intentAddCategory = new Intent("android.intent.action.VIEW", Uri.parse("http://")).addCategory("android.intent.category.BROWSABLE");
        kotlin.jvm.internal.i.d(intentAddCategory, "Intent(ACTION_VIEW, Uri.…ntent.CATEGORY_BROWSABLE)");
        int i8 = Build.VERSION.SDK_INT >= 23 ? 131072 : 65536;
        PackageManager packageManager = context.getPackageManager();
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intentAddCategory, i8);
        kotlin.jvm.internal.i.d(listQueryIntentActivities, "pm.queryIntentActivities(activityIntent, flag)");
        return z6.i.f(z6.i.c(z6.i.c(z6.i.d(q.i(listQueryIntentActivities), a.f14484g), C0174b.f14485g), new c(packageManager)));
    }
}

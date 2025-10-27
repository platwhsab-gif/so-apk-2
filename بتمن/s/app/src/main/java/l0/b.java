package l0;

import android.content.Context;
import android.net.Uri;
import java.util.List;
import kotlin.jvm.internal.i;
import l.d;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f14210a = new b();

    /* renamed from: b, reason: collision with root package name */
    private static final m0.a f14211b = new m0.a();

    public static final class a implements l0.a {

        /* renamed from: a, reason: collision with root package name */
        private final List<String> f14212a;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            this(m0.b.f14482a.b(context));
            i.e(context, "context");
        }

        public a(List<String> customTabsPackages) {
            i.e(customTabsPackages, "customTabsPackages");
            this.f14212a = customTabsPackages;
        }

        @Override // l0.a
        public void a(Context context, Uri uri, d customTabsIntent) {
            i.e(context, "context");
            i.e(uri, "uri");
            i.e(customTabsIntent, "customTabsIntent");
            if (this.f14212a.isEmpty()) {
                customTabsIntent.a(context, uri);
            } else {
                b.f14211b.a(context, customTabsIntent, uri, this.f14212a, null);
            }
        }
    }

    private b() {
    }

    public static final void b(Context context, d customTabsIntent, Uri uri, l0.a aVar) {
        i.e(context, "context");
        i.e(customTabsIntent, "customTabsIntent");
        i.e(uri, "uri");
        f14211b.a(context, customTabsIntent, uri, m0.b.f14482a.a(), aVar);
    }
}

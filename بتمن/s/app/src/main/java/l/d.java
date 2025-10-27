package l;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.SparseArray;
import java.util.ArrayList;
import l.a;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final Intent f14192a;

    /* renamed from: b, reason: collision with root package name */
    public final Bundle f14193b;

    public static final class a {

        /* renamed from: c, reason: collision with root package name */
        private ArrayList<Bundle> f14196c;

        /* renamed from: d, reason: collision with root package name */
        private Bundle f14197d;

        /* renamed from: e, reason: collision with root package name */
        private ArrayList<Bundle> f14198e;

        /* renamed from: f, reason: collision with root package name */
        private SparseArray<Bundle> f14199f;

        /* renamed from: g, reason: collision with root package name */
        private Bundle f14200g;

        /* renamed from: a, reason: collision with root package name */
        private final Intent f14194a = new Intent("android.intent.action.VIEW");

        /* renamed from: b, reason: collision with root package name */
        private final a.C0167a f14195b = new a.C0167a();

        /* renamed from: h, reason: collision with root package name */
        private int f14201h = 0;

        /* renamed from: i, reason: collision with root package name */
        private boolean f14202i = true;

        private void f(IBinder iBinder, PendingIntent pendingIntent) throws SecurityException {
            Bundle bundle = new Bundle();
            androidx.core.app.e.b(bundle, "android.support.customtabs.extra.SESSION", iBinder);
            if (pendingIntent != null) {
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
            }
            this.f14194a.putExtras(bundle);
        }

        @Deprecated
        public a a() {
            g(1);
            return this;
        }

        public d b() throws SecurityException {
            if (!this.f14194a.hasExtra("android.support.customtabs.extra.SESSION")) {
                f(null, null);
            }
            ArrayList<Bundle> arrayList = this.f14196c;
            if (arrayList != null) {
                this.f14194a.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
            }
            ArrayList<Bundle> arrayList2 = this.f14198e;
            if (arrayList2 != null) {
                this.f14194a.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
            }
            this.f14194a.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f14202i);
            this.f14194a.putExtras(this.f14195b.a().a());
            Bundle bundle = this.f14200g;
            if (bundle != null) {
                this.f14194a.putExtras(bundle);
            }
            if (this.f14199f != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.f14199f);
                this.f14194a.putExtras(bundle2);
            }
            this.f14194a.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.f14201h);
            return new d(this.f14194a, this.f14197d);
        }

        @Deprecated
        public a c() {
            this.f14194a.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", true);
            return this;
        }

        public a d(Context context, int i8, int i9) {
            this.f14194a.putExtra("android.support.customtabs.extra.EXIT_ANIMATION_BUNDLE", androidx.core.app.b.a(context, i8, i9).b());
            return this;
        }

        public a e(boolean z8) {
            this.f14202i = z8;
            return this;
        }

        public a g(int i8) {
            if (i8 < 0 || i8 > 2) {
                throw new IllegalArgumentException("Invalid value for the shareState argument");
            }
            this.f14201h = i8;
            if (i8 == 1) {
                this.f14194a.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", true);
            } else if (i8 == 2) {
                this.f14194a.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", false);
            } else {
                this.f14194a.removeExtra("android.support.customtabs.extra.SHARE_MENU_ITEM");
            }
            return this;
        }

        public a h(boolean z8) {
            this.f14194a.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", z8 ? 1 : 0);
            return this;
        }

        public a i(Context context, int i8, int i9) {
            this.f14197d = androidx.core.app.b.a(context, i8, i9).b();
            return this;
        }

        @Deprecated
        public a j(int i8) {
            this.f14195b.b(i8);
            return this;
        }
    }

    d(Intent intent, Bundle bundle) {
        this.f14192a = intent;
        this.f14193b = bundle;
    }

    public void a(Context context, Uri uri) {
        this.f14192a.setData(uri);
        androidx.core.content.a.l(context, this.f14192a, this.f14193b);
    }
}

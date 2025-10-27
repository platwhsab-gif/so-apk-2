package l;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private final Object f14205a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private final a.b f14206b;

    /* renamed from: c, reason: collision with root package name */
    private final a.a f14207c;

    /* renamed from: d, reason: collision with root package name */
    private final ComponentName f14208d;

    /* renamed from: e, reason: collision with root package name */
    private final PendingIntent f14209e;

    f(a.b bVar, a.a aVar, ComponentName componentName, PendingIntent pendingIntent) {
        this.f14206b = bVar;
        this.f14207c = aVar;
        this.f14208d = componentName;
        this.f14209e = pendingIntent;
    }

    private void a(Bundle bundle) {
        PendingIntent pendingIntent = this.f14209e;
        if (pendingIntent != null) {
            bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
        }
    }

    private Bundle b(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        a(bundle2);
        return bundle2;
    }

    public boolean c(Uri uri, Bundle bundle, List<Bundle> list) {
        try {
            return this.f14206b.p5(this.f14207c, uri, b(bundle), list);
        } catch (RemoteException unused) {
            return false;
        }
    }
}

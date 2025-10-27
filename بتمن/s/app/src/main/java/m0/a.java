package m0;

import android.content.Context;
import android.net.Uri;
import java.util.List;
import kotlin.jvm.internal.i;
import l.c;
import l.d;

/* loaded from: classes.dex */
public final class a {
    public final void a(Context context, d customTabsIntent, Uri uri, List<String> expectCustomTabsPackages, l0.a aVar) {
        i.e(context, "context");
        i.e(customTabsIntent, "customTabsIntent");
        i.e(uri, "uri");
        i.e(expectCustomTabsPackages, "expectCustomTabsPackages");
        String strC = c.c(context, expectCustomTabsPackages);
        if (strC == null && aVar != null) {
            aVar.a(context, uri, customTabsIntent);
        } else {
            customTabsIntent.f14192a.setPackage(strC);
            customTabsIntent.a(context, uri);
        }
    }
}

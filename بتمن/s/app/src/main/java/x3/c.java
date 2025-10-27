package x3;

import android.content.Context;
import android.util.Log;
import c4.d;
import com.pushpole.sdk.Constants;
import com.pushpole.sdk.PushPole;
import com.pushpole.sdk.internal.log.f;
import g4.j;
import java.io.IOException;
import java.util.regex.Pattern;
import k3.e;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f18736b = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");

    /* renamed from: a, reason: collision with root package name */
    public Context f18737a;

    public c(Context context) {
        this.f18737a = context;
    }

    private void b(String str, boolean z8) {
        w3.c.a(this.f18737a).d(Constants.a("\u0087DE"), (z8 ? new a(str, "0") : new a(str, "1")).a());
    }

    public final void a(String str) throws IOException, e {
        String strReplace = str.replace("/topics/", "");
        PushPole.l(this.f18737a).c(strReplace);
        b(strReplace, true);
        f.g("Topic Subscription Successful", new com.pushpole.sdk.internal.log.c("topic", strReplace));
        Log.i("PushPole", "Successfully subscribed to topic");
    }

    public final void c(String str) throws IOException, e {
        String strReplace = str.replace("/topics/", "");
        PushPole.l(this.f18737a).d(strReplace);
        b(strReplace, false);
        f.g("Topic Unsubscription Successful", new com.pushpole.sdk.internal.log.c("topic", strReplace));
        Log.i("PushPole", "Successfully unsubscribed from topic");
    }

    public final void d(String str) {
        String packageName = this.f18737a.getPackageName();
        if (packageName == null || packageName.isEmpty()) {
            f.s("PushPole: Error in getting PackageName in topic subscriber. Aborting subscription.", new com.pushpole.sdk.internal.log.c("Package name", packageName, "Channel name", str));
            Log.e("PushPole", "Subscribe to topic failed");
            return;
        }
        String str2 = "/topics/" + str + "_" + packageName.toLowerCase();
        if (str2 == null || !f18736b.matcher(str).matches()) {
            Log.e("PushPole", "bad channel name, channel name must just contains [a-zA-Z0-9-_.~%]{1,900}");
            return;
        }
        try {
            Log.i("PushPole", "Trying to subscribe to topic: ".concat(String.valueOf(str)));
            a(str2);
        } catch (IOException | IllegalArgumentException | e unused) {
            j jVar = new j();
            jVar.put(Constants.a("\u0087t\u0086~rtv\u0087|\u0082\u0081"), "subscribe");
            jVar.put(Constants.a("\u0087\u0082\u0083|v\u0086"), str2);
            b4.e.e(this.f18737a).h(f4.e.class, jVar, new d.a().g(960000L).c(60000L).f3178a);
        }
    }
}

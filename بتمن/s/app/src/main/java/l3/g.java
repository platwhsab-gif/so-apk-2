package l3;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.pushpole.sdk.Constants;
import java.util.List;

/* loaded from: classes.dex */
public class g extends com.pushpole.sdk.a.a {

    /* renamed from: a, reason: collision with root package name */
    protected String f14273a;

    /* renamed from: b, reason: collision with root package name */
    protected List<String> f14274b;

    /* renamed from: c, reason: collision with root package name */
    protected String f14275c;

    /* renamed from: d, reason: collision with root package name */
    protected String f14276d;

    /* renamed from: e, reason: collision with root package name */
    protected List<String> f14277e;

    private void d(Context context, Intent intent) {
        List<String> list = this.f14277e;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (String str : this.f14277e) {
            for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(intent, 0)) {
                if (resolveInfo.activityInfo.applicationInfo.packageName.equals(str)) {
                    ActivityInfo activityInfo = resolveInfo.activityInfo;
                    intent.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
                    return;
                }
            }
        }
    }

    private static boolean e(String str, Context context) {
        try {
            context.getPackageManager().getPackageInfo(str, 1);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    @Override // com.pushpole.sdk.a.a
    public com.pushpole.sdk.a.c a() {
        return com.pushpole.sdk.a.c.INTENT;
    }

    @Override // com.pushpole.sdk.a.a
    public void b(Context context) {
        Intent intent = new Intent();
        String str = this.f14275c;
        if (str != null && !str.isEmpty()) {
            intent.setAction(this.f14275c);
            com.pushpole.sdk.internal.log.f.m("Executing intent action. Extra: " + this.f14275c, new Object[0]);
        }
        List<String> list = this.f14274b;
        if (list != null && list.size() > 0) {
            for (int i8 = 0; i8 < this.f14274b.size(); i8++) {
                intent.addCategory(this.f14274b.get(i8));
                com.pushpole.sdk.internal.log.f.m("Executing intent action. Category: " + this.f14274b.toString(), new Object[0]);
            }
        }
        String str2 = this.f14273a;
        if (str2 != null) {
            intent.setData(Uri.parse(str2));
        }
        String str3 = this.f14276d;
        if (str3 != null && e(str3, context)) {
            intent.setPackage(this.f14276d);
        }
        d(context, intent);
        intent.setFlags(268435456);
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intent);
        } else {
            com.pushpole.sdk.internal.log.f.p("Intent action could not be resolved", new com.pushpole.sdk.internal.log.c("Action", this.f14275c, "Data", this.f14273a, "Categories", String.valueOf(this.f14274b)));
        }
    }

    @Override // com.pushpole.sdk.a.a
    public g4.j c() {
        g4.j jVarC = super.c();
        if (this.f14275c != null) {
            jVarC.put(Constants.a("tv\u0087|\u0082\u0081"), this.f14275c);
        }
        if (this.f14273a != null) {
            jVarC.put(Constants.a("\u0088\u0085|"), this.f14273a);
        }
        if (this.f14274b != null) {
            jVarC.put(Constants.a("vt\u0087xz\u0082\u0085\u008c"), new g4.d(this.f14274b));
        }
        if (this.f14277e != null) {
            jVarC.put(Constants.a("\u0085x\u0086\u0082\u007f\u0089x\u0085\u0086"), new g4.d(this.f14277e));
        }
        String str = this.f14276d;
        if (str != null && !str.isEmpty()) {
            jVarC.put(Constants.a("\u0080t\u0085~x\u0087r\u0083tv~tzxr\u0081t\u0080x"), this.f14276d);
        }
        return jVarC;
    }
}

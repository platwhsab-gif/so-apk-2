package l3;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.pushpole.sdk.Constants;

/* loaded from: classes.dex */
public final class i extends com.pushpole.sdk.a.a {

    /* renamed from: a, reason: collision with root package name */
    String f14278a;

    /* renamed from: b, reason: collision with root package name */
    String f14279b;

    @Override // com.pushpole.sdk.a.a
    public final com.pushpole.sdk.a.c a() {
        return com.pushpole.sdk.a.c.USER_ACTIVITY;
    }

    @Override // com.pushpole.sdk.a.a
    public final void b(Context context) {
        String str;
        Class<?> cls;
        try {
            String packageName = context.getPackageName();
            String str2 = this.f14278a;
            if (str2 == null || str2.isEmpty()) {
                throw new Exception("No activity name or package is received");
            }
            if (this.f14278a.startsWith(".")) {
                str = packageName + this.f14278a;
            } else {
                if (this.f14278a.contains(".")) {
                    try {
                        cls = Class.forName(this.f14278a);
                    } catch (ClassNotFoundException unused) {
                        str = packageName + "." + this.f14278a;
                    }
                    Intent intent = new Intent(context, cls);
                    intent.putExtra(Constants.a("\u0083\u0088\u0086{xrtv\u0087|\u0089|\u0087\u008crx\u008b\u0087\u0085t"), this.f14279b);
                    intent.setFlags(268435456);
                    context.startActivity(intent);
                }
                str = packageName + "." + this.f14278a;
            }
            cls = Class.forName(str);
            Intent intent2 = new Intent(context, cls);
            intent2.putExtra(Constants.a("\u0083\u0088\u0086{xrtv\u0087|\u0089|\u0087\u008crx\u008b\u0087\u0085t"), this.f14279b);
            intent2.setFlags(268435456);
            context.startActivity(intent2);
        } catch (Exception e8) {
            com.pushpole.sdk.internal.log.f.p("Failed to start user activity", new com.pushpole.sdk.internal.log.c("error", e8.getMessage(), "activity name", this.f14278a));
            Log.e("PushPole", "Failed to start activity", e8);
        }
    }

    @Override // com.pushpole.sdk.a.a
    public final g4.j c() {
        g4.j jVarC = super.c();
        jVarC.put(Constants.a("tv\u0087|\u0082\u0081rwt\u0087t"), this.f14278a);
        jVarC.put(Constants.a("\u0083\u0088\u0086{xrtv\u0087|\u0089|\u0087\u008crx\u008b\u0087\u0085t"), this.f14279b);
        return jVarC;
    }
}

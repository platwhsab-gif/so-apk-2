package t3;

import android.content.Context;
import com.pushpole.sdk.Constants;

/* loaded from: classes.dex */
public abstract class o extends h {

    /* renamed from: c, reason: collision with root package name */
    public boolean f16584c;

    /* renamed from: d, reason: collision with root package name */
    int f16585d;

    public static boolean d(Context context) {
        if (!(!e(context, Constants.a("\u008ax\u007fv\u0082\u0080x")))) {
            return false;
        }
        g(context);
        return true;
    }

    private static boolean e(Context context, String str) {
        g4.j jVarC = y3.b.e(context).c(Constants.a("\u0082\u0087~"));
        if (jVarC != null) {
            return jVarC.k(str, false);
        }
        return false;
    }

    private static void g(Context context) {
        g4.j jVarC = y3.b.e(context).c(Constants.a("\u0082\u0087~"));
        if (jVarC == null) {
            jVarC = new g4.j();
        }
        jVarC.p(Constants.a("\u008ax\u007fv\u0082\u0080x"), true);
        y3.b.e(context).f(Constants.a("\u0082\u0087~"), jVarC);
    }

    public final boolean f(Context context) {
        return this.f16585d > context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
    }

    public final boolean h() {
        return this.f16585d > 0;
    }
}

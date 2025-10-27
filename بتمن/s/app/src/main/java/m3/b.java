package m3;

import android.content.Context;
import com.pushpole.sdk.Constants;
import g4.j;

@c4.c
@c4.a
/* loaded from: classes.dex */
public final class b extends c {
    @Override // b4.c
    public final int a(Context context, j jVar) {
        com.pushpole.sdk.internal.log.f.m("Checking hidden app task", new Object[0]);
        boolean zG = y3.b.e(context).g("_$hde_check", false);
        boolean zB = new q3.b(context).b(context.getPackageName());
        if (zB != zG) {
            j jVar2 = new j();
            jVar2.p(Constants.a("{|wwx\u0081rt\u0083\u0083"), zB);
            c.b(context, jVar2, Constants.a("\u0087EL"));
            y3.b.e(context).l("_$hde_check", zB);
        }
        return b4.d.f2945g;
    }
}

package f4;

import android.content.Context;
import com.pushpole.sdk.Constants;
import g4.j;
import java.util.ArrayList;
import java.util.List;
import o3.p;

/* loaded from: classes.dex */
public class e implements b4.c {
    @Override // b4.c
    public final int a(Context context, j jVar) {
        String strA;
        if (jVar == null) {
            com.pushpole.sdk.internal.log.f.t("Null task passed to SubscribeTask, task execution aborted.", new Object[0]);
            return b4.d.f2946h;
        }
        try {
            strA = jVar.h(Constants.a("\u0087t\u0086~rtv\u0087|\u0082\u0081"), null);
        } catch (NumberFormatException unused) {
            com.pushpole.sdk.internal.log.f.q("No action defined for SubscribeTask", new Object[0]);
            strA = Constants.a("\u0086\u0088u\u0086v\u0085|ux");
        }
        p pVar = new p(context);
        String strH = jVar.h(Constants.a("\u0087\u0082\u0083|v\u0086"), null);
        if (strH == null) {
            com.pushpole.sdk.internal.log.f.t("No topic list given for SubscribeTask, aborting task", new Object[0]);
            return b4.d.f2946h;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : strH.split(";")) {
            arrayList.add(new x3.a(str));
        }
        List<x3.a> listC = pVar.c(strA, arrayList);
        if (listC.size() == 0) {
            return b4.d.f2945g;
        }
        jVar.put(Constants.a("\u0087\u0082\u0083|v\u0086"), p.b(listC));
        return b4.d.f2947i;
    }
}

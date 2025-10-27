package t3;

import com.pushpole.sdk.Constants;

/* loaded from: classes.dex */
public abstract class i {
    public static void b(h hVar, g4.j jVar) {
        hVar.f16446a = jVar.h(Constants.a("\u0080x\u0086\u0086tzxr|w"), null);
        if (jVar.containsKey(Constants.a("\u0085x\u0084\u0088x\u0086\u0087rwx\u007f|\u0089x\u0085\u008c"))) {
            hVar.f16524b = jVar.k(Constants.a("\u0085x\u0084\u0088x\u0086\u0087rwx\u007f|\u0089x\u0085\u008c"), false);
        }
        if (hVar instanceof o) {
            String strH = jVar.h(Constants.a("\u0082\u0087~"), "");
            o oVar = (o) hVar;
            if (strH.isEmpty() || !strH.equals(Constants.a("\u008ax\u007fv\u0082\u0080x"))) {
                oVar.f16584c = false;
            } else {
                oVar.f16584c = true;
            }
            int iC = jVar.c(Constants.a("t\u0089rv\u0082wx"), -1);
            if (iC > 0) {
                oVar.f16585d = iC;
            }
        }
    }

    public abstract h a(g4.j jVar);
}

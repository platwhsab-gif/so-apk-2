package f4;

import android.content.Context;
import android.util.Log;
import com.pushpole.sdk.Constants;
import g4.j;
import o3.n;
import u3.e;

@c4.c
/* loaded from: classes.dex */
public class d implements b4.c {
    @Override // b4.c
    public final int a(Context context, j jVar) {
        int iF = k3.f.b(context).f();
        n nVar = new n(context);
        if (iF == 0) {
            nVar.a();
            return b4.d.f2945g;
        }
        if (iF != 1) {
            if (iF == 2) {
                return b4.d.f2945g;
            }
            com.pushpole.sdk.internal.log.f.t("Invalid value for Sender Info Token State: %d", Integer.valueOf(iF));
            return b4.d.f2946h;
        }
        String strA = k3.f.b(context).a();
        if (strA == null) {
            k3.f.b(context).c(0);
        } else {
            new e.a();
            q3.c cVar = new q3.c(context);
            q3.d dVar = new q3.d(context);
            new q3.b(context);
            u3.e eVarC = e.a.c(context, cVar, dVar);
            try {
                Log.i("PushPole", "Trying to register to PushPole");
                j jVar2 = new j();
                jVar2.put(Constants.a("\u0087DC"), eVarC.b());
                jVar2.put(Constants.a("\u0087\u0082~x\u0081"), strA);
                jVar2.put(Constants.a("\u0080x\u0086\u0086tzxr|w"), g4.b.b(15));
                new w3.d(context).b(jVar2);
            } catch (Exception e8) {
                com.pushpole.sdk.internal.log.f.q("Sending Upstream Message failed in ServerRegisterTask class - " + e8.getLocalizedMessage(), new Object[0]);
                Log.e("PushPole", "Sending upstream message failed", e8);
            }
        }
        return b4.d.f2947i;
    }
}

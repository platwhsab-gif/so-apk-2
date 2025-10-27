package o3;

import android.content.Context;
import com.pushpole.sdk.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class p implements n3.a {

    /* renamed from: a, reason: collision with root package name */
    private Context f15393a;

    public p(Context context) {
        this.f15393a = context;
    }

    public static String b(List<x3.a> list) {
        StringBuilder sb = new StringBuilder();
        for (int i8 = 0; i8 < list.size(); i8++) {
            if (i8 != 0) {
                sb.append(';');
            }
            sb.append(list.get(i8).f18733a);
        }
        return sb.toString();
    }

    @Override // n3.a
    public final void a(t3.h hVar) {
        t3.s sVar = (t3.s) hVar;
        List<x3.a> listC = c(Constants.a("\u0086\u0088u\u0086v\u0085|ux"), sVar.f16588c);
        List<x3.a> listC2 = c(Constants.a("\u0088\u0081\u0086\u0088u\u0086v\u0085|ux"), sVar.f16589d);
        if (listC.size() > 0) {
            com.pushpole.sdk.internal.log.f.q("Subscribing topics failed, scheduling task", new Object[0]);
            g4.j jVar = new g4.j();
            jVar.put(Constants.a("\u0087t\u0086~rtv\u0087|\u0082\u0081"), String.valueOf(Constants.a("\u0086\u0088u\u0086v\u0085|ux")));
            jVar.put(Constants.a("\u0087\u0082\u0083|v\u0086"), b(listC));
            b4.e.e(this.f15393a).h(f4.e.class, jVar, null);
        }
        if (listC2.size() > 0) {
            com.pushpole.sdk.internal.log.f.q("Unsubscribing topics failed, scheduling task", new Object[0]);
            g4.j jVar2 = new g4.j();
            jVar2.put(Constants.a("\u0087t\u0086~rtv\u0087|\u0082\u0081"), Constants.a("\u0088\u0081\u0086\u0088u\u0086v\u0085|ux"));
            jVar2.put(Constants.a("\u0087\u0082\u0083|v\u0086"), b(listC2));
            b4.e.e(this.f15393a).h(f4.e.class, jVar2, null);
        }
    }

    public final List<x3.a> c(String str, List<x3.a> list) {
        String str2;
        com.pushpole.sdk.internal.log.c cVar;
        x3.c cVar2 = new x3.c(this.f15393a);
        ArrayList arrayList = new ArrayList();
        for (x3.a aVar : list) {
            try {
                if (str.equals(Constants.a("\u0086\u0088u\u0086v\u0085|ux"))) {
                    com.pushpole.sdk.internal.log.f.l("Subscribing to topic", new com.pushpole.sdk.internal.log.c("Topic", aVar.f18733a));
                    cVar2.a(aVar.f18733a);
                    x3.b.a();
                    x3.b.b(this.f15393a, aVar.f18733a, 0);
                } else if (str.equals(Constants.a("\u0088\u0081\u0086\u0088u\u0086v\u0085|ux"))) {
                    com.pushpole.sdk.internal.log.f.l("Unsubscribing from topic", new com.pushpole.sdk.internal.log.c("Topic", aVar.f18733a));
                    cVar2.c(aVar.f18733a);
                    x3.b.a();
                    x3.b.b(this.f15393a, aVar.f18733a, 1);
                }
            } catch (IOException e8) {
                com.pushpole.sdk.internal.log.f.p("Topic subscription/unsubscription failed - " + e8.getLocalizedMessage(), new com.pushpole.sdk.internal.log.c("Topic", aVar.f18733a));
                arrayList.add(aVar);
            } catch (IllegalArgumentException e9) {
                str2 = "Error subscribing/unsubscribing to topic - " + e9.getLocalizedMessage();
                cVar = new com.pushpole.sdk.internal.log.c("Error", e9.getMessage());
                com.pushpole.sdk.internal.log.f.p(str2, cVar);
            } catch (k3.e e10) {
                str2 = "Error subscribing/unsubscribing to topic - " + e10.getLocalizedMessage();
                cVar = new com.pushpole.sdk.internal.log.c("Error", e10.getMessage());
                com.pushpole.sdk.internal.log.f.p(str2, cVar);
            }
        }
        return arrayList;
    }
}

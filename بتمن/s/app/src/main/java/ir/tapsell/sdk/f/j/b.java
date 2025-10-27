package ir.tapsell.sdk.f.j;

import android.content.Context;
import ir.tapsell.sdk.models.requestModels.userExtraInfo.CellInfo;
import ir.tapsell.sdk.models.requestModels.userExtraInfo.UserExtraInfo;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private final Context f13226a;

    /* renamed from: b, reason: collision with root package name */
    private final c f13227b;

    public b(Context context) {
        this.f13226a = context;
        this.f13227b = new c(context);
    }

    public void a() {
        if (this.f13227b.j()) {
            this.f13227b.k();
            if (this.f13227b.i()) {
                ArrayList arrayList = new ArrayList(this.f13227b.d());
                if (arrayList.isEmpty()) {
                    return;
                }
                UserExtraInfo userExtraInfoH = y5.b.I().h();
                if (userExtraInfoH.cellList == null) {
                    userExtraInfoH.cellList = new ArrayList();
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    a aVar = (a) it.next();
                    CellInfo cellInfo = new CellInfo();
                    cellInfo.radio = aVar.a();
                    cellInfo.cid = aVar.k();
                    cellInfo.lac = aVar.l();
                    cellInfo.mcc = aVar.m();
                    cellInfo.mnc = aVar.n();
                    cellInfo.psc = aVar.p();
                    userExtraInfoH.cellList.add(cellInfo);
                }
            }
        }
    }
}

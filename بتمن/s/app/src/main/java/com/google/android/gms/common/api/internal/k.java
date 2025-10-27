package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
final class k extends p {

    /* renamed from: h, reason: collision with root package name */
    private final Map<Api.Client, h> f5705h;

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ zaaw f5706i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(zaaw zaawVar, Map<Api.Client, h> map) {
        super(zaawVar, null);
        this.f5706i = zaawVar;
        this.f5705h = map;
    }

    @Override // com.google.android.gms.common.api.internal.p
    public final void a() {
        com.google.android.gms.common.internal.zal zalVar = new com.google.android.gms.common.internal.zal(this.f5706i.f5756d);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Api.Client client : this.f5705h.keySet()) {
            if (!client.l() || this.f5705h.get(client).f5699c) {
                arrayList2.add(client);
            } else {
                arrayList.add(client);
            }
        }
        int iB = -1;
        int i8 = 0;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            while (i8 < size) {
                iB = zalVar.b(this.f5706i.f5755c, (Api.Client) arrayList.get(i8));
                i8++;
                if (iB != 0) {
                    break;
                }
            }
        } else {
            int size2 = arrayList2.size();
            while (i8 < size2) {
                iB = zalVar.b(this.f5706i.f5755c, (Api.Client) arrayList2.get(i8));
                i8++;
                if (iB == 0) {
                    break;
                }
            }
        }
        if (iB != 0) {
            ConnectionResult connectionResult = new ConnectionResult(iB, null);
            zaaw zaawVar = this.f5706i;
            zaawVar.f5753a.k(new i(this, zaawVar, connectionResult));
            return;
        }
        zaaw zaawVar2 = this.f5706i;
        if (zaawVar2.f5765m && zaawVar2.f5763k != null) {
            zaawVar2.f5763k.u();
        }
        for (Api.Client client2 : this.f5705h.keySet()) {
            h hVar = this.f5705h.get(client2);
            if (!client2.l() || zalVar.b(this.f5706i.f5755c, client2) == 0) {
                client2.i(hVar);
            } else {
                zaaw zaawVar3 = this.f5706i;
                zaawVar3.f5753a.k(new j(this, zaawVar3, hVar));
            }
        }
    }
}

package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Api;
import java.util.ArrayList;

/* loaded from: classes.dex */
final class l extends p {

    /* renamed from: h, reason: collision with root package name */
    private final ArrayList<Api.Client> f5711h;

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ zaaw f5712i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(zaaw zaawVar, ArrayList<Api.Client> arrayList) {
        super(zaawVar, null);
        this.f5712i = zaawVar;
        this.f5711h = arrayList;
    }

    @Override // com.google.android.gms.common.api.internal.p
    public final void a() {
        zaaw zaawVar = this.f5712i;
        zaawVar.f5753a.f5808t.f5786m = zaaw.x(zaawVar);
        ArrayList<Api.Client> arrayList = this.f5711h;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            Api.Client client = arrayList.get(i8);
            zaaw zaawVar2 = this.f5712i;
            client.d(zaawVar2.f5767o, zaawVar2.f5753a.f5808t.f5786m);
        }
    }
}

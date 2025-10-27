package o3;

import android.content.Context;

/* loaded from: classes.dex */
public final class r implements n3.a {

    /* renamed from: a, reason: collision with root package name */
    private Context f15396a;

    public r(Context context) {
        this.f15396a = context;
    }

    @Override // n3.a
    public final void a(t3.h hVar) {
        t3.r rVar = (t3.r) hVar;
        y3.b bVarE = y3.b.e(this.f15396a);
        String strE = rVar.e();
        try {
            for (String str : strE.substring(1, strE.length() - 1).split(", ")) {
                bVarE.h(str);
            }
        } catch (Exception e8) {
            com.pushpole.sdk.internal.log.f.q("Failed to remove config:\n" + e8.getMessage(), new Object[0]);
        }
        g4.j jVarD = rVar.d();
        if (jVarD != null) {
            try {
                for (String str2 : jVarD.keySet()) {
                    if (jVarD.get(str2) instanceof String) {
                        bVarE.k(str2, (String) jVarD.get(str2));
                    }
                }
            } catch (Exception e9) {
                com.pushpole.sdk.internal.log.f.t("Failed to update store:\n" + e9.getMessage(), new Object[0]);
            }
        }
    }
}

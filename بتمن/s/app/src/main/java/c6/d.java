package c6;

import ir.tapsell.sdk.models.responseModels.TokenModel;
import java.io.IOException;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.z;
import x7.r;
import y5.g;

/* loaded from: classes.dex */
public class d implements okhttp3.b {
    @Override // okhttp3.b
    public z a(d0 d0Var, b0 b0Var) throws IOException {
        r<TokenModel> rVarE = ((a) c.a(a.class)).h(y5.b.I().A()).e();
        if (!rVarE.e()) {
            return null;
        }
        g.e(rVarE.a().getToken());
        return b0Var.F().g().c("authorization", y5.d.a()).b();
    }
}

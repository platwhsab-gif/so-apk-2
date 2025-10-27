package o3;

import android.content.Context;
import com.pushpole.sdk.Constants;

/* loaded from: classes.dex */
public final class b implements n3.a {

    /* renamed from: a, reason: collision with root package name */
    private Context f15364a;

    public b(Context context) {
        this.f15364a = context;
    }

    @Override // n3.a
    public final void a(t3.h hVar) {
        w3.c cVarA = w3.c.a(this.f15364a);
        String strA = Constants.a("\u0087EL");
        g4.j jVar = new g4.j();
        jVar.p(Constants.a("{|wwx\u0081rt\u0083\u0083"), new q3.b(this.f15364a).b(this.f15364a.getPackageName()));
        cVarA.d(strA, jVar);
    }
}

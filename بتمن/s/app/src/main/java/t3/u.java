package t3;

import com.pushpole.sdk.Constants;
import t3.h;

/* loaded from: classes.dex */
public final class u extends h {

    /* renamed from: c, reason: collision with root package name */
    public String f16590c;

    /* renamed from: d, reason: collision with root package name */
    public int f16591d;

    public static class a extends i {
        @Override // t3.i
        public final h a(g4.j jVar) {
            com.pushpole.sdk.internal.log.f.h("[Sentry] Building sentry message", new Object[0]);
            u uVar = new u();
            uVar.f16590c = jVar.h(Constants.a("\u0088\u0086x\u0085rw\u0086\u0081"), "");
            int iC = jVar.c(Constants.a("\u0088\u0086x\u0085r\u0083x\u0085vx\u0081\u0087"), 100);
            uVar.f16591d = iC;
            if (iC > 100 || iC < 0) {
                uVar.f16591d = 100;
            }
            return uVar;
        }
    }

    @Override // t3.h
    public final h.a c() {
        return h.a.CONFIG_USER_SENTRY;
    }
}

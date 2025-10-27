package t3;

import com.pushpole.sdk.Constants;
import t3.h;

/* loaded from: classes.dex */
public final class l extends h {

    /* renamed from: c, reason: collision with root package name */
    public String f16550c = "";

    /* renamed from: d, reason: collision with root package name */
    public String f16551d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f16552e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f16553f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f16554g = "";

    public static class a extends i {
        @Override // t3.i
        public final h a(g4.j jVar) {
            l lVar = new l();
            String strH = jVar.h(Constants.a("\u0086\u0087t\u0087x"), "");
            if ("on".equalsIgnoreCase(strH)) {
                lVar.f16550c = "on";
            } else if ("off".equalsIgnoreCase(strH)) {
                lVar.f16550c = "off";
            }
            String strH2 = jVar.h(Constants.a("\u0086v\u0085xx\u0081r\u0086x\u0085\u0089|vx"), "");
            if ("on".equalsIgnoreCase(strH2)) {
                lVar.f16551d = "on";
            } else if ("off".equalsIgnoreCase(strH2)) {
                lVar.f16551d = "off";
            }
            String strH3 = jVar.h(Constants.a("u\u0082\u0082\u0087"), "");
            if ("on".equalsIgnoreCase(strH3)) {
                lVar.f16552e = "on";
            } else if ("off".equalsIgnoreCase(strH3)) {
                lVar.f16552e = "off";
            }
            String strH4 = jVar.h(Constants.a("t\u0083\u0083rv{t\u0081zx"), "");
            if ("on".equalsIgnoreCase(strH4)) {
                lVar.f16554g = "on";
            } else if ("off".equalsIgnoreCase(strH4)) {
                lVar.f16554g = "off";
            }
            String strH5 = jVar.h(Constants.a("v\u0082\u0081\u0081xv\u0087|\u0089|\u0087\u008c"), "");
            if ("on".equalsIgnoreCase(strH5)) {
                lVar.f16553f = "on";
            } else if ("off".equalsIgnoreCase(strH5)) {
                lVar.f16553f = "off";
            }
            return lVar;
        }
    }

    @Override // t3.h
    public final h.a c() {
        return h.a.CONNECTIVITY_INFO;
    }
}

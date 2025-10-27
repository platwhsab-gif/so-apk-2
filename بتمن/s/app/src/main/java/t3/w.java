package t3;

import com.pushpole.sdk.Constants;
import t3.h;

/* loaded from: classes.dex */
public final class w extends o {

    /* renamed from: e, reason: collision with root package name */
    public String f16592e;

    /* renamed from: f, reason: collision with root package name */
    public String f16593f;

    public static class a extends i {
        @Override // t3.i
        public final h a(g4.j jVar) {
            w wVar = new w();
            i.b(wVar, jVar);
            wVar.f16592e = jVar.h(Constants.a("\u0088\u0085\u007f"), null);
            wVar.f16593f = jVar.h(Constants.a("\u0080x\u0086\u0086tzxr|w"), null);
            return wVar;
        }
    }

    @Override // t3.h
    public final h.a c() {
        return h.a.WEBVIEW_NOT_SHOW_NOTIFICATION;
    }
}

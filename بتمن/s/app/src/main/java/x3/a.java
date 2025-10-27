package x3;

import com.pushpole.sdk.Constants;
import g4.j;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public String f18733a;

    /* renamed from: b, reason: collision with root package name */
    private String f18734b;

    public a() {
    }

    public a(String str) {
        this.f18733a = str;
    }

    public a(String str, String str2) {
        this.f18733a = str;
        this.f18734b = str2;
    }

    public final j a() {
        j jVar = new j();
        jVar.put(Constants.a("\u0087\u0082\u0083|v"), this.f18733a);
        jVar.put(Constants.a("\u0086\u0087t\u0087\u0088\u0086"), this.f18734b);
        jVar.put(Constants.a("\u0087|\u0080x"), String.valueOf(System.currentTimeMillis()));
        return jVar;
    }
}

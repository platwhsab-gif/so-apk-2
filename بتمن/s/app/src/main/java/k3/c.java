package k3;

import com.pushpole.sdk.Constants;
import g4.j;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private String f14004a;

    /* renamed from: b, reason: collision with root package name */
    private int f14005b;

    public c(String str, int i8) {
        this.f14004a = str;
        this.f14005b = i8;
    }

    public static c a(j jVar) {
        return new c(jVar.h(Constants.a("u|zrv\u0082\u0081\u0087x\u0081\u0087"), null), jVar.c(Constants.a("u\u0087\u0081r|w"), -1));
    }

    public int b() {
        return this.f14005b;
    }

    public String c() {
        return this.f14004a;
    }

    public j d() {
        j jVar = new j();
        jVar.put(Constants.a("u|zrv\u0082\u0081\u0087x\u0081\u0087"), c());
        jVar.n(Constants.a("u\u0087\u0081r|w"), b());
        return jVar;
    }

    public String toString() {
        return d().i().toString();
    }
}

package l7;

import java.io.IOException;
import java.net.Socket;
import javax.net.ssl.SSLSocket;
import n7.g;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.i;
import okhttp3.j;
import okhttp3.r;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static a f14403a;

    public abstract void a(r.a aVar, String str);

    public abstract void b(r.a aVar, String str, String str2);

    public abstract void c(j jVar, SSLSocket sSLSocket, boolean z8);

    public abstract int d(b0.a aVar);

    public abstract boolean e(i iVar, n7.c cVar);

    public abstract Socket f(i iVar, okhttp3.a aVar, g gVar);

    public abstract boolean g(okhttp3.a aVar, okhttp3.a aVar2);

    public abstract n7.c h(i iVar, okhttp3.a aVar, g gVar, d0 d0Var);

    public abstract void i(i iVar, n7.c cVar);

    public abstract n7.d j(i iVar);

    public abstract IOException k(okhttp3.d dVar, IOException iOException);
}

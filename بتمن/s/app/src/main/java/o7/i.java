package o7;

import java.net.Proxy;
import okhttp3.s;
import okhttp3.z;

/* loaded from: classes.dex */
public final class i {
    public static String a(z zVar, Proxy.Type type) {
        StringBuilder sb = new StringBuilder();
        sb.append(zVar.f());
        sb.append(' ');
        boolean zB = b(zVar, type);
        s sVarI = zVar.i();
        if (zB) {
            sb.append(sVarI);
        } else {
            sb.append(c(sVarI));
        }
        sb.append(" HTTP/1.1");
        return sb.toString();
    }

    private static boolean b(z zVar, Proxy.Type type) {
        return !zVar.e() && type == Proxy.Type.HTTP;
    }

    public static String c(s sVar) {
        String strH = sVar.h();
        String strJ = sVar.j();
        if (strJ == null) {
            return strH;
        }
        return strH + '?' + strJ;
    }
}

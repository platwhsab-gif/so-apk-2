package o2;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* loaded from: classes.dex */
public class b0 extends m {

    /* renamed from: h, reason: collision with root package name */
    public final p f15144h;

    /* renamed from: i, reason: collision with root package name */
    public final int f15145i;

    public b0(IOException iOException, p pVar, int i8, int i9) {
        super(iOException, b(i8, i9));
        this.f15144h = pVar;
        this.f15145i = i9;
    }

    public b0(String str, IOException iOException, p pVar, int i8, int i9) {
        super(str, iOException, b(i8, i9));
        this.f15144h = pVar;
        this.f15145i = i9;
    }

    public b0(String str, p pVar, int i8, int i9) {
        super(str, b(i8, i9));
        this.f15144h = pVar;
        this.f15145i = i9;
    }

    public b0(p pVar, int i8, int i9) {
        super(b(i8, i9));
        this.f15144h = pVar;
        this.f15145i = i9;
    }

    private static int b(int i8, int i9) {
        if (i8 == 2000 && i9 == 1) {
            return 2001;
        }
        return i8;
    }

    public static b0 c(IOException iOException, p pVar, int i8) {
        String message = iOException.getMessage();
        int i9 = iOException instanceof SocketTimeoutException ? 2002 : iOException instanceof InterruptedIOException ? 1004 : (message == null || !s2.b.e(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        return i9 == 2007 ? new a0(iOException, pVar) : new b0(iOException, pVar, i9, i8);
    }
}

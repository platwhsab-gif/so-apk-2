package o2;

import java.io.IOException;

/* loaded from: classes.dex */
public class m extends IOException {

    /* renamed from: g, reason: collision with root package name */
    public final int f15225g;

    public m(int i8) {
        this.f15225g = i8;
    }

    public m(String str, int i8) {
        super(str);
        this.f15225g = i8;
    }

    public m(String str, Throwable th, int i8) {
        super(str, th);
        this.f15225g = i8;
    }

    public m(Throwable th, int i8) {
        super(th);
        this.f15225g = i8;
    }

    public static boolean a(IOException iOException) {
        for (IOException cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof m) && ((m) cause).f15225g == 2008) {
                return true;
            }
        }
        return false;
    }
}

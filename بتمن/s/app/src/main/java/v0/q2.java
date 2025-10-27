package v0;

import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import v0.i;

/* loaded from: classes.dex */
public class q2 extends Exception implements i {

    /* renamed from: i, reason: collision with root package name */
    public static final i.a<q2> f17514i = new i.a() { // from class: v0.p2
        @Override // v0.i.a
        public final i a(Bundle bundle) {
            return new q2(bundle);
        }
    };

    /* renamed from: g, reason: collision with root package name */
    public final int f17515g;

    /* renamed from: h, reason: collision with root package name */
    public final long f17516h;

    protected q2(Bundle bundle) {
        this(bundle.getString(d(2)), c(bundle), bundle.getInt(d(0), 1000), bundle.getLong(d(1), SystemClock.elapsedRealtime()));
    }

    protected q2(String str, Throwable th, int i8, long j8) {
        super(str, th);
        this.f17515g = i8;
        this.f17516h = j8;
    }

    private static RemoteException a(String str) {
        return new RemoteException(str);
    }

    private static Throwable b(Class<?> cls, String str) throws Exception {
        return (Throwable) cls.getConstructor(String.class).newInstance(str);
    }

    private static Throwable c(Bundle bundle) {
        String string = bundle.getString(d(3));
        String string2 = bundle.getString(d(4));
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            Class<?> cls = Class.forName(string, true, q2.class.getClassLoader());
            Throwable thB = Throwable.class.isAssignableFrom(cls) ? b(cls, string2) : null;
            if (thB != null) {
                return thB;
            }
        } catch (Throwable unused) {
        }
        return a(string2);
    }

    protected static String d(int i8) {
        return Integer.toString(i8, 36);
    }
}

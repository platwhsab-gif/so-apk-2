package v0;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.IOException;
import v0.i;

/* loaded from: classes.dex */
public final class r extends q2 {

    /* renamed from: q, reason: collision with root package name */
    public static final i.a<r> f17518q = new i.a() { // from class: v0.q
        @Override // v0.i.a
        public final i a(Bundle bundle) {
            return r.e(bundle);
        }
    };

    /* renamed from: j, reason: collision with root package name */
    public final int f17519j;

    /* renamed from: k, reason: collision with root package name */
    public final String f17520k;

    /* renamed from: l, reason: collision with root package name */
    public final int f17521l;

    /* renamed from: m, reason: collision with root package name */
    public final r1 f17522m;

    /* renamed from: n, reason: collision with root package name */
    public final int f17523n;

    /* renamed from: o, reason: collision with root package name */
    public final u1.v f17524o;

    /* renamed from: p, reason: collision with root package name */
    final boolean f17525p;

    private r(int i8, Throwable th, int i9) {
        this(i8, th, null, i9, null, -1, null, 4, false);
    }

    private r(int i8, Throwable th, String str, int i9, String str2, int i10, r1 r1Var, int i11, boolean z8) {
        this(k(i8, str, str2, i10, r1Var, i11), th, i9, i8, str2, i10, r1Var, i11, null, SystemClock.elapsedRealtime(), z8);
    }

    private r(Bundle bundle) {
        super(bundle);
        this.f17519j = bundle.getInt(q2.d(1001), 2);
        this.f17520k = bundle.getString(q2.d(1002));
        this.f17521l = bundle.getInt(q2.d(1003), -1);
        Bundle bundle2 = bundle.getBundle(q2.d(1004));
        this.f17522m = bundle2 == null ? null : (r1) r1.N.a(bundle2);
        this.f17523n = bundle.getInt(q2.d(1005), 4);
        this.f17525p = bundle.getBoolean(q2.d(1006), false);
        this.f17524o = null;
    }

    private r(String str, Throwable th, int i8, int i9, String str2, int i10, r1 r1Var, int i11, u1.v vVar, long j8, boolean z8) {
        super(str, th, i8, j8);
        p2.a.a(!z8 || i9 == 1);
        p2.a.a(th != null || i9 == 3);
        this.f17519j = i9;
        this.f17520k = str2;
        this.f17521l = i10;
        this.f17522m = r1Var;
        this.f17523n = i11;
        this.f17524o = vVar;
        this.f17525p = z8;
    }

    public static /* synthetic */ r e(Bundle bundle) {
        return new r(bundle);
    }

    public static r g(Throwable th, String str, int i8, r1 r1Var, int i9, boolean z8, int i10) {
        return new r(1, th, null, i10, str, i8, r1Var, r1Var == null ? 4 : i9, z8);
    }

    public static r h(IOException iOException, int i8) {
        return new r(0, iOException, i8);
    }

    @Deprecated
    public static r i(RuntimeException runtimeException) {
        return j(runtimeException, 1000);
    }

    public static r j(RuntimeException runtimeException, int i8) {
        return new r(2, runtimeException, i8);
    }

    private static String k(int i8, String str, String str2, int i9, r1 r1Var, int i10) {
        String str3;
        if (i8 == 0) {
            str3 = "Source error";
        } else if (i8 != 1) {
            str3 = i8 != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            str3 = str2 + " error, index=" + i9 + ", format=" + r1Var + ", format_supported=" + p2.m0.W(i10);
        }
        if (TextUtils.isEmpty(str)) {
            return str3;
        }
        return str3 + ": " + str;
    }

    r f(u1.v vVar) {
        return new r((String) p2.m0.j(getMessage()), getCause(), this.f17515g, this.f17519j, this.f17520k, this.f17521l, this.f17522m, this.f17523n, vVar, this.f17516h, this.f17525p);
    }

    public Exception l() {
        p2.a.f(this.f17519j == 1);
        return (Exception) p2.a.e(getCause());
    }

    public IOException m() {
        p2.a.f(this.f17519j == 0);
        return (IOException) p2.a.e(getCause());
    }

    public RuntimeException n() {
        p2.a.f(this.f17519j == 2);
        return (RuntimeException) p2.a.e(getCause());
    }
}

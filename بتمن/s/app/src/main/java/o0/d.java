package o0;

import android.util.Log;

/* loaded from: classes.dex */
public class d implements e {

    /* renamed from: c, reason: collision with root package name */
    private static volatile e[] f15135c = new e[0];

    /* renamed from: d, reason: collision with root package name */
    private static volatile boolean f15136d = true;

    /* renamed from: a, reason: collision with root package name */
    protected final String f15137a;

    /* renamed from: b, reason: collision with root package name */
    protected final boolean f15138b;

    public d(String str) {
        this(str, true);
    }

    public d(String str, boolean z8) {
        this.f15137a = str;
        this.f15138b = z8;
    }

    public static void j(boolean z8) {
        f15136d = z8;
    }

    @Override // o0.e
    public void a(int i8, String str, String str2, Throwable th) {
        if (this.f15138b) {
            if (f15136d) {
                Log.println(i8, str, str2 + (th == null ? "" : '\n' + Log.getStackTraceString(th)));
            }
            e[] eVarArr = f15135c;
            if (eVarArr.length > 0) {
                for (e eVar : eVarArr) {
                    if (eVar != null) {
                        eVar.a(i8, str, str2, th);
                    }
                }
            }
        }
    }

    public void b(String str) {
        a(3, this.f15137a, str, null);
    }

    public void c(String str, Object... objArr) {
        a(3, this.f15137a, String.format(str, objArr), null);
    }

    public void d(String str) {
        a(6, this.f15137a, str, null);
    }

    public void e(String str, Object... objArr) {
        a(6, this.f15137a, String.format(str, objArr), null);
    }

    public void f(Throwable th) {
        String message = th.getMessage();
        String str = this.f15137a;
        if (message == null) {
            message = "empty message";
        }
        a(6, str, message, th);
    }

    public void g(Throwable th, String str, Object... objArr) {
        a(6, this.f15137a, String.format(str, objArr), th);
    }

    public void h(String str) {
        a(4, this.f15137a, str, null);
    }

    public void i(String str, Object... objArr) {
        a(4, this.f15137a, String.format(str, objArr), null);
    }

    public void k(String str) {
        a(5, this.f15137a, str, null);
    }

    public void l(String str, Object... objArr) {
        a(5, this.f15137a, String.format(str, objArr), null);
    }

    public void m(Throwable th, String str, Object... objArr) {
        a(5, this.f15137a, String.format(str, objArr), th);
    }
}

package ir.tapsell.sdk.utils;

/* loaded from: classes.dex */
public class f {

    /* renamed from: b, reason: collision with root package name */
    private static f f13395b;

    /* renamed from: a, reason: collision with root package name */
    private String f13396a = "";

    public static synchronized f a() {
        if (f13395b == null) {
            f13395b = new f();
        }
        return f13395b;
    }

    private String b(StackTraceElement[] stackTraceElementArr) {
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            sb.append(stackTraceElement.toString());
            sb.append("\n");
        }
        return sb.toString();
    }

    public void c(String str) {
        this.f13396a = str;
    }

    public String d() {
        String str = this.f13396a;
        return str == null ? "" : str;
    }

    public void e(StackTraceElement[] stackTraceElementArr) {
        this.f13396a = b(stackTraceElementArr);
    }

    public String f() {
        return (g.i() == null || !g.i().isStackTraceEnabled()) ? "" : d();
    }
}

package ir.tapsell.sdk.i;

/* loaded from: classes.dex */
public class d extends Exception {

    /* renamed from: g, reason: collision with root package name */
    f f13265g;

    public d(int i8, String str) {
        this(new f(i8, str));
    }

    public d(int i8, String str, Exception exc) {
        this(new f(i8, str), exc);
    }

    public d(f fVar) {
        this(fVar, (Exception) null);
    }

    public d(f fVar, Exception exc) {
        super(fVar.a(), exc);
        this.f13265g = fVar;
    }
}

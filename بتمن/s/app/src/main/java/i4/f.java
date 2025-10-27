package i4;

/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f12286a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12287b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12288c;

    public f(String str, String str2, long j8) {
        this.f12286a = str;
        this.f12287b = str2;
        this.f12288c = j8;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f12286a.equals(fVar.f12286a) && this.f12287b.equals(fVar.f12287b) && this.f12288c == fVar.f12288c;
    }
}

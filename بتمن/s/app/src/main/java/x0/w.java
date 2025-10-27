package x0;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final int f18611a;

    /* renamed from: b, reason: collision with root package name */
    public final float f18612b;

    public w(int i8, float f8) {
        this.f18611a = i8;
        this.f18612b = f8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w.class != obj.getClass()) {
            return false;
        }
        w wVar = (w) obj;
        return this.f18611a == wVar.f18611a && Float.compare(wVar.f18612b, this.f18612b) == 0;
    }

    public int hashCode() {
        return ((527 + this.f18611a) * 31) + Float.floatToIntBits(this.f18612b);
    }
}

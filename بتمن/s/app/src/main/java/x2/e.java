package x2;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;

@KeepForSdk
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private final Class<?> f18706a;

    /* renamed from: b, reason: collision with root package name */
    private final int f18707b;

    /* renamed from: c, reason: collision with root package name */
    private final int f18708c;

    private e(Class<?> cls, int i8, int i9) {
        this.f18706a = (Class) Preconditions.l(cls, "Null dependency anInterface.");
        this.f18707b = i8;
        this.f18708c = i9;
    }

    @KeepForSdk
    public static e a(Class<?> cls) {
        return new e(cls, 1, 0);
    }

    public final Class<?> b() {
        return this.f18706a;
    }

    public final boolean c() {
        return this.f18707b == 1;
    }

    public final boolean d() {
        return this.f18708c == 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f18706a == eVar.f18706a && this.f18707b == eVar.f18707b && this.f18708c == eVar.f18708c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f18706a.hashCode() ^ 1000003) * 1000003) ^ this.f18707b) * 1000003) ^ this.f18708c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f18706a);
        sb.append(", required=");
        sb.append(this.f18707b == 1);
        sb.append(", direct=");
        sb.append(this.f18708c == 0);
        sb.append("}");
        return sb.toString();
    }
}

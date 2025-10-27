package y2;

import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* loaded from: classes.dex */
public class a<T> {

    /* renamed from: a, reason: collision with root package name */
    private final Class<T> f19119a;

    /* renamed from: b, reason: collision with root package name */
    private final T f19120b;

    @KeepForSdk
    public Class<T> a() {
        return this.f19119a;
    }

    public String toString() {
        return String.format("Event{type: %s, payload: %s}", this.f19119a, this.f19120b);
    }
}

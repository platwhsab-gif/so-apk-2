package o7;

import okhttp3.c0;
import okhttp3.u;

/* loaded from: classes.dex */
public final class h extends c0 {

    /* renamed from: h, reason: collision with root package name */
    private final String f15436h;

    /* renamed from: i, reason: collision with root package name */
    private final long f15437i;

    /* renamed from: j, reason: collision with root package name */
    private final v7.e f15438j;

    public h(String str, long j8, v7.e eVar) {
        this.f15436h = str;
        this.f15437i = j8;
        this.f15438j = eVar;
    }

    @Override // okhttp3.c0
    public long f() {
        return this.f15437i;
    }

    @Override // okhttp3.c0
    public u h() {
        String str = this.f15436h;
        if (str != null) {
            return u.c(str);
        }
        return null;
    }

    @Override // okhttp3.c0
    public v7.e r() {
        return this.f15438j;
    }
}

package z1;

import android.net.Uri;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
final class e {

    /* renamed from: a, reason: collision with root package name */
    private final LinkedHashMap<Uri, byte[]> f19230a;

    class a extends LinkedHashMap<Uri, byte[]> {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f19231g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(e eVar, int i8, float f8, boolean z8, int i9) {
            super(i8, f8, z8);
            this.f19231g = i9;
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<Uri, byte[]> entry) {
            return size() > this.f19231g;
        }
    }

    public e(int i8) {
        this.f19230a = new a(this, i8 + 1, 1.0f, false, i8);
    }

    public byte[] a(Uri uri) {
        if (uri == null) {
            return null;
        }
        return this.f19230a.get(uri);
    }

    public byte[] b(Uri uri, byte[] bArr) {
        return this.f19230a.put((Uri) p2.a.e(uri), (byte[]) p2.a.e(bArr));
    }

    public byte[] c(Uri uri) {
        return this.f19230a.remove(p2.a.e(uri));
    }
}

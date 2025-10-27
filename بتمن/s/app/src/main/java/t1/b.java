package t1;

import android.net.Uri;
import com.google.android.exoplayer2.offline.StreamKey;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import o2.k0;
import t1.a;

/* loaded from: classes.dex */
public final class b<T extends a<T>> implements k0.a<T> {

    /* renamed from: a, reason: collision with root package name */
    private final k0.a<? extends T> f16501a;

    /* renamed from: b, reason: collision with root package name */
    private final List<StreamKey> f16502b;

    public b(k0.a<? extends T> aVar, List<StreamKey> list) {
        this.f16501a = aVar;
        this.f16502b = list;
    }

    @Override // o2.k0.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public T a(Uri uri, InputStream inputStream) throws IOException {
        T tA = this.f16501a.a(uri, inputStream);
        List<StreamKey> list = this.f16502b;
        return (list == null || list.isEmpty()) ? tA : (T) tA.a(this.f16502b);
    }
}

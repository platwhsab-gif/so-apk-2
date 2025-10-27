package z0;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class u extends IOException {

    /* renamed from: g, reason: collision with root package name */
    public final o2.p f19213g;

    /* renamed from: h, reason: collision with root package name */
    public final Uri f19214h;

    /* renamed from: i, reason: collision with root package name */
    public final Map<String, List<String>> f19215i;

    /* renamed from: j, reason: collision with root package name */
    public final long f19216j;

    public u(o2.p pVar, Uri uri, Map<String, List<String>> map, long j8, Throwable th) {
        super(th);
        this.f19213g = pVar;
        this.f19214h = uri;
        this.f19215i = map;
        this.f19216j = j8;
    }
}

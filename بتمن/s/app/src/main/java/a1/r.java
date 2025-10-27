package a1;

import android.net.Uri;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public interface r {

    /* renamed from: a, reason: collision with root package name */
    public static final r f184a = new r() { // from class: a1.p
        @Override // a1.r
        public final l[] a() {
            return q.c();
        }

        @Override // a1.r
        public /* synthetic */ l[] b(Uri uri, Map map) {
            return q.a(this, uri, map);
        }
    };

    l[] a();

    l[] b(Uri uri, Map<String, List<String>> map);
}

package d2;

import android.os.Bundle;
import com.google.common.collect.q;
import java.util.ArrayList;
import java.util.List;
import v0.i;

/* loaded from: classes.dex */
public final class e implements v0.i {

    /* renamed from: h, reason: collision with root package name */
    public static final e f11165h = new e(q.r());

    /* renamed from: i, reason: collision with root package name */
    public static final i.a<e> f11166i = new i.a() { // from class: d2.d
        @Override // v0.i.a
        public final v0.i a(Bundle bundle) {
            return e.b(bundle);
        }
    };

    /* renamed from: g, reason: collision with root package name */
    public final q<b> f11167g;

    public e(List<b> list) {
        this.f11167g = q.n(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e b(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(c(0));
        return new e(parcelableArrayList == null ? q.r() : p2.c.b(b.f11129y, parcelableArrayList));
    }

    private static String c(int i8) {
        return Integer.toString(i8, 36);
    }
}

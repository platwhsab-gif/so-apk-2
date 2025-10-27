package v0;

import android.os.Bundle;
import v0.i;

/* loaded from: classes.dex */
public abstract class b3 implements i {

    /* renamed from: g, reason: collision with root package name */
    public static final i.a<b3> f17179g = new i.a() { // from class: v0.a3
        @Override // v0.i.a
        public final i a(Bundle bundle) {
            return b3.b(bundle);
        }
    };

    b3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static b3 b(Bundle bundle) {
        i.a aVar;
        int i8 = bundle.getInt(c(0), -1);
        if (i8 == 0) {
            aVar = u1.f17669j;
        } else if (i8 == 1) {
            aVar = o2.f17497i;
        } else if (i8 == 2) {
            aVar = l3.f17410j;
        } else {
            if (i8 != 3) {
                throw new IllegalArgumentException("Unknown RatingType: " + i8);
            }
            aVar = p3.f17508j;
        }
        return (b3) aVar.a(bundle);
    }

    private static String c(int i8) {
        return Integer.toString(i8, 36);
    }
}

package o3;

import android.content.Context;
import java.util.Comparator;

/* loaded from: classes.dex */
public final class q implements n3.a, n3.c {

    /* renamed from: a, reason: collision with root package name */
    public Context f15394a;

    public class a implements Comparator<q3.a> {
        public a() {
        }

        @Override // java.util.Comparator
        public final /* bridge */ /* synthetic */ int compare(q3.a aVar, q3.a aVar2) {
            long j8 = aVar.f16110i;
            long j9 = aVar2.f16110i;
            if (j8 < j9) {
                return -1;
            }
            return j8 > j9 ? 1 : 0;
        }
    }

    public q(Context context) {
        this.f15394a = context;
    }

    @Override // n3.a
    public final void a(t3.h hVar) {
    }

    @Override // n3.c
    public final void b(s3.d dVar) {
    }
}

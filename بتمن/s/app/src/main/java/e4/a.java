package e4;

import b4.d;
import b4.e;
import com.evernote.android.job.b;
import com.pushpole.sdk.internal.log.f;

/* loaded from: classes.dex */
final class a extends com.evernote.android.job.b {

    /* renamed from: j, reason: collision with root package name */
    private String f11351j;

    /* renamed from: e4.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0106a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11352a;

        static {
            int[] iArr = new int[d.a().length];
            f11352a = iArr;
            try {
                iArr[d.f2945g - 1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11352a[d.f2946h - 1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11352a[d.f2947i - 1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public a(String str) {
        this.f11351j = str;
    }

    @Override // com.evernote.android.job.b
    protected final b.c q(b.C0068b c0068b) {
        f.b(c());
        com.pushpole.sdk.internal.log.a.f(c());
        int i8 = C0106a.f11352a[e.e(c()).b(this.f11351j) - 1];
        if (i8 == 1) {
            return b.c.SUCCESS;
        }
        if (i8 != 2 && i8 == 3) {
            return b.c.RESCHEDULE;
        }
        return b.c.FAILURE;
    }
}

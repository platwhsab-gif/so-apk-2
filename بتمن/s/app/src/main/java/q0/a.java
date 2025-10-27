package q0;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.content.Context;
import com.evernote.android.job.l;

@TargetApi(24)
/* loaded from: classes.dex */
public class a extends com.evernote.android.job.v21.a {

    /* renamed from: q0.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0189a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15975a;

        static {
            int[] iArr = new int[l.f.values().length];
            f15975a = iArr;
            try {
                iArr[l.f.NOT_ROAMING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public a(Context context) {
        this(context, "JobProxy24");
    }

    public a(Context context, String str) {
        super(context, str);
    }

    @Override // com.evernote.android.job.v21.a, com.evernote.android.job.j
    public boolean a(l lVar) {
        try {
            return k(j().getPendingJob(lVar.m()), lVar);
        } catch (Exception e8) {
            this.f4400b.f(e8);
            return false;
        }
    }

    @Override // com.evernote.android.job.v21.a, com.evernote.android.job.j
    public void d(l lVar) {
        this.f4400b.k("plantPeriodicFlexSupport called although flex is supported");
        super.d(lVar);
    }

    @Override // com.evernote.android.job.v21.a
    protected int f(l.f fVar) {
        if (C0189a.f15975a[fVar.ordinal()] != 1) {
            return super.f(fVar);
        }
        return 3;
    }

    @Override // com.evernote.android.job.v21.a
    protected JobInfo.Builder i(JobInfo.Builder builder, long j8, long j9) {
        return builder.setPeriodic(j8, j9);
    }
}

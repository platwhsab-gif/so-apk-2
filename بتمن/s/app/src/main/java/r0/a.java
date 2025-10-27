package r0;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.content.Context;
import com.evernote.android.job.l;

@TargetApi(26)
/* loaded from: classes.dex */
public class a extends q0.a {

    /* renamed from: r0.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0191a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16322a;

        static {
            int[] iArr = new int[l.f.values().length];
            f16322a = iArr;
            try {
                iArr[l.f.METERED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public a(Context context) {
        super(context, "JobProxy26");
    }

    @Override // q0.a, com.evernote.android.job.v21.a
    protected int f(l.f fVar) {
        if (C0191a.f16322a[fVar.ordinal()] != 1) {
            return super.f(fVar);
        }
        return 4;
    }

    @Override // com.evernote.android.job.v21.a
    protected JobInfo.Builder g(l lVar, boolean z8) {
        return super.g(lVar, z8).setRequiresBatteryNotLow(lVar.C()).setRequiresStorageNotLow(lVar.F());
    }

    @Override // com.evernote.android.job.v21.a
    protected boolean k(JobInfo jobInfo, l lVar) {
        return jobInfo != null && jobInfo.getId() == lVar.m();
    }

    @Override // com.evernote.android.job.v21.a
    protected JobInfo.Builder n(l lVar, JobInfo.Builder builder) {
        return builder.setTransientExtras(lVar.s());
    }
}

package androidx.media.app;

import android.app.PendingIntent;
import android.content.res.Resources;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat;
import android.widget.RemoteViews;
import androidx.core.app.i;
import androidx.core.app.j;
import androidx.media.R;

/* loaded from: classes.dex */
public class c extends j.f {

    /* renamed from: e, reason: collision with root package name */
    int[] f2381e = null;

    /* renamed from: f, reason: collision with root package name */
    MediaSessionCompat.Token f2382f;

    /* renamed from: g, reason: collision with root package name */
    boolean f2383g;

    /* renamed from: h, reason: collision with root package name */
    PendingIntent f2384h;

    private RemoteViews o(j.a aVar) {
        boolean z8 = aVar.a() == null;
        RemoteViews remoteViews = new RemoteViews(this.f1710a.f1684a.getPackageName(), R.layout.notification_media_action);
        int i8 = R.id.action0;
        remoteViews.setImageViewResource(i8, aVar.e());
        if (!z8) {
            remoteViews.setOnClickPendingIntent(i8, aVar.a());
        }
        if (Build.VERSION.SDK_INT >= 15) {
            a.a(remoteViews, i8, aVar.j());
        }
        return remoteViews;
    }

    @Override // androidx.core.app.j.f
    public void b(i iVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            b.d(iVar.a(), b.b(b.a(), this.f2381e, this.f2382f));
        } else if (this.f2383g) {
            iVar.a().setOngoing(true);
        }
    }

    @Override // androidx.core.app.j.f
    public RemoteViews i(i iVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            return null;
        }
        return m();
    }

    @Override // androidx.core.app.j.f
    public RemoteViews j(i iVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            return null;
        }
        return n();
    }

    RemoteViews m() throws Resources.NotFoundException {
        int iMin = Math.min(this.f1710a.f1685b.size(), 5);
        RemoteViews remoteViewsC = c(false, p(iMin), false);
        remoteViewsC.removeAllViews(R.id.media_actions);
        if (iMin > 0) {
            for (int i8 = 0; i8 < iMin; i8++) {
                remoteViewsC.addView(R.id.media_actions, o(this.f1710a.f1685b.get(i8)));
            }
        }
        if (this.f2383g) {
            int i9 = R.id.cancel_action;
            remoteViewsC.setViewVisibility(i9, 0);
            remoteViewsC.setInt(i9, "setAlpha", this.f1710a.f1684a.getResources().getInteger(R.integer.cancel_button_image_alpha));
            remoteViewsC.setOnClickPendingIntent(i9, this.f2384h);
        } else {
            remoteViewsC.setViewVisibility(R.id.cancel_action, 8);
        }
        return remoteViewsC;
    }

    RemoteViews n() throws Resources.NotFoundException {
        RemoteViews remoteViewsC = c(false, q(), true);
        int size = this.f1710a.f1685b.size();
        int[] iArr = this.f2381e;
        int iMin = iArr == null ? 0 : Math.min(iArr.length, 3);
        remoteViewsC.removeAllViews(R.id.media_actions);
        if (iMin > 0) {
            for (int i8 = 0; i8 < iMin; i8++) {
                if (i8 >= size) {
                    throw new IllegalArgumentException(String.format("setShowActionsInCompactView: action %d out of bounds (max %d)", Integer.valueOf(i8), Integer.valueOf(size - 1)));
                }
                remoteViewsC.addView(R.id.media_actions, o(this.f1710a.f1685b.get(this.f2381e[i8])));
            }
        }
        if (this.f2383g) {
            remoteViewsC.setViewVisibility(R.id.end_padder, 8);
            int i9 = R.id.cancel_action;
            remoteViewsC.setViewVisibility(i9, 0);
            remoteViewsC.setOnClickPendingIntent(i9, this.f2384h);
            remoteViewsC.setInt(i9, "setAlpha", this.f1710a.f1684a.getResources().getInteger(R.integer.cancel_button_image_alpha));
        } else {
            remoteViewsC.setViewVisibility(R.id.end_padder, 0);
            remoteViewsC.setViewVisibility(R.id.cancel_action, 8);
        }
        return remoteViewsC;
    }

    int p(int i8) {
        return i8 <= 3 ? R.layout.notification_template_big_media_narrow : R.layout.notification_template_big_media;
    }

    int q() {
        return R.layout.notification_template_media;
    }

    public c r(PendingIntent pendingIntent) {
        this.f2384h = pendingIntent;
        return this;
    }

    public c s(MediaSessionCompat.Token token) {
        this.f2382f = token;
        return this;
    }

    public c t(int... iArr) {
        this.f2381e = iArr;
        return this;
    }

    public c u(boolean z8) {
        if (Build.VERSION.SDK_INT < 21) {
            this.f2383g = z8;
        }
        return this;
    }
}

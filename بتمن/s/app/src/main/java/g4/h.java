package g4;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.util.Log;
import com.pushpole.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import t3.n;

/* loaded from: classes.dex */
public final class h extends g {

    /* renamed from: a, reason: collision with root package name */
    private Context f11807a;

    /* renamed from: b, reason: collision with root package name */
    private t3.n f11808b;

    /* renamed from: c, reason: collision with root package name */
    private int f11809c;

    public h(Context context, t3.n nVar, int i8) {
        this.f11807a = context;
        this.f11808b = nVar;
        this.f11809c = i8;
    }

    private Intent c(com.pushpole.sdk.a.a aVar, j jVar) {
        j jVar2 = new j();
        if (this.f11808b.f16560j != null) {
            jVar2.put(Constants.a("tv\u0087|\u0082\u0081"), aVar.c());
        }
        jVar2.put(Constants.a("\u0081\u0082\u0087|y|vt\u0087|\u0082\u0081r|w"), String.valueOf(this.f11809c));
        jVar2.put(Constants.a("\u0082\u0085|zr\u0080\u0086zr|w"), this.f11808b.f16446a);
        jVar2.put(Constants.a("\u0085x\u0086\u0083\u0082\u0081\u0086xrtv\u0087|\u0082\u0081"), Constants.a("v\u007f|v~xw"));
        jVar2.put(Constants.a("u\u0087\u0081r|w"), jVar);
        jVar2.put("data", g());
        return b4.e.e(this.f11807a).d(f4.c.class, jVar2);
    }

    @TargetApi(21)
    private void d(Notification.Builder builder) {
        List<n.a> list = this.f11808b.f16569s;
        if (list == null) {
            return;
        }
        for (n.a aVar : list) {
            int iA = e.a(this.f11807a, aVar.f16579c);
            if (iA == 0) {
                iA = this.f11807a.getResources().getIdentifier("ic_empty", "drawable", this.f11807a.getPackageName());
            }
            builder.addAction(iA, aVar.f16578b, PendingIntent.getService(this.f11807a, b.a(), c(aVar.f16577a, aVar.a()), 0));
        }
    }

    private void e(String str, String str2, boolean z8, int i8) {
        NotificationManager notificationManager = (NotificationManager) this.f11807a.getSystemService("notification");
        if (notificationManager.getNotificationChannel(str) == null) {
            NotificationChannel notificationChannel = new NotificationChannel(str, str2, 4);
            if (z8) {
                notificationChannel.setSound(null, null);
            }
            if (i8 != 0) {
                notificationChannel.enableLights(true);
                notificationChannel.setLightColor(i8);
            }
            notificationManager.createNotificationChannel(notificationChannel);
        }
    }

    @TargetApi(21)
    private Notification.Style f() throws z3.a {
        Notification.BigPictureStyle bigPictureStyle = new Notification.BigPictureStyle();
        String str = this.f11808b.f16557g;
        if (str != null && !str.isEmpty()) {
            bigPictureStyle.setBigContentTitle(this.f11808b.f16557g);
        }
        String str2 = this.f11808b.f16559i;
        if (str2 != null && !str2.isEmpty()) {
            bigPictureStyle.setSummaryText(this.f11808b.f16559i);
        }
        new w3.b();
        String str3 = this.f11808b.f16564n;
        if (str3 != null && !str3.isEmpty()) {
            try {
                Bitmap bitmapA = w3.b.a(this.f11808b.f16564n);
                if (bitmapA == null) {
                    throw new z3.a("Downloading pushpole_custom_notification big icon failed");
                }
                bigPictureStyle.bigLargeIcon(bitmapA);
            } catch (SecurityException e8) {
                Log.w("PushPole", "Could not download icon, probably due to missing INTERNET permission", e8);
            }
        }
        String str4 = this.f11808b.f16562l;
        if (str4 != null && !str4.isEmpty()) {
            try {
                Bitmap bitmapA2 = w3.b.a(this.f11808b.f16562l);
                if (bitmapA2 == null) {
                    throw new z3.a("Downloading pushpole_custom_notification image failed");
                }
                bigPictureStyle.bigPicture(bitmapA2);
            } catch (SecurityException e9) {
                Log.w("PushPole", "Could not download image, probably due to missing INTERNET permission", e9);
            }
        }
        return bigPictureStyle;
    }

    private j g() {
        j jVar = new j();
        jVar.put("title", this.f11808b.f16555e);
        jVar.put("content", this.f11808b.f16556f);
        String str = this.f11808b.f16557g;
        if (str != null) {
            jVar.put("bigTitle", str);
        }
        String str2 = this.f11808b.f16558h;
        if (str2 != null) {
            jVar.put("bigContent", str2);
        }
        String str3 = this.f11808b.f16559i;
        if (str3 != null) {
            jVar.put("summary", str3);
        }
        j jVar2 = this.f11808b.f16573w;
        if (jVar2 != null) {
            jVar.put("json", jVar2.i().toString());
        }
        String str4 = this.f11808b.f16563m;
        if (str4 != null) {
            jVar.put("iconUrl", str4);
        }
        String str5 = this.f11808b.f16562l;
        if (str5 != null) {
            jVar.put("imageUrl", str5);
        }
        if (this.f11808b.f16569s != null) {
            d dVar = new d();
            Iterator<n.a> it = this.f11808b.f16569s.iterator();
            while (it.hasNext()) {
                dVar.add(it.next().a());
            }
            jVar.put("buttons", dVar);
        }
        return jVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0306 A[PHI: r4
  0x0306: PHI (r4v51 int) = (r4v50 int), (r4v52 int) binds: [B:120:0x02f4, B:122:0x02f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // g4.g
    @android.annotation.TargetApi(21)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.app.Notification a() throws z3.a {
        /*
            Method dump skipped, instructions count: 782
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g4.h.a():android.app.Notification");
    }
}

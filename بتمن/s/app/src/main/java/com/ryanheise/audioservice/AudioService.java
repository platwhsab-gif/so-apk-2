package com.ryanheise.audioservice;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.LruCache;
import android.view.KeyEvent;
import androidx.core.app.j;
import androidx.media.d;
import androidx.media.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class AudioService extends androidx.media.d {
    static AudioService H;
    private static PendingIntent I;
    private static e J;
    private static List<MediaSessionCompat.QueueItem> K = new ArrayList();
    private static final Map<String, MediaMetadataCompat> L = new HashMap();
    private int C;
    private int D;
    private boolean E;
    private i G;

    /* renamed from: o, reason: collision with root package name */
    private io.flutter.embedding.engine.a f10938o;

    /* renamed from: p, reason: collision with root package name */
    private i4.c f10939p;

    /* renamed from: q, reason: collision with root package name */
    private PowerManager.WakeLock f10940q;

    /* renamed from: r, reason: collision with root package name */
    private MediaSessionCompat f10941r;

    /* renamed from: s, reason: collision with root package name */
    private d f10942s;

    /* renamed from: v, reason: collision with root package name */
    private int[] f10945v;

    /* renamed from: w, reason: collision with root package name */
    private MediaMetadataCompat f10946w;

    /* renamed from: x, reason: collision with root package name */
    private Bitmap f10947x;

    /* renamed from: y, reason: collision with root package name */
    private String f10948y;

    /* renamed from: z, reason: collision with root package name */
    private LruCache<String, Bitmap> f10949z;

    /* renamed from: t, reason: collision with root package name */
    private List<i4.f> f10943t = new ArrayList();

    /* renamed from: u, reason: collision with root package name */
    private List<j.a> f10944u = new ArrayList();
    private boolean A = false;
    private i4.a B = i4.a.idle;
    private final Handler F = new Handler(Looper.getMainLooper());

    class a extends LruCache<String, Bitmap> {
        a(int i8) {
            super(i8);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, Bitmap bitmap) {
            return bitmap.getByteCount() / 1024;
        }
    }

    class b extends i {
        b(int i8, int i9, int i10) {
            super(i8, i9, i10);
        }

        @Override // androidx.media.i
        public void e(int i8) {
            if (AudioService.J == null) {
                return;
            }
            AudioService.J.E(i8);
        }

        @Override // androidx.media.i
        public void f(int i8) {
            if (AudioService.J == null) {
                return;
            }
            AudioService.J.j(i8);
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10952a;

        static {
            int[] iArr = new int[i4.a.values().length];
            f10952a = iArr;
            try {
                iArr[i4.a.idle.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10952a[i4.a.loading.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10952a[i4.a.buffering.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10952a[i4.a.ready.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10952a[i4.a.completed.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10952a[i4.a.error.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public class d extends MediaSessionCompat.b {
        public d() {
        }

        private i4.e E(KeyEvent keyEvent) {
            int keyCode = keyEvent.getKeyCode();
            return (keyCode == 79 || keyCode == 85) ? i4.e.media : keyCode != 87 ? keyCode != 88 ? i4.e.media : i4.e.previous : i4.e.next;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void A() {
            if (AudioService.J == null) {
                return;
            }
            AudioService.J.r();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void B(long j8) {
            if (AudioService.J == null) {
                return;
            }
            AudioService.J.m(j8);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void C() {
            if (AudioService.J == null) {
                return;
            }
            AudioService.J.Q();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void b(MediaDescriptionCompat mediaDescriptionCompat) {
            if (AudioService.J == null) {
                return;
            }
            AudioService.J.l(AudioService.I(mediaDescriptionCompat.e()));
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void c(MediaDescriptionCompat mediaDescriptionCompat, int i8) {
            if (AudioService.J == null) {
                return;
            }
            AudioService.J.y(AudioService.I(mediaDescriptionCompat.e()), i8);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void e(String str, Bundle bundle) {
            if (AudioService.J == null) {
                return;
            }
            AudioService.J.C(str, bundle);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void f() {
            if (AudioService.J == null) {
                return;
            }
            AudioService.J.A();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public boolean g(Intent intent) {
            if (AudioService.J == null) {
                return false;
            }
            KeyEvent keyEvent = (KeyEvent) intent.getExtras().get("android.intent.extra.KEY_EVENT");
            if (keyEvent.getAction() != 0) {
                return true;
            }
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 79) {
                if (keyCode == 130) {
                    h();
                    return true;
                }
                if (keyCode != 126 && keyCode != 127) {
                    switch (keyCode) {
                        case 85:
                        case 87:
                        case 88:
                            break;
                        case 86:
                            C();
                            return true;
                        case 89:
                            r();
                            return true;
                        case 90:
                            f();
                            return true;
                        case 91:
                            i();
                            return true;
                        default:
                            return true;
                    }
                }
            }
            AudioService.J.s(E(keyEvent));
            return true;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void h() {
            if (AudioService.J == null) {
                return;
            }
            AudioService.J.onPause();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void i() {
            if (AudioService.J == null) {
                return;
            }
            AudioService.J.o();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void j(String str, Bundle bundle) {
            if (AudioService.J == null) {
                return;
            }
            AudioService.J.z(str, bundle);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void k(String str, Bundle bundle) {
            if (AudioService.J == null) {
                return;
            }
            AudioService.J.x(str, bundle);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void l(Uri uri, Bundle bundle) {
            if (AudioService.J == null) {
                return;
            }
            AudioService.J.G(uri, bundle);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void m() {
            if (AudioService.J == null) {
                return;
            }
            if (!AudioService.this.f10941r.e()) {
                AudioService.this.f10941r.g(true);
            }
            AudioService.J.u();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void n(String str, Bundle bundle) {
            if (AudioService.J == null) {
                return;
            }
            if (!AudioService.this.f10941r.e()) {
                AudioService.this.f10941r.g(true);
            }
            AudioService.J.q(str, bundle);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void o(String str, Bundle bundle) {
            if (AudioService.J == null) {
                return;
            }
            if (!AudioService.this.f10941r.e()) {
                AudioService.this.f10941r.g(true);
            }
            AudioService.J.D(str, bundle);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void p(Uri uri, Bundle bundle) {
            if (AudioService.J == null) {
                return;
            }
            if (!AudioService.this.f10941r.e()) {
                AudioService.this.f10941r.g(true);
            }
            AudioService.J.v(uri, bundle);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void q(MediaDescriptionCompat mediaDescriptionCompat) {
            if (AudioService.J == null) {
                return;
            }
            AudioService.J.t(AudioService.I(mediaDescriptionCompat.e()));
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void r() {
            if (AudioService.J == null) {
                return;
            }
            AudioService.J.i();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void s(long j8) {
            if (AudioService.J == null) {
                return;
            }
            AudioService.J.B(j8);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void t(boolean z8) {
            if (AudioService.J == null) {
                return;
            }
            AudioService.J.p(z8);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void u(float f8) {
            if (AudioService.J == null) {
                return;
            }
            AudioService.J.h(f8);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void v(RatingCompat ratingCompat) {
            if (AudioService.J == null) {
                return;
            }
            AudioService.J.w(ratingCompat);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void w(RatingCompat ratingCompat, Bundle bundle) {
            if (AudioService.J == null) {
                return;
            }
            AudioService.J.n(ratingCompat, bundle);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void x(int i8) {
            if (AudioService.J == null) {
                return;
            }
            AudioService.J.b(i8);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void y(int i8) {
            if (AudioService.J == null) {
                return;
            }
            AudioService.J.c(i8);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void z() {
            if (AudioService.J == null) {
                return;
            }
            AudioService.J.g();
        }
    }

    public interface e {
        void A();

        void B(long j8);

        void C(String str, Bundle bundle);

        void D(String str, Bundle bundle);

        void E(int i8);

        void G(Uri uri, Bundle bundle);

        void Q();

        void a();

        void b(int i8);

        void c(int i8);

        void d(String str, Bundle bundle, d.m<List<MediaBrowserCompat.MediaItem>> mVar);

        void e(String str, d.m<MediaBrowserCompat.MediaItem> mVar);

        void f(String str, d.m<List<MediaBrowserCompat.MediaItem>> mVar, Bundle bundle);

        void g();

        void h(float f8);

        void i();

        void j(int i8);

        void k();

        void l(MediaMetadataCompat mediaMetadataCompat);

        void m(long j8);

        void n(RatingCompat ratingCompat, Bundle bundle);

        void o();

        void onDestroy();

        void onPause();

        void p(boolean z8);

        void q(String str, Bundle bundle);

        void r();

        void s(i4.e eVar);

        void t(MediaMetadataCompat mediaMetadataCompat);

        void u();

        void v(Uri uri, Bundle bundle);

        void w(RatingCompat ratingCompat);

        void x(String str, Bundle bundle);

        void y(MediaMetadataCompat mediaMetadataCompat, int i8);

        void z(String str, Bundle bundle);
    }

    private void C() {
        NotificationManager notificationManagerK = K();
        if (notificationManagerK.getNotificationChannel(this.f10948y) == null) {
            NotificationChannel notificationChannel = new NotificationChannel(this.f10948y, this.f10939p.f12273d, 2);
            notificationChannel.setShowBadge(this.f10939p.f12277h);
            String str = this.f10939p.f12274e;
            if (str != null) {
                notificationChannel.setDescription(str);
            }
            notificationManagerK.createNotificationChannel(notificationChannel);
        }
    }

    private void E() {
        if (this.f10941r.e()) {
            this.f10941r.g(false);
        }
        K().cancel(1124);
    }

    private void F() {
        androidx.core.content.a.m(this, new Intent(this, (Class<?>) AudioService.class));
        if (!this.f10941r.e()) {
            this.f10941r.g(true);
        }
        v();
        this.f10941r.s(I);
        P();
    }

    private void G() {
        stopForeground(false);
        S();
    }

    private void H() {
        if (this.f10939p.f12280k) {
            G();
        }
    }

    static MediaMetadataCompat I(String str) {
        return L.get(str);
    }

    private j.e J() {
        if (Build.VERSION.SDK_INT >= 26) {
            C();
        }
        j.e eVarR = new j.e(this, this.f10948y).F(1).z(false).r(w());
        eVarR.A(M(this.f10939p.f12276g));
        return eVarR;
    }

    private NotificationManager K() {
        return (NotificationManager) getSystemService("notification");
    }

    public static void O(e eVar) {
        J = eVar;
    }

    private void P() {
        startForeground(1124, y());
        this.E = true;
    }

    private void R() {
        if (this.f10941r == null) {
            return;
        }
        E();
        this.f10941r.f();
        this.f10941r = null;
    }

    private void S() {
        if (this.f10940q.isHeld()) {
            this.f10940q.release();
        }
    }

    public static int Y(long j8) {
        if (j8 == 4) {
            return 91;
        }
        if (j8 == 2) {
            return 130;
        }
        return PlaybackStateCompat.j(j8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z() {
        if (this.E) {
            K().notify(1124, y());
        }
    }

    private void v() {
        if (this.f10940q.isHeld()) {
            return;
        }
        this.f10940q.acquire();
    }

    private Notification y() {
        int[] iArr = this.f10945v;
        if (iArr == null) {
            int iMin = Math.min(3, this.f10943t.size());
            int[] iArr2 = new int[iMin];
            for (int i8 = 0; i8 < iMin; i8++) {
                iArr2[i8] = i8;
            }
            iArr = iArr2;
        }
        j.e eVarJ = J();
        MediaMetadataCompat mediaMetadataCompat = this.f10946w;
        if (mediaMetadataCompat != null) {
            MediaDescriptionCompat mediaDescriptionCompatE = mediaMetadataCompat.e();
            if (mediaDescriptionCompatE.i() != null) {
                eVarJ.q(mediaDescriptionCompatE.i());
            }
            if (mediaDescriptionCompatE.g() != null) {
                eVarJ.p(mediaDescriptionCompatE.g());
            }
            if (mediaDescriptionCompatE.b() != null) {
                eVarJ.D(mediaDescriptionCompatE.b());
            }
            synchronized (this) {
                Bitmap bitmap = this.f10947x;
                if (bitmap != null) {
                    eVarJ.t(bitmap);
                }
            }
        }
        if (this.f10939p.f12278i) {
            eVarJ.o(this.f10941r.b().b());
        }
        int i9 = this.f10939p.f12275f;
        if (i9 != -1) {
            eVarJ.m(i9);
        }
        Iterator<j.a> it = this.f10944u.iterator();
        while (it.hasNext()) {
            eVarJ.b(it.next());
        }
        androidx.media.app.c cVarT = new androidx.media.app.c().s(this.f10941r.c()).t(iArr);
        if (this.f10939p.f12279j) {
            cVarT.u(true);
            cVarT.r(x(1L));
            eVarJ.w(true);
        }
        eVarJ.C(cVarT);
        return eVarJ.c();
    }

    private static int z(BitmapFactory.Options options, int i8, int i9) {
        int i10 = options.outHeight;
        int i11 = options.outWidth;
        int i12 = 1;
        if (i10 > i9 || i11 > i8) {
            int i13 = i10 / 2;
            int i14 = i11 / 2;
            while (i13 / i12 >= i9 && i14 / i12 >= i8) {
                i12 *= 2;
            }
        }
        return i12;
    }

    public void A(i4.c cVar) {
        this.f10939p = cVar;
        String str = cVar.f12272c;
        if (str == null) {
            str = getApplication().getPackageName() + ".channel";
        }
        this.f10948y = str;
        if (cVar.f12283n != null) {
            Context applicationContext = getApplicationContext();
            Intent intent = new Intent((String) null);
            intent.setComponent(new ComponentName(applicationContext, cVar.f12283n));
            intent.setAction("com.ryanheise.audioservice.NOTIFICATION_CLICK");
            I = PendingIntent.getActivity(applicationContext, 1000, intent, Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728);
        } else {
            I = null;
        }
        if (cVar.f12271b) {
            return;
        }
        this.f10941r.l(null);
    }

    j.a B(String str, String str2, long j8) {
        return new j.a(M(str), str2, x(j8));
    }

    MediaMetadataCompat D(String str, String str2, String str3, String str4, String str5, Long l8, String str6, Boolean bool, String str7, String str8, String str9, RatingCompat ratingCompat, Map<?, ?> map) {
        long jLongValue;
        String string;
        MediaMetadataCompat.b bVarE = new MediaMetadataCompat.b().e("android.media.metadata.MEDIA_ID", str).e("android.media.metadata.TITLE", str2);
        if (str3 != null) {
            bVarE.e("android.media.metadata.ALBUM", str3);
        }
        if (str4 != null) {
            bVarE.e("android.media.metadata.ARTIST", str4);
        }
        if (str5 != null) {
            bVarE.e("android.media.metadata.GENRE", str5);
        }
        if (l8 != null) {
            bVarE.c("android.media.metadata.DURATION", l8.longValue());
        }
        if (str6 != null) {
            bVarE.e("android.media.metadata.DISPLAY_ICON_URI", str6);
        }
        if (bool != null) {
            bVarE.c("playable_long", bool.booleanValue() ? 1L : 0L);
        }
        if (str7 != null) {
            bVarE.e("android.media.metadata.DISPLAY_TITLE", str7);
        }
        if (str8 != null) {
            bVarE.e("android.media.metadata.DISPLAY_SUBTITLE", str8);
        }
        if (str9 != null) {
            bVarE.e("android.media.metadata.DISPLAY_DESCRIPTION", str9);
        }
        if (ratingCompat != null) {
            bVarE.d("android.media.metadata.RATING", ratingCompat);
        }
        if (map != null) {
            Iterator<?> it = map.keySet().iterator();
            while (it.hasNext()) {
                String str10 = (String) it.next();
                Object obj = map.get(str10);
                if (obj instanceof Long) {
                    jLongValue = ((Long) obj).longValue();
                } else if (obj instanceof Integer) {
                    jLongValue = ((Integer) obj).intValue();
                } else {
                    if (obj instanceof String) {
                        string = (String) obj;
                    } else if (obj instanceof Boolean) {
                        jLongValue = ((Boolean) obj).booleanValue() ? 1L : 0L;
                    } else if (obj instanceof Double) {
                        string = obj.toString();
                    }
                    bVarE.e(str10, string);
                }
                bVarE.c(str10, jLongValue);
            }
        }
        MediaMetadataCompat mediaMetadataCompatA = bVarE.a();
        L.put(str, mediaMetadataCompatA);
        return mediaMetadataCompatA;
    }

    public int L() {
        int i8 = c.f10952a[this.B.ordinal()];
        if (i8 == 2) {
            return 8;
        }
        if (i8 != 3) {
            return i8 != 4 ? i8 != 5 ? i8 != 6 ? 0 : 7 : this.A ? 3 : 2 : this.A ? 3 : 2;
        }
        return 6;
    }

    int M(String str) {
        String[] strArrSplit = str.split("/");
        String str2 = strArrSplit[0];
        return getResources().getIdentifier(strArrSplit[1], str2, getApplicationContext().getPackageName());
    }

    public void N() {
        e eVar = J;
        if (eVar == null) {
            return;
        }
        eVar.a();
    }

    Bitmap Q(String str) {
        Bitmap bitmapDecodeFile;
        Bitmap bitmap = this.f10949z.get(str);
        if (bitmap != null) {
            return bitmap;
        }
        try {
            if (this.f10939p.f12281l != -1) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(str, options);
                i4.c cVar = this.f10939p;
                options.inSampleSize = z(options, cVar.f12281l, cVar.f12282m);
                options.inJustDecodeBounds = false;
                bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
            } else {
                bitmapDecodeFile = BitmapFactory.decodeFile(str);
            }
            this.f10949z.put(str, bitmapDecodeFile);
            return bitmapDecodeFile;
        } catch (Exception e8) {
            e8.printStackTrace();
            return null;
        }
    }

    synchronized void T(MediaMetadataCompat mediaMetadataCompat) {
        String strK = mediaMetadataCompat.k("artCacheFile");
        if (strK != null) {
            this.f10947x = Q(strK);
            mediaMetadataCompat = new MediaMetadataCompat.b(mediaMetadataCompat).b("android.media.metadata.ALBUM_ART", this.f10947x).b("android.media.metadata.DISPLAY_ICON", this.f10947x).a();
        }
        this.f10946w = mediaMetadataCompat;
        this.f10941r.m(mediaMetadataCompat);
        this.F.removeCallbacksAndMessages(null);
        this.F.post(new Runnable() { // from class: i4.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f12269g.Z();
            }
        });
    }

    public void U(int i8, Integer num, Integer num2, Integer num3) {
        if (i8 == 1) {
            this.f10941r.o(3);
            this.G = null;
        } else if (i8 == 2) {
            if (this.G != null && num.intValue() == this.G.c() && num2.intValue() == this.G.b()) {
                this.G.h(num3.intValue());
            } else {
                this.G = new b(num.intValue(), num2.intValue(), num3.intValue());
            }
            this.f10941r.p(this.G);
        }
    }

    synchronized void V(List<MediaSessionCompat.QueueItem> list) {
        K = list;
        this.f10941r.q(list);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void W(java.util.List<i4.f> r20, long r21, int[] r23, i4.a r24, boolean r25, long r26, long r28, float r30, long r31, java.lang.Integer r33, java.lang.String r34, int r35, int r36, boolean r37, java.lang.Long r38) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = r23
            r3 = r24
            r4 = r25
            r5 = r34
            r6 = r35
            r7 = r36
            int[] r8 = r0.f10945v
            boolean r8 = java.util.Arrays.equals(r2, r8)
            r9 = 1
            r8 = r8 ^ r9
            java.util.List<i4.f> r10 = r0.f10943t
            boolean r10 = r1.equals(r10)
            if (r10 != 0) goto L21
            goto L22
        L21:
            r9 = r8
        L22:
            r0.f10943t = r1
            java.util.List<androidx.core.app.j$a> r8 = r0.f10944u
            r8.clear()
            java.util.Iterator r1 = r20.iterator()
        L2d:
            boolean r8 = r1.hasNext()
            if (r8 == 0) goto L49
            java.lang.Object r8 = r1.next()
            i4.f r8 = (i4.f) r8
            java.util.List<androidx.core.app.j$a> r10 = r0.f10944u
            java.lang.String r11 = r8.f12286a
            java.lang.String r12 = r8.f12287b
            long r13 = r8.f12288c
            androidx.core.app.j$a r8 = r0.B(r11, r12, r13)
            r10.add(r8)
            goto L2d
        L49:
            r0.f10945v = r2
            boolean r1 = r0.A
            i4.a r2 = r0.B
            r0.B = r3
            r0.A = r4
            r0.C = r6
            r0.D = r7
            android.support.v4.media.session.PlaybackStateCompat$d r8 = new android.support.v4.media.session.PlaybackStateCompat$d
            r8.<init>()
            r10 = 3669711(0x37fecf, double:1.813078E-317)
            long r10 = r21 | r10
            android.support.v4.media.session.PlaybackStateCompat$d r12 = r8.b(r10)
            int r13 = r19.L()
            r14 = r26
            r16 = r30
            r17 = r31
            android.support.v4.media.session.PlaybackStateCompat$d r8 = r12.f(r13, r14, r16, r17)
            r10 = r28
            android.support.v4.media.session.PlaybackStateCompat$d r8 = r8.d(r10)
            if (r38 == 0) goto L82
            long r10 = r38.longValue()
            r8.c(r10)
        L82:
            if (r33 == 0) goto L8b
            if (r5 == 0) goto L8b
            int r10 = r33.intValue()
            goto L90
        L8b:
            if (r5 == 0) goto L93
            r10 = -987654(0xfffffffffff0edfa, float:NaN)
        L90:
            r8.e(r10, r5)
        L93:
            android.support.v4.media.session.MediaSessionCompat r5 = r0.f10941r
            android.support.v4.media.session.PlaybackStateCompat r8 = r8.a()
            r5.n(r8)
            android.support.v4.media.session.MediaSessionCompat r5 = r0.f10941r
            r5.r(r6)
            android.support.v4.media.session.MediaSessionCompat r5 = r0.f10941r
            r5.t(r7)
            android.support.v4.media.session.MediaSessionCompat r5 = r0.f10941r
            r6 = r37
            r5.j(r6)
            if (r1 != 0) goto Lb5
            if (r4 == 0) goto Lb5
            r19.F()
            goto Lbc
        Lb5:
            if (r1 == 0) goto Lbc
            if (r4 != 0) goto Lbc
            r19.H()
        Lbc:
            i4.a r1 = i4.a.idle
            if (r2 == r1) goto Lc6
            if (r3 != r1) goto Lc6
            r19.X()
            goto Lcd
        Lc6:
            if (r3 == r1) goto Lcd
            if (r9 == 0) goto Lcd
            r19.Z()
        Lcd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ryanheise.audioservice.AudioService.W(java.util.List, long, int[], i4.a, boolean, long, long, float, long, java.lang.Integer, java.lang.String, int, int, boolean, java.lang.Long):void");
    }

    public void X() {
        E();
        stopSelf();
    }

    @Override // androidx.media.d
    public d.e f(String str, int i8, Bundle bundle) {
        Boolean boolValueOf = bundle == null ? null : Boolean.valueOf(bundle.getBoolean("android.service.media.extra.RECENT"));
        if (boolValueOf == null) {
            boolValueOf = Boolean.FALSE;
        }
        return new d.e(boolValueOf.booleanValue() ? "recent" : "root", this.f10939p.a());
    }

    @Override // androidx.media.d
    public void g(String str, d.m<List<MediaBrowserCompat.MediaItem>> mVar) {
        h(str, mVar, null);
    }

    @Override // androidx.media.d
    public void h(String str, d.m<List<MediaBrowserCompat.MediaItem>> mVar, Bundle bundle) {
        e eVar = J;
        if (eVar == null) {
            mVar.g(new ArrayList());
        } else {
            eVar.f(str, mVar, bundle);
        }
    }

    @Override // androidx.media.d
    public void i(String str, d.m<MediaBrowserCompat.MediaItem> mVar) {
        e eVar = J;
        if (eVar == null) {
            mVar.g(null);
        } else {
            eVar.e(str, mVar);
        }
    }

    @Override // androidx.media.d
    public void j(String str, Bundle bundle, d.m<List<MediaBrowserCompat.MediaItem>> mVar) {
        e eVar = J;
        if (eVar == null) {
            mVar.g(new ArrayList());
        } else {
            eVar.d(str, bundle, mVar);
        }
    }

    @Override // androidx.media.d, android.app.Service
    public void onCreate() {
        super.onCreate();
        H = this;
        this.C = 0;
        this.D = 0;
        this.E = false;
        this.A = false;
        this.B = i4.a.idle;
        this.f10941r = new MediaSessionCompat(this, "media-session");
        A(new i4.c(getApplicationContext()));
        this.f10941r.k(4);
        this.f10941r.n(new PlaybackStateCompat.d().b(3669711L).a());
        MediaSessionCompat mediaSessionCompat = this.f10941r;
        d dVar = new d();
        this.f10942s = dVar;
        mediaSessionCompat.h(dVar);
        r(this.f10941r.c());
        this.f10941r.q(K);
        this.f10940q = ((PowerManager) getSystemService("power")).newWakeLock(1, AudioService.class.getName());
        this.f10949z = new a(((int) (Runtime.getRuntime().maxMemory() / 1024)) / 8);
        this.f10938o = com.ryanheise.audioservice.a.F(this);
        System.out.println("flutterEngine warmed up");
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        e eVar = J;
        if (eVar != null) {
            eVar.onDestroy();
            J = null;
        }
        this.f10946w = null;
        this.f10947x = null;
        K.clear();
        L.clear();
        this.f10943t.clear();
        this.f10949z.evictAll();
        this.f10945v = null;
        R();
        stopForeground(!this.f10939p.f12271b);
        S();
        H = null;
        this.E = false;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i8, int i9) {
        e0.a.c(this.f10941r, intent);
        return 2;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        e eVar = J;
        if (eVar != null) {
            eVar.k();
        }
        super.onTaskRemoved(intent);
    }

    PendingIntent w() {
        Intent intent = new Intent(this, (Class<?>) MediaButtonReceiver.class);
        intent.setAction("com.ryanheise.audioservice.intent.action.ACTION_NOTIFICATION_DELETE");
        return PendingIntent.getBroadcast(this, 0, intent, Build.VERSION.SDK_INT >= 23 ? 67108864 : 0);
    }

    PendingIntent x(long j8) {
        int iY = Y(j8);
        if (iY == 0) {
            return null;
        }
        Intent intent = new Intent(this, (Class<?>) MediaButtonReceiver.class);
        intent.setAction("android.intent.action.MEDIA_BUTTON");
        intent.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(0, iY));
        return PendingIntent.getBroadcast(this, iY, intent, Build.VERSION.SDK_INT >= 23 ? 67108864 : 0);
    }
}

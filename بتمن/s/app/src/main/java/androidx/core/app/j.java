package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.R;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class j {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        final Bundle f1668a;

        /* renamed from: b, reason: collision with root package name */
        private IconCompat f1669b;

        /* renamed from: c, reason: collision with root package name */
        private final o[] f1670c;

        /* renamed from: d, reason: collision with root package name */
        private final o[] f1671d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f1672e;

        /* renamed from: f, reason: collision with root package name */
        boolean f1673f;

        /* renamed from: g, reason: collision with root package name */
        private final int f1674g;

        /* renamed from: h, reason: collision with root package name */
        private final boolean f1675h;

        /* renamed from: i, reason: collision with root package name */
        @Deprecated
        public int f1676i;

        /* renamed from: j, reason: collision with root package name */
        public CharSequence f1677j;

        /* renamed from: k, reason: collision with root package name */
        public PendingIntent f1678k;

        public a(int i8, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i8 != 0 ? IconCompat.i(null, "", i8) : null, charSequence, pendingIntent);
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false);
        }

        a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, o[] oVarArr, o[] oVarArr2, boolean z8, int i8, boolean z9, boolean z10) {
            this.f1673f = true;
            this.f1669b = iconCompat;
            if (iconCompat != null && iconCompat.p() == 2) {
                this.f1676i = iconCompat.k();
            }
            this.f1677j = e.i(charSequence);
            this.f1678k = pendingIntent;
            this.f1668a = bundle == null ? new Bundle() : bundle;
            this.f1670c = oVarArr;
            this.f1671d = oVarArr2;
            this.f1672e = z8;
            this.f1674g = i8;
            this.f1673f = z9;
            this.f1675h = z10;
        }

        public PendingIntent a() {
            return this.f1678k;
        }

        public boolean b() {
            return this.f1672e;
        }

        public o[] c() {
            return this.f1671d;
        }

        public Bundle d() {
            return this.f1668a;
        }

        @Deprecated
        public int e() {
            return this.f1676i;
        }

        public IconCompat f() {
            int i8;
            if (this.f1669b == null && (i8 = this.f1676i) != 0) {
                this.f1669b = IconCompat.i(null, "", i8);
            }
            return this.f1669b;
        }

        public o[] g() {
            return this.f1670c;
        }

        public int h() {
            return this.f1674g;
        }

        public boolean i() {
            return this.f1673f;
        }

        public CharSequence j() {
            return this.f1677j;
        }

        public boolean k() {
            return this.f1675h;
        }
    }

    public static class b extends f {

        /* renamed from: e, reason: collision with root package name */
        private Bitmap f1679e;

        /* renamed from: f, reason: collision with root package name */
        private IconCompat f1680f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f1681g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f1682h;

        private static class a {
            static void a(Notification.BigPictureStyle bigPictureStyle, Bitmap bitmap) {
                bigPictureStyle.bigLargeIcon(bitmap);
            }

            static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setSummaryText(charSequence);
            }
        }

        /* renamed from: androidx.core.app.j$b$b, reason: collision with other inner class name */
        private static class C0025b {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        private static class c {
            static void a(Notification.BigPictureStyle bigPictureStyle, boolean z8) {
                bigPictureStyle.showBigPictureWhenCollapsed(z8);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
        @Override // androidx.core.app.j.f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void b(androidx.core.app.i r6) {
            /*
                r5 = this;
                int r0 = android.os.Build.VERSION.SDK_INT
                r1 = 16
                if (r0 < r1) goto L62
                android.app.Notification$BigPictureStyle r1 = new android.app.Notification$BigPictureStyle
                android.app.Notification$Builder r2 = r6.a()
                r1.<init>(r2)
                java.lang.CharSequence r2 = r5.f1711b
                android.app.Notification$BigPictureStyle r1 = r1.setBigContentTitle(r2)
                android.graphics.Bitmap r2 = r5.f1679e
                android.app.Notification$BigPictureStyle r1 = r1.bigPicture(r2)
                boolean r2 = r5.f1681g
                if (r2 == 0) goto L50
                androidx.core.graphics.drawable.IconCompat r2 = r5.f1680f
                r3 = 0
                if (r2 != 0) goto L28
            L24:
                androidx.core.app.j.b.a.a(r1, r3)
                goto L50
            L28:
                r4 = 23
                if (r0 < r4) goto L40
                boolean r2 = r6 instanceof androidx.core.app.k
                if (r2 == 0) goto L36
                androidx.core.app.k r6 = (androidx.core.app.k) r6
                android.content.Context r3 = r6.f()
            L36:
                androidx.core.graphics.drawable.IconCompat r6 = r5.f1680f
                android.graphics.drawable.Icon r6 = r6.x(r3)
                androidx.core.app.j.b.C0025b.a(r1, r6)
                goto L50
            L40:
                int r6 = r2.p()
                r2 = 1
                if (r6 != r2) goto L24
                androidx.core.graphics.drawable.IconCompat r6 = r5.f1680f
                android.graphics.Bitmap r6 = r6.j()
                androidx.core.app.j.b.a.a(r1, r6)
            L50:
                boolean r6 = r5.f1713d
                if (r6 == 0) goto L59
                java.lang.CharSequence r6 = r5.f1712c
                androidx.core.app.j.b.a.b(r1, r6)
            L59:
                r6 = 31
                if (r0 < r6) goto L62
                boolean r6 = r5.f1682h
                androidx.core.app.j.b.c.a(r1, r6)
            L62:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.j.b.b(androidx.core.app.i):void");
        }

        @Override // androidx.core.app.j.f
        protected String h() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        public b m(Bitmap bitmap) {
            this.f1680f = bitmap == null ? null : IconCompat.g(bitmap);
            this.f1681g = true;
            return this;
        }

        public b n(Bitmap bitmap) {
            this.f1679e = bitmap;
            return this;
        }

        public b o(CharSequence charSequence) {
            this.f1711b = e.i(charSequence);
            return this;
        }

        public b p(CharSequence charSequence) {
            this.f1712c = e.i(charSequence);
            this.f1713d = true;
            return this;
        }
    }

    public static class c extends f {

        /* renamed from: e, reason: collision with root package name */
        private CharSequence f1683e;

        @Override // androidx.core.app.j.f
        public void a(Bundle bundle) {
            super.a(bundle);
            if (Build.VERSION.SDK_INT < 21) {
                bundle.putCharSequence("android.bigText", this.f1683e);
            }
        }

        @Override // androidx.core.app.j.f
        public void b(i iVar) {
            if (Build.VERSION.SDK_INT >= 16) {
                Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(iVar.a()).setBigContentTitle(this.f1711b).bigText(this.f1683e);
                if (this.f1713d) {
                    bigTextStyleBigText.setSummaryText(this.f1712c);
                }
            }
        }

        @Override // androidx.core.app.j.f
        protected String h() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        public c m(CharSequence charSequence) {
            this.f1683e = e.i(charSequence);
            return this;
        }

        public c n(CharSequence charSequence) {
            this.f1711b = e.i(charSequence);
            return this;
        }

        public c o(CharSequence charSequence) {
            this.f1712c = e.i(charSequence);
            this.f1713d = true;
            return this;
        }
    }

    public static final class d {
        public static Notification.BubbleMetadata a(d dVar) {
            return null;
        }
    }

    public static class e {
        boolean A;
        boolean B;
        boolean C;
        String D;
        Bundle E;
        int F;
        int G;
        Notification H;
        RemoteViews I;
        RemoteViews J;
        RemoteViews K;
        String L;
        int M;
        String N;
        long O;
        int P;
        int Q;
        boolean R;
        d S;
        Notification T;
        boolean U;
        Icon V;

        @Deprecated
        public ArrayList<String> W;

        /* renamed from: a, reason: collision with root package name */
        public Context f1684a;

        /* renamed from: b, reason: collision with root package name */
        public ArrayList<a> f1685b;

        /* renamed from: c, reason: collision with root package name */
        public ArrayList<n> f1686c;

        /* renamed from: d, reason: collision with root package name */
        ArrayList<a> f1687d;

        /* renamed from: e, reason: collision with root package name */
        CharSequence f1688e;

        /* renamed from: f, reason: collision with root package name */
        CharSequence f1689f;

        /* renamed from: g, reason: collision with root package name */
        PendingIntent f1690g;

        /* renamed from: h, reason: collision with root package name */
        PendingIntent f1691h;

        /* renamed from: i, reason: collision with root package name */
        RemoteViews f1692i;

        /* renamed from: j, reason: collision with root package name */
        Bitmap f1693j;

        /* renamed from: k, reason: collision with root package name */
        CharSequence f1694k;

        /* renamed from: l, reason: collision with root package name */
        int f1695l;

        /* renamed from: m, reason: collision with root package name */
        int f1696m;

        /* renamed from: n, reason: collision with root package name */
        boolean f1697n;

        /* renamed from: o, reason: collision with root package name */
        boolean f1698o;

        /* renamed from: p, reason: collision with root package name */
        boolean f1699p;

        /* renamed from: q, reason: collision with root package name */
        f f1700q;

        /* renamed from: r, reason: collision with root package name */
        CharSequence f1701r;

        /* renamed from: s, reason: collision with root package name */
        CharSequence f1702s;

        /* renamed from: t, reason: collision with root package name */
        CharSequence[] f1703t;

        /* renamed from: u, reason: collision with root package name */
        int f1704u;

        /* renamed from: v, reason: collision with root package name */
        int f1705v;

        /* renamed from: w, reason: collision with root package name */
        boolean f1706w;

        /* renamed from: x, reason: collision with root package name */
        String f1707x;

        /* renamed from: y, reason: collision with root package name */
        boolean f1708y;

        /* renamed from: z, reason: collision with root package name */
        String f1709z;

        @Deprecated
        public e(Context context) {
            this(context, null);
        }

        public e(Context context, String str) {
            this.f1685b = new ArrayList<>();
            this.f1686c = new ArrayList<>();
            this.f1687d = new ArrayList<>();
            this.f1697n = true;
            this.A = false;
            this.F = 0;
            this.G = 0;
            this.M = 0;
            this.P = 0;
            this.Q = 0;
            Notification notification = new Notification();
            this.T = notification;
            this.f1684a = context;
            this.L = str;
            notification.when = System.currentTimeMillis();
            this.T.audioStreamType = -1;
            this.f1696m = 0;
            this.W = new ArrayList<>();
            this.R = true;
        }

        protected static CharSequence i(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        private Bitmap j(Bitmap bitmap) throws Resources.NotFoundException {
            if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
                return bitmap;
            }
            Resources resources = this.f1684a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
            if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
                return bitmap;
            }
            double d8 = dimensionPixelSize;
            double dMax = Math.max(1, bitmap.getWidth());
            Double.isNaN(d8);
            Double.isNaN(dMax);
            double d9 = d8 / dMax;
            double d10 = dimensionPixelSize2;
            double dMax2 = Math.max(1, bitmap.getHeight());
            Double.isNaN(d10);
            Double.isNaN(dMax2);
            double dMin = Math.min(d9, d10 / dMax2);
            double width = bitmap.getWidth();
            Double.isNaN(width);
            int iCeil = (int) Math.ceil(width * dMin);
            double height = bitmap.getHeight();
            Double.isNaN(height);
            return Bitmap.createScaledBitmap(bitmap, iCeil, (int) Math.ceil(height * dMin), true);
        }

        private void s(int i8, boolean z8) {
            Notification notification;
            int i9;
            if (z8) {
                notification = this.T;
                i9 = i8 | notification.flags;
            } else {
                notification = this.T;
                i9 = (i8 ^ (-1)) & notification.flags;
            }
            notification.flags = i9;
        }

        public e A(int i8) {
            this.T.icon = i8;
            return this;
        }

        public e B(Uri uri) {
            Notification notification = this.T;
            notification.sound = uri;
            notification.audioStreamType = -1;
            if (Build.VERSION.SDK_INT >= 21) {
                notification.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
            }
            return this;
        }

        public e C(f fVar) {
            if (this.f1700q != fVar) {
                this.f1700q = fVar;
                if (fVar != null) {
                    fVar.l(this);
                }
            }
            return this;
        }

        public e D(CharSequence charSequence) {
            this.f1701r = i(charSequence);
            return this;
        }

        public e E(CharSequence charSequence) {
            this.T.tickerText = i(charSequence);
            return this;
        }

        public e F(int i8) {
            this.G = i8;
            return this;
        }

        public e G(long j8) {
            this.T.when = j8;
            return this;
        }

        public e a(int i8, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f1685b.add(new a(i8, charSequence, pendingIntent));
            return this;
        }

        public e b(a aVar) {
            if (aVar != null) {
                this.f1685b.add(aVar);
            }
            return this;
        }

        public Notification c() {
            return new k(this).c();
        }

        public int d() {
            return this.F;
        }

        public Bundle e() {
            if (this.E == null) {
                this.E = new Bundle();
            }
            return this.E;
        }

        @Deprecated
        public Notification f() {
            return c();
        }

        public int g() {
            return this.f1696m;
        }

        public long h() {
            if (this.f1697n) {
                return this.T.when;
            }
            return 0L;
        }

        public e k(boolean z8) {
            s(16, z8);
            return this;
        }

        public e l(String str) {
            this.L = str;
            return this;
        }

        public e m(int i8) {
            this.F = i8;
            return this;
        }

        public e n(RemoteViews remoteViews) {
            this.T.contentView = remoteViews;
            return this;
        }

        public e o(PendingIntent pendingIntent) {
            this.f1690g = pendingIntent;
            return this;
        }

        public e p(CharSequence charSequence) {
            this.f1689f = i(charSequence);
            return this;
        }

        public e q(CharSequence charSequence) {
            this.f1688e = i(charSequence);
            return this;
        }

        public e r(PendingIntent pendingIntent) {
            this.T.deleteIntent = pendingIntent;
            return this;
        }

        public e t(Bitmap bitmap) {
            this.f1693j = j(bitmap);
            return this;
        }

        public e u(int i8, int i9, int i10) {
            Notification notification = this.T;
            notification.ledARGB = i8;
            notification.ledOnMS = i9;
            notification.ledOffMS = i10;
            notification.flags = ((i9 == 0 || i10 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        public e v(boolean z8) {
            this.A = z8;
            return this;
        }

        public e w(boolean z8) {
            s(2, z8);
            return this;
        }

        public e x(int i8) {
            this.f1696m = i8;
            return this;
        }

        public e y(int i8, int i9, boolean z8) {
            this.f1704u = i8;
            this.f1705v = i9;
            this.f1706w = z8;
            return this;
        }

        public e z(boolean z8) {
            this.f1697n = z8;
            return this;
        }
    }

    public static abstract class f {

        /* renamed from: a, reason: collision with root package name */
        protected e f1710a;

        /* renamed from: b, reason: collision with root package name */
        CharSequence f1711b;

        /* renamed from: c, reason: collision with root package name */
        CharSequence f1712c;

        /* renamed from: d, reason: collision with root package name */
        boolean f1713d = false;

        private Bitmap e(int i8, int i9, int i10) {
            return f(IconCompat.h(this.f1710a.f1684a, i8), i9, i10);
        }

        private Bitmap f(IconCompat iconCompat, int i8, int i9) {
            Drawable drawableU = iconCompat.u(this.f1710a.f1684a);
            int intrinsicWidth = i9 == 0 ? drawableU.getIntrinsicWidth() : i9;
            if (i9 == 0) {
                i9 = drawableU.getIntrinsicHeight();
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, i9, Bitmap.Config.ARGB_8888);
            drawableU.setBounds(0, 0, intrinsicWidth, i9);
            if (i8 != 0) {
                drawableU.mutate().setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.SRC_IN));
            }
            drawableU.draw(new Canvas(bitmapCreateBitmap));
            return bitmapCreateBitmap;
        }

        private Bitmap g(int i8, int i9, int i10, int i11) {
            int i12 = R.drawable.notification_icon_background;
            if (i11 == 0) {
                i11 = 0;
            }
            Bitmap bitmapE = e(i12, i11, i9);
            Canvas canvas = new Canvas(bitmapE);
            Drawable drawableMutate = this.f1710a.f1684a.getResources().getDrawable(i8).mutate();
            drawableMutate.setFilterBitmap(true);
            int i13 = (i9 - i10) / 2;
            int i14 = i10 + i13;
            drawableMutate.setBounds(i13, i13, i14, i14);
            drawableMutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_ATOP));
            drawableMutate.draw(canvas);
            return bitmapE;
        }

        public void a(Bundle bundle) {
            if (this.f1713d) {
                bundle.putCharSequence("android.summaryText", this.f1712c);
            }
            CharSequence charSequence = this.f1711b;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String strH = h();
            if (strH != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", strH);
            }
        }

        public abstract void b(i iVar);

        /* JADX WARN: Removed duplicated region for block: B:67:0x017b  */
        /* JADX WARN: Removed duplicated region for block: B:71:0x0182  */
        /* JADX WARN: Removed duplicated region for block: B:75:0x01a4  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x01ea  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x01ef  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x01f1  */
        /* JADX WARN: Removed duplicated region for block: B:92:0x01fb  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public android.widget.RemoteViews c(boolean r17, int r18, boolean r19) throws android.content.res.Resources.NotFoundException {
            /*
                Method dump skipped, instructions count: 513
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.j.f.c(boolean, int, boolean):android.widget.RemoteViews");
        }

        public Bitmap d(int i8, int i9) {
            return e(i8, i9, 0);
        }

        protected String h() {
            return null;
        }

        public RemoteViews i(i iVar) {
            return null;
        }

        public RemoteViews j(i iVar) {
            return null;
        }

        public RemoteViews k(i iVar) {
            return null;
        }

        public void l(e eVar) {
            if (this.f1710a != eVar) {
                this.f1710a = eVar;
                if (eVar != null) {
                    eVar.C(this);
                }
            }
        }
    }

    public static Bundle a(Notification notification) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 19) {
            return notification.extras;
        }
        if (i8 >= 16) {
            return l.c(notification);
        }
        return null;
    }
}

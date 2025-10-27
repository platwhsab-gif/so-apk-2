package androidx.core.app;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.RemoteViews;
import androidx.core.app.j;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
class k implements i {

    /* renamed from: a, reason: collision with root package name */
    private final Context f1714a;

    /* renamed from: b, reason: collision with root package name */
    private final Notification.Builder f1715b;

    /* renamed from: c, reason: collision with root package name */
    private final j.e f1716c;

    /* renamed from: d, reason: collision with root package name */
    private RemoteViews f1717d;

    /* renamed from: e, reason: collision with root package name */
    private RemoteViews f1718e;

    /* renamed from: f, reason: collision with root package name */
    private final List<Bundle> f1719f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private final Bundle f1720g = new Bundle();

    /* renamed from: h, reason: collision with root package name */
    private int f1721h;

    /* renamed from: i, reason: collision with root package name */
    private RemoteViews f1722i;

    k(j.e eVar) {
        int i8;
        Icon icon;
        List<String> listE;
        Bundle bundle;
        String str;
        this.f1716c = eVar;
        this.f1714a = eVar.f1684a;
        int i9 = Build.VERSION.SDK_INT;
        Context context = eVar.f1684a;
        this.f1715b = i9 >= 26 ? new Notification.Builder(context, eVar.L) : new Notification.Builder(context);
        Notification notification = eVar.T;
        this.f1715b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, eVar.f1692i).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(eVar.f1688e).setContentText(eVar.f1689f).setContentInfo(eVar.f1694k).setContentIntent(eVar.f1690g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(eVar.f1691h, (notification.flags & 128) != 0).setLargeIcon(eVar.f1693j).setNumber(eVar.f1695l).setProgress(eVar.f1704u, eVar.f1705v, eVar.f1706w);
        if (i9 < 21) {
            this.f1715b.setSound(notification.sound, notification.audioStreamType);
        }
        if (i9 >= 16) {
            this.f1715b.setSubText(eVar.f1701r).setUsesChronometer(eVar.f1698o).setPriority(eVar.f1696m);
            Iterator<j.a> it = eVar.f1685b.iterator();
            while (it.hasNext()) {
                b(it.next());
            }
            Bundle bundle2 = eVar.E;
            if (bundle2 != null) {
                this.f1720g.putAll(bundle2);
            }
            if (Build.VERSION.SDK_INT < 20) {
                if (eVar.A) {
                    this.f1720g.putBoolean("android.support.localOnly", true);
                }
                String str2 = eVar.f1707x;
                if (str2 != null) {
                    this.f1720g.putString("android.support.groupKey", str2);
                    if (eVar.f1708y) {
                        bundle = this.f1720g;
                        str = "android.support.isGroupSummary";
                    } else {
                        bundle = this.f1720g;
                        str = "android.support.useSideChannel";
                    }
                    bundle.putBoolean(str, true);
                }
                String str3 = eVar.f1709z;
                if (str3 != null) {
                    this.f1720g.putString("android.support.sortKey", str3);
                }
            }
            this.f1717d = eVar.I;
            this.f1718e = eVar.J;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 17) {
            this.f1715b.setShowWhen(eVar.f1697n);
        }
        if (i10 >= 19 && i10 < 21 && (listE = e(g(eVar.f1686c), eVar.W)) != null && !listE.isEmpty()) {
            this.f1720g.putStringArray("android.people", (String[]) listE.toArray(new String[listE.size()]));
        }
        if (i10 >= 20) {
            this.f1715b.setLocalOnly(eVar.A).setGroup(eVar.f1707x).setGroupSummary(eVar.f1708y).setSortKey(eVar.f1709z);
            this.f1721h = eVar.P;
        }
        if (i10 >= 21) {
            this.f1715b.setCategory(eVar.D).setColor(eVar.F).setVisibility(eVar.G).setPublicVersion(eVar.H).setSound(notification.sound, notification.audioAttributes);
            List listE2 = i10 < 28 ? e(g(eVar.f1686c), eVar.W) : eVar.W;
            if (listE2 != null && !listE2.isEmpty()) {
                Iterator it2 = listE2.iterator();
                while (it2.hasNext()) {
                    this.f1715b.addPerson((String) it2.next());
                }
            }
            this.f1722i = eVar.K;
            if (eVar.f1687d.size() > 0) {
                Bundle bundle3 = eVar.e().getBundle("android.car.EXTENSIONS");
                bundle3 = bundle3 == null ? new Bundle() : bundle3;
                Bundle bundle4 = new Bundle(bundle3);
                Bundle bundle5 = new Bundle();
                for (int i11 = 0; i11 < eVar.f1687d.size(); i11++) {
                    bundle5.putBundle(Integer.toString(i11), l.b(eVar.f1687d.get(i11)));
                }
                bundle3.putBundle("invisible_actions", bundle5);
                bundle4.putBundle("invisible_actions", bundle5);
                eVar.e().putBundle("android.car.EXTENSIONS", bundle3);
                this.f1720g.putBundle("android.car.EXTENSIONS", bundle4);
            }
        }
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 23 && (icon = eVar.V) != null) {
            this.f1715b.setSmallIcon(icon);
        }
        if (i12 >= 24) {
            this.f1715b.setExtras(eVar.E).setRemoteInputHistory(eVar.f1703t);
            RemoteViews remoteViews = eVar.I;
            if (remoteViews != null) {
                this.f1715b.setCustomContentView(remoteViews);
            }
            RemoteViews remoteViews2 = eVar.J;
            if (remoteViews2 != null) {
                this.f1715b.setCustomBigContentView(remoteViews2);
            }
            RemoteViews remoteViews3 = eVar.K;
            if (remoteViews3 != null) {
                this.f1715b.setCustomHeadsUpContentView(remoteViews3);
            }
        }
        if (i12 >= 26) {
            this.f1715b.setBadgeIconType(eVar.M).setSettingsText(eVar.f1702s).setShortcutId(eVar.N).setTimeoutAfter(eVar.O).setGroupAlertBehavior(eVar.P);
            if (eVar.C) {
                this.f1715b.setColorized(eVar.B);
            }
            if (!TextUtils.isEmpty(eVar.L)) {
                this.f1715b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i12 >= 28) {
            Iterator<n> it3 = eVar.f1686c.iterator();
            while (it3.hasNext()) {
                this.f1715b.addPerson(it3.next().h());
            }
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 29) {
            this.f1715b.setAllowSystemGeneratedContextualActions(eVar.R);
            this.f1715b.setBubbleMetadata(j.d.a(eVar.S));
        }
        if (t.a.c() && (i8 = eVar.Q) != 0) {
            this.f1715b.setForegroundServiceBehavior(i8);
        }
        if (eVar.U) {
            if (this.f1716c.f1708y) {
                this.f1721h = 2;
            } else {
                this.f1721h = 1;
            }
            this.f1715b.setVibrate(null);
            this.f1715b.setSound(null);
            int i14 = notification.defaults & (-2);
            notification.defaults = i14;
            int i15 = i14 & (-3);
            notification.defaults = i15;
            this.f1715b.setDefaults(i15);
            if (i13 >= 26) {
                if (TextUtils.isEmpty(this.f1716c.f1707x)) {
                    this.f1715b.setGroup("silent");
                }
                this.f1715b.setGroupAlertBehavior(this.f1721h);
            }
        }
    }

    private void b(j.a aVar) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 20) {
            if (i8 >= 16) {
                this.f1719f.add(l.f(this.f1715b, aVar));
                return;
            }
            return;
        }
        IconCompat iconCompatF = aVar.f();
        Notification.Action.Builder builder = i8 >= 23 ? new Notification.Action.Builder(iconCompatF != null ? iconCompatF.w() : null, aVar.j(), aVar.a()) : new Notification.Action.Builder(iconCompatF != null ? iconCompatF.k() : 0, aVar.j(), aVar.a());
        if (aVar.g() != null) {
            for (RemoteInput remoteInput : o.b(aVar.g())) {
                builder.addRemoteInput(remoteInput);
            }
        }
        Bundle bundle = aVar.d() != null ? new Bundle(aVar.d()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 24) {
            builder.setAllowGeneratedReplies(aVar.b());
        }
        bundle.putInt("android.support.action.semanticAction", aVar.h());
        if (i9 >= 28) {
            builder.setSemanticAction(aVar.h());
        }
        if (i9 >= 29) {
            builder.setContextual(aVar.k());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", aVar.i());
        builder.addExtras(bundle);
        this.f1715b.addAction(builder.build());
    }

    private static List<String> e(List<String> list, List<String> list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        m.b bVar = new m.b(list.size() + list2.size());
        bVar.addAll(list);
        bVar.addAll(list2);
        return new ArrayList(bVar);
    }

    private static List<String> g(List<n> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<n> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().g());
        }
        return arrayList;
    }

    private void h(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        int i8 = notification.defaults & (-2);
        notification.defaults = i8;
        notification.defaults = i8 & (-3);
    }

    @Override // androidx.core.app.i
    public Notification.Builder a() {
        return this.f1715b;
    }

    public Notification c() {
        Bundle bundleA;
        RemoteViews remoteViewsK;
        RemoteViews remoteViewsI;
        j.f fVar = this.f1716c.f1700q;
        if (fVar != null) {
            fVar.b(this);
        }
        RemoteViews remoteViewsJ = fVar != null ? fVar.j(this) : null;
        Notification notificationD = d();
        if (remoteViewsJ != null || (remoteViewsJ = this.f1716c.I) != null) {
            notificationD.contentView = remoteViewsJ;
        }
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 16 && fVar != null && (remoteViewsI = fVar.i(this)) != null) {
            notificationD.bigContentView = remoteViewsI;
        }
        if (i8 >= 21 && fVar != null && (remoteViewsK = this.f1716c.f1700q.k(this)) != null) {
            notificationD.headsUpContentView = remoteViewsK;
        }
        if (i8 >= 16 && fVar != null && (bundleA = j.a(notificationD)) != null) {
            fVar.a(bundleA);
        }
        return notificationD;
    }

    protected Notification d() {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 26) {
            return this.f1715b.build();
        }
        if (i8 >= 24) {
            Notification notificationBuild = this.f1715b.build();
            if (this.f1721h != 0) {
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) != 0 && this.f1721h == 2) {
                    h(notificationBuild);
                }
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) == 0 && this.f1721h == 1) {
                    h(notificationBuild);
                }
            }
            return notificationBuild;
        }
        if (i8 >= 21) {
            this.f1715b.setExtras(this.f1720g);
            Notification notificationBuild2 = this.f1715b.build();
            RemoteViews remoteViews = this.f1717d;
            if (remoteViews != null) {
                notificationBuild2.contentView = remoteViews;
            }
            RemoteViews remoteViews2 = this.f1718e;
            if (remoteViews2 != null) {
                notificationBuild2.bigContentView = remoteViews2;
            }
            RemoteViews remoteViews3 = this.f1722i;
            if (remoteViews3 != null) {
                notificationBuild2.headsUpContentView = remoteViews3;
            }
            if (this.f1721h != 0) {
                if (notificationBuild2.getGroup() != null && (notificationBuild2.flags & 512) != 0 && this.f1721h == 2) {
                    h(notificationBuild2);
                }
                if (notificationBuild2.getGroup() != null && (notificationBuild2.flags & 512) == 0 && this.f1721h == 1) {
                    h(notificationBuild2);
                }
            }
            return notificationBuild2;
        }
        if (i8 >= 20) {
            this.f1715b.setExtras(this.f1720g);
            Notification notificationBuild3 = this.f1715b.build();
            RemoteViews remoteViews4 = this.f1717d;
            if (remoteViews4 != null) {
                notificationBuild3.contentView = remoteViews4;
            }
            RemoteViews remoteViews5 = this.f1718e;
            if (remoteViews5 != null) {
                notificationBuild3.bigContentView = remoteViews5;
            }
            if (this.f1721h != 0) {
                if (notificationBuild3.getGroup() != null && (notificationBuild3.flags & 512) != 0 && this.f1721h == 2) {
                    h(notificationBuild3);
                }
                if (notificationBuild3.getGroup() != null && (notificationBuild3.flags & 512) == 0 && this.f1721h == 1) {
                    h(notificationBuild3);
                }
            }
            return notificationBuild3;
        }
        if (i8 >= 19) {
            SparseArray<Bundle> sparseArrayA = l.a(this.f1719f);
            if (sparseArrayA != null) {
                this.f1720g.putSparseParcelableArray("android.support.actionExtras", sparseArrayA);
            }
            this.f1715b.setExtras(this.f1720g);
            Notification notificationBuild4 = this.f1715b.build();
            RemoteViews remoteViews6 = this.f1717d;
            if (remoteViews6 != null) {
                notificationBuild4.contentView = remoteViews6;
            }
            RemoteViews remoteViews7 = this.f1718e;
            if (remoteViews7 != null) {
                notificationBuild4.bigContentView = remoteViews7;
            }
            return notificationBuild4;
        }
        if (i8 < 16) {
            return this.f1715b.getNotification();
        }
        Notification notificationBuild5 = this.f1715b.build();
        Bundle bundleA = j.a(notificationBuild5);
        Bundle bundle = new Bundle(this.f1720g);
        for (String str : this.f1720g.keySet()) {
            if (bundleA.containsKey(str)) {
                bundle.remove(str);
            }
        }
        bundleA.putAll(bundle);
        SparseArray<Bundle> sparseArrayA2 = l.a(this.f1719f);
        if (sparseArrayA2 != null) {
            j.a(notificationBuild5).putSparseParcelableArray("android.support.actionExtras", sparseArrayA2);
        }
        RemoteViews remoteViews8 = this.f1717d;
        if (remoteViews8 != null) {
            notificationBuild5.contentView = remoteViews8;
        }
        RemoteViews remoteViews9 = this.f1718e;
        if (remoteViews9 != null) {
            notificationBuild5.bigContentView = remoteViews9;
        }
        return notificationBuild5;
    }

    Context f() {
        return this.f1714a;
    }
}

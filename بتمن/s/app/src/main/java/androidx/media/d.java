package androidx.media;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.media.browse.MediaBrowser;
import android.media.session.MediaSession;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.service.media.MediaBrowserService;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class d extends Service {

    /* renamed from: n, reason: collision with root package name */
    static final boolean f2385n = Log.isLoggable("MBServiceCompat", 3);

    /* renamed from: g, reason: collision with root package name */
    private g f2386g;

    /* renamed from: k, reason: collision with root package name */
    f f2390k;

    /* renamed from: m, reason: collision with root package name */
    MediaSessionCompat.Token f2392m;

    /* renamed from: h, reason: collision with root package name */
    final f f2387h = new f("android.media.session.MediaController", -1, -1, null, null);

    /* renamed from: i, reason: collision with root package name */
    final ArrayList<f> f2388i = new ArrayList<>();

    /* renamed from: j, reason: collision with root package name */
    final m.a<IBinder, f> f2389j = new m.a<>();

    /* renamed from: l, reason: collision with root package name */
    final r f2391l = new r();

    class a extends m<List<MediaBrowserCompat.MediaItem>> {

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ f f2393f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f2394g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ Bundle f2395h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ Bundle f2396i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Object obj, f fVar, String str, Bundle bundle, Bundle bundle2) {
            super(obj);
            this.f2393f = fVar;
            this.f2394g = str;
            this.f2395h = bundle;
            this.f2396i = bundle2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.media.d.m
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void e(List<MediaBrowserCompat.MediaItem> list) {
            if (d.this.f2389j.get(this.f2393f.f2411f.asBinder()) != this.f2393f) {
                if (d.f2385n) {
                    Log.d("MBServiceCompat", "Not sending onLoadChildren result for connection that has been disconnected. pkg=" + this.f2393f.f2406a + " id=" + this.f2394g);
                    return;
                }
                return;
            }
            if ((b() & 1) != 0) {
                list = d.this.b(list, this.f2395h);
            }
            try {
                this.f2393f.f2411f.a(this.f2394g, list, this.f2395h, this.f2396i);
            } catch (RemoteException unused) {
                Log.w("MBServiceCompat", "Calling onLoadChildren() failed for id=" + this.f2394g + " package=" + this.f2393f.f2406a);
            }
        }
    }

    class b extends m<MediaBrowserCompat.MediaItem> {

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ ResultReceiver f2398f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Object obj, ResultReceiver resultReceiver) {
            super(obj);
            this.f2398f = resultReceiver;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.media.d.m
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void e(MediaBrowserCompat.MediaItem mediaItem) {
            if ((b() & 2) != 0) {
                this.f2398f.b(-1, null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable("media_item", mediaItem);
            this.f2398f.b(0, bundle);
        }
    }

    class c extends m<List<MediaBrowserCompat.MediaItem>> {

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ ResultReceiver f2400f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Object obj, ResultReceiver resultReceiver) {
            super(obj);
            this.f2400f = resultReceiver;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.media.d.m
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void e(List<MediaBrowserCompat.MediaItem> list) {
            if ((b() & 4) != 0 || list == null) {
                this.f2400f.b(-1, null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelableArray("search_results", (Parcelable[]) list.toArray(new MediaBrowserCompat.MediaItem[0]));
            this.f2400f.b(0, bundle);
        }
    }

    /* renamed from: androidx.media.d$d, reason: collision with other inner class name */
    class C0036d extends m<Bundle> {

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ ResultReceiver f2402f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0036d(Object obj, ResultReceiver resultReceiver) {
            super(obj);
            this.f2402f = resultReceiver;
        }

        @Override // androidx.media.d.m
        void d(Bundle bundle) {
            this.f2402f.b(-1, bundle);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.media.d.m
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void e(Bundle bundle) {
            this.f2402f.b(0, bundle);
        }
    }

    public static final class e {

        /* renamed from: a, reason: collision with root package name */
        private final String f2404a;

        /* renamed from: b, reason: collision with root package name */
        private final Bundle f2405b;

        public e(String str, Bundle bundle) {
            if (str == null) {
                throw new IllegalArgumentException("The root id in BrowserRoot cannot be null. Use null for BrowserRoot instead");
            }
            this.f2404a = str;
            this.f2405b = bundle;
        }

        public Bundle c() {
            return this.f2405b;
        }

        public String d() {
            return this.f2404a;
        }
    }

    private class f implements IBinder.DeathRecipient {

        /* renamed from: a, reason: collision with root package name */
        public final String f2406a;

        /* renamed from: b, reason: collision with root package name */
        public final int f2407b;

        /* renamed from: c, reason: collision with root package name */
        public final int f2408c;

        /* renamed from: d, reason: collision with root package name */
        public final androidx.media.e f2409d;

        /* renamed from: e, reason: collision with root package name */
        public final Bundle f2410e;

        /* renamed from: f, reason: collision with root package name */
        public final p f2411f;

        /* renamed from: g, reason: collision with root package name */
        public final HashMap<String, List<w.d<IBinder, Bundle>>> f2412g = new HashMap<>();

        /* renamed from: h, reason: collision with root package name */
        public e f2413h;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = f.this;
                d.this.f2389j.remove(fVar.f2411f.asBinder());
            }
        }

        f(String str, int i8, int i9, Bundle bundle, p pVar) {
            this.f2406a = str;
            this.f2407b = i8;
            this.f2408c = i9;
            this.f2409d = new androidx.media.e(str, i8, i9);
            this.f2410e = bundle;
            this.f2411f = pVar;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            d.this.f2391l.post(new a());
        }
    }

    interface g {
        IBinder a(Intent intent);

        void b(String str, Bundle bundle);

        void c(MediaSessionCompat.Token token);

        void onCreate();
    }

    class h implements g {

        /* renamed from: a, reason: collision with root package name */
        final List<Bundle> f2416a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        MediaBrowserService f2417b;

        /* renamed from: c, reason: collision with root package name */
        Messenger f2418c;

        class a implements Runnable {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ MediaSessionCompat.Token f2420g;

            a(MediaSessionCompat.Token token) {
                this.f2420g = token;
            }

            @Override // java.lang.Runnable
            public void run() throws SecurityException {
                h.this.i(this.f2420g);
            }
        }

        class b extends m<List<MediaBrowserCompat.MediaItem>> {

            /* renamed from: f, reason: collision with root package name */
            final /* synthetic */ n f2422f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Object obj, n nVar) {
                super(obj);
                this.f2422f = nVar;
            }

            @Override // androidx.media.d.m
            public void a() {
                this.f2422f.a();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.media.d.m
            /* renamed from: i, reason: merged with bridge method [inline-methods] */
            public void e(List<MediaBrowserCompat.MediaItem> list) {
                ArrayList arrayList;
                if (list != null) {
                    arrayList = new ArrayList();
                    for (MediaBrowserCompat.MediaItem mediaItem : list) {
                        Parcel parcelObtain = Parcel.obtain();
                        mediaItem.writeToParcel(parcelObtain, 0);
                        arrayList.add(parcelObtain);
                    }
                } else {
                    arrayList = null;
                }
                this.f2422f.c(arrayList);
            }
        }

        class c implements Runnable {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ String f2424g;

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ Bundle f2425h;

            c(String str, Bundle bundle) {
                this.f2424g = str;
                this.f2425h = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                Iterator<IBinder> it = d.this.f2389j.keySet().iterator();
                while (it.hasNext()) {
                    h.this.e(d.this.f2389j.get(it.next()), this.f2424g, this.f2425h);
                }
            }
        }

        /* renamed from: androidx.media.d$h$d, reason: collision with other inner class name */
        class C0037d extends MediaBrowserService {
            C0037d(Context context) {
                attachBaseContext(context);
            }

            @Override // android.service.media.MediaBrowserService
            @SuppressLint({"SyntheticAccessor"})
            public MediaBrowserService.BrowserRoot onGetRoot(String str, int i8, Bundle bundle) throws SecurityException {
                MediaSessionCompat.a(bundle);
                e eVarG = h.this.g(str, i8, bundle == null ? null : new Bundle(bundle));
                if (eVarG == null) {
                    return null;
                }
                return new MediaBrowserService.BrowserRoot(eVarG.f2404a, eVarG.f2405b);
            }

            @Override // android.service.media.MediaBrowserService
            public void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result) {
                h.this.h(str, new n<>(result));
            }
        }

        h() {
        }

        @Override // androidx.media.d.g
        public IBinder a(Intent intent) {
            return this.f2417b.onBind(intent);
        }

        @Override // androidx.media.d.g
        public void b(String str, Bundle bundle) {
            f(str, bundle);
            d(str, bundle);
        }

        @Override // androidx.media.d.g
        public void c(MediaSessionCompat.Token token) {
            d.this.f2391l.a(new a(token));
        }

        void d(String str, Bundle bundle) {
            d.this.f2391l.post(new c(str, bundle));
        }

        void e(f fVar, String str, Bundle bundle) {
            List<w.d<IBinder, Bundle>> list = fVar.f2412g.get(str);
            if (list != null) {
                for (w.d<IBinder, Bundle> dVar : list) {
                    if (androidx.media.c.b(bundle, dVar.f18000b)) {
                        d.this.n(str, fVar, dVar.f18000b, bundle);
                    }
                }
            }
        }

        void f(String str, Bundle bundle) {
            this.f2417b.notifyChildrenChanged(str);
        }

        public e g(String str, int i8, Bundle bundle) throws SecurityException {
            Bundle bundleC;
            int i9;
            if (bundle == null || bundle.getInt("extra_client_version", 0) == 0) {
                bundleC = null;
                i9 = -1;
            } else {
                bundle.remove("extra_client_version");
                this.f2418c = new Messenger(d.this.f2391l);
                bundleC = new Bundle();
                bundleC.putInt("extra_service_version", 2);
                androidx.core.app.e.b(bundleC, "extra_messenger", this.f2418c.getBinder());
                MediaSessionCompat.Token token = d.this.f2392m;
                if (token != null) {
                    android.support.v4.media.session.b bVarD = token.d();
                    androidx.core.app.e.b(bundleC, "extra_session_binder", bVarD == null ? null : bVarD.asBinder());
                } else {
                    this.f2416a.add(bundleC);
                }
                int i10 = bundle.getInt("extra_calling_pid", -1);
                bundle.remove("extra_calling_pid");
                i9 = i10;
            }
            f fVar = d.this.new f(str, i9, i8, bundle, null);
            d dVar = d.this;
            dVar.f2390k = fVar;
            e eVarF = dVar.f(str, i8, bundle);
            d dVar2 = d.this;
            dVar2.f2390k = null;
            if (eVarF == null) {
                return null;
            }
            if (this.f2418c != null) {
                dVar2.f2388i.add(fVar);
            }
            if (bundleC == null) {
                bundleC = eVarF.c();
            } else if (eVarF.c() != null) {
                bundleC.putAll(eVarF.c());
            }
            return new e(eVarF.d(), bundleC);
        }

        public void h(String str, n<List<Parcel>> nVar) {
            b bVar = new b(str, nVar);
            d dVar = d.this;
            dVar.f2390k = dVar.f2387h;
            dVar.g(str, bVar);
            d.this.f2390k = null;
        }

        void i(MediaSessionCompat.Token token) throws SecurityException {
            if (!this.f2416a.isEmpty()) {
                android.support.v4.media.session.b bVarD = token.d();
                if (bVarD != null) {
                    Iterator<Bundle> it = this.f2416a.iterator();
                    while (it.hasNext()) {
                        androidx.core.app.e.b(it.next(), "extra_session_binder", bVarD.asBinder());
                    }
                }
                this.f2416a.clear();
            }
            this.f2417b.setSessionToken((MediaSession.Token) token.g());
        }

        @Override // androidx.media.d.g
        public void onCreate() {
            C0037d c0037d = new C0037d(d.this);
            this.f2417b = c0037d;
            c0037d.onCreate();
        }
    }

    class i extends h {

        class a extends m<MediaBrowserCompat.MediaItem> {

            /* renamed from: f, reason: collision with root package name */
            final /* synthetic */ n f2429f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Object obj, n nVar) {
                super(obj);
                this.f2429f = nVar;
            }

            @Override // androidx.media.d.m
            public void a() {
                this.f2429f.a();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.media.d.m
            /* renamed from: i, reason: merged with bridge method [inline-methods] */
            public void e(MediaBrowserCompat.MediaItem mediaItem) {
                Parcel parcelObtain;
                n nVar;
                if (mediaItem == null) {
                    nVar = this.f2429f;
                    parcelObtain = null;
                } else {
                    parcelObtain = Parcel.obtain();
                    mediaItem.writeToParcel(parcelObtain, 0);
                    nVar = this.f2429f;
                }
                nVar.c(parcelObtain);
            }
        }

        class b extends h.C0037d {
            b(Context context) {
                super(context);
            }

            @Override // android.service.media.MediaBrowserService
            public void onLoadItem(String str, MediaBrowserService.Result<MediaBrowser.MediaItem> result) {
                i.this.j(str, new n<>(result));
            }
        }

        i() {
            super();
        }

        public void j(String str, n<Parcel> nVar) {
            a aVar = new a(str, nVar);
            d dVar = d.this;
            dVar.f2390k = dVar.f2387h;
            dVar.i(str, aVar);
            d.this.f2390k = null;
        }

        @Override // androidx.media.d.h, androidx.media.d.g
        public void onCreate() {
            b bVar = new b(d.this);
            this.f2417b = bVar;
            bVar.onCreate();
        }
    }

    class j extends i {

        class a extends m<List<MediaBrowserCompat.MediaItem>> {

            /* renamed from: f, reason: collision with root package name */
            final /* synthetic */ n f2433f;

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ Bundle f2434g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Object obj, n nVar, Bundle bundle) {
                super(obj);
                this.f2433f = nVar;
                this.f2434g = bundle;
            }

            @Override // androidx.media.d.m
            public void a() {
                this.f2433f.a();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.media.d.m
            /* renamed from: i, reason: merged with bridge method [inline-methods] */
            public void e(List<MediaBrowserCompat.MediaItem> list) {
                ArrayList arrayList;
                n nVar;
                if (list == null) {
                    nVar = this.f2433f;
                    arrayList = null;
                } else {
                    if ((b() & 1) != 0) {
                        list = d.this.b(list, this.f2434g);
                    }
                    arrayList = new ArrayList();
                    for (MediaBrowserCompat.MediaItem mediaItem : list) {
                        Parcel parcelObtain = Parcel.obtain();
                        mediaItem.writeToParcel(parcelObtain, 0);
                        arrayList.add(parcelObtain);
                    }
                    nVar = this.f2433f;
                }
                nVar.c(arrayList);
            }
        }

        class b extends i.b {
            b(Context context) {
                super(context);
            }

            @Override // android.service.media.MediaBrowserService
            public void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result, Bundle bundle) {
                MediaSessionCompat.a(bundle);
                j jVar = j.this;
                d dVar = d.this;
                dVar.f2390k = dVar.f2387h;
                jVar.k(str, new n<>(result), bundle);
                d.this.f2390k = null;
            }
        }

        j() {
            super();
        }

        @Override // androidx.media.d.h
        void f(String str, Bundle bundle) {
            if (bundle != null) {
                this.f2417b.notifyChildrenChanged(str, bundle);
            } else {
                super.f(str, bundle);
            }
        }

        public void k(String str, n<List<Parcel>> nVar, Bundle bundle) {
            a aVar = new a(str, nVar, bundle);
            d dVar = d.this;
            dVar.f2390k = dVar.f2387h;
            dVar.h(str, aVar, bundle);
            d.this.f2390k = null;
        }

        @Override // androidx.media.d.i, androidx.media.d.h, androidx.media.d.g
        public void onCreate() {
            b bVar = new b(d.this);
            this.f2417b = bVar;
            bVar.onCreate();
        }
    }

    class k extends j {
        k() {
            super();
        }
    }

    class l implements g {

        /* renamed from: a, reason: collision with root package name */
        private Messenger f2438a;

        class a implements Runnable {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ MediaSessionCompat.Token f2440g;

            a(MediaSessionCompat.Token token) {
                this.f2440g = token;
            }

            @Override // java.lang.Runnable
            public void run() {
                Iterator<f> it = d.this.f2389j.values().iterator();
                while (it.hasNext()) {
                    f next = it.next();
                    try {
                        next.f2411f.c(next.f2413h.d(), this.f2440g, next.f2413h.c());
                    } catch (RemoteException unused) {
                        Log.w("MBServiceCompat", "Connection for " + next.f2406a + " is no longer valid.");
                        it.remove();
                    }
                }
            }
        }

        class b implements Runnable {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ String f2442g;

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ Bundle f2443h;

            b(String str, Bundle bundle) {
                this.f2442g = str;
                this.f2443h = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                Iterator<IBinder> it = d.this.f2389j.keySet().iterator();
                while (it.hasNext()) {
                    l.this.d(d.this.f2389j.get(it.next()), this.f2442g, this.f2443h);
                }
            }
        }

        l() {
        }

        @Override // androidx.media.d.g
        public IBinder a(Intent intent) {
            if ("android.media.browse.MediaBrowserService".equals(intent.getAction())) {
                return this.f2438a.getBinder();
            }
            return null;
        }

        @Override // androidx.media.d.g
        public void b(String str, Bundle bundle) {
            d.this.f2391l.post(new b(str, bundle));
        }

        @Override // androidx.media.d.g
        public void c(MediaSessionCompat.Token token) {
            d.this.f2391l.post(new a(token));
        }

        void d(f fVar, String str, Bundle bundle) {
            List<w.d<IBinder, Bundle>> list = fVar.f2412g.get(str);
            if (list != null) {
                for (w.d<IBinder, Bundle> dVar : list) {
                    if (androidx.media.c.b(bundle, dVar.f18000b)) {
                        d.this.n(str, fVar, dVar.f18000b, bundle);
                    }
                }
            }
        }

        @Override // androidx.media.d.g
        public void onCreate() {
            this.f2438a = new Messenger(d.this.f2391l);
        }
    }

    public static class m<T> {

        /* renamed from: a, reason: collision with root package name */
        private final Object f2445a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f2446b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f2447c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f2448d;

        /* renamed from: e, reason: collision with root package name */
        private int f2449e;

        m(Object obj) {
            this.f2445a = obj;
        }

        public void a() {
            if (this.f2446b) {
                throw new IllegalStateException("detach() called when detach() had already been called for: " + this.f2445a);
            }
            if (this.f2447c) {
                throw new IllegalStateException("detach() called when sendResult() had already been called for: " + this.f2445a);
            }
            if (!this.f2448d) {
                this.f2446b = true;
                return;
            }
            throw new IllegalStateException("detach() called when sendError() had already been called for: " + this.f2445a);
        }

        int b() {
            return this.f2449e;
        }

        boolean c() {
            return this.f2446b || this.f2447c || this.f2448d;
        }

        void d(Bundle bundle) {
            throw new UnsupportedOperationException("It is not supported to send an error for " + this.f2445a);
        }

        void e(T t8) {
            throw null;
        }

        public void f(Bundle bundle) {
            if (!this.f2447c && !this.f2448d) {
                this.f2448d = true;
                d(bundle);
            } else {
                throw new IllegalStateException("sendError() called when either sendResult() or sendError() had already been called for: " + this.f2445a);
            }
        }

        public void g(T t8) {
            if (!this.f2447c && !this.f2448d) {
                this.f2447c = true;
                e(t8);
            } else {
                throw new IllegalStateException("sendResult() called when either sendResult() or sendError() had already been called for: " + this.f2445a);
            }
        }

        void h(int i8) {
            this.f2449e = i8;
        }
    }

    static class n<T> {

        /* renamed from: a, reason: collision with root package name */
        MediaBrowserService.Result f2450a;

        n(MediaBrowserService.Result result) {
            this.f2450a = result;
        }

        public void a() {
            this.f2450a.detach();
        }

        List<MediaBrowser.MediaItem> b(List<Parcel> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Parcel parcel : list) {
                parcel.setDataPosition(0);
                arrayList.add((MediaBrowser.MediaItem) MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
                parcel.recycle();
            }
            return arrayList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void c(T t8) {
            if (t8 instanceof List) {
                this.f2450a.sendResult(b((List) t8));
                return;
            }
            if (!(t8 instanceof Parcel)) {
                this.f2450a.sendResult(null);
                return;
            }
            Parcel parcel = (Parcel) t8;
            parcel.setDataPosition(0);
            this.f2450a.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
            parcel.recycle();
        }
    }

    private class o {

        class a implements Runnable {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ p f2452g;

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ String f2453h;

            /* renamed from: i, reason: collision with root package name */
            final /* synthetic */ int f2454i;

            /* renamed from: j, reason: collision with root package name */
            final /* synthetic */ int f2455j;

            /* renamed from: k, reason: collision with root package name */
            final /* synthetic */ Bundle f2456k;

            a(p pVar, String str, int i8, int i9, Bundle bundle) {
                this.f2452g = pVar;
                this.f2453h = str;
                this.f2454i = i8;
                this.f2455j = i9;
                this.f2456k = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                IBinder iBinderAsBinder = this.f2452g.asBinder();
                d.this.f2389j.remove(iBinderAsBinder);
                f fVar = d.this.new f(this.f2453h, this.f2454i, this.f2455j, this.f2456k, this.f2452g);
                d dVar = d.this;
                dVar.f2390k = fVar;
                e eVarF = dVar.f(this.f2453h, this.f2455j, this.f2456k);
                fVar.f2413h = eVarF;
                d dVar2 = d.this;
                dVar2.f2390k = null;
                if (eVarF != null) {
                    try {
                        dVar2.f2389j.put(iBinderAsBinder, fVar);
                        iBinderAsBinder.linkToDeath(fVar, 0);
                        if (d.this.f2392m != null) {
                            this.f2452g.c(fVar.f2413h.d(), d.this.f2392m, fVar.f2413h.c());
                            return;
                        }
                        return;
                    } catch (RemoteException unused) {
                        Log.w("MBServiceCompat", "Calling onConnect() failed. Dropping client. pkg=" + this.f2453h);
                        d.this.f2389j.remove(iBinderAsBinder);
                        return;
                    }
                }
                Log.i("MBServiceCompat", "No root for client " + this.f2453h + " from service " + getClass().getName());
                try {
                    this.f2452g.b();
                } catch (RemoteException unused2) {
                    Log.w("MBServiceCompat", "Calling onConnectFailed() failed. Ignoring. pkg=" + this.f2453h);
                }
            }
        }

        class b implements Runnable {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ p f2458g;

            b(p pVar) {
                this.f2458g = pVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVarRemove = d.this.f2389j.remove(this.f2458g.asBinder());
                if (fVarRemove != null) {
                    fVarRemove.f2411f.asBinder().unlinkToDeath(fVarRemove, 0);
                }
            }
        }

        class c implements Runnable {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ p f2460g;

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ String f2461h;

            /* renamed from: i, reason: collision with root package name */
            final /* synthetic */ IBinder f2462i;

            /* renamed from: j, reason: collision with root package name */
            final /* synthetic */ Bundle f2463j;

            c(p pVar, String str, IBinder iBinder, Bundle bundle) {
                this.f2460g = pVar;
                this.f2461h = str;
                this.f2462i = iBinder;
                this.f2463j = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = d.this.f2389j.get(this.f2460g.asBinder());
                if (fVar != null) {
                    d.this.a(this.f2461h, fVar, this.f2462i, this.f2463j);
                    return;
                }
                Log.w("MBServiceCompat", "addSubscription for callback that isn't registered id=" + this.f2461h);
            }
        }

        /* renamed from: androidx.media.d$o$d, reason: collision with other inner class name */
        class RunnableC0038d implements Runnable {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ p f2465g;

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ String f2466h;

            /* renamed from: i, reason: collision with root package name */
            final /* synthetic */ IBinder f2467i;

            RunnableC0038d(p pVar, String str, IBinder iBinder) {
                this.f2465g = pVar;
                this.f2466h = str;
                this.f2467i = iBinder;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = d.this.f2389j.get(this.f2465g.asBinder());
                if (fVar == null) {
                    Log.w("MBServiceCompat", "removeSubscription for callback that isn't registered id=" + this.f2466h);
                    return;
                }
                if (d.this.q(this.f2466h, fVar, this.f2467i)) {
                    return;
                }
                Log.w("MBServiceCompat", "removeSubscription called for " + this.f2466h + " which is not subscribed");
            }
        }

        class e implements Runnable {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ p f2469g;

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ String f2470h;

            /* renamed from: i, reason: collision with root package name */
            final /* synthetic */ ResultReceiver f2471i;

            e(p pVar, String str, ResultReceiver resultReceiver) {
                this.f2469g = pVar;
                this.f2470h = str;
                this.f2471i = resultReceiver;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = d.this.f2389j.get(this.f2469g.asBinder());
                if (fVar != null) {
                    d.this.o(this.f2470h, fVar, this.f2471i);
                    return;
                }
                Log.w("MBServiceCompat", "getMediaItem for callback that isn't registered id=" + this.f2470h);
            }
        }

        class f implements Runnable {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ p f2473g;

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ int f2474h;

            /* renamed from: i, reason: collision with root package name */
            final /* synthetic */ String f2475i;

            /* renamed from: j, reason: collision with root package name */
            final /* synthetic */ int f2476j;

            /* renamed from: k, reason: collision with root package name */
            final /* synthetic */ Bundle f2477k;

            f(p pVar, int i8, String str, int i9, Bundle bundle) {
                this.f2473g = pVar;
                this.f2474h = i8;
                this.f2475i = str;
                this.f2476j = i9;
                this.f2477k = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar;
                IBinder iBinderAsBinder = this.f2473g.asBinder();
                d.this.f2389j.remove(iBinderAsBinder);
                Iterator<f> it = d.this.f2388i.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    f next = it.next();
                    if (next.f2408c == this.f2474h) {
                        fVar = (TextUtils.isEmpty(this.f2475i) || this.f2476j <= 0) ? d.this.new f(next.f2406a, next.f2407b, next.f2408c, this.f2477k, this.f2473g) : null;
                        it.remove();
                    }
                }
                if (fVar == null) {
                    fVar = d.this.new f(this.f2475i, this.f2476j, this.f2474h, this.f2477k, this.f2473g);
                }
                d.this.f2389j.put(iBinderAsBinder, fVar);
                try {
                    iBinderAsBinder.linkToDeath(fVar, 0);
                } catch (RemoteException unused) {
                    Log.w("MBServiceCompat", "IBinder is already dead.");
                }
            }
        }

        class g implements Runnable {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ p f2479g;

            g(p pVar) {
                this.f2479g = pVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                IBinder iBinderAsBinder = this.f2479g.asBinder();
                f fVarRemove = d.this.f2389j.remove(iBinderAsBinder);
                if (fVarRemove != null) {
                    iBinderAsBinder.unlinkToDeath(fVarRemove, 0);
                }
            }
        }

        class h implements Runnable {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ p f2481g;

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ String f2482h;

            /* renamed from: i, reason: collision with root package name */
            final /* synthetic */ Bundle f2483i;

            /* renamed from: j, reason: collision with root package name */
            final /* synthetic */ ResultReceiver f2484j;

            h(p pVar, String str, Bundle bundle, ResultReceiver resultReceiver) {
                this.f2481g = pVar;
                this.f2482h = str;
                this.f2483i = bundle;
                this.f2484j = resultReceiver;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = d.this.f2389j.get(this.f2481g.asBinder());
                if (fVar != null) {
                    d.this.p(this.f2482h, this.f2483i, fVar, this.f2484j);
                    return;
                }
                Log.w("MBServiceCompat", "search for callback that isn't registered query=" + this.f2482h);
            }
        }

        class i implements Runnable {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ p f2486g;

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ String f2487h;

            /* renamed from: i, reason: collision with root package name */
            final /* synthetic */ Bundle f2488i;

            /* renamed from: j, reason: collision with root package name */
            final /* synthetic */ ResultReceiver f2489j;

            i(p pVar, String str, Bundle bundle, ResultReceiver resultReceiver) {
                this.f2486g = pVar;
                this.f2487h = str;
                this.f2488i = bundle;
                this.f2489j = resultReceiver;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = d.this.f2389j.get(this.f2486g.asBinder());
                if (fVar != null) {
                    d.this.m(this.f2487h, this.f2488i, fVar, this.f2489j);
                    return;
                }
                Log.w("MBServiceCompat", "sendCustomAction for callback that isn't registered action=" + this.f2487h + ", extras=" + this.f2488i);
            }
        }

        o() {
        }

        public void a(String str, IBinder iBinder, Bundle bundle, p pVar) {
            d.this.f2391l.a(new c(pVar, str, iBinder, bundle));
        }

        public void b(String str, int i8, int i9, Bundle bundle, p pVar) {
            if (d.this.c(str, i9)) {
                d.this.f2391l.a(new a(pVar, str, i8, i9, bundle));
                return;
            }
            throw new IllegalArgumentException("Package/uid mismatch: uid=" + i9 + " package=" + str);
        }

        public void c(p pVar) {
            d.this.f2391l.a(new b(pVar));
        }

        public void d(String str, ResultReceiver resultReceiver, p pVar) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            d.this.f2391l.a(new e(pVar, str, resultReceiver));
        }

        public void e(p pVar, String str, int i8, int i9, Bundle bundle) {
            d.this.f2391l.a(new f(pVar, i9, str, i8, bundle));
        }

        public void f(String str, IBinder iBinder, p pVar) {
            d.this.f2391l.a(new RunnableC0038d(pVar, str, iBinder));
        }

        public void g(String str, Bundle bundle, ResultReceiver resultReceiver, p pVar) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            d.this.f2391l.a(new h(pVar, str, bundle, resultReceiver));
        }

        public void h(String str, Bundle bundle, ResultReceiver resultReceiver, p pVar) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            d.this.f2391l.a(new i(pVar, str, bundle, resultReceiver));
        }

        public void i(p pVar) {
            d.this.f2391l.a(new g(pVar));
        }
    }

    private interface p {
        void a(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2) throws RemoteException;

        IBinder asBinder();

        void b() throws RemoteException;

        void c(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException;
    }

    private static class q implements p {

        /* renamed from: a, reason: collision with root package name */
        final Messenger f2491a;

        q(Messenger messenger) {
            this.f2491a = messenger;
        }

        private void d(int i8, Bundle bundle) throws RemoteException {
            Message messageObtain = Message.obtain();
            messageObtain.what = i8;
            messageObtain.arg1 = 2;
            messageObtain.setData(bundle);
            this.f2491a.send(messageObtain);
        }

        @Override // androidx.media.d.p
        public void a(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2) throws RemoteException {
            Bundle bundle3 = new Bundle();
            bundle3.putString("data_media_item_id", str);
            bundle3.putBundle("data_options", bundle);
            bundle3.putBundle("data_notify_children_changed_options", bundle2);
            if (list != null) {
                bundle3.putParcelableArrayList("data_media_item_list", list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
            }
            d(3, bundle3);
        }

        @Override // androidx.media.d.p
        public IBinder asBinder() {
            return this.f2491a.getBinder();
        }

        @Override // androidx.media.d.p
        public void b() throws RemoteException {
            d(2, null);
        }

        @Override // androidx.media.d.p
        public void c(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putInt("extra_service_version", 2);
            Bundle bundle2 = new Bundle();
            bundle2.putString("data_media_item_id", str);
            bundle2.putParcelable("data_media_session_token", token);
            bundle2.putBundle("data_root_hints", bundle);
            d(1, bundle2);
        }
    }

    private final class r extends Handler {

        /* renamed from: a, reason: collision with root package name */
        private final o f2492a;

        r() {
            this.f2492a = d.this.new o();
        }

        public void a(Runnable runnable) {
            if (Thread.currentThread() == getLooper().getThread()) {
                runnable.run();
            } else {
                post(runnable);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Bundle data = message.getData();
            switch (message.what) {
                case 1:
                    Bundle bundle = data.getBundle("data_root_hints");
                    MediaSessionCompat.a(bundle);
                    this.f2492a.b(data.getString("data_package_name"), data.getInt("data_calling_pid"), data.getInt("data_calling_uid"), bundle, new q(message.replyTo));
                    break;
                case 2:
                    this.f2492a.c(new q(message.replyTo));
                    break;
                case 3:
                    Bundle bundle2 = data.getBundle("data_options");
                    MediaSessionCompat.a(bundle2);
                    this.f2492a.a(data.getString("data_media_item_id"), androidx.core.app.e.a(data, "data_callback_token"), bundle2, new q(message.replyTo));
                    break;
                case 4:
                    this.f2492a.f(data.getString("data_media_item_id"), androidx.core.app.e.a(data, "data_callback_token"), new q(message.replyTo));
                    break;
                case 5:
                    this.f2492a.d(data.getString("data_media_item_id"), (ResultReceiver) data.getParcelable("data_result_receiver"), new q(message.replyTo));
                    break;
                case 6:
                    Bundle bundle3 = data.getBundle("data_root_hints");
                    MediaSessionCompat.a(bundle3);
                    this.f2492a.e(new q(message.replyTo), data.getString("data_package_name"), data.getInt("data_calling_pid"), data.getInt("data_calling_uid"), bundle3);
                    break;
                case 7:
                    this.f2492a.i(new q(message.replyTo));
                    break;
                case 8:
                    Bundle bundle4 = data.getBundle("data_search_extras");
                    MediaSessionCompat.a(bundle4);
                    this.f2492a.g(data.getString("data_search_query"), bundle4, (ResultReceiver) data.getParcelable("data_result_receiver"), new q(message.replyTo));
                    break;
                case 9:
                    Bundle bundle5 = data.getBundle("data_custom_action_extras");
                    MediaSessionCompat.a(bundle5);
                    this.f2492a.h(data.getString("data_custom_action"), bundle5, (ResultReceiver) data.getParcelable("data_result_receiver"), new q(message.replyTo));
                    break;
                default:
                    Log.w("MBServiceCompat", "Unhandled message: " + message + "\n  Service version: 2\n  Client version: " + message.arg1);
                    break;
            }
        }

        @Override // android.os.Handler
        public boolean sendMessageAtTime(Message message, long j8) {
            Bundle data = message.getData();
            data.setClassLoader(MediaBrowserCompat.class.getClassLoader());
            data.putInt("data_calling_uid", Binder.getCallingUid());
            int callingPid = Binder.getCallingPid();
            if (callingPid > 0) {
                data.putInt("data_calling_pid", callingPid);
            } else if (!data.containsKey("data_calling_pid")) {
                callingPid = -1;
                data.putInt("data_calling_pid", callingPid);
            }
            return super.sendMessageAtTime(message, j8);
        }
    }

    void a(String str, f fVar, IBinder iBinder, Bundle bundle) {
        List<w.d<IBinder, Bundle>> arrayList = fVar.f2412g.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        for (w.d<IBinder, Bundle> dVar : arrayList) {
            if (iBinder == dVar.f17999a && androidx.media.c.a(bundle, dVar.f18000b)) {
                return;
            }
        }
        arrayList.add(new w.d<>(iBinder, bundle));
        fVar.f2412g.put(str, arrayList);
        n(str, fVar, bundle, null);
        this.f2390k = fVar;
        k(str, bundle);
        this.f2390k = null;
    }

    List<MediaBrowserCompat.MediaItem> b(List<MediaBrowserCompat.MediaItem> list, Bundle bundle) {
        if (list == null) {
            return null;
        }
        int i8 = bundle.getInt("android.media.browse.extra.PAGE", -1);
        int i9 = bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
        if (i8 == -1 && i9 == -1) {
            return list;
        }
        int i10 = i9 * i8;
        int size = i10 + i9;
        if (i8 < 0 || i9 < 1 || i10 >= list.size()) {
            return Collections.emptyList();
        }
        if (size > list.size()) {
            size = list.size();
        }
        return list.subList(i10, size);
    }

    boolean c(String str, int i8) {
        if (str == null) {
            return false;
        }
        for (String str2 : getPackageManager().getPackagesForUid(i8)) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public void d(String str, Bundle bundle) {
        if (str == null) {
            throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
        }
        if (bundle == null) {
            throw new IllegalArgumentException("options cannot be null in notifyChildrenChanged");
        }
        this.f2386g.b(str, bundle);
    }

    @Override // android.app.Service
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public void e(String str, Bundle bundle, m<Bundle> mVar) {
        mVar.f(null);
    }

    public abstract e f(String str, int i8, Bundle bundle);

    public abstract void g(String str, m<List<MediaBrowserCompat.MediaItem>> mVar);

    public void h(String str, m<List<MediaBrowserCompat.MediaItem>> mVar, Bundle bundle) {
        mVar.h(1);
        g(str, mVar);
    }

    public void i(String str, m<MediaBrowserCompat.MediaItem> mVar) {
        mVar.h(2);
        mVar.g(null);
    }

    public void j(String str, Bundle bundle, m<List<MediaBrowserCompat.MediaItem>> mVar) {
        mVar.h(4);
        mVar.g(null);
    }

    public void k(String str, Bundle bundle) {
    }

    public void l(String str) {
    }

    void m(String str, Bundle bundle, f fVar, ResultReceiver resultReceiver) {
        C0036d c0036d = new C0036d(str, resultReceiver);
        this.f2390k = fVar;
        e(str, bundle, c0036d);
        this.f2390k = null;
        if (c0036d.c()) {
            return;
        }
        throw new IllegalStateException("onCustomAction must call detach() or sendResult() or sendError() before returning for action=" + str + " extras=" + bundle);
    }

    void n(String str, f fVar, Bundle bundle, Bundle bundle2) {
        a aVar = new a(str, fVar, str, bundle, bundle2);
        this.f2390k = fVar;
        if (bundle == null) {
            g(str, aVar);
        } else {
            h(str, aVar, bundle);
        }
        this.f2390k = null;
        if (aVar.c()) {
            return;
        }
        throw new IllegalStateException("onLoadChildren must call detach() or sendResult() before returning for package=" + fVar.f2406a + " id=" + str);
    }

    void o(String str, f fVar, ResultReceiver resultReceiver) {
        b bVar = new b(str, resultReceiver);
        this.f2390k = fVar;
        i(str, bVar);
        this.f2390k = null;
        if (bVar.c()) {
            return;
        }
        throw new IllegalStateException("onLoadItem must call detach() or sendResult() before returning for id=" + str);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f2386g.a(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        int i8 = Build.VERSION.SDK_INT;
        this.f2386g = i8 >= 28 ? new k() : i8 >= 26 ? new j() : i8 >= 23 ? new i() : i8 >= 21 ? new h() : new l();
        this.f2386g.onCreate();
    }

    void p(String str, Bundle bundle, f fVar, ResultReceiver resultReceiver) {
        c cVar = new c(str, resultReceiver);
        this.f2390k = fVar;
        j(str, bundle, cVar);
        this.f2390k = null;
        if (cVar.c()) {
            return;
        }
        throw new IllegalStateException("onSearch must call detach() or sendResult() before returning for query=" + str);
    }

    boolean q(String str, f fVar, IBinder iBinder) {
        boolean z8 = false;
        try {
            if (iBinder == null) {
                return fVar.f2412g.remove(str) != null;
            }
            List<w.d<IBinder, Bundle>> list = fVar.f2412g.get(str);
            if (list != null) {
                Iterator<w.d<IBinder, Bundle>> it = list.iterator();
                while (it.hasNext()) {
                    if (iBinder == it.next().f17999a) {
                        it.remove();
                        z8 = true;
                    }
                }
                if (list.size() == 0) {
                    fVar.f2412g.remove(str);
                }
            }
            return z8;
        } finally {
            this.f2390k = fVar;
            l(str);
            this.f2390k = null;
        }
    }

    public void r(MediaSessionCompat.Token token) {
        if (token == null) {
            throw new IllegalArgumentException("Session token may not be null");
        }
        if (this.f2392m != null) {
            throw new IllegalStateException("The session token has already been set");
        }
        this.f2392m = token;
        this.f2386g.c(token);
    }
}

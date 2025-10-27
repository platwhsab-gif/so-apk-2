package android.support.v4.media;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.media.MediaDescription;
import android.media.browse.MediaBrowser;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.b;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class MediaBrowserCompat {

    /* renamed from: b, reason: collision with root package name */
    static final boolean f376b = Log.isLoggable("MediaBrowserCompat", 3);

    /* renamed from: a, reason: collision with root package name */
    private final d f377a;

    private static class CustomActionResultReceiver extends ResultReceiver {
        @Override // android.support.v4.os.ResultReceiver
        protected void a(int i8, Bundle bundle) {
        }
    }

    private static class ItemReceiver extends ResultReceiver {
        @Override // android.support.v4.os.ResultReceiver
        protected void a(int i8, Bundle bundle) {
            if (bundle != null) {
                bundle = MediaSessionCompat.u(bundle);
            }
            if (i8 != 0 || bundle == null || !bundle.containsKey("media_item")) {
                throw null;
            }
            Parcelable parcelable = bundle.getParcelable("media_item");
            if (parcelable != null && !(parcelable instanceof MediaItem)) {
                throw null;
            }
            throw null;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class MediaItem implements Parcelable {
        public static final Parcelable.Creator<MediaItem> CREATOR = new a();

        /* renamed from: g, reason: collision with root package name */
        private final int f378g;

        /* renamed from: h, reason: collision with root package name */
        private final MediaDescriptionCompat f379h;

        class a implements Parcelable.Creator<MediaItem> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public MediaItem createFromParcel(Parcel parcel) {
                return new MediaItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public MediaItem[] newArray(int i8) {
                return new MediaItem[i8];
            }
        }

        MediaItem(Parcel parcel) {
            this.f378g = parcel.readInt();
            this.f379h = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        }

        public MediaItem(MediaDescriptionCompat mediaDescriptionCompat, int i8) {
            if (mediaDescriptionCompat == null) {
                throw new IllegalArgumentException("description cannot be null");
            }
            if (TextUtils.isEmpty(mediaDescriptionCompat.e())) {
                throw new IllegalArgumentException("description must have a non-empty media id");
            }
            this.f378g = i8;
            this.f379h = mediaDescriptionCompat;
        }

        public static MediaItem a(Object obj) {
            if (obj == null || Build.VERSION.SDK_INT < 21) {
                return null;
            }
            MediaBrowser.MediaItem mediaItem = (MediaBrowser.MediaItem) obj;
            return new MediaItem(MediaDescriptionCompat.a(a.a(mediaItem)), a.b(mediaItem));
        }

        public static List<MediaItem> b(List<?> list) {
            if (list == null || Build.VERSION.SDK_INT < 21) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(a(it.next()));
            }
            return arrayList;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "MediaItem{mFlags=" + this.f378g + ", mDescription=" + this.f379h + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            parcel.writeInt(this.f378g);
            this.f379h.writeToParcel(parcel, i8);
        }
    }

    private static class SearchResultReceiver extends ResultReceiver {
        @Override // android.support.v4.os.ResultReceiver
        protected void a(int i8, Bundle bundle) {
            if (bundle != null) {
                bundle = MediaSessionCompat.u(bundle);
            }
            if (i8 != 0 || bundle == null || !bundle.containsKey("search_results")) {
                throw null;
            }
            Parcelable[] parcelableArray = bundle.getParcelableArray("search_results");
            parcelableArray.getClass();
            ArrayList arrayList = new ArrayList();
            for (Parcelable parcelable : parcelableArray) {
                arrayList.add((MediaItem) parcelable);
            }
            throw null;
        }
    }

    private static class a {
        static MediaDescription a(MediaBrowser.MediaItem mediaItem) {
            return mediaItem.getDescription();
        }

        static int b(MediaBrowser.MediaItem mediaItem) {
            return mediaItem.getFlags();
        }
    }

    private static class b extends Handler {

        /* renamed from: a, reason: collision with root package name */
        private final WeakReference<i> f380a;

        /* renamed from: b, reason: collision with root package name */
        private WeakReference<Messenger> f381b;

        b(i iVar) {
            this.f380a = new WeakReference<>(iVar);
        }

        void a(Messenger messenger) {
            this.f381b = new WeakReference<>(messenger);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            WeakReference<Messenger> weakReference = this.f381b;
            if (weakReference == null || weakReference.get() == null || this.f380a.get() == null) {
                return;
            }
            Bundle data = message.getData();
            MediaSessionCompat.a(data);
            i iVar = this.f380a.get();
            Messenger messenger = this.f381b.get();
            try {
                int i8 = message.what;
                if (i8 == 1) {
                    Bundle bundle = data.getBundle("data_root_hints");
                    MediaSessionCompat.a(bundle);
                    iVar.a(messenger, data.getString("data_media_item_id"), (MediaSessionCompat.Token) data.getParcelable("data_media_session_token"), bundle);
                } else if (i8 == 2) {
                    iVar.g(messenger);
                } else if (i8 != 3) {
                    Log.w("MediaBrowserCompat", "Unhandled message: " + message + "\n  Client version: 1\n  Service version: " + message.arg1);
                } else {
                    Bundle bundle2 = data.getBundle("data_options");
                    MediaSessionCompat.a(bundle2);
                    Bundle bundle3 = data.getBundle("data_notify_children_changed_options");
                    MediaSessionCompat.a(bundle3);
                    iVar.b(messenger, data.getString("data_media_item_id"), data.getParcelableArrayList("data_media_item_list"), bundle2, bundle3);
                }
            } catch (BadParcelableException unused) {
                Log.e("MediaBrowserCompat", "Could not unparcel the data.");
                if (message.what == 1) {
                    iVar.g(messenger);
                }
            }
        }
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        final MediaBrowser.ConnectionCallback f382a;

        /* renamed from: b, reason: collision with root package name */
        b f383b;

        private class a extends MediaBrowser.ConnectionCallback {
            a() {
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnected() {
                b bVar = c.this.f383b;
                if (bVar != null) {
                    bVar.h();
                }
                c.this.a();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnectionFailed() {
                b bVar = c.this.f383b;
                if (bVar != null) {
                    bVar.i();
                }
                c.this.b();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnectionSuspended() {
                b bVar = c.this.f383b;
                if (bVar != null) {
                    bVar.c();
                }
                c.this.c();
            }
        }

        interface b {
            void c();

            void h();

            void i();
        }

        public c() {
            this.f382a = Build.VERSION.SDK_INT >= 21 ? new a() : null;
        }

        public void a() {
            throw null;
        }

        public void b() {
            throw null;
        }

        public void c() {
            throw null;
        }

        void d(b bVar) {
            this.f383b = bVar;
        }
    }

    interface d {
        MediaSessionCompat.Token d();

        void e();

        void f();
    }

    static class e implements d, i, c.b {

        /* renamed from: a, reason: collision with root package name */
        final Context f385a;

        /* renamed from: b, reason: collision with root package name */
        protected final MediaBrowser f386b;

        /* renamed from: c, reason: collision with root package name */
        protected final Bundle f387c;

        /* renamed from: d, reason: collision with root package name */
        protected final b f388d = new b(this);

        /* renamed from: e, reason: collision with root package name */
        private final m.a<String, k> f389e = new m.a<>();

        /* renamed from: f, reason: collision with root package name */
        protected int f390f;

        /* renamed from: g, reason: collision with root package name */
        protected j f391g;

        /* renamed from: h, reason: collision with root package name */
        protected Messenger f392h;

        /* renamed from: i, reason: collision with root package name */
        private MediaSessionCompat.Token f393i;

        /* renamed from: j, reason: collision with root package name */
        private Bundle f394j;

        e(Context context, ComponentName componentName, c cVar, Bundle bundle) {
            this.f385a = context;
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            this.f387c = bundle2;
            bundle2.putInt("extra_client_version", 1);
            bundle2.putInt("extra_calling_pid", Process.myPid());
            cVar.d(this);
            this.f386b = new MediaBrowser(context, componentName, cVar.f382a, bundle2);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.i
        public void a(Messenger messenger, String str, MediaSessionCompat.Token token, Bundle bundle) {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.i
        public void b(Messenger messenger, String str, List<MediaItem> list, Bundle bundle, Bundle bundle2) {
            if (this.f392h != messenger) {
                return;
            }
            k kVar = this.f389e.get(str);
            if (kVar == null) {
                if (MediaBrowserCompat.f376b) {
                    Log.d("MediaBrowserCompat", "onLoadChildren for id that isn't subscribed id=" + str);
                    return;
                }
                return;
            }
            l lVarA = kVar.a(bundle);
            if (lVarA != null) {
                if (bundle == null) {
                    if (list == null) {
                        lVarA.c(str);
                        return;
                    } else {
                        this.f394j = bundle2;
                        lVarA.a(str, list);
                    }
                } else if (list == null) {
                    lVarA.d(str, bundle);
                    return;
                } else {
                    this.f394j = bundle2;
                    lVarA.b(str, list, bundle);
                }
                this.f394j = null;
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.c.b
        public void c() {
            this.f391g = null;
            this.f392h = null;
            this.f393i = null;
            this.f388d.a(null);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.d
        public MediaSessionCompat.Token d() {
            if (this.f393i == null) {
                this.f393i = MediaSessionCompat.Token.b(this.f386b.getSessionToken());
            }
            return this.f393i;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.d
        public void e() {
            Messenger messenger;
            j jVar = this.f391g;
            if (jVar != null && (messenger = this.f392h) != null) {
                try {
                    jVar.f(messenger);
                } catch (RemoteException unused) {
                    Log.i("MediaBrowserCompat", "Remote error unregistering client messenger.");
                }
            }
            this.f386b.disconnect();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.d
        public void f() {
            this.f386b.connect();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.i
        public void g(Messenger messenger) {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.c.b
        public void h() {
            try {
                Bundle extras = this.f386b.getExtras();
                if (extras == null) {
                    return;
                }
                this.f390f = extras.getInt("extra_service_version", 0);
                IBinder iBinderA = androidx.core.app.e.a(extras, "extra_messenger");
                if (iBinderA != null) {
                    this.f391g = new j(iBinderA, this.f387c);
                    Messenger messenger = new Messenger(this.f388d);
                    this.f392h = messenger;
                    this.f388d.a(messenger);
                    try {
                        this.f391g.d(this.f385a, this.f392h);
                    } catch (RemoteException unused) {
                        Log.i("MediaBrowserCompat", "Remote error registering client messenger.");
                    }
                }
                android.support.v4.media.session.b bVarC = b.a.C(androidx.core.app.e.a(extras, "extra_session_binder"));
                if (bVarC != null) {
                    this.f393i = MediaSessionCompat.Token.c(this.f386b.getSessionToken(), bVarC);
                }
            } catch (IllegalStateException e8) {
                Log.e("MediaBrowserCompat", "Unexpected IllegalStateException", e8);
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.c.b
        public void i() {
        }
    }

    static class f extends e {
        f(Context context, ComponentName componentName, c cVar, Bundle bundle) {
            super(context, componentName, cVar, bundle);
        }
    }

    static class g extends f {
        g(Context context, ComponentName componentName, c cVar, Bundle bundle) {
            super(context, componentName, cVar, bundle);
        }
    }

    static class h implements d, i {

        /* renamed from: a, reason: collision with root package name */
        final Context f395a;

        /* renamed from: b, reason: collision with root package name */
        final ComponentName f396b;

        /* renamed from: c, reason: collision with root package name */
        final c f397c;

        /* renamed from: d, reason: collision with root package name */
        final Bundle f398d;

        /* renamed from: e, reason: collision with root package name */
        final b f399e = new b(this);

        /* renamed from: f, reason: collision with root package name */
        private final m.a<String, k> f400f = new m.a<>();

        /* renamed from: g, reason: collision with root package name */
        int f401g = 1;

        /* renamed from: h, reason: collision with root package name */
        c f402h;

        /* renamed from: i, reason: collision with root package name */
        j f403i;

        /* renamed from: j, reason: collision with root package name */
        Messenger f404j;

        /* renamed from: k, reason: collision with root package name */
        private String f405k;

        /* renamed from: l, reason: collision with root package name */
        private MediaSessionCompat.Token f406l;

        /* renamed from: m, reason: collision with root package name */
        private Bundle f407m;

        /* renamed from: n, reason: collision with root package name */
        private Bundle f408n;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                h hVar = h.this;
                if (hVar.f401g == 0) {
                    return;
                }
                hVar.f401g = 2;
                if (MediaBrowserCompat.f376b && hVar.f402h != null) {
                    throw new RuntimeException("mServiceConnection should be null. Instead it is " + h.this.f402h);
                }
                if (hVar.f403i != null) {
                    throw new RuntimeException("mServiceBinderWrapper should be null. Instead it is " + h.this.f403i);
                }
                if (hVar.f404j != null) {
                    throw new RuntimeException("mCallbacksMessenger should be null. Instead it is " + h.this.f404j);
                }
                Intent intent = new Intent("android.media.browse.MediaBrowserService");
                intent.setComponent(h.this.f396b);
                h hVar2 = h.this;
                hVar2.f402h = hVar2.new c();
                boolean zBindService = false;
                try {
                    h hVar3 = h.this;
                    zBindService = hVar3.f395a.bindService(intent, hVar3.f402h, 1);
                } catch (Exception unused) {
                    Log.e("MediaBrowserCompat", "Failed binding to service " + h.this.f396b);
                }
                if (!zBindService) {
                    h.this.h();
                    h.this.f397c.b();
                }
                if (MediaBrowserCompat.f376b) {
                    Log.d("MediaBrowserCompat", "connect...");
                    h.this.c();
                }
            }
        }

        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                h hVar = h.this;
                Messenger messenger = hVar.f404j;
                if (messenger != null) {
                    try {
                        hVar.f403i.c(messenger);
                    } catch (RemoteException unused) {
                        Log.w("MediaBrowserCompat", "RemoteException during connect for " + h.this.f396b);
                    }
                }
                h hVar2 = h.this;
                int i8 = hVar2.f401g;
                hVar2.h();
                if (i8 != 0) {
                    h.this.f401g = i8;
                }
                if (MediaBrowserCompat.f376b) {
                    Log.d("MediaBrowserCompat", "disconnect...");
                    h.this.c();
                }
            }
        }

        private class c implements ServiceConnection {

            class a implements Runnable {

                /* renamed from: g, reason: collision with root package name */
                final /* synthetic */ ComponentName f412g;

                /* renamed from: h, reason: collision with root package name */
                final /* synthetic */ IBinder f413h;

                a(ComponentName componentName, IBinder iBinder) {
                    this.f412g = componentName;
                    this.f413h = iBinder;
                }

                @Override // java.lang.Runnable
                public void run() {
                    boolean z8 = MediaBrowserCompat.f376b;
                    if (z8) {
                        Log.d("MediaBrowserCompat", "MediaServiceConnection.onServiceConnected name=" + this.f412g + " binder=" + this.f413h);
                        h.this.c();
                    }
                    if (c.this.a("onServiceConnected")) {
                        h hVar = h.this;
                        hVar.f403i = new j(this.f413h, hVar.f398d);
                        h.this.f404j = new Messenger(h.this.f399e);
                        h hVar2 = h.this;
                        hVar2.f399e.a(hVar2.f404j);
                        h.this.f401g = 2;
                        if (z8) {
                            try {
                                Log.d("MediaBrowserCompat", "ServiceCallbacks.onConnect...");
                                h.this.c();
                            } catch (RemoteException unused) {
                                Log.w("MediaBrowserCompat", "RemoteException during connect for " + h.this.f396b);
                                if (MediaBrowserCompat.f376b) {
                                    Log.d("MediaBrowserCompat", "ServiceCallbacks.onConnect...");
                                    h.this.c();
                                    return;
                                }
                                return;
                            }
                        }
                        h hVar3 = h.this;
                        hVar3.f403i.b(hVar3.f395a, hVar3.f404j);
                    }
                }
            }

            class b implements Runnable {

                /* renamed from: g, reason: collision with root package name */
                final /* synthetic */ ComponentName f415g;

                b(ComponentName componentName) {
                    this.f415g = componentName;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (MediaBrowserCompat.f376b) {
                        Log.d("MediaBrowserCompat", "MediaServiceConnection.onServiceDisconnected name=" + this.f415g + " this=" + this + " mServiceConnection=" + h.this.f402h);
                        h.this.c();
                    }
                    if (c.this.a("onServiceDisconnected")) {
                        h hVar = h.this;
                        hVar.f403i = null;
                        hVar.f404j = null;
                        hVar.f399e.a(null);
                        h hVar2 = h.this;
                        hVar2.f401g = 4;
                        hVar2.f397c.c();
                    }
                }
            }

            c() {
            }

            private void b(Runnable runnable) {
                if (Thread.currentThread() == h.this.f399e.getLooper().getThread()) {
                    runnable.run();
                } else {
                    h.this.f399e.post(runnable);
                }
            }

            boolean a(String str) {
                int i8;
                h hVar = h.this;
                if (hVar.f402h == this && (i8 = hVar.f401g) != 0 && i8 != 1) {
                    return true;
                }
                int i9 = hVar.f401g;
                if (i9 == 0 || i9 == 1) {
                    return false;
                }
                Log.i("MediaBrowserCompat", str + " for " + h.this.f396b + " with mServiceConnection=" + h.this.f402h + " this=" + this);
                return false;
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                b(new a(componentName, iBinder));
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                b(new b(componentName));
            }
        }

        public h(Context context, ComponentName componentName, c cVar, Bundle bundle) {
            if (context == null) {
                throw new IllegalArgumentException("context must not be null");
            }
            if (componentName == null) {
                throw new IllegalArgumentException("service component must not be null");
            }
            if (cVar == null) {
                throw new IllegalArgumentException("connection callback must not be null");
            }
            this.f395a = context;
            this.f396b = componentName;
            this.f397c = cVar;
            this.f398d = bundle == null ? null : new Bundle(bundle);
        }

        private static String i(int i8) {
            if (i8 == 0) {
                return "CONNECT_STATE_DISCONNECTING";
            }
            if (i8 == 1) {
                return "CONNECT_STATE_DISCONNECTED";
            }
            if (i8 == 2) {
                return "CONNECT_STATE_CONNECTING";
            }
            if (i8 == 3) {
                return "CONNECT_STATE_CONNECTED";
            }
            if (i8 == 4) {
                return "CONNECT_STATE_SUSPENDED";
            }
            return "UNKNOWN/" + i8;
        }

        private boolean k(Messenger messenger, String str) {
            int i8;
            if (this.f404j == messenger && (i8 = this.f401g) != 0 && i8 != 1) {
                return true;
            }
            int i9 = this.f401g;
            if (i9 == 0 || i9 == 1) {
                return false;
            }
            Log.i("MediaBrowserCompat", str + " for " + this.f396b + " with mCallbacksMessenger=" + this.f404j + " this=" + this);
            return false;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.i
        public void a(Messenger messenger, String str, MediaSessionCompat.Token token, Bundle bundle) throws SecurityException {
            if (k(messenger, "onConnect")) {
                if (this.f401g != 2) {
                    Log.w("MediaBrowserCompat", "onConnect from service while mState=" + i(this.f401g) + "... ignoring");
                    return;
                }
                this.f405k = str;
                this.f406l = token;
                this.f407m = bundle;
                this.f401g = 3;
                if (MediaBrowserCompat.f376b) {
                    Log.d("MediaBrowserCompat", "ServiceCallbacks.onConnect...");
                    c();
                }
                this.f397c.a();
                try {
                    for (Map.Entry<String, k> entry : this.f400f.entrySet()) {
                        String key = entry.getKey();
                        k value = entry.getValue();
                        List<l> listB = value.b();
                        List<Bundle> listC = value.c();
                        for (int i8 = 0; i8 < listB.size(); i8++) {
                            this.f403i.a(key, listB.get(i8).f422b, listC.get(i8), this.f404j);
                        }
                    }
                } catch (RemoteException unused) {
                    Log.d("MediaBrowserCompat", "addSubscription failed with RemoteException.");
                }
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.i
        public void b(Messenger messenger, String str, List<MediaItem> list, Bundle bundle, Bundle bundle2) {
            if (k(messenger, "onLoadChildren")) {
                boolean z8 = MediaBrowserCompat.f376b;
                if (z8) {
                    Log.d("MediaBrowserCompat", "onLoadChildren for " + this.f396b + " id=" + str);
                }
                k kVar = this.f400f.get(str);
                if (kVar == null) {
                    if (z8) {
                        Log.d("MediaBrowserCompat", "onLoadChildren for id that isn't subscribed id=" + str);
                        return;
                    }
                    return;
                }
                l lVarA = kVar.a(bundle);
                if (lVarA != null) {
                    if (bundle == null) {
                        if (list == null) {
                            lVarA.c(str);
                            return;
                        } else {
                            this.f408n = bundle2;
                            lVarA.a(str, list);
                        }
                    } else if (list == null) {
                        lVarA.d(str, bundle);
                        return;
                    } else {
                        this.f408n = bundle2;
                        lVarA.b(str, list, bundle);
                    }
                    this.f408n = null;
                }
            }
        }

        void c() {
            Log.d("MediaBrowserCompat", "MediaBrowserCompat...");
            Log.d("MediaBrowserCompat", "  mServiceComponent=" + this.f396b);
            Log.d("MediaBrowserCompat", "  mCallback=" + this.f397c);
            Log.d("MediaBrowserCompat", "  mRootHints=" + this.f398d);
            Log.d("MediaBrowserCompat", "  mState=" + i(this.f401g));
            Log.d("MediaBrowserCompat", "  mServiceConnection=" + this.f402h);
            Log.d("MediaBrowserCompat", "  mServiceBinderWrapper=" + this.f403i);
            Log.d("MediaBrowserCompat", "  mCallbacksMessenger=" + this.f404j);
            Log.d("MediaBrowserCompat", "  mRootId=" + this.f405k);
            Log.d("MediaBrowserCompat", "  mMediaSessionToken=" + this.f406l);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.d
        public MediaSessionCompat.Token d() {
            if (j()) {
                return this.f406l;
            }
            throw new IllegalStateException("getSessionToken() called while not connected(state=" + this.f401g + ")");
        }

        @Override // android.support.v4.media.MediaBrowserCompat.d
        public void e() {
            this.f401g = 0;
            this.f399e.post(new b());
        }

        @Override // android.support.v4.media.MediaBrowserCompat.d
        public void f() {
            int i8 = this.f401g;
            if (i8 == 0 || i8 == 1) {
                this.f401g = 2;
                this.f399e.post(new a());
            } else {
                throw new IllegalStateException("connect() called while neigther disconnecting nor disconnected (state=" + i(this.f401g) + ")");
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.i
        public void g(Messenger messenger) {
            Log.e("MediaBrowserCompat", "onConnectFailed for " + this.f396b);
            if (k(messenger, "onConnectFailed")) {
                if (this.f401g == 2) {
                    h();
                    this.f397c.b();
                    return;
                }
                Log.w("MediaBrowserCompat", "onConnect from service while mState=" + i(this.f401g) + "... ignoring");
            }
        }

        void h() {
            c cVar = this.f402h;
            if (cVar != null) {
                this.f395a.unbindService(cVar);
            }
            this.f401g = 1;
            this.f402h = null;
            this.f403i = null;
            this.f404j = null;
            this.f399e.a(null);
            this.f405k = null;
            this.f406l = null;
        }

        public boolean j() {
            return this.f401g == 3;
        }
    }

    interface i {
        void a(Messenger messenger, String str, MediaSessionCompat.Token token, Bundle bundle);

        void b(Messenger messenger, String str, List<MediaItem> list, Bundle bundle, Bundle bundle2);

        void g(Messenger messenger);
    }

    private static class j {

        /* renamed from: a, reason: collision with root package name */
        private Messenger f417a;

        /* renamed from: b, reason: collision with root package name */
        private Bundle f418b;

        public j(IBinder iBinder, Bundle bundle) {
            this.f417a = new Messenger(iBinder);
            this.f418b = bundle;
        }

        private void e(int i8, Bundle bundle, Messenger messenger) throws RemoteException {
            Message messageObtain = Message.obtain();
            messageObtain.what = i8;
            messageObtain.arg1 = 1;
            messageObtain.setData(bundle);
            messageObtain.replyTo = messenger;
            this.f417a.send(messageObtain);
        }

        void a(String str, IBinder iBinder, Bundle bundle, Messenger messenger) throws SecurityException, RemoteException {
            Bundle bundle2 = new Bundle();
            bundle2.putString("data_media_item_id", str);
            androidx.core.app.e.b(bundle2, "data_callback_token", iBinder);
            bundle2.putBundle("data_options", bundle);
            e(3, bundle2, messenger);
        }

        void b(Context context, Messenger messenger) throws RemoteException {
            Bundle bundle = new Bundle();
            bundle.putString("data_package_name", context.getPackageName());
            bundle.putInt("data_calling_pid", Process.myPid());
            bundle.putBundle("data_root_hints", this.f418b);
            e(1, bundle, messenger);
        }

        void c(Messenger messenger) throws RemoteException {
            e(2, null, messenger);
        }

        void d(Context context, Messenger messenger) throws RemoteException {
            Bundle bundle = new Bundle();
            bundle.putString("data_package_name", context.getPackageName());
            bundle.putInt("data_calling_pid", Process.myPid());
            bundle.putBundle("data_root_hints", this.f418b);
            e(6, bundle, messenger);
        }

        void f(Messenger messenger) throws RemoteException {
            e(7, null, messenger);
        }
    }

    private static class k {

        /* renamed from: a, reason: collision with root package name */
        private final List<l> f419a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        private final List<Bundle> f420b = new ArrayList();

        public l a(Bundle bundle) {
            for (int i8 = 0; i8 < this.f420b.size(); i8++) {
                if (androidx.media.c.a(this.f420b.get(i8), bundle)) {
                    return this.f419a.get(i8);
                }
            }
            return null;
        }

        public List<l> b() {
            return this.f419a;
        }

        public List<Bundle> c() {
            return this.f420b;
        }
    }

    public static abstract class l {

        /* renamed from: a, reason: collision with root package name */
        final MediaBrowser.SubscriptionCallback f421a;

        /* renamed from: b, reason: collision with root package name */
        final IBinder f422b = new Binder();

        /* renamed from: c, reason: collision with root package name */
        WeakReference<k> f423c;

        private class a extends MediaBrowser.SubscriptionCallback {
            a() {
            }

            List<MediaItem> a(List<MediaItem> list, Bundle bundle) {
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

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onChildrenLoaded(String str, List<MediaBrowser.MediaItem> list) {
                WeakReference<k> weakReference = l.this.f423c;
                k kVar = weakReference == null ? null : weakReference.get();
                if (kVar == null) {
                    l.this.a(str, MediaItem.b(list));
                    return;
                }
                List<MediaItem> listB = MediaItem.b(list);
                List<l> listB2 = kVar.b();
                List<Bundle> listC = kVar.c();
                for (int i8 = 0; i8 < listB2.size(); i8++) {
                    Bundle bundle = listC.get(i8);
                    if (bundle == null) {
                        l.this.a(str, listB);
                    } else {
                        l.this.b(str, a(listB, bundle), bundle);
                    }
                }
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onError(String str) {
                l.this.c(str);
            }
        }

        private class b extends a {
            b() {
                super();
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onChildrenLoaded(String str, List<MediaBrowser.MediaItem> list, Bundle bundle) {
                MediaSessionCompat.a(bundle);
                l.this.b(str, MediaItem.b(list), bundle);
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onError(String str, Bundle bundle) {
                MediaSessionCompat.a(bundle);
                l.this.d(str, bundle);
            }
        }

        public l() {
            int i8 = Build.VERSION.SDK_INT;
            this.f421a = i8 >= 26 ? new b() : i8 >= 21 ? new a() : null;
        }

        public void a(String str, List<MediaItem> list) {
        }

        public void b(String str, List<MediaItem> list, Bundle bundle) {
        }

        public void c(String str) {
        }

        public void d(String str, Bundle bundle) {
        }
    }

    public MediaBrowserCompat(Context context, ComponentName componentName, c cVar, Bundle bundle) {
        int i8 = Build.VERSION.SDK_INT;
        this.f377a = i8 >= 26 ? new g(context, componentName, cVar, bundle) : i8 >= 23 ? new f(context, componentName, cVar, bundle) : i8 >= 21 ? new e(context, componentName, cVar, bundle) : new h(context, componentName, cVar, bundle);
    }

    public void a() {
        Log.d("MediaBrowserCompat", "Connecting to a MediaBrowserService.");
        this.f377a.f();
    }

    public void b() {
        this.f377a.e();
    }

    public MediaSessionCompat.Token c() {
        return this.f377a.d();
    }
}

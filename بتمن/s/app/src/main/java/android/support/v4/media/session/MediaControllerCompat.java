package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.a;
import android.support.v4.media.session.b;
import android.util.Log;
import android.view.KeyEvent;
import androidx.media.AudioAttributesCompat;
import androidx.media.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class MediaControllerCompat {

    /* renamed from: a, reason: collision with root package name */
    private final b f454a;

    /* renamed from: b, reason: collision with root package name */
    private final MediaSessionCompat.Token f455b;

    /* renamed from: c, reason: collision with root package name */
    @SuppressLint({"BanConcurrentHashMap"})
    private final ConcurrentHashMap<a, Boolean> f456c = new ConcurrentHashMap<>();

    static class MediaControllerImplApi21 implements b {

        /* renamed from: a, reason: collision with root package name */
        protected final MediaController f457a;

        /* renamed from: b, reason: collision with root package name */
        final Object f458b = new Object();

        /* renamed from: c, reason: collision with root package name */
        private final List<a> f459c = new ArrayList();

        /* renamed from: d, reason: collision with root package name */
        private HashMap<a, a> f460d = new HashMap<>();

        /* renamed from: e, reason: collision with root package name */
        final MediaSessionCompat.Token f461e;

        private static class ExtraBinderRequestResultReceiver extends ResultReceiver {

            /* renamed from: g, reason: collision with root package name */
            private WeakReference<MediaControllerImplApi21> f462g;

            ExtraBinderRequestResultReceiver(MediaControllerImplApi21 mediaControllerImplApi21) {
                super(null);
                this.f462g = new WeakReference<>(mediaControllerImplApi21);
            }

            @Override // android.os.ResultReceiver
            protected void onReceiveResult(int i8, Bundle bundle) {
                MediaControllerImplApi21 mediaControllerImplApi21 = this.f462g.get();
                if (mediaControllerImplApi21 == null || bundle == null) {
                    return;
                }
                synchronized (mediaControllerImplApi21.f458b) {
                    mediaControllerImplApi21.f461e.i(b.a.C(androidx.core.app.e.a(bundle, "android.support.v4.media.session.EXTRA_BINDER")));
                    mediaControllerImplApi21.f461e.j(i0.a.b(bundle, "android.support.v4.media.session.SESSION_TOKEN2"));
                    mediaControllerImplApi21.e();
                }
            }
        }

        private static class a extends a.c {
            a(a aVar) {
                super(aVar);
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.a.c, android.support.v4.media.session.a
            public void C2(Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.a.c, android.support.v4.media.session.a
            public void D4(CharSequence charSequence) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.a.c, android.support.v4.media.session.a
            public void N4() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.a.c, android.support.v4.media.session.a
            public void P2(List<MediaSessionCompat.QueueItem> list) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.a.c, android.support.v4.media.session.a
            public void R4(MediaMetadataCompat mediaMetadataCompat) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.MediaControllerCompat.a.c, android.support.v4.media.session.a
            public void l7(ParcelableVolumeInfo parcelableVolumeInfo) throws RemoteException {
                throw new AssertionError();
            }
        }

        MediaControllerImplApi21(Context context, MediaSessionCompat.Token token) {
            this.f461e = token;
            this.f457a = new MediaController(context, (MediaSession.Token) token.g());
            if (token.d() == null) {
                f();
            }
        }

        private void f() {
            g("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new ExtraBinderRequestResultReceiver(this));
        }

        static void h(Activity activity, MediaControllerCompat mediaControllerCompat) {
            activity.setMediaController(mediaControllerCompat != null ? new MediaController(activity, (MediaSession.Token) mediaControllerCompat.c().g()) : null);
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.b
        public final void a(a aVar) {
            this.f457a.unregisterCallback(aVar.f463a);
            synchronized (this.f458b) {
                if (this.f461e.d() != null) {
                    try {
                        a aVarRemove = this.f460d.remove(aVar);
                        if (aVarRemove != null) {
                            aVar.f465c = null;
                            this.f461e.d().h3(aVarRemove);
                        }
                    } catch (RemoteException e8) {
                        Log.e("MediaControllerCompat", "Dead object in unregisterCallback.", e8);
                    }
                }
                this.f459c.remove(aVar);
            }
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.b
        public boolean b(KeyEvent keyEvent) {
            return this.f457a.dispatchMediaButtonEvent(keyEvent);
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.b
        public PendingIntent c() {
            return this.f457a.getSessionActivity();
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.b
        public final void d(a aVar, Handler handler) {
            this.f457a.registerCallback(aVar.f463a, handler);
            synchronized (this.f458b) {
                if (this.f461e.d() != null) {
                    a aVar2 = new a(aVar);
                    this.f460d.put(aVar, aVar2);
                    aVar.f465c = aVar2;
                    try {
                        this.f461e.d().n1(aVar2);
                        aVar.m(13, null, null);
                    } catch (RemoteException e8) {
                        Log.e("MediaControllerCompat", "Dead object in registerCallback.", e8);
                    }
                } else {
                    aVar.f465c = null;
                    this.f459c.add(aVar);
                }
            }
        }

        void e() {
            if (this.f461e.d() == null) {
                return;
            }
            for (a aVar : this.f459c) {
                a aVar2 = new a(aVar);
                this.f460d.put(aVar, aVar2);
                aVar.f465c = aVar2;
                try {
                    this.f461e.d().n1(aVar2);
                    aVar.m(13, null, null);
                } catch (RemoteException e8) {
                    Log.e("MediaControllerCompat", "Dead object in registerCallback.", e8);
                }
            }
            this.f459c.clear();
        }

        public void g(String str, Bundle bundle, ResultReceiver resultReceiver) {
            this.f457a.sendCommand(str, bundle, resultReceiver);
        }
    }

    public static abstract class a implements IBinder.DeathRecipient {

        /* renamed from: a, reason: collision with root package name */
        final MediaController.Callback f463a;

        /* renamed from: b, reason: collision with root package name */
        b f464b;

        /* renamed from: c, reason: collision with root package name */
        android.support.v4.media.session.a f465c;

        /* renamed from: android.support.v4.media.session.MediaControllerCompat$a$a, reason: collision with other inner class name */
        private static class C0008a extends MediaController.Callback {

            /* renamed from: a, reason: collision with root package name */
            private final WeakReference<a> f466a;

            C0008a(a aVar) {
                this.f466a = new WeakReference<>(aVar);
            }

            @Override // android.media.session.MediaController.Callback
            public void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
                a aVar = this.f466a.get();
                if (aVar != null) {
                    aVar.a(new e(playbackInfo.getPlaybackType(), AudioAttributesCompat.f(playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume()));
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onExtrasChanged(Bundle bundle) {
                MediaSessionCompat.a(bundle);
                a aVar = this.f466a.get();
                if (aVar != null) {
                    aVar.c(bundle);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onMetadataChanged(MediaMetadata mediaMetadata) {
                a aVar = this.f466a.get();
                if (aVar != null) {
                    aVar.d(MediaMetadataCompat.b(mediaMetadata));
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onPlaybackStateChanged(PlaybackState playbackState) {
                a aVar = this.f466a.get();
                if (aVar == null || aVar.f465c != null) {
                    return;
                }
                aVar.e(PlaybackStateCompat.a(playbackState));
            }

            @Override // android.media.session.MediaController.Callback
            public void onQueueChanged(List<MediaSession.QueueItem> list) {
                a aVar = this.f466a.get();
                if (aVar != null) {
                    aVar.f(MediaSessionCompat.QueueItem.b(list));
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onQueueTitleChanged(CharSequence charSequence) {
                a aVar = this.f466a.get();
                if (aVar != null) {
                    aVar.g(charSequence);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onSessionDestroyed() {
                a aVar = this.f466a.get();
                if (aVar != null) {
                    aVar.i();
                }
            }

            @Override // android.media.session.MediaController.Callback
            public void onSessionEvent(String str, Bundle bundle) {
                MediaSessionCompat.a(bundle);
                a aVar = this.f466a.get();
                if (aVar != null) {
                    if (aVar.f465c == null || Build.VERSION.SDK_INT >= 23) {
                        aVar.j(str, bundle);
                    }
                }
            }
        }

        private class b extends Handler {

            /* renamed from: a, reason: collision with root package name */
            boolean f467a;

            b(Looper looper) {
                super(looper);
                this.f467a = false;
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (this.f467a) {
                    switch (message.what) {
                        case 1:
                            Bundle data = message.getData();
                            MediaSessionCompat.a(data);
                            a.this.j((String) message.obj, data);
                            break;
                        case 2:
                            a.this.e((PlaybackStateCompat) message.obj);
                            break;
                        case 3:
                            a.this.d((MediaMetadataCompat) message.obj);
                            break;
                        case 4:
                            a.this.a((e) message.obj);
                            break;
                        case 5:
                            a.this.f((List) message.obj);
                            break;
                        case 6:
                            a.this.g((CharSequence) message.obj);
                            break;
                        case 7:
                            Bundle bundle = (Bundle) message.obj;
                            MediaSessionCompat.a(bundle);
                            a.this.c(bundle);
                            break;
                        case 8:
                            a.this.i();
                            break;
                        case 9:
                            a.this.h(((Integer) message.obj).intValue());
                            break;
                        case 11:
                            a.this.b(((Boolean) message.obj).booleanValue());
                            break;
                        case 12:
                            a.this.l(((Integer) message.obj).intValue());
                            break;
                        case 13:
                            a.this.k();
                            break;
                    }
                }
            }
        }

        private static class c extends a.AbstractBinderC0010a {

            /* renamed from: g, reason: collision with root package name */
            private final WeakReference<a> f469g;

            c(a aVar) {
                this.f469g = new WeakReference<>(aVar);
            }

            @Override // android.support.v4.media.session.a
            public void A0(int i8) throws RemoteException {
                a aVar = this.f469g.get();
                if (aVar != null) {
                    aVar.m(9, Integer.valueOf(i8), null);
                }
            }

            @Override // android.support.v4.media.session.a
            public void B2() throws RemoteException {
                a aVar = this.f469g.get();
                if (aVar != null) {
                    aVar.m(13, null, null);
                }
            }

            public void C2(Bundle bundle) throws RemoteException {
                a aVar = this.f469g.get();
                if (aVar != null) {
                    aVar.m(7, bundle, null);
                }
            }

            public void D4(CharSequence charSequence) throws RemoteException {
                a aVar = this.f469g.get();
                if (aVar != null) {
                    aVar.m(6, charSequence, null);
                }
            }

            @Override // android.support.v4.media.session.a
            public void D5(int i8) throws RemoteException {
                a aVar = this.f469g.get();
                if (aVar != null) {
                    aVar.m(12, Integer.valueOf(i8), null);
                }
            }

            @Override // android.support.v4.media.session.a
            public void M3(boolean z8) throws RemoteException {
                a aVar = this.f469g.get();
                if (aVar != null) {
                    aVar.m(11, Boolean.valueOf(z8), null);
                }
            }

            public void N4() throws RemoteException {
                a aVar = this.f469g.get();
                if (aVar != null) {
                    aVar.m(8, null, null);
                }
            }

            public void P2(List<MediaSessionCompat.QueueItem> list) throws RemoteException {
                a aVar = this.f469g.get();
                if (aVar != null) {
                    aVar.m(5, list, null);
                }
            }

            public void R4(MediaMetadataCompat mediaMetadataCompat) throws RemoteException {
                a aVar = this.f469g.get();
                if (aVar != null) {
                    aVar.m(3, mediaMetadataCompat, null);
                }
            }

            @Override // android.support.v4.media.session.a
            public void X6(PlaybackStateCompat playbackStateCompat) throws RemoteException {
                a aVar = this.f469g.get();
                if (aVar != null) {
                    aVar.m(2, playbackStateCompat, null);
                }
            }

            @Override // android.support.v4.media.session.a
            public void Y6(String str, Bundle bundle) throws RemoteException {
                a aVar = this.f469g.get();
                if (aVar != null) {
                    aVar.m(1, str, bundle);
                }
            }

            public void l7(ParcelableVolumeInfo parcelableVolumeInfo) throws RemoteException {
                a aVar = this.f469g.get();
                if (aVar != null) {
                    aVar.m(4, parcelableVolumeInfo != null ? new e(parcelableVolumeInfo.f547g, parcelableVolumeInfo.f548h, parcelableVolumeInfo.f549i, parcelableVolumeInfo.f550j, parcelableVolumeInfo.f551k) : null, null);
                }
            }

            @Override // android.support.v4.media.session.a
            public void x4(boolean z8) throws RemoteException {
            }
        }

        public a() {
            if (Build.VERSION.SDK_INT >= 21) {
                this.f463a = new C0008a(this);
            } else {
                this.f463a = null;
                this.f465c = new c(this);
            }
        }

        public void a(e eVar) {
        }

        public void b(boolean z8) {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            m(8, null, null);
        }

        public void c(Bundle bundle) {
        }

        public void d(MediaMetadataCompat mediaMetadataCompat) {
        }

        public void e(PlaybackStateCompat playbackStateCompat) {
        }

        public void f(List<MediaSessionCompat.QueueItem> list) {
        }

        public void g(CharSequence charSequence) {
        }

        public void h(int i8) {
        }

        public void i() {
        }

        public void j(String str, Bundle bundle) {
        }

        public void k() {
        }

        public void l(int i8) {
        }

        void m(int i8, Object obj, Bundle bundle) {
            b bVar = this.f464b;
            if (bVar != null) {
                Message messageObtainMessage = bVar.obtainMessage(i8, obj);
                messageObtainMessage.setData(bundle);
                messageObtainMessage.sendToTarget();
            }
        }

        void n(Handler handler) {
            if (handler != null) {
                b bVar = new b(handler.getLooper());
                this.f464b = bVar;
                bVar.f467a = true;
            } else {
                b bVar2 = this.f464b;
                if (bVar2 != null) {
                    bVar2.f467a = false;
                    bVar2.removeCallbacksAndMessages(null);
                    this.f464b = null;
                }
            }
        }
    }

    interface b {
        void a(a aVar);

        boolean b(KeyEvent keyEvent);

        PendingIntent c();

        void d(a aVar, Handler handler);
    }

    static class c extends MediaControllerImplApi21 {
        c(Context context, MediaSessionCompat.Token token) {
            super(context, token);
        }
    }

    static class d implements b {

        /* renamed from: a, reason: collision with root package name */
        private android.support.v4.media.session.b f470a;

        d(MediaSessionCompat.Token token) {
            this.f470a = b.a.C((IBinder) token.g());
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.b
        public void a(a aVar) {
            if (aVar == null) {
                throw new IllegalArgumentException("callback may not be null.");
            }
            try {
                this.f470a.h3(aVar.f465c);
                this.f470a.asBinder().unlinkToDeath(aVar, 0);
            } catch (RemoteException e8) {
                Log.e("MediaControllerCompat", "Dead object in unregisterCallback.", e8);
            }
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.b
        public boolean b(KeyEvent keyEvent) {
            if (keyEvent == null) {
                throw new IllegalArgumentException("event may not be null.");
            }
            try {
                this.f470a.t4(keyEvent);
                return false;
            } catch (RemoteException e8) {
                Log.e("MediaControllerCompat", "Dead object in dispatchMediaButtonEvent.", e8);
                return false;
            }
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.b
        public PendingIntent c() {
            try {
                return this.f470a.g2();
            } catch (RemoteException e8) {
                Log.e("MediaControllerCompat", "Dead object in getSessionActivity.", e8);
                return null;
            }
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.b
        public void d(a aVar, Handler handler) {
            if (aVar == null) {
                throw new IllegalArgumentException("callback may not be null.");
            }
            try {
                this.f470a.asBinder().linkToDeath(aVar, 0);
                this.f470a.n1(aVar.f465c);
                aVar.m(13, null, null);
            } catch (RemoteException e8) {
                Log.e("MediaControllerCompat", "Dead object in registerCallback.", e8);
                aVar.m(8, null, null);
            }
        }
    }

    public static final class e {

        /* renamed from: a, reason: collision with root package name */
        private final int f471a;

        /* renamed from: b, reason: collision with root package name */
        private final AudioAttributesCompat f472b;

        /* renamed from: c, reason: collision with root package name */
        private final int f473c;

        /* renamed from: d, reason: collision with root package name */
        private final int f474d;

        /* renamed from: e, reason: collision with root package name */
        private final int f475e;

        e(int i8, int i9, int i10, int i11, int i12) {
            this(i8, new AudioAttributesCompat.a().d(i9).a(), i10, i11, i12);
        }

        e(int i8, AudioAttributesCompat audioAttributesCompat, int i9, int i10, int i11) {
            this.f471a = i8;
            this.f472b = audioAttributesCompat;
            this.f473c = i9;
            this.f474d = i10;
            this.f475e = i11;
        }
    }

    public MediaControllerCompat(Context context, MediaSessionCompat.Token token) {
        if (token == null) {
            throw new IllegalArgumentException("sessionToken must not be null");
        }
        this.f455b = token;
        if (Build.VERSION.SDK_INT >= 21) {
            this.f454a = new MediaControllerImplApi21(context, token);
        } else {
            this.f454a = new d(token);
        }
    }

    public MediaControllerCompat(Context context, MediaSessionCompat mediaSessionCompat) {
        b mediaControllerImplApi21;
        if (mediaSessionCompat == null) {
            throw new IllegalArgumentException("session must not be null");
        }
        MediaSessionCompat.Token tokenC = mediaSessionCompat.c();
        this.f455b = tokenC;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 29) {
            mediaControllerImplApi21 = new c(context, tokenC);
        } else {
            if (i8 < 21) {
                this.f454a = new d(tokenC);
                return;
            }
            mediaControllerImplApi21 = new MediaControllerImplApi21(context, tokenC);
        }
        this.f454a = mediaControllerImplApi21;
    }

    public static void f(Activity activity, MediaControllerCompat mediaControllerCompat) {
        activity.getWindow().getDecorView().setTag(R.id.media_controller_compat_view_tag, mediaControllerCompat);
        if (Build.VERSION.SDK_INT >= 21) {
            MediaControllerImplApi21.h(activity, mediaControllerCompat);
        }
    }

    public boolean a(KeyEvent keyEvent) {
        if (keyEvent != null) {
            return this.f454a.b(keyEvent);
        }
        throw new IllegalArgumentException("KeyEvent may not be null");
    }

    public PendingIntent b() {
        return this.f454a.c();
    }

    public MediaSessionCompat.Token c() {
        return this.f455b;
    }

    public void d(a aVar) {
        e(aVar, null);
    }

    public void e(a aVar, Handler handler) {
        if (aVar == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        if (this.f456c.putIfAbsent(aVar, Boolean.TRUE) != null) {
            Log.w("MediaControllerCompat", "the callback has already been registered");
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        aVar.n(handler);
        this.f454a.d(aVar, handler);
    }

    public void g(a aVar) {
        if (aVar == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        if (this.f456c.remove(aVar) == null) {
            Log.w("MediaControllerCompat", "the callback has never been registered");
            return;
        }
        try {
            this.f454a.a(aVar);
        } finally {
            aVar.n(null);
        }
    }
}

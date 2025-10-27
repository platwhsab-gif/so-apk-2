package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaDescription;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.RemoteControlClient;
import android.media.VolumeProvider;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.b;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import androidx.media.i;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class MediaSessionCompat {

    /* renamed from: d, reason: collision with root package name */
    public static final int f476d;

    /* renamed from: e, reason: collision with root package name */
    static int f477e;

    /* renamed from: a, reason: collision with root package name */
    private final c f478a;

    /* renamed from: b, reason: collision with root package name */
    private final MediaControllerCompat f479b;

    /* renamed from: c, reason: collision with root package name */
    private final ArrayList<k> f480c;

    @SuppressLint({"BanParcelableUsage"})
    public static final class QueueItem implements Parcelable {
        public static final Parcelable.Creator<QueueItem> CREATOR = new a();

        /* renamed from: g, reason: collision with root package name */
        private final MediaDescriptionCompat f481g;

        /* renamed from: h, reason: collision with root package name */
        private final long f482h;

        /* renamed from: i, reason: collision with root package name */
        private MediaSession.QueueItem f483i;

        class a implements Parcelable.Creator<QueueItem> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public QueueItem createFromParcel(Parcel parcel) {
                return new QueueItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public QueueItem[] newArray(int i8) {
                return new QueueItem[i8];
            }
        }

        private static class b {
            static MediaSession.QueueItem a(MediaDescription mediaDescription, long j8) {
                return new MediaSession.QueueItem(mediaDescription, j8);
            }

            static MediaDescription b(MediaSession.QueueItem queueItem) {
                return queueItem.getDescription();
            }

            static long c(MediaSession.QueueItem queueItem) {
                return queueItem.getQueueId();
            }
        }

        private QueueItem(MediaSession.QueueItem queueItem, MediaDescriptionCompat mediaDescriptionCompat, long j8) {
            if (mediaDescriptionCompat == null) {
                throw new IllegalArgumentException("Description cannot be null");
            }
            if (j8 == -1) {
                throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
            }
            this.f481g = mediaDescriptionCompat;
            this.f482h = j8;
            this.f483i = queueItem;
        }

        QueueItem(Parcel parcel) {
            this.f481g = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
            this.f482h = parcel.readLong();
        }

        public QueueItem(MediaDescriptionCompat mediaDescriptionCompat, long j8) {
            this(null, mediaDescriptionCompat, j8);
        }

        public static QueueItem a(Object obj) {
            if (obj == null || Build.VERSION.SDK_INT < 21) {
                return null;
            }
            MediaSession.QueueItem queueItem = (MediaSession.QueueItem) obj;
            return new QueueItem(queueItem, MediaDescriptionCompat.a(b.b(queueItem)), b.c(queueItem));
        }

        public static List<QueueItem> b(List<?> list) {
            if (list == null || Build.VERSION.SDK_INT < 21) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(a(it.next()));
            }
            return arrayList;
        }

        public MediaDescriptionCompat c() {
            return this.f481g;
        }

        public long d() {
            return this.f482h;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Object e() {
            MediaSession.QueueItem queueItem = this.f483i;
            if (queueItem != null || Build.VERSION.SDK_INT < 21) {
                return queueItem;
            }
            MediaSession.QueueItem queueItemA = b.a((MediaDescription) this.f481g.d(), this.f482h);
            this.f483i = queueItemA;
            return queueItemA;
        }

        public String toString() {
            return "MediaSession.QueueItem {Description=" + this.f481g + ", Id=" + this.f482h + " }";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            this.f481g.writeToParcel(parcel, i8);
            parcel.writeLong(this.f482h);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    static final class ResultReceiverWrapper implements Parcelable {
        public static final Parcelable.Creator<ResultReceiverWrapper> CREATOR = new a();

        /* renamed from: g, reason: collision with root package name */
        ResultReceiver f484g;

        class a implements Parcelable.Creator<ResultReceiverWrapper> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ResultReceiverWrapper createFromParcel(Parcel parcel) {
                return new ResultReceiverWrapper(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public ResultReceiverWrapper[] newArray(int i8) {
                return new ResultReceiverWrapper[i8];
            }
        }

        ResultReceiverWrapper(Parcel parcel) {
            this.f484g = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            this.f484g.writeToParcel(parcel, i8);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static final class Token implements Parcelable {
        public static final Parcelable.Creator<Token> CREATOR = new a();

        /* renamed from: g, reason: collision with root package name */
        private final Object f485g;

        /* renamed from: h, reason: collision with root package name */
        private final Object f486h;

        /* renamed from: i, reason: collision with root package name */
        private android.support.v4.media.session.b f487i;

        /* renamed from: j, reason: collision with root package name */
        private i0.b f488j;

        class a implements Parcelable.Creator<Token> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Token createFromParcel(Parcel parcel) {
                return new Token(Build.VERSION.SDK_INT >= 21 ? parcel.readParcelable(null) : parcel.readStrongBinder());
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Token[] newArray(int i8) {
                return new Token[i8];
            }
        }

        Token(Object obj) {
            this(obj, null, null);
        }

        Token(Object obj, android.support.v4.media.session.b bVar) {
            this(obj, bVar, null);
        }

        Token(Object obj, android.support.v4.media.session.b bVar, i0.b bVar2) {
            this.f485g = new Object();
            this.f486h = obj;
            this.f487i = bVar;
            this.f488j = bVar2;
        }

        public static Token a(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            bundle.setClassLoader(Token.class.getClassLoader());
            android.support.v4.media.session.b bVarC = b.a.C(androidx.core.app.e.a(bundle, "android.support.v4.media.session.EXTRA_BINDER"));
            i0.b bVarB = i0.a.b(bundle, "android.support.v4.media.session.SESSION_TOKEN2");
            Token token = (Token) bundle.getParcelable("android.support.v4.media.session.TOKEN");
            if (token == null) {
                return null;
            }
            return new Token(token.f486h, bVarC, bVarB);
        }

        public static Token b(Object obj) {
            return c(obj, null);
        }

        public static Token c(Object obj, android.support.v4.media.session.b bVar) {
            if (obj == null || Build.VERSION.SDK_INT < 21) {
                return null;
            }
            if (obj instanceof MediaSession.Token) {
                return new Token(obj, bVar);
            }
            throw new IllegalArgumentException("token is not a valid MediaSession.Token object");
        }

        public android.support.v4.media.session.b d() {
            android.support.v4.media.session.b bVar;
            synchronized (this.f485g) {
                bVar = this.f487i;
            }
            return bVar;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public i0.b e() {
            i0.b bVar;
            synchronized (this.f485g) {
                bVar = this.f488j;
            }
            return bVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Token)) {
                return false;
            }
            Object obj2 = this.f486h;
            Object obj3 = ((Token) obj).f486h;
            if (obj2 == null) {
                return obj3 == null;
            }
            if (obj3 == null) {
                return false;
            }
            return obj2.equals(obj3);
        }

        public Object g() {
            return this.f486h;
        }

        public int hashCode() {
            Object obj = this.f486h;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public void i(android.support.v4.media.session.b bVar) {
            synchronized (this.f485g) {
                this.f487i = bVar;
            }
        }

        public void j(i0.b bVar) {
            synchronized (this.f485g) {
                this.f488j = bVar;
            }
        }

        public Bundle k() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("android.support.v4.media.session.TOKEN", this);
            synchronized (this.f485g) {
                android.support.v4.media.session.b bVar = this.f487i;
                if (bVar != null) {
                    androidx.core.app.e.b(bundle, "android.support.v4.media.session.EXTRA_BINDER", bVar.asBinder());
                }
                i0.b bVar2 = this.f488j;
                if (bVar2 != null) {
                    i0.a.c(bundle, "android.support.v4.media.session.SESSION_TOKEN2", bVar2);
                }
            }
            return bundle;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            if (Build.VERSION.SDK_INT >= 21) {
                parcel.writeParcelable((Parcelable) this.f486h, i8);
            } else {
                parcel.writeStrongBinder((IBinder) this.f486h);
            }
        }
    }

    class a extends b {
        a() {
        }
    }

    public static abstract class b {

        /* renamed from: a, reason: collision with root package name */
        final Object f490a = new Object();

        /* renamed from: b, reason: collision with root package name */
        final MediaSession.Callback f491b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f492c;

        /* renamed from: d, reason: collision with root package name */
        WeakReference<c> f493d;

        /* renamed from: e, reason: collision with root package name */
        a f494e;

        private class a extends Handler {
            a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                c cVar;
                b bVar;
                a aVar;
                if (message.what == 1) {
                    synchronized (b.this.f490a) {
                        cVar = b.this.f493d.get();
                        bVar = b.this;
                        aVar = bVar.f494e;
                    }
                    if (cVar == null || bVar != cVar.i() || aVar == null) {
                        return;
                    }
                    cVar.n((androidx.media.e) message.obj);
                    b.this.a(cVar, aVar);
                    cVar.n(null);
                }
            }
        }

        /* renamed from: android.support.v4.media.session.MediaSessionCompat$b$b, reason: collision with other inner class name */
        private class C0009b extends MediaSession.Callback {
            C0009b() {
            }

            private void a(c cVar) {
                cVar.n(null);
            }

            private f b() {
                f fVar;
                synchronized (b.this.f490a) {
                    fVar = (f) b.this.f493d.get();
                }
                if (fVar == null || b.this != fVar.i()) {
                    return null;
                }
                return fVar;
            }

            private void c(c cVar) {
                if (Build.VERSION.SDK_INT >= 28) {
                    return;
                }
                String strE = cVar.e();
                if (TextUtils.isEmpty(strE)) {
                    strE = "android.media.session.MediaController";
                }
                cVar.n(new androidx.media.e(strE, -1, -1));
            }

            @Override // android.media.session.MediaSession.Callback
            public void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) throws SecurityException {
                b bVar;
                MediaDescriptionCompat mediaDescriptionCompatC;
                f fVarB = b();
                if (fVarB == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                c(fVarB);
                try {
                    QueueItem queueItem = null;
                    IBinder iBinderAsBinder = null;
                    queueItem = null;
                    if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                        Bundle bundle2 = new Bundle();
                        Token tokenD = fVarB.d();
                        android.support.v4.media.session.b bVarD = tokenD.d();
                        if (bVarD != null) {
                            iBinderAsBinder = bVarD.asBinder();
                        }
                        androidx.core.app.e.b(bundle2, "android.support.v4.media.session.EXTRA_BINDER", iBinderAsBinder);
                        i0.a.c(bundle2, "android.support.v4.media.session.SESSION_TOKEN2", tokenD.e());
                        resultReceiver.send(0, bundle2);
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                        b.this.b((MediaDescriptionCompat) bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"));
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                        b.this.c((MediaDescriptionCompat) bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                    } else {
                        if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                            bVar = b.this;
                            mediaDescriptionCompatC = (MediaDescriptionCompat) bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION");
                        } else if (!str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                            b.this.d(str, bundle, resultReceiver);
                        } else if (fVarB.f506h != null) {
                            int i8 = bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                            if (i8 >= 0 && i8 < fVarB.f506h.size()) {
                                queueItem = fVarB.f506h.get(i8);
                            }
                            if (queueItem != null) {
                                bVar = b.this;
                                mediaDescriptionCompatC = queueItem.c();
                            }
                        }
                        bVar.q(mediaDescriptionCompatC);
                    }
                } catch (BadParcelableException unused) {
                    Log.e("MediaSessionCompat", "Could not unparcel the extra data.");
                }
                a(fVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onCustomAction(String str, Bundle bundle) {
                f fVarB = b();
                if (fVarB == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                c(fVarB);
                try {
                    if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                        Uri uri = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                        Bundle bundle2 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                        MediaSessionCompat.a(bundle2);
                        b.this.l(uri, bundle2);
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                        b.this.m();
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                        String string = bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                        Bundle bundle3 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                        MediaSessionCompat.a(bundle3);
                        b.this.n(string, bundle3);
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                        String string2 = bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                        Bundle bundle4 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                        MediaSessionCompat.a(bundle4);
                        b.this.o(string2, bundle4);
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                        Uri uri2 = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                        Bundle bundle5 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                        MediaSessionCompat.a(bundle5);
                        b.this.p(uri2, bundle5);
                    } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                        b.this.t(bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED"));
                    } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                        b.this.x(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                    } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                        b.this.y(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                    } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                        RatingCompat ratingCompat = (RatingCompat) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING");
                        Bundle bundle6 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                        MediaSessionCompat.a(bundle6);
                        b.this.w(ratingCompat, bundle6);
                    } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                        b.this.u(bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                    } else {
                        b.this.e(str, bundle);
                    }
                } catch (BadParcelableException unused) {
                    Log.e("MediaSessionCompat", "Could not unparcel the data.");
                }
                a(fVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onFastForward() {
                f fVarB = b();
                if (fVarB == null) {
                    return;
                }
                c(fVarB);
                b.this.f();
                a(fVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public boolean onMediaButtonEvent(Intent intent) {
                f fVarB = b();
                if (fVarB == null) {
                    return false;
                }
                c(fVarB);
                boolean zG = b.this.g(intent);
                a(fVarB);
                return zG || super.onMediaButtonEvent(intent);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPause() {
                f fVarB = b();
                if (fVarB == null) {
                    return;
                }
                c(fVarB);
                b.this.h();
                a(fVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPlay() {
                f fVarB = b();
                if (fVarB == null) {
                    return;
                }
                c(fVarB);
                b.this.i();
                a(fVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPlayFromMediaId(String str, Bundle bundle) {
                f fVarB = b();
                if (fVarB == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                c(fVarB);
                b.this.j(str, bundle);
                a(fVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPlayFromSearch(String str, Bundle bundle) {
                f fVarB = b();
                if (fVarB == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                c(fVarB);
                b.this.k(str, bundle);
                a(fVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPlayFromUri(Uri uri, Bundle bundle) {
                f fVarB = b();
                if (fVarB == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                c(fVarB);
                b.this.l(uri, bundle);
                a(fVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPrepare() {
                f fVarB = b();
                if (fVarB == null) {
                    return;
                }
                c(fVarB);
                b.this.m();
                a(fVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPrepareFromMediaId(String str, Bundle bundle) {
                f fVarB = b();
                if (fVarB == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                c(fVarB);
                b.this.n(str, bundle);
                a(fVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPrepareFromSearch(String str, Bundle bundle) {
                f fVarB = b();
                if (fVarB == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                c(fVarB);
                b.this.o(str, bundle);
                a(fVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onPrepareFromUri(Uri uri, Bundle bundle) {
                f fVarB = b();
                if (fVarB == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                c(fVarB);
                b.this.p(uri, bundle);
                a(fVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onRewind() {
                f fVarB = b();
                if (fVarB == null) {
                    return;
                }
                c(fVarB);
                b.this.r();
                a(fVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSeekTo(long j8) {
                f fVarB = b();
                if (fVarB == null) {
                    return;
                }
                c(fVarB);
                b.this.s(j8);
                a(fVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSetPlaybackSpeed(float f8) {
                f fVarB = b();
                if (fVarB == null) {
                    return;
                }
                c(fVarB);
                b.this.u(f8);
                a(fVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSetRating(Rating rating) {
                f fVarB = b();
                if (fVarB == null) {
                    return;
                }
                c(fVarB);
                b.this.v(RatingCompat.a(rating));
                a(fVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSkipToNext() {
                f fVarB = b();
                if (fVarB == null) {
                    return;
                }
                c(fVarB);
                b.this.z();
                a(fVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSkipToPrevious() {
                f fVarB = b();
                if (fVarB == null) {
                    return;
                }
                c(fVarB);
                b.this.A();
                a(fVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onSkipToQueueItem(long j8) {
                f fVarB = b();
                if (fVarB == null) {
                    return;
                }
                c(fVarB);
                b.this.B(j8);
                a(fVarB);
            }

            @Override // android.media.session.MediaSession.Callback
            public void onStop() {
                f fVarB = b();
                if (fVarB == null) {
                    return;
                }
                c(fVarB);
                b.this.C();
                a(fVarB);
            }
        }

        public b() {
            if (Build.VERSION.SDK_INT >= 21) {
                this.f491b = new C0009b();
            } else {
                this.f491b = null;
            }
            this.f493d = new WeakReference<>(null);
        }

        public void A() {
        }

        public void B(long j8) {
        }

        public void C() {
        }

        void D(c cVar, Handler handler) {
            synchronized (this.f490a) {
                this.f493d = new WeakReference<>(cVar);
                a aVar = this.f494e;
                a aVar2 = null;
                if (aVar != null) {
                    aVar.removeCallbacksAndMessages(null);
                }
                if (cVar != null && handler != null) {
                    aVar2 = new a(handler.getLooper());
                }
                this.f494e = aVar2;
            }
        }

        void a(c cVar, Handler handler) {
            if (this.f492c) {
                this.f492c = false;
                handler.removeMessages(1);
                PlaybackStateCompat playbackStateCompatQ = cVar.q();
                long jB = playbackStateCompatQ == null ? 0L : playbackStateCompatQ.b();
                boolean z8 = playbackStateCompatQ != null && playbackStateCompatQ.i() == 3;
                boolean z9 = (516 & jB) != 0;
                boolean z10 = (jB & 514) != 0;
                if (z8 && z10) {
                    h();
                } else {
                    if (z8 || !z9) {
                        return;
                    }
                    i();
                }
            }
        }

        public void b(MediaDescriptionCompat mediaDescriptionCompat) {
        }

        public void c(MediaDescriptionCompat mediaDescriptionCompat, int i8) {
        }

        public void d(String str, Bundle bundle, ResultReceiver resultReceiver) {
        }

        public void e(String str, Bundle bundle) {
        }

        public void f() {
        }

        public boolean g(Intent intent) {
            c cVar;
            a aVar;
            KeyEvent keyEvent;
            if (Build.VERSION.SDK_INT >= 27) {
                return false;
            }
            synchronized (this.f490a) {
                cVar = this.f493d.get();
                aVar = this.f494e;
            }
            if (cVar == null || aVar == null || (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) == null || keyEvent.getAction() != 0) {
                return false;
            }
            androidx.media.e eVarR = cVar.r();
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 79 && keyCode != 85) {
                a(cVar, aVar);
                return false;
            }
            if (keyEvent.getRepeatCount() != 0) {
                a(cVar, aVar);
            } else if (this.f492c) {
                aVar.removeMessages(1);
                this.f492c = false;
                PlaybackStateCompat playbackStateCompatQ = cVar.q();
                if (((playbackStateCompatQ == null ? 0L : playbackStateCompatQ.b()) & 32) != 0) {
                    z();
                }
            } else {
                this.f492c = true;
                aVar.sendMessageDelayed(aVar.obtainMessage(1, eVarR), ViewConfiguration.getDoubleTapTimeout());
            }
            return true;
        }

        public void h() {
        }

        public void i() {
        }

        public void j(String str, Bundle bundle) {
        }

        public void k(String str, Bundle bundle) {
        }

        public void l(Uri uri, Bundle bundle) {
        }

        public void m() {
        }

        public void n(String str, Bundle bundle) {
        }

        public void o(String str, Bundle bundle) {
        }

        public void p(Uri uri, Bundle bundle) {
        }

        public void q(MediaDescriptionCompat mediaDescriptionCompat) {
        }

        public void r() {
        }

        public void s(long j8) {
        }

        public void t(boolean z8) {
        }

        public void u(float f8) {
        }

        public void v(RatingCompat ratingCompat) {
        }

        public void w(RatingCompat ratingCompat, Bundle bundle) {
        }

        public void x(int i8) {
        }

        public void y(int i8) {
        }

        public void z() {
        }
    }

    interface c {
        void S0(int i8);

        void W(int i8);

        void a();

        boolean b();

        void c(int i8);

        Token d();

        String e();

        void f(PendingIntent pendingIntent);

        void g(b bVar, Handler handler);

        void h(int i8);

        b i();

        void j(MediaMetadataCompat mediaMetadataCompat);

        void k(PendingIntent pendingIntent);

        void l(List<QueueItem> list);

        void m(boolean z8);

        void n(androidx.media.e eVar);

        void o(PlaybackStateCompat playbackStateCompat);

        void p(androidx.media.i iVar);

        PlaybackStateCompat q();

        androidx.media.e r();

        void z0(boolean z8);
    }

    static class d extends j {
        private static boolean G = true;

        class a implements RemoteControlClient.OnPlaybackPositionUpdateListener {
            a() {
            }

            @Override // android.media.RemoteControlClient.OnPlaybackPositionUpdateListener
            public void onPlaybackPositionUpdate(long j8) {
                d.this.x(18, -1, -1, Long.valueOf(j8), null);
            }
        }

        d(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, i0.b bVar, Bundle bundle) {
            super(context, str, componentName, pendingIntent, bVar, bundle);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.j
        void H(PlaybackStateCompat playbackStateCompat) {
            long jG = playbackStateCompat.g();
            float fD = playbackStateCompat.d();
            long jC = playbackStateCompat.c();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (playbackStateCompat.i() == 3) {
                long j8 = 0;
                if (jG > 0) {
                    if (jC > 0) {
                        j8 = jElapsedRealtime - jC;
                        if (fD > 0.0f && fD != 1.0f) {
                            j8 = (long) (j8 * fD);
                        }
                    }
                    jG += j8;
                }
            }
            this.f524j.setPlaybackState(v(playbackStateCompat.i()), jG, fD);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.j
        void J(PendingIntent pendingIntent, ComponentName componentName) {
            if (G) {
                this.f523i.unregisterMediaButtonEventReceiver(pendingIntent);
            } else {
                super.J(pendingIntent, componentName);
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.j, android.support.v4.media.session.MediaSessionCompat.c
        public void g(b bVar, Handler handler) {
            super.g(bVar, handler);
            if (bVar == null) {
                this.f524j.setPlaybackPositionUpdateListener(null);
            } else {
                this.f524j.setPlaybackPositionUpdateListener(new a());
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.j
        int w(long j8) {
            int iW = super.w(j8);
            return (j8 & 256) != 0 ? iW | 256 : iW;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.j
        void y(PendingIntent pendingIntent, ComponentName componentName) {
            if (G) {
                try {
                    this.f523i.registerMediaButtonEventReceiver(pendingIntent);
                } catch (NullPointerException unused) {
                    Log.w("MediaSessionCompat", "Unable to register media button event receiver with PendingIntent, falling back to ComponentName.");
                    G = false;
                }
            }
            if (G) {
                return;
            }
            super.y(pendingIntent, componentName);
        }
    }

    static class e extends d {

        class a implements RemoteControlClient.OnMetadataUpdateListener {
            a() {
            }

            @Override // android.media.RemoteControlClient.OnMetadataUpdateListener
            public void onMetadataUpdate(int i8, Object obj) {
                if (i8 == 268435457 && (obj instanceof Rating)) {
                    e.this.x(19, -1, -1, RatingCompat.a(obj), null);
                }
            }
        }

        e(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, i0.b bVar, Bundle bundle) {
            super(context, str, componentName, pendingIntent, bVar, bundle);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.d, android.support.v4.media.session.MediaSessionCompat.j, android.support.v4.media.session.MediaSessionCompat.c
        public void g(b bVar, Handler handler) {
            super.g(bVar, handler);
            if (bVar == null) {
                this.f524j.setMetadataUpdateListener(null);
            } else {
                this.f524j.setMetadataUpdateListener(new a());
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.j
        RemoteControlClient.MetadataEditor t(Bundle bundle) throws IllegalArgumentException {
            RemoteControlClient.MetadataEditor metadataEditorT = super.t(bundle);
            PlaybackStateCompat playbackStateCompat = this.f534t;
            if (((playbackStateCompat == null ? 0L : playbackStateCompat.b()) & 128) != 0) {
                metadataEditorT.addEditableKey(268435457);
            }
            if (bundle == null) {
                return metadataEditorT;
            }
            if (bundle.containsKey("android.media.metadata.YEAR")) {
                metadataEditorT.putLong(8, bundle.getLong("android.media.metadata.YEAR"));
            }
            if (bundle.containsKey("android.media.metadata.RATING")) {
                metadataEditorT.putObject(101, (Object) bundle.getParcelable("android.media.metadata.RATING"));
            }
            if (bundle.containsKey("android.media.metadata.USER_RATING")) {
                metadataEditorT.putObject(268435457, (Object) bundle.getParcelable("android.media.metadata.USER_RATING"));
            }
            return metadataEditorT;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.d, android.support.v4.media.session.MediaSessionCompat.j
        int w(long j8) {
            int iW = super.w(j8);
            return (j8 & 128) != 0 ? iW | 512 : iW;
        }
    }

    static class f implements c {

        /* renamed from: a, reason: collision with root package name */
        final MediaSession f499a;

        /* renamed from: b, reason: collision with root package name */
        final Token f500b;

        /* renamed from: d, reason: collision with root package name */
        Bundle f502d;

        /* renamed from: g, reason: collision with root package name */
        PlaybackStateCompat f505g;

        /* renamed from: h, reason: collision with root package name */
        List<QueueItem> f506h;

        /* renamed from: i, reason: collision with root package name */
        MediaMetadataCompat f507i;

        /* renamed from: j, reason: collision with root package name */
        int f508j;

        /* renamed from: k, reason: collision with root package name */
        boolean f509k;

        /* renamed from: l, reason: collision with root package name */
        int f510l;

        /* renamed from: m, reason: collision with root package name */
        int f511m;

        /* renamed from: n, reason: collision with root package name */
        b f512n;

        /* renamed from: o, reason: collision with root package name */
        androidx.media.e f513o;

        /* renamed from: c, reason: collision with root package name */
        final Object f501c = new Object();

        /* renamed from: e, reason: collision with root package name */
        boolean f503e = false;

        /* renamed from: f, reason: collision with root package name */
        final RemoteCallbackList<android.support.v4.media.session.a> f504f = new RemoteCallbackList<>();

        class a extends b.a {
            a() {
            }

            @Override // android.support.v4.media.session.b
            public void B3() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public void D() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public void D1(int i8, int i9, String str) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public void F3(Uri uri, Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public void G1(Uri uri, Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public void G4(int i8, int i9, String str) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public long K0() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public String L() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public int L0() {
                return f.this.f510l;
            }

            @Override // android.support.v4.media.session.b
            public void L4(RatingCompat ratingCompat, Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public void N5(String str, Bundle bundle, ResultReceiverWrapper resultReceiverWrapper) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public void O4(MediaDescriptionCompat mediaDescriptionCompat, int i8) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public List<QueueItem> P5() {
                return null;
            }

            @Override // android.support.v4.media.session.b
            public String Q6() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public void S() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public void S0(int i8) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public CharSequence U2() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public void W(int i8) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public void X1(MediaDescriptionCompat mediaDescriptionCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public boolean Y1() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public void Y5() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public void b2(MediaDescriptionCompat mediaDescriptionCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public MediaMetadataCompat e3() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public void f1(String str, Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public void f3(String str, Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public PendingIntent g2() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public Bundle g3() {
                if (f.this.f502d == null) {
                    return null;
                }
                return new Bundle(f.this.f502d);
            }

            @Override // android.support.v4.media.session.b
            public Bundle getExtras() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public void h3(android.support.v4.media.session.a aVar) {
                f.this.f504f.unregister(aVar);
            }

            @Override // android.support.v4.media.session.b
            public void i4(float f8) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public int k5() {
                return f.this.f511m;
            }

            @Override // android.support.v4.media.session.b
            public int m2() {
                return f.this.f508j;
            }

            @Override // android.support.v4.media.session.b
            public void n0(long j8) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public void n1(android.support.v4.media.session.a aVar) {
                if (f.this.f503e) {
                    return;
                }
                f.this.f504f.register(aVar, new androidx.media.e("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
            }

            @Override // android.support.v4.media.session.b
            public void next() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public void pause() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public void previous() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public PlaybackStateCompat q() {
                f fVar = f.this;
                return MediaSessionCompat.d(fVar.f505g, fVar.f507i);
            }

            @Override // android.support.v4.media.session.b
            public void q2(String str, Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public void s3(String str, Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public void s5(int i8) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public void stop() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public boolean t4(KeyEvent keyEvent) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public void v6(long j8) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public boolean w1() {
                return false;
            }

            @Override // android.support.v4.media.session.b
            public void x1(RatingCompat ratingCompat) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public void x3(String str, Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public boolean x5() {
                return f.this.f509k;
            }

            @Override // android.support.v4.media.session.b
            public void x6(boolean z8) throws RemoteException {
            }

            @Override // android.support.v4.media.session.b
            public ParcelableVolumeInfo y6() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public void z0(boolean z8) throws RemoteException {
                throw new AssertionError();
            }
        }

        f(Context context, String str, i0.b bVar, Bundle bundle) {
            MediaSession mediaSessionS = s(context, str, bundle);
            this.f499a = mediaSessionS;
            this.f500b = new Token(mediaSessionS.getSessionToken(), new a(), bVar);
            this.f502d = bundle;
            c(3);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void S0(int i8) {
            if (this.f511m != i8) {
                this.f511m = i8;
                for (int iBeginBroadcast = this.f504f.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                    try {
                        ((android.support.v4.media.session.a) this.f504f.getBroadcastItem(iBeginBroadcast)).D5(i8);
                    } catch (RemoteException unused) {
                    }
                }
                this.f504f.finishBroadcast();
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void W(int i8) {
            if (this.f510l != i8) {
                this.f510l = i8;
                for (int iBeginBroadcast = this.f504f.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                    try {
                        ((android.support.v4.media.session.a) this.f504f.getBroadcastItem(iBeginBroadcast)).A0(i8);
                    } catch (RemoteException unused) {
                    }
                }
                this.f504f.finishBroadcast();
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void a() {
            this.f503e = true;
            this.f504f.kill();
            if (Build.VERSION.SDK_INT == 27) {
                try {
                    Field declaredField = this.f499a.getClass().getDeclaredField("mCallback");
                    declaredField.setAccessible(true);
                    Handler handler = (Handler) declaredField.get(this.f499a);
                    if (handler != null) {
                        handler.removeCallbacksAndMessages(null);
                    }
                } catch (Exception e8) {
                    Log.w("MediaSessionCompat", "Exception happened while accessing MediaSession.mCallback.", e8);
                }
            }
            this.f499a.setCallback(null);
            this.f499a.release();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public boolean b() {
            return this.f499a.isActive();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        @SuppressLint({"WrongConstant"})
        public void c(int i8) {
            this.f499a.setFlags(i8 | 1 | 2);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public Token d() {
            return this.f500b;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public String e() {
            if (Build.VERSION.SDK_INT < 24) {
                return null;
            }
            try {
                return (String) this.f499a.getClass().getMethod("getCallingPackage", new Class[0]).invoke(this.f499a, new Object[0]);
            } catch (Exception e8) {
                Log.e("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e8);
                return null;
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void f(PendingIntent pendingIntent) {
            this.f499a.setSessionActivity(pendingIntent);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void g(b bVar, Handler handler) {
            synchronized (this.f501c) {
                this.f512n = bVar;
                this.f499a.setCallback(bVar == null ? null : bVar.f491b, handler);
                if (bVar != null) {
                    bVar.D(this, handler);
                }
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void h(int i8) {
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i8);
            this.f499a.setPlaybackToLocal(builder.build());
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public b i() {
            b bVar;
            synchronized (this.f501c) {
                bVar = this.f512n;
            }
            return bVar;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void j(MediaMetadataCompat mediaMetadataCompat) {
            this.f507i = mediaMetadataCompat;
            this.f499a.setMetadata(mediaMetadataCompat == null ? null : (MediaMetadata) mediaMetadataCompat.i());
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void k(PendingIntent pendingIntent) {
            this.f499a.setMediaButtonReceiver(pendingIntent);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void l(List<QueueItem> list) {
            ArrayList arrayList;
            MediaSession mediaSession;
            this.f506h = list;
            if (list == null) {
                mediaSession = this.f499a;
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                Iterator<QueueItem> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((MediaSession.QueueItem) it.next().e());
                }
                mediaSession = this.f499a;
            }
            mediaSession.setQueue(arrayList);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void m(boolean z8) {
            this.f499a.setActive(z8);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void n(androidx.media.e eVar) {
            synchronized (this.f501c) {
                this.f513o = eVar;
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void o(PlaybackStateCompat playbackStateCompat) {
            this.f505g = playbackStateCompat;
            for (int iBeginBroadcast = this.f504f.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                try {
                    ((android.support.v4.media.session.a) this.f504f.getBroadcastItem(iBeginBroadcast)).X6(playbackStateCompat);
                } catch (RemoteException unused) {
                }
            }
            this.f504f.finishBroadcast();
            this.f499a.setPlaybackState(playbackStateCompat == null ? null : (PlaybackState) playbackStateCompat.e());
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void p(androidx.media.i iVar) {
            this.f499a.setPlaybackToRemote((VolumeProvider) iVar.d());
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public PlaybackStateCompat q() {
            return this.f505g;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public androidx.media.e r() {
            androidx.media.e eVar;
            synchronized (this.f501c) {
                eVar = this.f513o;
            }
            return eVar;
        }

        public MediaSession s(Context context, String str, Bundle bundle) {
            return new MediaSession(context, str);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void z0(boolean z8) {
            if (this.f509k != z8) {
                this.f509k = z8;
                for (int iBeginBroadcast = this.f504f.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                    try {
                        ((android.support.v4.media.session.a) this.f504f.getBroadcastItem(iBeginBroadcast)).M3(z8);
                    } catch (RemoteException unused) {
                    }
                }
                this.f504f.finishBroadcast();
            }
        }
    }

    static class g extends f {
        g(Context context, String str, i0.b bVar, Bundle bundle) {
            super(context, str, bVar, bundle);
        }
    }

    static class h extends g {
        h(Context context, String str, i0.b bVar, Bundle bundle) {
            super(context, str, bVar, bundle);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.f, android.support.v4.media.session.MediaSessionCompat.c
        public void n(androidx.media.e eVar) {
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.f, android.support.v4.media.session.MediaSessionCompat.c
        public final androidx.media.e r() {
            return new androidx.media.e(this.f499a.getCurrentControllerInfo());
        }
    }

    static class i extends h {
        i(Context context, String str, i0.b bVar, Bundle bundle) {
            super(context, str, bVar, bundle);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.f
        public MediaSession s(Context context, String str, Bundle bundle) {
            return new MediaSession(context, str, bundle);
        }
    }

    static class j implements c {
        int A;
        Bundle B;
        int C;
        int D;
        androidx.media.i E;

        /* renamed from: a, reason: collision with root package name */
        private final Context f515a;

        /* renamed from: b, reason: collision with root package name */
        private final ComponentName f516b;

        /* renamed from: c, reason: collision with root package name */
        private final PendingIntent f517c;

        /* renamed from: d, reason: collision with root package name */
        private final c f518d;

        /* renamed from: e, reason: collision with root package name */
        private final Token f519e;

        /* renamed from: f, reason: collision with root package name */
        final String f520f;

        /* renamed from: g, reason: collision with root package name */
        final Bundle f521g;

        /* renamed from: h, reason: collision with root package name */
        final String f522h;

        /* renamed from: i, reason: collision with root package name */
        final AudioManager f523i;

        /* renamed from: j, reason: collision with root package name */
        final RemoteControlClient f524j;

        /* renamed from: m, reason: collision with root package name */
        private d f527m;

        /* renamed from: p, reason: collision with root package name */
        volatile b f530p;

        /* renamed from: q, reason: collision with root package name */
        private androidx.media.e f531q;

        /* renamed from: s, reason: collision with root package name */
        MediaMetadataCompat f533s;

        /* renamed from: t, reason: collision with root package name */
        PlaybackStateCompat f534t;

        /* renamed from: u, reason: collision with root package name */
        PendingIntent f535u;

        /* renamed from: v, reason: collision with root package name */
        List<QueueItem> f536v;

        /* renamed from: w, reason: collision with root package name */
        CharSequence f537w;

        /* renamed from: x, reason: collision with root package name */
        int f538x;

        /* renamed from: y, reason: collision with root package name */
        boolean f539y;

        /* renamed from: z, reason: collision with root package name */
        int f540z;

        /* renamed from: k, reason: collision with root package name */
        final Object f525k = new Object();

        /* renamed from: l, reason: collision with root package name */
        final RemoteCallbackList<android.support.v4.media.session.a> f526l = new RemoteCallbackList<>();

        /* renamed from: n, reason: collision with root package name */
        boolean f528n = false;

        /* renamed from: o, reason: collision with root package name */
        boolean f529o = false;

        /* renamed from: r, reason: collision with root package name */
        int f532r = 3;
        private i.d F = new a();

        class a extends i.d {
            a() {
            }

            @Override // androidx.media.i.d
            public void a(androidx.media.i iVar) {
                if (j.this.E != iVar) {
                    return;
                }
                j jVar = j.this;
                j.this.G(new ParcelableVolumeInfo(jVar.C, jVar.D, iVar.c(), iVar.b(), iVar.a()));
            }
        }

        private static final class b {

            /* renamed from: a, reason: collision with root package name */
            public final String f542a;

            /* renamed from: b, reason: collision with root package name */
            public final Bundle f543b;

            /* renamed from: c, reason: collision with root package name */
            public final ResultReceiver f544c;

            public b(String str, Bundle bundle, ResultReceiver resultReceiver) {
                this.f542a = str;
                this.f543b = bundle;
                this.f544c = resultReceiver;
            }
        }

        class c extends b.a {
            c() {
            }

            @Override // android.support.v4.media.session.b
            public void B3() throws RemoteException {
                T(16);
            }

            @Override // android.support.v4.media.session.b
            public void D() throws RemoteException {
                T(3);
            }

            @Override // android.support.v4.media.session.b
            public void D1(int i8, int i9, String str) {
                j.this.I(i8, i9);
            }

            @Override // android.support.v4.media.session.b
            public void F3(Uri uri, Bundle bundle) throws RemoteException {
                k0(10, uri, bundle);
            }

            @Override // android.support.v4.media.session.b
            public void G1(Uri uri, Bundle bundle) throws RemoteException {
                k0(6, uri, bundle);
            }

            @Override // android.support.v4.media.session.b
            public void G4(int i8, int i9, String str) {
                j.this.s(i8, i9);
            }

            @Override // android.support.v4.media.session.b
            public long K0() {
                long j8;
                synchronized (j.this.f525k) {
                    j8 = j.this.f532r;
                }
                return j8;
            }

            @Override // android.support.v4.media.session.b
            public String L() {
                return j.this.f522h;
            }

            @Override // android.support.v4.media.session.b
            public int L0() {
                return j.this.f540z;
            }

            @Override // android.support.v4.media.session.b
            public void L4(RatingCompat ratingCompat, Bundle bundle) throws RemoteException {
                k0(31, ratingCompat, bundle);
            }

            @Override // android.support.v4.media.session.b
            public void N5(String str, Bundle bundle, ResultReceiverWrapper resultReceiverWrapper) {
                c0(1, new b(str, bundle, resultReceiverWrapper == null ? null : resultReceiverWrapper.f484g));
            }

            @Override // android.support.v4.media.session.b
            public void O4(MediaDescriptionCompat mediaDescriptionCompat, int i8) {
                g0(26, mediaDescriptionCompat, i8);
            }

            @Override // android.support.v4.media.session.b
            public List<QueueItem> P5() {
                List<QueueItem> list;
                synchronized (j.this.f525k) {
                    list = j.this.f536v;
                }
                return list;
            }

            @Override // android.support.v4.media.session.b
            public String Q6() {
                return j.this.f520f;
            }

            @Override // android.support.v4.media.session.b
            public void S() throws RemoteException {
                T(7);
            }

            @Override // android.support.v4.media.session.b
            public void S0(int i8) throws RemoteException {
                Z(30, i8);
            }

            void T(int i8) {
                j.this.x(i8, 0, 0, null, null);
            }

            @Override // android.support.v4.media.session.b
            public CharSequence U2() {
                return j.this.f537w;
            }

            @Override // android.support.v4.media.session.b
            public void W(int i8) throws RemoteException {
                Z(23, i8);
            }

            @Override // android.support.v4.media.session.b
            public void X1(MediaDescriptionCompat mediaDescriptionCompat) {
                c0(27, mediaDescriptionCompat);
            }

            @Override // android.support.v4.media.session.b
            public boolean Y1() {
                return true;
            }

            @Override // android.support.v4.media.session.b
            public void Y5() throws RemoteException {
                T(17);
            }

            void Z(int i8, int i9) {
                j.this.x(i8, i9, 0, null, null);
            }

            @Override // android.support.v4.media.session.b
            public void b2(MediaDescriptionCompat mediaDescriptionCompat) {
                c0(25, mediaDescriptionCompat);
            }

            void c0(int i8, Object obj) {
                j.this.x(i8, 0, 0, obj, null);
            }

            @Override // android.support.v4.media.session.b
            public MediaMetadataCompat e3() {
                return j.this.f533s;
            }

            @Override // android.support.v4.media.session.b
            public void f1(String str, Bundle bundle) throws RemoteException {
                k0(20, str, bundle);
            }

            @Override // android.support.v4.media.session.b
            public void f3(String str, Bundle bundle) throws RemoteException {
                k0(4, str, bundle);
            }

            void g0(int i8, Object obj, int i9) {
                j.this.x(i8, i9, 0, obj, null);
            }

            @Override // android.support.v4.media.session.b
            public PendingIntent g2() {
                PendingIntent pendingIntent;
                synchronized (j.this.f525k) {
                    pendingIntent = j.this.f535u;
                }
                return pendingIntent;
            }

            @Override // android.support.v4.media.session.b
            public Bundle g3() {
                if (j.this.f521g == null) {
                    return null;
                }
                return new Bundle(j.this.f521g);
            }

            @Override // android.support.v4.media.session.b
            public Bundle getExtras() {
                Bundle bundle;
                synchronized (j.this.f525k) {
                    bundle = j.this.B;
                }
                return bundle;
            }

            @Override // android.support.v4.media.session.b
            public void h3(android.support.v4.media.session.a aVar) {
                j.this.f526l.unregister(aVar);
            }

            @Override // android.support.v4.media.session.b
            public void i4(float f8) throws RemoteException {
                c0(32, Float.valueOf(f8));
            }

            void k0(int i8, Object obj, Bundle bundle) {
                j.this.x(i8, 0, 0, obj, bundle);
            }

            @Override // android.support.v4.media.session.b
            public int k5() {
                return j.this.A;
            }

            @Override // android.support.v4.media.session.b
            public int m2() {
                return j.this.f538x;
            }

            @Override // android.support.v4.media.session.b
            public void n0(long j8) throws RemoteException {
                c0(18, Long.valueOf(j8));
            }

            @Override // android.support.v4.media.session.b
            public void n1(android.support.v4.media.session.a aVar) {
                if (j.this.f528n) {
                    try {
                        aVar.N4();
                    } catch (Exception unused) {
                    }
                } else {
                    j.this.f526l.register(aVar, new androidx.media.e(j.this.u(Binder.getCallingUid()), Binder.getCallingPid(), Binder.getCallingUid()));
                }
            }

            @Override // android.support.v4.media.session.b
            public void next() throws RemoteException {
                T(14);
            }

            @Override // android.support.v4.media.session.b
            public void pause() throws RemoteException {
                T(12);
            }

            @Override // android.support.v4.media.session.b
            public void previous() throws RemoteException {
                T(15);
            }

            @Override // android.support.v4.media.session.b
            public PlaybackStateCompat q() {
                PlaybackStateCompat playbackStateCompat;
                MediaMetadataCompat mediaMetadataCompat;
                synchronized (j.this.f525k) {
                    j jVar = j.this;
                    playbackStateCompat = jVar.f534t;
                    mediaMetadataCompat = jVar.f533s;
                }
                return MediaSessionCompat.d(playbackStateCompat, mediaMetadataCompat);
            }

            @Override // android.support.v4.media.session.b
            public void q2(String str, Bundle bundle) throws RemoteException {
                k0(5, str, bundle);
            }

            @Override // android.support.v4.media.session.b
            public void s3(String str, Bundle bundle) throws RemoteException {
                k0(8, str, bundle);
            }

            @Override // android.support.v4.media.session.b
            public void s5(int i8) {
                Z(28, i8);
            }

            @Override // android.support.v4.media.session.b
            public void stop() throws RemoteException {
                T(13);
            }

            @Override // android.support.v4.media.session.b
            public boolean t4(KeyEvent keyEvent) {
                c0(21, keyEvent);
                return true;
            }

            @Override // android.support.v4.media.session.b
            public void v6(long j8) {
                c0(11, Long.valueOf(j8));
            }

            @Override // android.support.v4.media.session.b
            public boolean w1() {
                return false;
            }

            @Override // android.support.v4.media.session.b
            public void x1(RatingCompat ratingCompat) throws RemoteException {
                c0(19, ratingCompat);
            }

            @Override // android.support.v4.media.session.b
            public void x3(String str, Bundle bundle) throws RemoteException {
                k0(9, str, bundle);
            }

            @Override // android.support.v4.media.session.b
            public boolean x5() {
                return j.this.f539y;
            }

            @Override // android.support.v4.media.session.b
            public void x6(boolean z8) throws RemoteException {
            }

            @Override // android.support.v4.media.session.b
            public ParcelableVolumeInfo y6() {
                int i8;
                int i9;
                int i10;
                int streamMaxVolume;
                int streamVolume;
                synchronized (j.this.f525k) {
                    j jVar = j.this;
                    i8 = jVar.C;
                    i9 = jVar.D;
                    androidx.media.i iVar = jVar.E;
                    i10 = 2;
                    if (i8 == 2) {
                        int iC = iVar.c();
                        int iB = iVar.b();
                        streamVolume = iVar.a();
                        streamMaxVolume = iB;
                        i10 = iC;
                    } else {
                        streamMaxVolume = jVar.f523i.getStreamMaxVolume(i9);
                        streamVolume = j.this.f523i.getStreamVolume(i9);
                    }
                }
                return new ParcelableVolumeInfo(i8, i9, i10, streamMaxVolume, streamVolume);
            }

            @Override // android.support.v4.media.session.b
            public void z0(boolean z8) throws RemoteException {
                c0(29, Boolean.valueOf(z8));
            }
        }

        class d extends Handler {
            public d(Looper looper) {
                super(looper);
            }

            private void a(KeyEvent keyEvent, b bVar) {
                if (keyEvent == null || keyEvent.getAction() != 0) {
                    return;
                }
                PlaybackStateCompat playbackStateCompat = j.this.f534t;
                long jB = playbackStateCompat == null ? 0L : playbackStateCompat.b();
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 79) {
                    if (keyCode == 126) {
                        if ((jB & 4) != 0) {
                            bVar.i();
                            return;
                        }
                        return;
                    }
                    if (keyCode == 127) {
                        if ((jB & 2) != 0) {
                            bVar.h();
                            return;
                        }
                        return;
                    }
                    switch (keyCode) {
                        case 86:
                            if ((jB & 1) != 0) {
                                bVar.C();
                                break;
                            }
                            break;
                        case 87:
                            if ((jB & 32) != 0) {
                                bVar.z();
                                break;
                            }
                            break;
                        case 88:
                            if ((jB & 16) != 0) {
                                bVar.A();
                                break;
                            }
                            break;
                        case 89:
                            if ((jB & 8) != 0) {
                                bVar.r();
                                break;
                            }
                            break;
                        case 90:
                            if ((jB & 64) != 0) {
                                bVar.f();
                                break;
                            }
                            break;
                    }
                }
                Log.w("MediaSessionCompat", "KEYCODE_MEDIA_PLAY_PAUSE and KEYCODE_HEADSETHOOK are handled already");
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                MediaDescriptionCompat mediaDescriptionCompatC;
                b bVar = j.this.f530p;
                if (bVar == null) {
                    return;
                }
                Bundle data = message.getData();
                MediaSessionCompat.a(data);
                j.this.n(new androidx.media.e(data.getString("data_calling_pkg"), data.getInt("data_calling_pid"), data.getInt("data_calling_uid")));
                Bundle bundle = data.getBundle("data_extras");
                MediaSessionCompat.a(bundle);
                try {
                    switch (message.what) {
                        case 1:
                            b bVar2 = (b) message.obj;
                            bVar.d(bVar2.f542a, bVar2.f543b, bVar2.f544c);
                            break;
                        case 2:
                            j.this.s(message.arg1, 0);
                            break;
                        case 3:
                            bVar.m();
                            break;
                        case 4:
                            bVar.n((String) message.obj, bundle);
                            break;
                        case 5:
                            bVar.o((String) message.obj, bundle);
                            break;
                        case 6:
                            bVar.p((Uri) message.obj, bundle);
                            break;
                        case 7:
                            bVar.i();
                            break;
                        case 8:
                            bVar.j((String) message.obj, bundle);
                            break;
                        case 9:
                            bVar.k((String) message.obj, bundle);
                            break;
                        case 10:
                            bVar.l((Uri) message.obj, bundle);
                            break;
                        case 11:
                            bVar.B(((Long) message.obj).longValue());
                            break;
                        case 12:
                            bVar.h();
                            break;
                        case 13:
                            bVar.C();
                            break;
                        case 14:
                            bVar.z();
                            break;
                        case 15:
                            bVar.A();
                            break;
                        case 16:
                            bVar.f();
                            break;
                        case 17:
                            bVar.r();
                            break;
                        case 18:
                            bVar.s(((Long) message.obj).longValue());
                            break;
                        case 19:
                            bVar.v((RatingCompat) message.obj);
                            break;
                        case 20:
                            bVar.e((String) message.obj, bundle);
                            break;
                        case 21:
                            KeyEvent keyEvent = (KeyEvent) message.obj;
                            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
                            intent.putExtra("android.intent.extra.KEY_EVENT", keyEvent);
                            if (!bVar.g(intent)) {
                                a(keyEvent, bVar);
                                break;
                            }
                            break;
                        case 22:
                            j.this.I(message.arg1, 0);
                            break;
                        case 23:
                            bVar.x(message.arg1);
                            break;
                        case 25:
                            bVar.b((MediaDescriptionCompat) message.obj);
                            break;
                        case 26:
                            bVar.c((MediaDescriptionCompat) message.obj, message.arg1);
                            break;
                        case 27:
                            mediaDescriptionCompatC = (MediaDescriptionCompat) message.obj;
                            bVar.q(mediaDescriptionCompatC);
                            break;
                        case 28:
                            List<QueueItem> list = j.this.f536v;
                            if (list != null) {
                                int i8 = message.arg1;
                                QueueItem queueItem = (i8 < 0 || i8 >= list.size()) ? null : j.this.f536v.get(message.arg1);
                                if (queueItem != null) {
                                    mediaDescriptionCompatC = queueItem.c();
                                    bVar.q(mediaDescriptionCompatC);
                                    break;
                                }
                            }
                            break;
                        case 29:
                            bVar.t(((Boolean) message.obj).booleanValue());
                            break;
                        case 30:
                            bVar.y(message.arg1);
                            break;
                        case 31:
                            bVar.w((RatingCompat) message.obj, bundle);
                            break;
                        case 32:
                            bVar.u(((Float) message.obj).floatValue());
                            break;
                    }
                } finally {
                    j.this.n(null);
                }
            }
        }

        public j(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, i0.b bVar, Bundle bundle) {
            if (componentName == null) {
                throw new IllegalArgumentException("MediaButtonReceiver component may not be null");
            }
            this.f515a = context;
            this.f520f = context.getPackageName();
            this.f521g = bundle;
            this.f523i = (AudioManager) context.getSystemService("audio");
            this.f522h = str;
            this.f516b = componentName;
            this.f517c = pendingIntent;
            c cVar = new c();
            this.f518d = cVar;
            this.f519e = new Token(cVar, null, bVar);
            this.f538x = 0;
            this.C = 1;
            this.D = 3;
            this.f524j = new RemoteControlClient(pendingIntent);
        }

        private void A(MediaMetadataCompat mediaMetadataCompat) {
            for (int iBeginBroadcast = this.f526l.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                try {
                    ((android.support.v4.media.session.a) this.f526l.getBroadcastItem(iBeginBroadcast)).R4(mediaMetadataCompat);
                } catch (RemoteException unused) {
                }
            }
            this.f526l.finishBroadcast();
        }

        private void B(List<QueueItem> list) {
            for (int iBeginBroadcast = this.f526l.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                try {
                    ((android.support.v4.media.session.a) this.f526l.getBroadcastItem(iBeginBroadcast)).P2(list);
                } catch (RemoteException unused) {
                }
            }
            this.f526l.finishBroadcast();
        }

        private void C(int i8) {
            for (int iBeginBroadcast = this.f526l.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                try {
                    ((android.support.v4.media.session.a) this.f526l.getBroadcastItem(iBeginBroadcast)).A0(i8);
                } catch (RemoteException unused) {
                }
            }
            this.f526l.finishBroadcast();
        }

        private void D() {
            for (int iBeginBroadcast = this.f526l.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                try {
                    ((android.support.v4.media.session.a) this.f526l.getBroadcastItem(iBeginBroadcast)).N4();
                } catch (RemoteException unused) {
                }
            }
            this.f526l.finishBroadcast();
            this.f526l.kill();
        }

        private void E(int i8) {
            for (int iBeginBroadcast = this.f526l.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                try {
                    ((android.support.v4.media.session.a) this.f526l.getBroadcastItem(iBeginBroadcast)).D5(i8);
                } catch (RemoteException unused) {
                }
            }
            this.f526l.finishBroadcast();
        }

        private void F(PlaybackStateCompat playbackStateCompat) {
            for (int iBeginBroadcast = this.f526l.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                try {
                    ((android.support.v4.media.session.a) this.f526l.getBroadcastItem(iBeginBroadcast)).X6(playbackStateCompat);
                } catch (RemoteException unused) {
                }
            }
            this.f526l.finishBroadcast();
        }

        private void z(boolean z8) {
            for (int iBeginBroadcast = this.f526l.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                try {
                    ((android.support.v4.media.session.a) this.f526l.getBroadcastItem(iBeginBroadcast)).M3(z8);
                } catch (RemoteException unused) {
                }
            }
            this.f526l.finishBroadcast();
        }

        void G(ParcelableVolumeInfo parcelableVolumeInfo) {
            for (int iBeginBroadcast = this.f526l.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                try {
                    ((android.support.v4.media.session.a) this.f526l.getBroadcastItem(iBeginBroadcast)).l7(parcelableVolumeInfo);
                } catch (RemoteException unused) {
                }
            }
            this.f526l.finishBroadcast();
        }

        void H(PlaybackStateCompat playbackStateCompat) {
            this.f524j.setPlaybackState(v(playbackStateCompat.i()));
        }

        void I(int i8, int i9) {
            if (this.C != 2) {
                this.f523i.setStreamVolume(this.D, i8, i9);
                return;
            }
            androidx.media.i iVar = this.E;
            if (iVar != null) {
                iVar.f(i8);
            }
        }

        void J(PendingIntent pendingIntent, ComponentName componentName) {
            this.f523i.unregisterMediaButtonEventReceiver(componentName);
        }

        void K() {
            if (!this.f529o) {
                J(this.f517c, this.f516b);
                this.f524j.setPlaybackState(0);
                this.f523i.unregisterRemoteControlClient(this.f524j);
            } else {
                y(this.f517c, this.f516b);
                this.f523i.registerRemoteControlClient(this.f524j);
                j(this.f533s);
                o(this.f534t);
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void S0(int i8) {
            if (this.A != i8) {
                this.A = i8;
                E(i8);
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void W(int i8) {
            if (this.f540z != i8) {
                this.f540z = i8;
                C(i8);
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void a() {
            this.f529o = false;
            this.f528n = true;
            K();
            D();
            g(null, null);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public boolean b() {
            return this.f529o;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void c(int i8) {
            synchronized (this.f525k) {
                this.f532r = i8 | 1 | 2;
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public Token d() {
            return this.f519e;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public String e() {
            return null;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void f(PendingIntent pendingIntent) {
            synchronized (this.f525k) {
                this.f535u = pendingIntent;
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void g(b bVar, Handler handler) {
            synchronized (this.f525k) {
                d dVar = this.f527m;
                if (dVar != null) {
                    dVar.removeCallbacksAndMessages(null);
                }
                this.f527m = (bVar == null || handler == null) ? null : new d(handler.getLooper());
                if (this.f530p != bVar && this.f530p != null) {
                    this.f530p.D(null, null);
                }
                this.f530p = bVar;
                if (this.f530p != null) {
                    this.f530p.D(this, handler);
                }
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void h(int i8) {
            androidx.media.i iVar = this.E;
            if (iVar != null) {
                iVar.g(null);
            }
            this.D = i8;
            this.C = 1;
            int i9 = this.C;
            int i10 = this.D;
            G(new ParcelableVolumeInfo(i9, i10, 2, this.f523i.getStreamMaxVolume(i10), this.f523i.getStreamVolume(this.D)));
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public b i() {
            b bVar;
            synchronized (this.f525k) {
                bVar = this.f530p;
            }
            return bVar;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void j(MediaMetadataCompat mediaMetadataCompat) {
            if (mediaMetadataCompat != null) {
                mediaMetadataCompat = new MediaMetadataCompat.b(mediaMetadataCompat, MediaSessionCompat.f477e).a();
            }
            synchronized (this.f525k) {
                this.f533s = mediaMetadataCompat;
            }
            A(mediaMetadataCompat);
            if (this.f529o) {
                t(mediaMetadataCompat == null ? null : mediaMetadataCompat.d()).apply();
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void k(PendingIntent pendingIntent) {
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void l(List<QueueItem> list) {
            this.f536v = list;
            B(list);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void m(boolean z8) {
            if (z8 == this.f529o) {
                return;
            }
            this.f529o = z8;
            K();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void n(androidx.media.e eVar) {
            synchronized (this.f525k) {
                this.f531q = eVar;
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void o(PlaybackStateCompat playbackStateCompat) {
            synchronized (this.f525k) {
                this.f534t = playbackStateCompat;
            }
            F(playbackStateCompat);
            if (this.f529o) {
                if (playbackStateCompat == null) {
                    this.f524j.setPlaybackState(0);
                    this.f524j.setTransportControlFlags(0);
                } else {
                    H(playbackStateCompat);
                    this.f524j.setTransportControlFlags(w(playbackStateCompat.b()));
                }
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void p(androidx.media.i iVar) {
            if (iVar == null) {
                throw new IllegalArgumentException("volumeProvider may not be null");
            }
            androidx.media.i iVar2 = this.E;
            if (iVar2 != null) {
                iVar2.g(null);
            }
            this.C = 2;
            this.E = iVar;
            G(new ParcelableVolumeInfo(this.C, this.D, this.E.c(), this.E.b(), this.E.a()));
            iVar.g(this.F);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public PlaybackStateCompat q() {
            PlaybackStateCompat playbackStateCompat;
            synchronized (this.f525k) {
                playbackStateCompat = this.f534t;
            }
            return playbackStateCompat;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public androidx.media.e r() {
            androidx.media.e eVar;
            synchronized (this.f525k) {
                eVar = this.f531q;
            }
            return eVar;
        }

        void s(int i8, int i9) {
            if (this.C != 2) {
                this.f523i.adjustStreamVolume(this.D, i8, i9);
                return;
            }
            androidx.media.i iVar = this.E;
            if (iVar != null) {
                iVar.e(i8);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x001d A[PHI: r2
  0x001d: PHI (r2v30 android.graphics.Bitmap) = (r2v3 android.graphics.Bitmap), (r2v33 android.graphics.Bitmap) binds: [B:14:0x0037, B:8:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        android.media.RemoteControlClient.MetadataEditor t(android.os.Bundle r7) throws java.lang.IllegalArgumentException {
            /*
                Method dump skipped, instructions count: 270
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.session.MediaSessionCompat.j.t(android.os.Bundle):android.media.RemoteControlClient$MetadataEditor");
        }

        String u(int i8) {
            String nameForUid = this.f515a.getPackageManager().getNameForUid(i8);
            return TextUtils.isEmpty(nameForUid) ? "android.media.session.MediaController" : nameForUid;
        }

        int v(int i8) {
            switch (i8) {
                case 0:
                    return 0;
                case 1:
                    return 1;
                case 2:
                    return 2;
                case 3:
                    return 3;
                case 4:
                    return 4;
                case 5:
                    return 5;
                case 6:
                case 8:
                    return 8;
                case 7:
                    return 9;
                case 9:
                    return 7;
                case 10:
                case 11:
                    return 6;
                default:
                    return -1;
            }
        }

        int w(long j8) {
            int i8 = (1 & j8) != 0 ? 32 : 0;
            if ((2 & j8) != 0) {
                i8 |= 16;
            }
            if ((4 & j8) != 0) {
                i8 |= 4;
            }
            if ((8 & j8) != 0) {
                i8 |= 2;
            }
            if ((16 & j8) != 0) {
                i8 |= 1;
            }
            if ((32 & j8) != 0) {
                i8 |= 128;
            }
            if ((64 & j8) != 0) {
                i8 |= 64;
            }
            return (j8 & 512) != 0 ? i8 | 8 : i8;
        }

        void x(int i8, int i9, int i10, Object obj, Bundle bundle) {
            synchronized (this.f525k) {
                d dVar = this.f527m;
                if (dVar != null) {
                    Message messageObtainMessage = dVar.obtainMessage(i8, i9, i10, obj);
                    Bundle bundle2 = new Bundle();
                    int callingUid = Binder.getCallingUid();
                    bundle2.putInt("data_calling_uid", callingUid);
                    bundle2.putString("data_calling_pkg", u(callingUid));
                    int callingPid = Binder.getCallingPid();
                    if (callingPid > 0) {
                        bundle2.putInt("data_calling_pid", callingPid);
                    } else {
                        bundle2.putInt("data_calling_pid", -1);
                    }
                    if (bundle != null) {
                        bundle2.putBundle("data_extras", bundle);
                    }
                    messageObtainMessage.setData(bundle2);
                    messageObtainMessage.sendToTarget();
                }
            }
        }

        void y(PendingIntent pendingIntent, ComponentName componentName) {
            this.f523i.registerMediaButtonEventReceiver(componentName);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public void z0(boolean z8) {
            if (this.f539y != z8) {
                this.f539y = z8;
                z(z8);
            }
        }
    }

    public interface k {
        void a();
    }

    static {
        f476d = t.a.c() ? 33554432 : 0;
    }

    public MediaSessionCompat(Context context, String str) {
        this(context, str, null, null);
    }

    public MediaSessionCompat(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        this(context, str, componentName, pendingIntent, null);
    }

    public MediaSessionCompat(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        this(context, str, componentName, pendingIntent, bundle, null);
    }

    @SuppressLint({"WrongConstant"})
    public MediaSessionCompat(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle, i0.b bVar) {
        this.f480c = new ArrayList<>();
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("tag must not be null or empty");
        }
        if (componentName == null && (componentName = e0.a.a(context)) == null) {
            Log.w("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
        }
        ComponentName componentName2 = componentName;
        if (componentName2 != null && pendingIntent == null) {
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setComponent(componentName2);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent, f476d);
        }
        PendingIntent pendingIntent2 = pendingIntent;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 21) {
            this.f478a = i8 >= 29 ? new i(context, str, bVar, bundle) : i8 >= 28 ? new h(context, str, bVar, bundle) : i8 >= 22 ? new g(context, str, bVar, bundle) : new f(context, str, bVar, bundle);
            i(new a(), new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper()));
            this.f478a.k(pendingIntent2);
        } else {
            this.f478a = i8 >= 19 ? new e(context, str, componentName2, pendingIntent2, bVar, bundle) : i8 >= 18 ? new d(context, str, componentName2, pendingIntent2, bVar, bundle) : new j(context, str, componentName2, pendingIntent2, bVar, bundle);
        }
        this.f479b = new MediaControllerCompat(context, this);
        if (f477e == 0) {
            f477e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
        }
    }

    public static void a(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(MediaSessionCompat.class.getClassLoader());
        }
    }

    static PlaybackStateCompat d(PlaybackStateCompat playbackStateCompat, MediaMetadataCompat mediaMetadataCompat) {
        if (playbackStateCompat == null) {
            return playbackStateCompat;
        }
        long jG = -1;
        if (playbackStateCompat.g() == -1) {
            return playbackStateCompat;
        }
        if (playbackStateCompat.i() != 3 && playbackStateCompat.i() != 4 && playbackStateCompat.i() != 5) {
            return playbackStateCompat;
        }
        if (playbackStateCompat.c() <= 0) {
            return playbackStateCompat;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jD = ((long) (playbackStateCompat.d() * (jElapsedRealtime - r0))) + playbackStateCompat.g();
        if (mediaMetadataCompat != null && mediaMetadataCompat.a("android.media.metadata.DURATION")) {
            jG = mediaMetadataCompat.g("android.media.metadata.DURATION");
        }
        return new PlaybackStateCompat.d(playbackStateCompat).f(playbackStateCompat.i(), (jG < 0 || jD <= jG) ? jD < 0 ? 0L : jD : jG, playbackStateCompat.d(), jElapsedRealtime).a();
    }

    public static Bundle u(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        a(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    public MediaControllerCompat b() {
        return this.f479b;
    }

    public Token c() {
        return this.f478a.d();
    }

    public boolean e() {
        return this.f478a.b();
    }

    public void f() {
        this.f478a.a();
    }

    public void g(boolean z8) {
        this.f478a.m(z8);
        Iterator<k> it = this.f480c.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public void h(b bVar) {
        i(bVar, null);
    }

    public void i(b bVar, Handler handler) {
        if (bVar == null) {
            this.f478a.g(null, null);
            return;
        }
        c cVar = this.f478a;
        if (handler == null) {
            handler = new Handler();
        }
        cVar.g(bVar, handler);
    }

    public void j(boolean z8) {
        this.f478a.z0(z8);
    }

    public void k(int i8) {
        this.f478a.c(i8);
    }

    public void l(PendingIntent pendingIntent) {
        this.f478a.k(pendingIntent);
    }

    public void m(MediaMetadataCompat mediaMetadataCompat) {
        this.f478a.j(mediaMetadataCompat);
    }

    public void n(PlaybackStateCompat playbackStateCompat) {
        this.f478a.o(playbackStateCompat);
    }

    public void o(int i8) {
        this.f478a.h(i8);
    }

    public void p(androidx.media.i iVar) {
        if (iVar == null) {
            throw new IllegalArgumentException("volumeProvider may not be null!");
        }
        this.f478a.p(iVar);
    }

    public void q(List<QueueItem> list) {
        if (list != null) {
            HashSet hashSet = new HashSet();
            for (QueueItem queueItem : list) {
                if (queueItem == null) {
                    throw new IllegalArgumentException("queue shouldn't have null items");
                }
                if (hashSet.contains(Long.valueOf(queueItem.d()))) {
                    Log.e("MediaSessionCompat", "Found duplicate queue id: " + queueItem.d(), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(queueItem.d()));
            }
        }
        this.f478a.l(list);
    }

    public void r(int i8) {
        this.f478a.W(i8);
    }

    public void s(PendingIntent pendingIntent) {
        this.f478a.f(pendingIntent);
    }

    public void t(int i8) {
        this.f478a.S0(i8);
    }
}

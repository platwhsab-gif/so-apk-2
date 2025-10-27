package com.ryanheise.audioservice;

import a5.a;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.util.Log;
import androidx.media.d;
import com.ryanheise.audioservice.AudioService;
import com.ryanheise.audioservice.a;
import i5.j;
import i5.k;
import i5.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import w4.a;

/* loaded from: classes.dex */
public class a implements a5.a, b5.a {

    /* renamed from: l, reason: collision with root package name */
    private static String f10954l = "audio_service_engine";

    /* renamed from: m, reason: collision with root package name */
    private static Context f10955m;

    /* renamed from: o, reason: collision with root package name */
    private static d f10957o;

    /* renamed from: p, reason: collision with root package name */
    private static c f10958p;

    /* renamed from: r, reason: collision with root package name */
    private static k.d f10960r;

    /* renamed from: s, reason: collision with root package name */
    private static boolean f10961s;

    /* renamed from: t, reason: collision with root package name */
    private static MediaBrowserCompat f10962t;

    /* renamed from: u, reason: collision with root package name */
    private static MediaControllerCompat f10963u;

    /* renamed from: g, reason: collision with root package name */
    private a.b f10965g;

    /* renamed from: h, reason: collision with root package name */
    private b5.c f10966h;

    /* renamed from: i, reason: collision with root package name */
    private n f10967i;

    /* renamed from: j, reason: collision with root package name */
    private d f10968j;

    /* renamed from: k, reason: collision with root package name */
    private final MediaBrowserCompat.c f10969k = new b();

    /* renamed from: n, reason: collision with root package name */
    private static final Set<d> f10956n = new HashSet();

    /* renamed from: q, reason: collision with root package name */
    private static final long f10959q = System.currentTimeMillis() - SystemClock.elapsedRealtime();

    /* renamed from: v, reason: collision with root package name */
    private static final MediaControllerCompat.a f10964v = new C0092a();

    /* renamed from: com.ryanheise.audioservice.a$a, reason: collision with other inner class name */
    class C0092a extends MediaControllerCompat.a {
        C0092a() {
        }
    }

    class b extends MediaBrowserCompat.c {
        b() {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.c
        public void a() {
            try {
                MediaControllerCompat unused = a.f10963u = new MediaControllerCompat(a.f10955m, a.f10962t.c());
                Activity activity = a.f10957o != null ? a.f10957o.f10983h : null;
                if (activity != null) {
                    MediaControllerCompat.f(activity, a.f10963u);
                }
                a.f10963u.d(a.f10964v);
                if (a.f10960r != null) {
                    a.f10960r.a(a.J(new Object[0]));
                    k.d unused2 = a.f10960r = null;
                }
            } catch (Exception e8) {
                e8.printStackTrace();
                throw new RuntimeException(e8);
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.c
        public void b() {
            if (a.f10960r != null) {
                a.f10960r.b("Unable to bind to AudioService. Please ensure you have declared a <service> element as described in the README.", null, null);
            } else {
                a.this.f10968j.f(true);
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.c
        public void c() {
            System.out.println("### UNHANDLED: onConnectionSuspended");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class c implements k.c, AudioService.e {

        /* renamed from: g, reason: collision with root package name */
        public i5.c f10971g;

        /* renamed from: h, reason: collision with root package name */
        public k f10972h;

        /* renamed from: i, reason: collision with root package name */
        private AudioTrack f10973i;

        /* renamed from: j, reason: collision with root package name */
        private final Handler f10974j = new Handler(Looper.getMainLooper());

        /* renamed from: k, reason: collision with root package name */
        private List<e> f10975k = new LinkedList();

        /* renamed from: com.ryanheise.audioservice.a$c$a, reason: collision with other inner class name */
        class C0093a implements k.d {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ d.m f10976a;

            C0093a(d.m mVar) {
                this.f10976a = mVar;
            }

            @Override // i5.k.d
            public void a(Object obj) {
                List<Map> list = (List) ((Map) obj).get("children");
                ArrayList arrayList = new ArrayList();
                for (Map map : list) {
                    arrayList.add(new MediaBrowserCompat.MediaItem(a.C(map).e(), ((Boolean) map.get("playable")).booleanValue() ? 2 : 1));
                }
                this.f10976a.g(arrayList);
            }

            @Override // i5.k.d
            public void b(String str, String str2, Object obj) {
                this.f10976a.f(new Bundle());
            }

            @Override // i5.k.d
            public void c() {
                this.f10976a.f(new Bundle());
            }
        }

        class b implements k.d {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ d.m f10978a;

            b(d.m mVar) {
                this.f10978a = mVar;
            }

            @Override // i5.k.d
            public void a(Object obj) {
                Map map = (Map) ((Map) obj).get("mediaItem");
                if (map != null) {
                    this.f10978a.g(new MediaBrowserCompat.MediaItem(a.C(map).e(), ((Boolean) map.get("playable")).booleanValue() ? 2 : 1));
                } else {
                    this.f10978a.g(null);
                }
            }

            @Override // i5.k.d
            public void b(String str, String str2, Object obj) {
                this.f10978a.f(new Bundle());
            }

            @Override // i5.k.d
            public void c() {
                this.f10978a.f(new Bundle());
            }
        }

        /* renamed from: com.ryanheise.audioservice.a$c$c, reason: collision with other inner class name */
        class C0094c implements k.d {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ d.m f10980a;

            C0094c(d.m mVar) {
                this.f10980a = mVar;
            }

            @Override // i5.k.d
            public void a(Object obj) {
                List<Map> list = (List) ((Map) obj).get("mediaItems");
                ArrayList arrayList = new ArrayList();
                for (Map map : list) {
                    arrayList.add(new MediaBrowserCompat.MediaItem(a.C(map).e(), ((Boolean) map.get("playable")).booleanValue() ? 2 : 1));
                }
                this.f10980a.g(arrayList);
            }

            @Override // i5.k.d
            public void b(String str, String str2, Object obj) {
                this.f10980a.f(new Bundle());
            }

            @Override // i5.k.d
            public void c() {
                this.f10980a.f(new Bundle());
            }
        }

        public c(i5.c cVar) {
            this.f10971g = cVar;
            k kVar = new k(cVar, "com.ryanheise.audio_service.handler.methods");
            this.f10972h = kVar;
            kVar.e(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void O() {
            AudioTrack audioTrack = this.f10973i;
            if (audioTrack != null) {
                audioTrack.release();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void U(k.d dVar, Exception exc) {
            dVar.b("UNEXPECTED_ERROR", "Unexpected error", Log.getStackTraceString(exc));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void V(Map map, final k.d dVar) {
            try {
                AudioService.H.T(a.C((Map) map.get("mediaItem")));
                this.f10974j.post(new Runnable() { // from class: com.ryanheise.audioservice.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        dVar.a(null);
                    }
                });
            } catch (Exception e8) {
                this.f10974j.post(new Runnable() { // from class: com.ryanheise.audioservice.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.c.U(dVar, e8);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void X(k.d dVar, Exception exc) {
            dVar.b("UNEXPECTED_ERROR", "Unexpected error", Log.getStackTraceString(exc));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void Y(Map map, final k.d dVar) {
            try {
                AudioService.H.V(a.O((List) map.get("queue")));
                this.f10974j.post(new Runnable() { // from class: com.ryanheise.audioservice.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        dVar.a(null);
                    }
                });
            } catch (Exception e8) {
                this.f10974j.post(new Runnable() { // from class: com.ryanheise.audioservice.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.c.X(dVar, e8);
                    }
                });
            }
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void A() {
            P("fastForward", a.J(new Object[0]));
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void B(long j8) {
            P("seek", a.J("position", Long.valueOf(j8 * 1000)));
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void C(String str, Bundle bundle) {
            P("customAction", a.J("name", str, "extras", a.A(bundle)));
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void D(String str, Bundle bundle) {
            P("prepareFromSearch", a.J("query", str, "extras", a.A(bundle)));
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void E(int i8) {
            P("androidAdjustRemoteVolume", a.J("direction", Integer.valueOf(i8)));
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // i5.k.c
        public void F(j jVar, final k.d dVar) throws IllegalStateException {
            ExecutorService executorServiceNewSingleThreadExecutor;
            Runnable runnable;
            int[] iArr;
            final Map map = (Map) jVar.f12314b;
            String str = jVar.f12313a;
            str.hashCode();
            int i8 = 1;
            char c8 = 65535;
            switch (str.hashCode()) {
                case -615448875:
                    if (str.equals("setMediaItem")) {
                        c8 = 0;
                        break;
                    }
                    break;
                case -3300612:
                    if (str.equals("androidForceEnableMediaButtons")) {
                        c8 = 1;
                        break;
                    }
                    break;
                case 534585782:
                    if (str.equals("setAndroidPlaybackInfo")) {
                        c8 = 2;
                        break;
                    }
                    break;
                case 699379795:
                    if (str.equals("stopService")) {
                        c8 = 3;
                        break;
                    }
                    break;
                case 1402657231:
                    if (str.equals("setQueue")) {
                        c8 = 4;
                        break;
                    }
                    break;
                case 1404470607:
                    if (str.equals("setState")) {
                        c8 = 5;
                        break;
                    }
                    break;
                case 1742026028:
                    if (str.equals("notifyChildrenChanged")) {
                        c8 = 6;
                        break;
                    }
                    break;
            }
            Object obj = null;
            switch (c8) {
                case 0:
                    executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                    runnable = new Runnable() { // from class: com.ryanheise.audioservice.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f10991g.V(map, dVar);
                        }
                    };
                    executorServiceNewSingleThreadExecutor.execute(runnable);
                    break;
                case 1:
                    if (this.f10973i == null) {
                        AudioTrack audioTrack = new AudioTrack(3, 44100, 2, 3, 2048, 0);
                        this.f10973i = audioTrack;
                        audioTrack.write(new byte[2048], 0, 2048);
                    }
                    this.f10973i.reloadStaticData();
                    this.f10973i.play();
                    obj = null;
                    dVar.a(obj);
                    break;
                case 2:
                    Map map2 = (Map) map.get("playbackInfo");
                    AudioService.H.U(((Integer) map2.get("playbackType")).intValue(), (Integer) map2.get("volumeControlType"), (Integer) map2.get("maxVolume"), (Integer) map2.get("volume"));
                    break;
                case 3:
                    AudioService audioService = AudioService.H;
                    if (audioService != null) {
                        audioService.X();
                    }
                    obj = null;
                    dVar.a(obj);
                    break;
                case 4:
                    executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                    runnable = new Runnable() { // from class: com.ryanheise.audioservice.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f10994g.Y(map, dVar);
                        }
                    };
                    executorServiceNewSingleThreadExecutor.execute(runnable);
                    break;
                case 5:
                    Map map3 = (Map) map.get("state");
                    i4.a aVar = i4.a.values()[((Integer) map3.get("processingState")).intValue()];
                    boolean zBooleanValue = ((Boolean) map3.get("playing")).booleanValue();
                    List<Map> list = (List) map3.get("controls");
                    List list2 = (List) map3.get("androidCompactActionIndices");
                    List list3 = (List) map3.get("systemActions");
                    long jLongValue = a.H(map3.get("updatePosition")).longValue();
                    long jLongValue2 = a.H(map3.get("bufferedPosition")).longValue();
                    float fDoubleValue = (float) ((Double) map3.get("speed")).doubleValue();
                    long jCurrentTimeMillis = map3.get("updateTime") == null ? System.currentTimeMillis() : a.H(map3.get("updateTime")).longValue();
                    Integer num = (Integer) map3.get("errorCode");
                    String str2 = (String) map3.get("errorMessage");
                    int iIntValue = ((Integer) map3.get("repeatMode")).intValue();
                    int iIntValue2 = ((Integer) map3.get("shuffleMode")).intValue();
                    Long lH = a.H(map3.get("queueIndex"));
                    boolean zBooleanValue2 = ((Boolean) map3.get("captioningEnabled")).booleanValue();
                    long j8 = jCurrentTimeMillis - a.f10959q;
                    ArrayList arrayList = new ArrayList();
                    long jIntValue = 0;
                    for (Map map4 : list) {
                        String str3 = (String) map4.get("androidIcon");
                        String str4 = (String) map4.get("label");
                        long jIntValue2 = i8 << ((Integer) map4.get("action")).intValue();
                        jIntValue |= jIntValue2;
                        arrayList.add(new i4.f(str3, str4, jIntValue2));
                        i8 = 1;
                    }
                    while (list3.iterator().hasNext()) {
                        jIntValue |= 1 << ((Integer) r1.next()).intValue();
                    }
                    if (list2 != null) {
                        int iMin = Math.min(3, list2.size());
                        iArr = new int[iMin];
                        for (int i9 = 0; i9 < iMin; i9++) {
                            iArr[i9] = ((Integer) list2.get(i9)).intValue();
                        }
                    } else {
                        iArr = null;
                    }
                    AudioService.H.W(arrayList, jIntValue, iArr, aVar, zBooleanValue, jLongValue, jLongValue2, fDoubleValue, j8, num, str2, iIntValue, iIntValue2, zBooleanValue2, lH);
                    obj = null;
                    dVar.a(obj);
                    break;
                case 6:
                    AudioService.H.d((String) map.get("parentMediaId"), a.K((Map) map.get("options")));
                    dVar.a(obj);
                    break;
            }
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void G(Uri uri, Bundle bundle) {
            P("playFromUri", a.J("uri", uri.toString(), "extras", a.A(bundle)));
        }

        public void P(String str, Object obj) {
            R(str, obj, null);
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void Q() {
            P("stop", a.J(new Object[0]));
        }

        public void R(String str, Object obj, k.d dVar) {
            if (a.f10961s) {
                this.f10972h.d(str, obj, dVar);
            } else {
                this.f10975k.add(new e(str, obj, dVar));
            }
        }

        public void S() {
            for (e eVar : this.f10975k) {
                this.f10972h.d(eVar.f10988a, eVar.f10989b, eVar.f10990c);
            }
            this.f10975k.clear();
        }

        public void Z(i5.c cVar) {
            this.f10972h.e(null);
            this.f10971g = cVar;
            k kVar = new k(cVar, "com.ryanheise.audio_service.handler.methods");
            this.f10972h = kVar;
            kVar.e(this);
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void a() {
            P("onNotificationDeleted", a.J(new Object[0]));
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void b(int i8) {
            P("setRepeatMode", a.J("repeatMode", Integer.valueOf(i8)));
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void c(int i8) {
            P("setShuffleMode", a.J("shuffleMode", Integer.valueOf(i8)));
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void d(String str, Bundle bundle, d.m<List<MediaBrowserCompat.MediaItem>> mVar) {
            if (a.f10958p != null) {
                HashMap map = new HashMap();
                map.put("query", str);
                map.put("extras", a.A(bundle));
                a.f10958p.R("search", map, new C0094c(mVar));
            }
            mVar.a();
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void e(String str, d.m<MediaBrowserCompat.MediaItem> mVar) {
            if (a.f10958p != null) {
                HashMap map = new HashMap();
                map.put("mediaId", str);
                a.f10958p.R("getMediaItem", map, new b(mVar));
            }
            mVar.a();
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void f(String str, d.m<List<MediaBrowserCompat.MediaItem>> mVar, Bundle bundle) {
            if (a.f10958p != null) {
                HashMap map = new HashMap();
                map.put("parentMediaId", str);
                map.put("options", a.A(bundle));
                a.f10958p.R("getChildren", map, new C0093a(mVar));
            }
            mVar.a();
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void g() {
            P("skipToNext", a.J(new Object[0]));
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void h(float f8) {
            P("setSpeed", a.J("speed", Float.valueOf(f8)));
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void i() {
            P("rewind", a.J(new Object[0]));
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void j(int i8) {
            P("androidSetRemoteVolume", a.J("volumeIndex", Integer.valueOf(i8)));
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void k() {
            P("onTaskRemoved", a.J(new Object[0]));
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void l(MediaMetadataCompat mediaMetadataCompat) {
            P("addQueueItem", a.J("mediaItem", a.L(mediaMetadataCompat)));
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void m(long j8) {
            P("skipToQueueItem", a.J("index", Long.valueOf(j8)));
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void n(RatingCompat ratingCompat, Bundle bundle) {
            P("setRating", a.J("rating", a.N(ratingCompat), "extras", a.A(bundle)));
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void o() {
            P("play", a.J(new Object[0]));
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void onDestroy() {
            a.E();
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void onPause() {
            P("pause", a.J(new Object[0]));
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void p(boolean z8) {
            P("setCaptioningEnabled", a.J("enabled", Boolean.valueOf(z8)));
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void q(String str, Bundle bundle) {
            P("prepareFromMediaId", a.J("mediaId", str, "extras", a.A(bundle)));
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void r() {
            P("skipToPrevious", a.J(new Object[0]));
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void s(i4.e eVar) {
            P("click", a.J("button", Integer.valueOf(eVar.ordinal())));
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void t(MediaMetadataCompat mediaMetadataCompat) {
            P("removeQueueItem", a.J("mediaItem", a.L(mediaMetadataCompat)));
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void u() {
            P("prepare", a.J(new Object[0]));
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void v(Uri uri, Bundle bundle) {
            P("prepareFromUri", a.J("uri", uri.toString(), "extras", a.A(bundle)));
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void w(RatingCompat ratingCompat) {
            P("setRating", a.J("rating", a.N(ratingCompat), "extras", null));
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void x(String str, Bundle bundle) {
            P("playFromSearch", a.J("query", str, "extras", a.A(bundle)));
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void y(MediaMetadataCompat mediaMetadataCompat, int i8) {
            P("insertQueueItem", a.J("mediaItem", a.L(mediaMetadataCompat), "index", Integer.valueOf(i8)));
        }

        @Override // com.ryanheise.audioservice.AudioService.e
        public void z(String str, Bundle bundle) {
            P("playFromMediaId", a.J("mediaId", str, "extras", a.A(bundle)));
        }
    }

    private static class d implements k.c {

        /* renamed from: g, reason: collision with root package name */
        private Context f10982g;

        /* renamed from: h, reason: collision with root package name */
        private Activity f10983h;

        /* renamed from: i, reason: collision with root package name */
        public final i5.c f10984i;

        /* renamed from: j, reason: collision with root package name */
        private final k f10985j;

        /* renamed from: k, reason: collision with root package name */
        private boolean f10986k;

        /* renamed from: l, reason: collision with root package name */
        private boolean f10987l;

        public d(i5.c cVar) {
            this.f10984i = cVar;
            k kVar = new k(cVar, "com.ryanheise.audio_service.client.methods");
            this.f10985j = kVar;
            kVar.e(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(Activity activity) {
            this.f10983h = activity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e(Context context) {
            this.f10982g = context;
        }

        @Override // i5.k.c
        public void F(j jVar, k.d dVar) {
            try {
                if (this.f10986k) {
                    throw new IllegalStateException("The Activity class declared in your AndroidManifest.xml is wrong or has not provided the correct FlutterEngine. Please see the README for instructions.");
                }
                String str = jVar.f12313a;
                if (((str.hashCode() == -804429082 && str.equals("configure")) ? (char) 0 : (char) 65535) != 0) {
                    return;
                }
                if (this.f10987l) {
                    throw new IllegalStateException("Unable to bind to AudioService. Please ensure you have declared a <service> element as described in the README.");
                }
                boolean unused = a.f10961s = true;
                Map map = (Map) ((Map) jVar.f12314b).get("config");
                i4.c cVar = new i4.c(this.f10982g.getApplicationContext());
                cVar.f12278i = ((Boolean) map.get("androidNotificationClickStartsActivity")).booleanValue();
                cVar.f12279j = ((Boolean) map.get("androidNotificationOngoing")).booleanValue();
                cVar.f12271b = ((Boolean) map.get("androidResumeOnClick")).booleanValue();
                cVar.f12272c = (String) map.get("androidNotificationChannelId");
                cVar.f12273d = (String) map.get("androidNotificationChannelName");
                cVar.f12274e = (String) map.get("androidNotificationChannelDescription");
                cVar.f12275f = map.get("notificationColor") == null ? -1 : a.G(map.get("notificationColor")).intValue();
                cVar.f12276g = (String) map.get("androidNotificationIcon");
                cVar.f12277h = ((Boolean) map.get("androidShowNotificationBadge")).booleanValue();
                cVar.f12280k = ((Boolean) map.get("androidStopForegroundOnPause")).booleanValue();
                cVar.f12281l = map.get("artDownscaleWidth") != null ? ((Integer) map.get("artDownscaleWidth")).intValue() : -1;
                cVar.f12282m = map.get("artDownscaleHeight") != null ? ((Integer) map.get("artDownscaleHeight")).intValue() : -1;
                cVar.c((Map) map.get("androidBrowsableRootExtras"));
                Activity activity = this.f10983h;
                if (activity != null) {
                    cVar.f12283n = activity.getClass().getName();
                }
                cVar.b();
                AudioService audioService = AudioService.H;
                if (audioService != null) {
                    audioService.A(cVar);
                }
                d unused2 = a.f10957o = this;
                if (a.f10958p == null) {
                    c unused3 = a.f10958p = new c(this.f10984i);
                    AudioService.O(a.f10958p);
                } else {
                    if (a.f10958p.f10971g != this.f10984i) {
                        a.f10958p.Z(this.f10984i);
                    }
                    a.f10958p.S();
                }
                if (a.f10963u != null) {
                    dVar.a(a.J(new Object[0]));
                } else {
                    k.d unused4 = a.f10960r = dVar;
                }
            } catch (Exception e8) {
                e8.printStackTrace();
                dVar.b(e8.getMessage(), null, null);
            }
        }

        public void f(boolean z8) {
            this.f10987l = z8;
        }

        public void g(boolean z8) {
            this.f10986k = z8;
        }

        protected boolean h() {
            return (this.f10983h.getIntent().getFlags() & 1048576) == 1048576;
        }
    }

    static class e {

        /* renamed from: a, reason: collision with root package name */
        public final String f10988a;

        /* renamed from: b, reason: collision with root package name */
        public final Object f10989b;

        /* renamed from: c, reason: collision with root package name */
        public final k.d f10990c;

        public e(String str, Object obj, k.d dVar) {
            this.f10988a = str;
            this.f10989b = obj;
            this.f10990c = dVar;
        }
    }

    static Map<String, Object> A(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof Boolean) || (obj instanceof String)) {
                map.put(str, obj);
            }
        }
        return map;
    }

    private void B() {
        if (f10962t == null) {
            MediaBrowserCompat mediaBrowserCompat = new MediaBrowserCompat(f10955m, new ComponentName(f10955m, (Class<?>) AudioService.class), this.f10969k, null);
            f10962t = mediaBrowserCompat;
            mediaBrowserCompat.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static MediaMetadataCompat C(Map<?, ?> map) {
        return AudioService.H.D((String) map.get("id"), (String) map.get("title"), (String) map.get("album"), (String) map.get("artist"), (String) map.get("genre"), H(map.get("duration")), (String) map.get("artUri"), (Boolean) map.get("playable"), (String) map.get("displayTitle"), (String) map.get("displaySubtitle"), (String) map.get("displayDescription"), P((Map) map.get("rating")), (Map) map.get("extras"));
    }

    private void D() {
        d dVar = f10957o;
        Activity activity = dVar != null ? dVar.f10983h : null;
        if (activity != null) {
            activity.setIntent(new Intent("android.intent.action.MAIN"));
        }
        MediaControllerCompat mediaControllerCompat = f10963u;
        if (mediaControllerCompat != null) {
            mediaControllerCompat.g(f10964v);
            f10963u = null;
        }
        MediaBrowserCompat mediaBrowserCompat = f10962t;
        if (mediaBrowserCompat != null) {
            mediaBrowserCompat.b();
            f10962t = null;
        }
    }

    public static void E() {
        io.flutter.embedding.engine.a aVarA = io.flutter.embedding.engine.b.b().a(f10954l);
        if (aVarA != null) {
            aVarA.f();
            io.flutter.embedding.engine.b.b().d(f10954l);
        }
    }

    public static synchronized io.flutter.embedding.engine.a F(Context context) {
        io.flutter.embedding.engine.a aVarA;
        io.flutter.embedding.android.d dVar;
        Uri data;
        aVarA = io.flutter.embedding.engine.b.b().a(f10954l);
        if (aVarA == null) {
            aVarA = new io.flutter.embedding.engine.a(context.getApplicationContext());
            String strP = null;
            if ((context instanceof io.flutter.embedding.android.d) && (strP = (dVar = (io.flutter.embedding.android.d) context).p()) == null && dVar.l() && (data = dVar.getIntent().getData()) != null) {
                strP = data.getPath();
                if (data.getQuery() != null && !data.getQuery().isEmpty()) {
                    strP = strP + "?" + data.getQuery();
                }
            }
            if (strP == null) {
                strP = "/";
            }
            aVarA.n().c(strP);
            aVarA.i().j(a.b.a());
            io.flutter.embedding.engine.b.b().c(f10954l, aVarA);
        }
        return aVarA;
    }

    public static Integer G(Object obj) {
        return (obj == null || (obj instanceof Integer)) ? (Integer) obj : Integer.valueOf((int) ((Long) obj).longValue());
    }

    public static Long H(Object obj) {
        return (obj == null || (obj instanceof Long)) ? (Long) obj : Long.valueOf(((Integer) obj).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean I(Intent intent) {
        this.f10968j.f10983h.setIntent(intent);
        R();
        return true;
    }

    static Map<String, Object> J(Object... objArr) {
        HashMap map = new HashMap();
        for (int i8 = 0; i8 < objArr.length; i8 += 2) {
            map.put((String) objArr[i8], objArr[i8 + 1]);
        }
        return map;
    }

    static Bundle K(Map<?, ?> map) {
        if (map == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        Iterator<?> it = map.keySet().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Object obj = map.get(str);
            if (obj instanceof Integer) {
                bundle.putInt(str, ((Integer) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof String) {
                bundle.putString(str, (String) obj);
            }
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<?, ?> L(MediaMetadataCompat mediaMetadataCompat) {
        if (mediaMetadataCompat == null) {
            return null;
        }
        MediaDescriptionCompat mediaDescriptionCompatE = mediaMetadataCompat.e();
        HashMap map = new HashMap();
        map.put("id", mediaDescriptionCompatE.e());
        map.put("title", M(mediaMetadataCompat, "android.media.metadata.TITLE"));
        map.put("album", M(mediaMetadataCompat, "android.media.metadata.ALBUM"));
        if (mediaDescriptionCompatE.c() != null) {
            map.put("artUri", mediaDescriptionCompatE.c().toString());
        }
        map.put("artist", M(mediaMetadataCompat, "android.media.metadata.ARTIST"));
        map.put("genre", M(mediaMetadataCompat, "android.media.metadata.GENRE"));
        if (mediaMetadataCompat.a("android.media.metadata.DURATION")) {
            map.put("duration", Long.valueOf(mediaMetadataCompat.g("android.media.metadata.DURATION")));
        }
        map.put("playable", Boolean.valueOf(mediaMetadataCompat.g("playable_long") != 0));
        map.put("displayTitle", M(mediaMetadataCompat, "android.media.metadata.DISPLAY_TITLE"));
        map.put("displaySubtitle", M(mediaMetadataCompat, "android.media.metadata.DISPLAY_SUBTITLE"));
        map.put("displayDescription", M(mediaMetadataCompat, "android.media.metadata.DISPLAY_DESCRIPTION"));
        if (mediaMetadataCompat.a("android.media.metadata.RATING")) {
            map.put("rating", N(mediaMetadataCompat.j("android.media.metadata.RATING")));
        }
        Map<String, Object> mapA = A(mediaMetadataCompat.d());
        if (mapA.size() > 0) {
            map.put("extras", mapA);
        }
        return map;
    }

    private static String M(MediaMetadataCompat mediaMetadataCompat, String str) {
        CharSequence charSequenceL = mediaMetadataCompat.l(str);
        if (charSequenceL != null) {
            return charSequenceL.toString();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.HashMap<java.lang.String, java.lang.Object> N(android.support.v4.media.RatingCompat r4) {
        /*
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            int r1 = r4.d()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "type"
            r0.put(r2, r1)
            boolean r1 = r4.i()
            r2 = 0
            java.lang.String r3 = "value"
            if (r1 == 0) goto L42
            int r1 = r4.d()
            switch(r1) {
                case 0: goto L42;
                case 1: goto L36;
                case 2: goto L31;
                case 3: goto L28;
                case 4: goto L28;
                case 5: goto L28;
                case 6: goto L23;
                default: goto L22;
            }
        L22:
            goto L45
        L23:
            float r4 = r4.b()
            goto L2c
        L28:
            float r4 = r4.e()
        L2c:
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            goto L3e
        L31:
            boolean r4 = r4.j()
            goto L3a
        L36:
            boolean r4 = r4.g()
        L3a:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
        L3e:
            r0.put(r3, r4)
            goto L45
        L42:
            r0.put(r3, r2)
        L45:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ryanheise.audioservice.a.N(android.support.v4.media.RatingCompat):java.util.HashMap");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<MediaSessionCompat.QueueItem> O(List<Map<?, ?>> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<Map<?, ?>> it = list.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            arrayList.add(new MediaSessionCompat.QueueItem(C(it.next()).e(), i8));
            i8++;
        }
        return arrayList;
    }

    private static RatingCompat P(Map<?, ?> map) {
        if (map == null) {
            return null;
        }
        Integer num = (Integer) map.get("type");
        Object obj = map.get("value");
        if (obj == null) {
            return RatingCompat.p(num.intValue());
        }
        switch (num.intValue()) {
            case 1:
                return RatingCompat.k(((Boolean) obj).booleanValue());
            case 2:
                return RatingCompat.n(((Boolean) obj).booleanValue());
            case 3:
            case 4:
            case 5:
                return RatingCompat.m(num.intValue(), ((Integer) obj).intValue());
            case 6:
                return RatingCompat.l(((Double) obj).floatValue());
            default:
                return RatingCompat.p(num.intValue());
        }
    }

    private void Q() {
        b5.c cVar = this.f10966h;
        n nVar = new n() { // from class: i4.d
            @Override // i5.n
            public final boolean K(Intent intent) {
                return this.f12285a.I(intent);
            }
        };
        this.f10967i = nVar;
        cVar.h(nVar);
    }

    private void R() {
        Activity activity = this.f10968j.f10983h;
        if (activity.getIntent().getAction() != null) {
            f10958p.P("onNotificationClicked", J("clicked", Boolean.valueOf(activity.getIntent().getAction().equals("com.ryanheise.audioservice.NOTIFICATION_CLICK"))));
        }
    }

    @Override // b5.a
    public void a() {
        this.f10966h.j(this.f10967i);
        this.f10966h = null;
        this.f10968j.d(null);
        this.f10968j.e(this.f10965g.a());
    }

    @Override // b5.a
    public void b() {
        this.f10966h.j(this.f10967i);
        this.f10966h = null;
        this.f10967i = null;
        this.f10968j.d(null);
        this.f10968j.e(this.f10965g.a());
        if (f10956n.size() == 1) {
            D();
        }
        if (this.f10968j == f10957o) {
            f10957o = null;
        }
    }

    @Override // a5.a
    public void c(a.b bVar) {
        this.f10965g = bVar;
        d dVar = new d(bVar.b());
        this.f10968j = dVar;
        dVar.e(this.f10965g.a());
        f10956n.add(this.f10968j);
        if (f10955m == null) {
            f10955m = this.f10965g.a();
        }
        if (f10958p == null) {
            c cVar = new c(this.f10965g.b());
            f10958p = cVar;
            AudioService.O(cVar);
        }
        if (f10962t == null) {
            B();
        }
    }

    @Override // b5.a
    public void d(b5.c cVar) {
        this.f10966h = cVar;
        this.f10968j.d(cVar.e());
        this.f10968j.e(cVar.e());
        this.f10968j.g(this.f10965g.b() != F(cVar.e()).i());
        f10957o = this.f10968j;
        Q();
        if (f10963u != null) {
            MediaControllerCompat.f(f10957o.f10983h, f10963u);
        }
        if (f10962t == null) {
            B();
        }
        Activity activity = f10957o.f10983h;
        if (this.f10968j.h()) {
            activity.setIntent(new Intent("android.intent.action.MAIN"));
        }
        R();
    }

    @Override // b5.a
    public void f(b5.c cVar) {
        this.f10966h = cVar;
        this.f10968j.d(cVar.e());
        this.f10968j.e(cVar.e());
        Q();
    }

    @Override // a5.a
    public void j(a.b bVar) {
        Set<d> set = f10956n;
        if (set.size() == 1) {
            D();
        }
        set.remove(this.f10968j);
        this.f10968j.e(null);
        this.f10965g = null;
        this.f10968j = null;
        f10955m = null;
        c cVar = f10958p;
        if (cVar != null) {
            cVar.O();
            f10958p = null;
        }
    }
}

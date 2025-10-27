package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import com.google.android.gms.ads.internal.zzbv;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@TargetApi(14)
@zzadh
/* loaded from: classes.dex */
public final class zzaov extends zzapg implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener, TextureView.SurfaceTextureListener {

    /* renamed from: x, reason: collision with root package name */
    private static final Map<Integer, String> f8172x;

    /* renamed from: i, reason: collision with root package name */
    private final zzapx f8173i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f8174j;

    /* renamed from: k, reason: collision with root package name */
    private int f8175k;

    /* renamed from: l, reason: collision with root package name */
    private int f8176l;

    /* renamed from: m, reason: collision with root package name */
    private MediaPlayer f8177m;

    /* renamed from: n, reason: collision with root package name */
    private Uri f8178n;

    /* renamed from: o, reason: collision with root package name */
    private int f8179o;

    /* renamed from: p, reason: collision with root package name */
    private int f8180p;

    /* renamed from: q, reason: collision with root package name */
    private int f8181q;

    /* renamed from: r, reason: collision with root package name */
    private int f8182r;

    /* renamed from: s, reason: collision with root package name */
    private int f8183s;

    /* renamed from: t, reason: collision with root package name */
    private zzapu f8184t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f8185u;

    /* renamed from: v, reason: collision with root package name */
    private int f8186v;

    /* renamed from: w, reason: collision with root package name */
    private zzapf f8187w;

    static {
        HashMap map = new HashMap();
        f8172x = map;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 17) {
            map.put(-1004, "MEDIA_ERROR_IO");
            map.put(-1007, "MEDIA_ERROR_MALFORMED");
            map.put(-1010, "MEDIA_ERROR_UNSUPPORTED");
            map.put(-110, "MEDIA_ERROR_TIMED_OUT");
            map.put(3, "MEDIA_INFO_VIDEO_RENDERING_START");
        }
        map.put(100, "MEDIA_ERROR_SERVER_DIED");
        map.put(1, "MEDIA_ERROR_UNKNOWN");
        map.put(1, "MEDIA_INFO_UNKNOWN");
        map.put(700, "MEDIA_INFO_VIDEO_TRACK_LAGGING");
        map.put(701, "MEDIA_INFO_BUFFERING_START");
        map.put(702, "MEDIA_INFO_BUFFERING_END");
        map.put(800, "MEDIA_INFO_BAD_INTERLEAVING");
        map.put(801, "MEDIA_INFO_NOT_SEEKABLE");
        map.put(802, "MEDIA_INFO_METADATA_UPDATE");
        if (i8 >= 19) {
            map.put(901, "MEDIA_INFO_UNSUPPORTED_SUBTITLE");
            map.put(902, "MEDIA_INFO_SUBTITLE_TIMED_OUT");
        }
    }

    public zzaov(Context context, boolean z8, boolean z9, zzapv zzapvVar, zzapx zzapxVar) {
        super(context);
        this.f8175k = 0;
        this.f8176l = 0;
        setSurfaceTextureListener(this);
        this.f8173i = zzapxVar;
        this.f8185u = z8;
        this.f8174j = z9;
        zzapxVar.b(this);
    }

    private final void j(float f8) {
        MediaPlayer mediaPlayer = this.f8177m;
        if (mediaPlayer == null) {
            zzane.i("AdMediaPlayerView setMediaPlayerVolume() called before onPrepared().");
        } else {
            try {
                mediaPlayer.setVolume(f8, f8);
            } catch (IllegalStateException unused) {
            }
        }
    }

    private final void k(int i8) {
        if (i8 == 3) {
            this.f8173i.e();
            this.f8189h.d();
        } else if (this.f8175k == 3) {
            this.f8173i.f();
            this.f8189h.e();
        }
        this.f8175k = i8;
    }

    private final void l(boolean z8) {
        zzakb.l("AdMediaPlayerView release");
        zzapu zzapuVar = this.f8184t;
        if (zzapuVar != null) {
            zzapuVar.j();
            this.f8184t = null;
        }
        MediaPlayer mediaPlayer = this.f8177m;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
            this.f8177m.release();
            this.f8177m = null;
            k(0);
            if (z8) {
                this.f8176l = 0;
                this.f8176l = 0;
            }
        }
    }

    private final void n() {
        zzakb.l("AdMediaPlayerView init MediaPlayer");
        SurfaceTexture surfaceTexture = getSurfaceTexture();
        if (this.f8178n == null || surfaceTexture == null) {
            return;
        }
        l(false);
        try {
            zzbv.w();
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.f8177m = mediaPlayer;
            mediaPlayer.setOnBufferingUpdateListener(this);
            this.f8177m.setOnCompletionListener(this);
            this.f8177m.setOnErrorListener(this);
            this.f8177m.setOnInfoListener(this);
            this.f8177m.setOnPreparedListener(this);
            this.f8177m.setOnVideoSizeChangedListener(this);
            this.f8181q = 0;
            if (this.f8185u) {
                zzapu zzapuVar = new zzapu(getContext());
                this.f8184t = zzapuVar;
                zzapuVar.b(surfaceTexture, getWidth(), getHeight());
                this.f8184t.start();
                SurfaceTexture surfaceTextureK = this.f8184t.k();
                if (surfaceTextureK != null) {
                    surfaceTexture = surfaceTextureK;
                } else {
                    this.f8184t.j();
                    this.f8184t = null;
                }
            }
            this.f8177m.setDataSource(getContext(), this.f8178n);
            zzbv.x();
            this.f8177m.setSurface(new Surface(surfaceTexture));
            this.f8177m.setAudioStreamType(3);
            this.f8177m.setScreenOnWhilePlaying(true);
            this.f8177m.prepareAsync();
            k(1);
        } catch (IOException | IllegalArgumentException | IllegalStateException e8) {
            String strValueOf = String.valueOf(this.f8178n);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 36);
            sb.append("Failed to initialize MediaPlayer at ");
            sb.append(strValueOf);
            zzane.e(sb.toString(), e8);
            onError(this.f8177m, 1, 0);
        }
    }

    private final void o() throws IllegalStateException {
        if (this.f8174j && p() && this.f8177m.getCurrentPosition() > 0 && this.f8176l != 3) {
            zzakb.l("AdMediaPlayerView nudging MediaPlayer");
            j(0.0f);
            this.f8177m.start();
            int currentPosition = this.f8177m.getCurrentPosition();
            long jB = zzbv.m().b();
            while (p() && this.f8177m.getCurrentPosition() == currentPosition && zzbv.m().b() - jB <= 250) {
            }
            this.f8177m.pause();
            a();
        }
    }

    private final boolean p() {
        int i8;
        return (this.f8177m == null || (i8 = this.f8175k) == -1 || i8 == 0 || i8 == 1) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzapg, com.google.android.gms.internal.ads.q5
    public final void a() {
        j(this.f8189h.a());
    }

    @Override // com.google.android.gms.internal.ads.zzapg
    public final void b() throws IllegalStateException {
        zzakb.l("AdMediaPlayerView pause");
        if (p() && this.f8177m.isPlaying()) {
            this.f8177m.pause();
            k(4);
            zzakk.f8052h.post(new g5(this));
        }
        this.f8176l = 4;
    }

    @Override // com.google.android.gms.internal.ads.zzapg
    public final void c() throws IllegalStateException {
        zzakb.l("AdMediaPlayerView play");
        if (p()) {
            this.f8177m.start();
            k(3);
            this.f8188g.b();
            zzakk.f8052h.post(new f5(this));
        }
        this.f8176l = 3;
    }

    @Override // com.google.android.gms.internal.ads.zzapg
    public final void d(int i8) throws IllegalStateException {
        StringBuilder sb = new StringBuilder(34);
        sb.append("AdMediaPlayerView seek ");
        sb.append(i8);
        zzakb.l(sb.toString());
        if (!p()) {
            this.f8186v = i8;
        } else {
            this.f8177m.seekTo(i8);
            this.f8186v = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzapg
    public final void e() throws IllegalStateException {
        zzakb.l("AdMediaPlayerView stop");
        MediaPlayer mediaPlayer = this.f8177m;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.f8177m.release();
            this.f8177m = null;
            k(0);
            this.f8176l = 0;
        }
        this.f8173i.a();
    }

    @Override // com.google.android.gms.internal.ads.zzapg
    public final void f(float f8, float f9) {
        zzapu zzapuVar = this.f8184t;
        if (zzapuVar != null) {
            zzapuVar.e(f8, f9);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzapg
    public final void g(zzapf zzapfVar) {
        this.f8187w = zzapfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzapg
    public final int getCurrentPosition() {
        if (p()) {
            return this.f8177m.getCurrentPosition();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzapg
    public final int getDuration() {
        if (p()) {
            return this.f8177m.getDuration();
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzapg
    public final int getVideoHeight() {
        MediaPlayer mediaPlayer = this.f8177m;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzapg
    public final int getVideoWidth() {
        MediaPlayer mediaPlayer = this.f8177m;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzapg
    public final String h() {
        String str = this.f8185u ? " spherical" : "";
        return str.length() != 0 ? "MediaPlayer".concat(str) : new String("MediaPlayer");
    }

    final /* synthetic */ void m(int i8) {
        zzapf zzapfVar = this.f8187w;
        if (zzapfVar != null) {
            zzapfVar.onWindowVisibilityChanged(i8);
        }
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i8) {
        this.f8181q = i8;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        zzakb.l("AdMediaPlayerView completion");
        k(5);
        this.f8176l = 5;
        zzakk.f8052h.post(new a5(this));
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i8, int i9) {
        Map<Integer, String> map = f8172x;
        String str = map.get(Integer.valueOf(i8));
        String str2 = map.get(Integer.valueOf(i9));
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 38 + String.valueOf(str2).length());
        sb.append("AdMediaPlayerView MediaPlayer error: ");
        sb.append(str);
        sb.append(":");
        sb.append(str2);
        zzane.i(sb.toString());
        k(-1);
        this.f8176l = -1;
        zzakk.f8052h.post(new b5(this, str, str2));
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i8, int i9) {
        Map<Integer, String> map = f8172x;
        String str = map.get(Integer.valueOf(i8));
        String str2 = map.get(Integer.valueOf(i9));
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 37 + String.valueOf(str2).length());
        sb.append("AdMediaPlayerView MediaPlayer info: ");
        sb.append(str);
        sb.append(":");
        sb.append(str2);
        zzakb.l(sb.toString());
        return true;
    }

    @Override // android.view.View
    protected final void onMeasure(int i8, int i9) throws IllegalStateException {
        int i10;
        int i11;
        int defaultSize = TextureView.getDefaultSize(this.f8179o, i8);
        int defaultSize2 = TextureView.getDefaultSize(this.f8180p, i9);
        if (this.f8179o > 0 && this.f8180p > 0 && this.f8184t == null) {
            int mode = View.MeasureSpec.getMode(i8);
            int size = View.MeasureSpec.getSize(i8);
            int mode2 = View.MeasureSpec.getMode(i9);
            int size2 = View.MeasureSpec.getSize(i9);
            if (mode == 1073741824 && mode2 == 1073741824) {
                int i12 = this.f8179o;
                int i13 = i12 * size2;
                int i14 = this.f8180p;
                if (i13 < size * i14) {
                    defaultSize = (i12 * size2) / i14;
                    defaultSize2 = size2;
                } else {
                    if (i12 * size2 > size * i14) {
                        defaultSize2 = (i14 * size) / i12;
                        defaultSize = size;
                    }
                    defaultSize = size;
                    defaultSize2 = size2;
                }
            } else if (mode == 1073741824) {
                int i15 = (this.f8180p * size) / this.f8179o;
                if (mode2 != Integer.MIN_VALUE || i15 <= size2) {
                    defaultSize2 = i15;
                    defaultSize = size;
                }
                defaultSize = size;
                defaultSize2 = size2;
            } else {
                if (mode2 == 1073741824) {
                    i11 = (this.f8179o * size2) / this.f8180p;
                    if (mode == Integer.MIN_VALUE && i11 > size) {
                        defaultSize = size;
                    }
                    defaultSize2 = size2;
                } else {
                    int i16 = this.f8179o;
                    int i17 = this.f8180p;
                    if (mode2 != Integer.MIN_VALUE || i17 <= size2) {
                        i11 = i16;
                        size2 = i17;
                    } else {
                        i11 = (size2 * i16) / i17;
                    }
                    if (mode == Integer.MIN_VALUE && i11 > size) {
                        defaultSize2 = (i17 * size) / i16;
                        defaultSize = size;
                    }
                }
                defaultSize = i11;
                defaultSize2 = size2;
            }
        }
        setMeasuredDimension(defaultSize, defaultSize2);
        zzapu zzapuVar = this.f8184t;
        if (zzapuVar != null) {
            zzapuVar.i(defaultSize, defaultSize2);
        }
        if (Build.VERSION.SDK_INT == 16) {
            int i18 = this.f8182r;
            if ((i18 > 0 && i18 != defaultSize) || ((i10 = this.f8183s) > 0 && i10 != defaultSize2)) {
                o();
            }
            this.f8182r = defaultSize;
            this.f8183s = defaultSize2;
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
        zzakb.l("AdMediaPlayerView prepared");
        k(2);
        this.f8173i.d();
        zzakk.f8052h.post(new z4(this));
        this.f8179o = mediaPlayer.getVideoWidth();
        this.f8180p = mediaPlayer.getVideoHeight();
        int i8 = this.f8186v;
        if (i8 != 0) {
            d(i8);
        }
        o();
        int i9 = this.f8179o;
        int i10 = this.f8180p;
        StringBuilder sb = new StringBuilder(62);
        sb.append("AdMediaPlayerView stream dimensions: ");
        sb.append(i9);
        sb.append(" x ");
        sb.append(i10);
        zzane.h(sb.toString());
        if (this.f8176l == 3) {
            c();
        }
        a();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i8, int i9) {
        zzakb.l("AdMediaPlayerView surface created");
        n();
        zzakk.f8052h.post(new c5(this));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        zzakb.l("AdMediaPlayerView surface destroyed");
        MediaPlayer mediaPlayer = this.f8177m;
        if (mediaPlayer != null && this.f8186v == 0) {
            this.f8186v = mediaPlayer.getCurrentPosition();
        }
        zzapu zzapuVar = this.f8184t;
        if (zzapuVar != null) {
            zzapuVar.j();
        }
        zzakk.f8052h.post(new e5(this));
        l(true);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i8, int i9) {
        zzakb.l("AdMediaPlayerView surface changed");
        boolean z8 = this.f8176l == 3;
        boolean z9 = this.f8179o == i8 && this.f8180p == i9;
        if (this.f8177m != null && z8 && z9) {
            int i10 = this.f8186v;
            if (i10 != 0) {
                d(i10);
            }
            c();
        }
        zzapu zzapuVar = this.f8184t;
        if (zzapuVar != null) {
            zzapuVar.i(i8, i9);
        }
        zzakk.f8052h.post(new d5(this, i8, i9));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.f8173i.c(this);
        this.f8188g.a(surfaceTexture, this.f8187w);
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i8, int i9) {
        StringBuilder sb = new StringBuilder(57);
        sb.append("AdMediaPlayerView size changed: ");
        sb.append(i8);
        sb.append(" x ");
        sb.append(i9);
        zzakb.l(sb.toString());
        this.f8179o = mediaPlayer.getVideoWidth();
        int videoHeight = mediaPlayer.getVideoHeight();
        this.f8180p = videoHeight;
        if (this.f8179o == 0 || videoHeight == 0) {
            return;
        }
        requestLayout();
    }

    @Override // android.view.View
    protected final void onWindowVisibilityChanged(final int i8) {
        StringBuilder sb = new StringBuilder(58);
        sb.append("AdMediaPlayerView window visibility changed to ");
        sb.append(i8);
        zzakb.l(sb.toString());
        zzakk.f8052h.post(new Runnable(this, i8) { // from class: com.google.android.gms.internal.ads.y4

            /* renamed from: g, reason: collision with root package name */
            private final zzaov f7372g;

            /* renamed from: h, reason: collision with root package name */
            private final int f7373h;

            {
                this.f7372g = this;
                this.f7373h = i8;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f7372g.m(this.f7373h);
            }
        });
        super.onWindowVisibilityChanged(i8);
    }

    @Override // com.google.android.gms.internal.ads.zzapg
    public final void setVideoPath(String str) {
        Uri uri = Uri.parse(str);
        zzhl zzhlVarT = zzhl.t(uri);
        if (zzhlVarT != null) {
            uri = Uri.parse(zzhlVarT.f9125g);
        }
        this.f8178n = uri;
        this.f8186v = 0;
        n();
        requestLayout();
        invalidate();
    }

    @Override // android.view.View
    public final String toString() {
        String name = zzaov.class.getName();
        String hexString = Integer.toHexString(hashCode());
        StringBuilder sb = new StringBuilder(name.length() + 1 + String.valueOf(hexString).length());
        sb.append(name);
        sb.append("@");
        sb.append(hexString);
        return sb.toString();
    }
}

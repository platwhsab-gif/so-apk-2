package ir.tapsell.sdk.advertiser.views;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.MediaController;
import android.widget.VideoView;
import ir.tapsell.sdk.models.sdkErrorLogModels.SdkErrorTypeEnum;
import java.io.IOException;

/* loaded from: classes.dex */
public class a extends SurfaceView implements MediaController.MediaPlayerControl {
    MediaPlayer.OnVideoSizeChangedListener A;
    MediaPlayer.OnPreparedListener B;
    private MediaPlayer.OnCompletionListener C;
    private MediaPlayer.OnInfoListener D;
    private MediaPlayer.OnErrorListener E;
    private MediaPlayer.OnBufferingUpdateListener F;
    private boolean G;
    private MediaPlayer.OnSeekCompleteListener H;
    SurfaceHolder.Callback I;

    /* renamed from: g, reason: collision with root package name */
    private Uri f13131g;

    /* renamed from: h, reason: collision with root package name */
    private int f13132h;

    /* renamed from: i, reason: collision with root package name */
    private int f13133i;

    /* renamed from: j, reason: collision with root package name */
    private SurfaceHolder f13134j;

    /* renamed from: k, reason: collision with root package name */
    private MediaPlayer f13135k;

    /* renamed from: l, reason: collision with root package name */
    private int f13136l;

    /* renamed from: m, reason: collision with root package name */
    private int f13137m;

    /* renamed from: n, reason: collision with root package name */
    private int f13138n;

    /* renamed from: o, reason: collision with root package name */
    private int f13139o;

    /* renamed from: p, reason: collision with root package name */
    private int f13140p;

    /* renamed from: q, reason: collision with root package name */
    private MediaController f13141q;

    /* renamed from: r, reason: collision with root package name */
    private MediaPlayer.OnCompletionListener f13142r;

    /* renamed from: s, reason: collision with root package name */
    private MediaPlayer.OnPreparedListener f13143s;

    /* renamed from: t, reason: collision with root package name */
    private int f13144t;

    /* renamed from: u, reason: collision with root package name */
    private MediaPlayer.OnErrorListener f13145u;

    /* renamed from: v, reason: collision with root package name */
    private MediaPlayer.OnInfoListener f13146v;

    /* renamed from: w, reason: collision with root package name */
    private int f13147w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f13148x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f13149y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f13150z;

    /* renamed from: ir.tapsell.sdk.advertiser.views.a$a, reason: collision with other inner class name */
    class C0146a implements MediaPlayer.OnVideoSizeChangedListener {
        C0146a() {
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i8, int i9) {
            a.this.f13137m = mediaPlayer.getVideoWidth();
            a.this.f13138n = mediaPlayer.getVideoHeight();
            if (a.this.f13137m == 0 || a.this.f13138n == 0) {
                return;
            }
            a.this.getHolder().setFixedSize(a.this.f13137m, a.this.f13138n);
            a.this.requestLayout();
        }
    }

    class b implements MediaPlayer.OnPreparedListener {
        b() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
            a.this.f13132h = 2;
            a aVar = a.this;
            aVar.f13148x = aVar.f13149y = aVar.f13150z = true;
            if (a.this.f13143s != null) {
                a.this.f13143s.onPrepared(a.this.f13135k);
            }
            if (a.this.f13141q != null) {
                a.this.f13141q.setEnabled(true);
            }
            a.this.f13137m = mediaPlayer.getVideoWidth();
            a.this.f13138n = mediaPlayer.getVideoHeight();
            int i8 = a.this.f13147w;
            if (i8 != 0) {
                a.this.seekTo(i8);
            }
            if (a.this.f13137m == 0 || a.this.f13138n == 0) {
                if (a.this.f13133i == 3) {
                    a.this.start();
                    return;
                }
                return;
            }
            a.this.getHolder().setFixedSize(a.this.f13137m, a.this.f13138n);
            if (a.this.f13139o == a.this.f13137m && a.this.f13140p == a.this.f13138n) {
                if (a.this.f13133i == 3) {
                    a.this.start();
                    if (a.this.f13141q != null) {
                        a.this.f13141q.show();
                        return;
                    }
                    return;
                }
                if (a.this.isPlaying()) {
                    return;
                }
                if ((i8 != 0 || a.this.getCurrentPosition() > 0) && a.this.f13141q != null) {
                    a.this.f13141q.show(0);
                }
            }
        }
    }

    class c implements MediaPlayer.OnCompletionListener {
        c() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            a.this.f13132h = 5;
            a.this.f13133i = 5;
            if (a.this.f13141q != null) {
                a.this.f13141q.hide();
            }
            if (a.this.f13142r != null) {
                a.this.f13142r.onCompletion(a.this.f13135k);
            }
        }
    }

    class d implements MediaPlayer.OnInfoListener {
        d() {
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i8, int i9) {
            if (a.this.f13146v == null) {
                return true;
            }
            a.this.f13146v.onInfo(mediaPlayer, i8, i9);
            return true;
        }
    }

    class e implements MediaPlayer.OnErrorListener {
        e() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i8, int i9) {
            b6.b.e("BaseVideoView", i8 + ", " + i9);
            d6.b.a(null, "Error: " + i8 + "," + i9, SdkErrorTypeEnum.TAPSELL_VIDEO);
            a.this.f13132h = -1;
            a.this.f13133i = -1;
            if (a.this.f13141q != null) {
                a.this.f13141q.hide();
            }
            if (a.this.f13145u != null && a.this.f13145u.onError(a.this.f13135k, i8, i9)) {
                return true;
            }
            try {
                if (a.this.f13142r != null) {
                    a.this.f13142r.onCompletion(a.this.f13135k);
                }
            } catch (Throwable th) {
                b6.a.a(th);
            }
            return true;
        }
    }

    class f implements MediaPlayer.OnBufferingUpdateListener {
        f() {
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int i8) {
            a.this.f13144t = i8;
        }
    }

    class g implements SurfaceHolder.Callback {
        g() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i8, int i9, int i10) throws IllegalStateException {
            a.this.f13139o = i9;
            a.this.f13140p = i10;
            boolean z8 = a.this.f13133i == 3;
            boolean z9 = a.this.f13137m == i9 && a.this.f13138n == i10;
            if (a.this.f13135k != null && z8 && z9) {
                if (a.this.f13147w != 0) {
                    a aVar = a.this;
                    aVar.seekTo(aVar.f13147w);
                }
                a.this.start();
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) throws IllegalStateException, SecurityException {
            a.this.f13134j = surfaceHolder;
            a.this.n();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            a.this.f13134j = null;
            if (a.this.f13141q != null) {
                a.this.f13141q.hide();
            }
            a.this.g(true);
        }
    }

    public a(Context context) {
        this(context, null);
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public a(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f13132h = 0;
        this.f13133i = 0;
        this.f13134j = null;
        this.f13135k = null;
        this.A = new C0146a();
        this.B = new b();
        this.C = new c();
        this.D = new d();
        this.E = new e();
        this.F = new f();
        this.G = false;
        this.H = null;
        this.I = new g();
        this.f13137m = 0;
        this.f13138n = 0;
        getHolder().addCallback(this.I);
        getHolder().setType(3);
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        this.f13132h = 0;
        this.f13133i = 0;
    }

    private void d() {
        MediaController mediaController;
        if (this.f13135k == null || (mediaController = this.f13141q) == null) {
            return;
        }
        mediaController.setMediaPlayer(this);
        this.f13141q.setAnchorView(getParent() instanceof View ? (View) getParent() : this);
        this.f13141q.setEnabled(j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(boolean z8) {
        MediaPlayer mediaPlayer = this.f13135k;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
            this.f13135k.release();
            this.f13135k = null;
            this.f13132h = 0;
            if (z8) {
                this.f13133i = 0;
            }
            AudioManager audioManager = (AudioManager) getContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.abandonAudioFocus(null);
            }
        }
    }

    private boolean j() {
        int i8;
        return (this.f13135k == null || (i8 = this.f13132h) == -1 || i8 == 0 || i8 == 1) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() throws IllegalStateException, SecurityException {
        StringBuilder sb;
        if (this.f13131g == null || this.f13134j == null) {
            return;
        }
        g(false);
        AudioManager audioManager = (AudioManager) getContext().getSystemService("audio");
        if (audioManager != null) {
            audioManager.requestAudioFocus(null, 3, 1);
        }
        try {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.f13135k = mediaPlayer;
            MediaPlayer.OnSeekCompleteListener onSeekCompleteListener = this.H;
            if (onSeekCompleteListener != null) {
                mediaPlayer.setOnSeekCompleteListener(onSeekCompleteListener);
            }
            int i8 = this.f13136l;
            if (i8 != 0) {
                this.f13135k.setAudioSessionId(i8);
            } else {
                this.f13136l = this.f13135k.getAudioSessionId();
            }
            this.f13135k.setOnPreparedListener(this.B);
            this.f13135k.setOnVideoSizeChangedListener(this.A);
            this.f13135k.setOnCompletionListener(this.C);
            this.f13135k.setOnErrorListener(this.E);
            this.f13135k.setOnInfoListener(this.D);
            this.f13135k.setOnBufferingUpdateListener(this.F);
            this.f13144t = 0;
            this.f13135k.setDataSource(getContext(), this.f13131g);
            this.f13135k.setDisplay(this.f13134j);
            this.f13135k.setAudioStreamType(3);
            this.f13135k.setScreenOnWhilePlaying(true);
            this.f13135k.prepareAsync();
            this.f13132h = 1;
            d();
        } catch (IOException e8) {
            b6.b.r("BaseVideoView", "Unable to open content: " + this.f13131g, e8);
            sb = new StringBuilder();
            sb.append("Unable to open content: ");
            sb.append(this.f13131g);
            d6.b.a(null, sb.toString(), SdkErrorTypeEnum.TAPSELL_VIDEO);
            this.f13132h = -1;
            this.f13133i = -1;
            this.E.onError(this.f13135k, 1, 0);
        } catch (IllegalArgumentException e9) {
            b6.b.r("BaseVideoView", "Unable to open content: " + this.f13131g, e9);
            sb = new StringBuilder();
            sb.append("Unable to open content: ");
            sb.append(this.f13131g);
            d6.b.a(null, sb.toString(), SdkErrorTypeEnum.TAPSELL_VIDEO);
            this.f13132h = -1;
            this.f13133i = -1;
            this.E.onError(this.f13135k, 1, 0);
        }
    }

    private void y() {
        if (this.f13141q.isShowing()) {
            this.f13141q.hide();
        } else {
            this.f13141q.show();
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canPause() {
        return this.f13148x;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekBackward() {
        return this.f13149y;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekForward() {
        return this.f13150z;
    }

    public void e(int i8, MediaPlayer.OnSeekCompleteListener onSeekCompleteListener) throws IllegalStateException {
        this.H = onSeekCompleteListener;
        MediaPlayer mediaPlayer = this.f13135k;
        if (mediaPlayer != null) {
            mediaPlayer.setOnSeekCompleteListener(onSeekCompleteListener);
            if (j()) {
                this.f13135k.seekTo(i8);
                i8 = 0;
            }
        }
        this.f13147w = i8;
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return VideoView.class.getName();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        if (this.f13136l == 0) {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.f13136l = mediaPlayer.getAudioSessionId();
            mediaPlayer.release();
        }
        return this.f13136l;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        if (this.f13135k != null) {
            return this.f13144t;
        }
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getCurrentPosition() {
        if (j()) {
            return this.f13135k.getCurrentPosition();
        }
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getDuration() {
        if (j()) {
            return this.f13135k.getDuration();
        }
        return -1;
    }

    public MediaPlayer getPlayer() {
        return this.f13135k;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean isPlaying() {
        return j() && this.f13135k.isPlaying();
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i8, KeyEvent keyEvent) throws IllegalStateException {
        boolean z8 = (i8 == 4 || i8 == 24 || i8 == 25 || i8 == 164 || i8 == 82 || i8 == 5 || i8 == 6) ? false : true;
        if (j() && z8 && this.f13141q != null) {
            if (i8 == 79 || i8 == 85) {
                if (this.f13135k.isPlaying()) {
                    pause();
                    this.f13141q.show();
                } else {
                    start();
                    this.f13141q.hide();
                }
                return true;
            }
            if (i8 != 86) {
                if (i8 == 126) {
                    if (!this.f13135k.isPlaying()) {
                        start();
                        this.f13141q.hide();
                    }
                    return true;
                }
                if (i8 != 127) {
                    y();
                }
            }
            if (this.f13135k.isPlaying()) {
                pause();
                this.f13141q.show();
            }
            return true;
        }
        return super.onKeyDown(i8, keyEvent);
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int i8, int i9) {
        int i10;
        int defaultSize = SurfaceView.getDefaultSize(this.f13137m, i8);
        int defaultSize2 = SurfaceView.getDefaultSize(this.f13138n, i9);
        if (this.f13137m > 0 && this.f13138n > 0) {
            int mode = View.MeasureSpec.getMode(i8);
            int size = View.MeasureSpec.getSize(i8);
            int mode2 = View.MeasureSpec.getMode(i9);
            int size2 = View.MeasureSpec.getSize(i9);
            if (mode == 1073741824 && mode2 == 1073741824) {
                int i11 = this.f13137m;
                int i12 = i11 * size2;
                int i13 = this.f13138n;
                int i14 = size * i13;
                if (i12 < i14) {
                    defaultSize = i12 / i13;
                    defaultSize2 = size2;
                } else {
                    if (i12 > i14) {
                        defaultSize2 = i14 / i11;
                        defaultSize = size;
                    }
                    defaultSize = size;
                    defaultSize2 = size2;
                }
            } else if (mode == 1073741824) {
                int i15 = (this.f13138n * size) / this.f13137m;
                if (mode2 != Integer.MIN_VALUE || i15 <= size2) {
                    defaultSize2 = i15;
                    defaultSize = size;
                }
                defaultSize = size;
                defaultSize2 = size2;
            } else {
                if (mode2 == 1073741824) {
                    i10 = (this.f13137m * size2) / this.f13138n;
                    if (mode == Integer.MIN_VALUE && i10 > size) {
                        defaultSize = size;
                    }
                    defaultSize2 = size2;
                } else {
                    int i16 = this.f13137m;
                    int i17 = this.f13138n;
                    if (mode2 != Integer.MIN_VALUE || i17 <= size2) {
                        i10 = i16;
                        size2 = i17;
                    } else {
                        i10 = (size2 * i16) / i17;
                    }
                    if (mode == Integer.MIN_VALUE && i10 > size) {
                        defaultSize2 = (i17 * size) / i16;
                        defaultSize = size;
                    }
                }
                defaultSize = i10;
                defaultSize2 = size2;
            }
        }
        setMeasuredDimension(defaultSize, defaultSize2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!j() || this.f13141q == null) {
            return false;
        }
        y();
        return false;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!j() || this.f13141q == null) {
            return false;
        }
        y();
        return false;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void pause() throws IllegalStateException {
        if (j() && this.f13135k.isPlaying()) {
            this.f13135k.pause();
            this.f13132h = 4;
        }
        this.f13133i = 4;
    }

    public void r() throws IllegalStateException, SecurityException {
        n();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void seekTo(int i8) throws IllegalStateException {
        if (j()) {
            this.f13135k.seekTo(i8);
            i8 = 0;
        }
        this.f13147w = i8;
    }

    public void setMediaController(MediaController mediaController) {
        MediaController mediaController2 = this.f13141q;
        if (mediaController2 != null) {
            mediaController2.hide();
        }
        this.f13141q = mediaController;
        d();
    }

    public void setOnCompletionListener(MediaPlayer.OnCompletionListener onCompletionListener) {
        this.f13142r = onCompletionListener;
    }

    public void setOnErrorListener(MediaPlayer.OnErrorListener onErrorListener) {
        this.f13145u = onErrorListener;
    }

    public void setOnInfoListener(MediaPlayer.OnInfoListener onInfoListener) {
        this.f13146v = onInfoListener;
    }

    public void setOnPreparedListener(MediaPlayer.OnPreparedListener onPreparedListener) {
        this.f13143s = onPreparedListener;
    }

    public void setOnSeekCompleteListener(MediaPlayer.OnSeekCompleteListener onSeekCompleteListener) {
        this.H = onSeekCompleteListener;
        MediaPlayer mediaPlayer = this.f13135k;
        if (mediaPlayer != null) {
            mediaPlayer.setOnSeekCompleteListener(onSeekCompleteListener);
        }
    }

    public void setVideoPath(String str) throws IllegalStateException, SecurityException {
        setVideoURI(Uri.parse(str));
    }

    public void setVideoURI(Uri uri) throws IllegalStateException, SecurityException {
        this.f13131g = uri;
        this.f13147w = 0;
        n();
        requestLayout();
        invalidate();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void start() throws IllegalStateException {
        if (j()) {
            this.f13135k.start();
            this.f13132h = 3;
        }
        this.f13133i = 3;
    }

    public void v() {
        g(true);
    }
}

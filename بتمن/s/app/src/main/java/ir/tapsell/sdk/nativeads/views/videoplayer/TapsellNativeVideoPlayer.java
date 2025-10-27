package ir.tapsell.sdk.nativeads.views.videoplayer;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import ir.tapsell.sdk.NoProguard;
import ir.tapsell.sdk.R;
import ir.tapsell.sdk.models.suggestions.NativeVideoAdSuggestion;
import java.io.IOException;

@TargetApi(14)
/* loaded from: classes.dex */
public class TapsellNativeVideoPlayer extends FrameLayout implements NoProguard, TextureView.SurfaceTextureListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnVideoSizeChangedListener, MediaPlayer.OnErrorListener {
    private static final int UPDATE_INTERVAL = 500;
    private boolean audioFocusGranted;
    private boolean autoFullscreen;
    private boolean autoPlay;
    private ir.tapsell.sdk.nativeads.views.videoplayer.b callback;
    private View clickFrame;
    private Handler handler;
    private int initialPosition;
    private int initialTextureHeight;
    private int initialTextureWidth;
    private boolean isMuted;
    private boolean isPrepared;
    private boolean loop;
    private AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener;
    private MediaPlayer player;
    private c progressCallback;
    private Uri source;
    private Surface surface;
    private boolean surfaceAvailable;
    private TextureView textureView;
    private final Runnable updateCounters;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TapsellNativeVideoPlayer.this.handler == null || !TapsellNativeVideoPlayer.this.isPrepared || TapsellNativeVideoPlayer.this.player == null || !TapsellNativeVideoPlayer.this.player.isPlaying()) {
                return;
            }
            int currentPosition = TapsellNativeVideoPlayer.this.player.getCurrentPosition();
            int duration = TapsellNativeVideoPlayer.this.player.getDuration();
            if (currentPosition > duration) {
                currentPosition = duration;
            }
            if (TapsellNativeVideoPlayer.this.progressCallback != null) {
                TapsellNativeVideoPlayer.this.progressCallback.a(currentPosition, duration);
            }
            if (TapsellNativeVideoPlayer.this.handler != null) {
                TapsellNativeVideoPlayer.this.handler.postDelayed(this, 500L);
            }
        }
    }

    class b implements View.OnClickListener {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ TapsellNativeVideoPlayer f13391g;

        b(TapsellNativeVideoPlayer tapsellNativeVideoPlayer) {
            this.f13391g = tapsellNativeVideoPlayer;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TapsellNativeVideoPlayer.this.callback != null) {
                TapsellNativeVideoPlayer.this.callback.c(this.f13391g);
            }
        }
    }

    public TapsellNativeVideoPlayer(Context context) {
        super(context);
        this.audioFocusGranted = false;
        this.isMuted = false;
        this.initialPosition = -1;
        this.autoFullscreen = false;
        this.loop = false;
        this.updateCounters = new a();
        init(context, null);
    }

    public TapsellNativeVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.audioFocusGranted = false;
        this.isMuted = false;
        this.initialPosition = -1;
        this.autoFullscreen = false;
        this.loop = false;
        this.updateCounters = new a();
        init(context, attributeSet);
    }

    public TapsellNativeVideoPlayer(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.audioFocusGranted = false;
        this.isMuted = false;
        this.initialPosition = -1;
        this.autoFullscreen = false;
        this.loop = false;
        this.updateCounters = new a();
        init(context, attributeSet);
    }

    private void abandonAudioFocus() {
        AudioManager audioManager = (AudioManager) getContext().getSystemService("audio");
        if (audioManager == null) {
            return;
        }
        if (audioManager.abandonAudioFocus(this.onAudioFocusChangeListener) == 1) {
            this.audioFocusGranted = false;
        }
        this.onAudioFocusChangeListener = null;
    }

    private void adjustAspectRatio(int i8, int i9, int i10, int i11) {
        int i12;
        double d8 = i11;
        double d9 = i10;
        Double.isNaN(d8);
        Double.isNaN(d9);
        double d10 = d8 / d9;
        double d11 = i8;
        Double.isNaN(d11);
        int i13 = (int) (d11 * d10);
        if (i9 > i13) {
            i12 = i8;
        } else {
            double d12 = i9;
            Double.isNaN(d12);
            i12 = (int) (d12 / d10);
            i13 = i9;
        }
        Matrix matrix = new Matrix();
        this.textureView.getTransform(matrix);
        matrix.setScale(i12 / i8, i13 / i9);
        matrix.postTranslate((i8 - i12) / 2, (i9 - i13) / 2);
        this.textureView.setTransform(matrix);
    }

    private void init(Context context, AttributeSet attributeSet) {
        setBackgroundColor(-16777216);
        if (attributeSet == null || !w5.a.a()) {
            this.autoPlay = false;
            this.autoFullscreen = false;
            this.loop = false;
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.TapsellNativeVideoPlayer, 0, 0);
        try {
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.TapsellNativeVideoPlayer_tnvp_source);
            if (string != null && !string.trim().isEmpty()) {
                this.source = Uri.parse(string);
            }
            this.autoPlay = typedArrayObtainStyledAttributes.getBoolean(R.styleable.TapsellNativeVideoPlayer_tnvp_autoPlay, false);
            this.autoFullscreen = typedArrayObtainStyledAttributes.getBoolean(R.styleable.TapsellNativeVideoPlayer_tnvp_autoFullscreen, false);
            this.loop = typedArrayObtainStyledAttributes.getBoolean(R.styleable.TapsellNativeVideoPlayer_tnvp_loop, false);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void prepare() {
        if (!this.surfaceAvailable || this.source == null || this.player == null || this.isPrepared) {
            return;
        }
        ir.tapsell.sdk.nativeads.views.videoplayer.b bVar = this.callback;
        if (bVar != null) {
            bVar.h(this);
        }
        try {
            this.player.setSurface(this.surface);
            setSourceInternal();
        } catch (Exception e8) {
            throwError(e8);
        }
    }

    private boolean requestAudioFocus() {
        if (!this.audioFocusGranted) {
            AudioManager audioManager = (AudioManager) getContext().getSystemService("audio");
            if (audioManager == null) {
                return false;
            }
            if (audioManager.requestAudioFocus(this.onAudioFocusChangeListener, 3, 1) == 1) {
                this.audioFocusGranted = true;
            }
        }
        return this.audioFocusGranted;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    @TargetApi(14)
    private void setFullscreen(boolean z8) {
        if (this.autoFullscreen) {
            ?? r32 = z8;
            if (Build.VERSION.SDK_INT >= 19) {
                int i8 = (z8 ? 1 : 0) | 1792;
                r32 = z8 ? i8 | 2054 : i8;
            }
            this.clickFrame.setSystemUiVisibility(r32);
        }
    }

    private void setSourceInternal() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        AssetManager assets;
        String string;
        String str;
        if (this.source.getScheme() == null || !(this.source.getScheme().equals("http") || this.source.getScheme().equals("https"))) {
            if (this.source.getScheme() != null && this.source.getScheme().equals("file") && this.source.getPath().contains("/android_assets/")) {
                assets = getContext().getAssets();
                string = this.source.toString();
                str = "file:///android_assets/";
            } else if (this.source.getScheme() == null || !this.source.getScheme().equals("asset")) {
                this.player.setDataSource(getContext(), this.source);
            } else {
                assets = getContext().getAssets();
                string = this.source.toString();
                str = "asset://";
            }
            AssetFileDescriptor assetFileDescriptorOpenFd = assets.openFd(string.replace(str, ""));
            this.player.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
            assetFileDescriptorOpenFd.close();
        } else {
            this.player.setDataSource(this.source.toString());
        }
        this.player.prepareAsync();
    }

    private void sourceChanged() throws IllegalStateException, SecurityException, IllegalArgumentException {
        this.player.reset();
        ir.tapsell.sdk.nativeads.views.videoplayer.b bVar = this.callback;
        if (bVar != null) {
            bVar.h(this);
        }
        try {
            setSourceInternal();
        } catch (IOException e8) {
            throwError(e8);
        }
    }

    private void throwError(Exception exc) {
        ir.tapsell.sdk.nativeads.views.videoplayer.b bVar = this.callback;
        if (bVar == null) {
            throw new RuntimeException(exc);
        }
        bVar.a(this, exc);
    }

    public void fullscreenVideo(Context context, NativeVideoAdSuggestion nativeVideoAdSuggestion) {
        if (this.player != null) {
            ir.tapsell.sdk.nativeads.c.a(nativeVideoAdSuggestion).show(((Activity) context).getFragmentManager(), "fullScreenVideoDialog");
        }
    }

    public int getCurrentPosition() {
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer == null) {
            return -1;
        }
        return mediaPlayer.getCurrentPosition();
    }

    public int getDuration() {
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer == null) {
            return -1;
        }
        return mediaPlayer.getDuration();
    }

    public MediaPlayer getMediaPlayer() {
        return this.player;
    }

    public boolean hasPlayer() {
        return this.player != null;
    }

    public void initPlayer() {
        if (this.player != null) {
            return;
        }
        setKeepScreenOn(true);
        this.handler = new Handler();
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.player = mediaPlayer;
        mediaPlayer.setOnPreparedListener(this);
        this.player.setOnBufferingUpdateListener(this);
        this.player.setOnCompletionListener(this);
        this.player.setOnVideoSizeChangedListener(this);
        this.player.setOnErrorListener(this);
        this.player.setAudioStreamType(3);
        this.player.setLooping(this.loop);
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        TextureView textureView = new TextureView(getContext());
        this.textureView = textureView;
        addView(textureView, layoutParams);
        this.textureView.setSurfaceTextureListener(this);
        this.clickFrame = new FrameLayout(getContext());
        w5.a.a();
        ((FrameLayout) this.clickFrame).setForeground(d.a(getContext(), android.R.attr.selectableItemBackground));
        addView(this.clickFrame, new ViewGroup.LayoutParams(-1, -1));
        this.clickFrame.setOnClickListener(new b(this));
        prepare();
    }

    public boolean isAutoPlayEnabled() {
        return this.autoPlay;
    }

    public boolean isMuted() {
        return this.isMuted;
    }

    public boolean isPlaying() {
        MediaPlayer mediaPlayer = this.player;
        return mediaPlayer != null && mediaPlayer.isPlaying();
    }

    public boolean isPrepared() {
        return this.player != null && this.isPrepared;
    }

    public void muteVideo() {
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer != null) {
            this.isMuted = true;
            mediaPlayer.setVolume(0.0f, 0.0f);
        }
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(MediaPlayer mediaPlayer, int i8) {
        ir.tapsell.sdk.nativeads.views.videoplayer.b bVar = this.callback;
        if (bVar != null) {
            bVar.b(this, i8);
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        Handler handler;
        if (this.loop && (handler = this.handler) != null) {
            handler.removeCallbacks(this.updateCounters);
        }
        ir.tapsell.sdk.nativeads.views.videoplayer.b bVar = this.callback;
        if (bVar != null) {
            bVar.e(this);
            if (this.loop) {
                this.callback.d(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        release();
        this.clickFrame = null;
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacks(this.updateCounters);
            this.handler = null;
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i8, int i9) {
        StringBuilder sb;
        String str;
        if (i8 == -38) {
            return false;
        }
        String str2 = "Preparation/playback error (" + i8 + "): ";
        if (i8 == -1010) {
            sb = new StringBuilder();
            sb.append(str2);
            str = "Unsupported";
        } else if (i8 == -1007) {
            sb = new StringBuilder();
            sb.append(str2);
            str = "Malformed";
        } else if (i8 == -1004) {
            sb = new StringBuilder();
            sb.append(str2);
            str = "I/O error";
        } else if (i8 == -110) {
            sb = new StringBuilder();
            sb.append(str2);
            str = "Timed out";
        } else if (i8 == 100) {
            sb = new StringBuilder();
            sb.append(str2);
            str = "Server died";
        } else if (i8 != 200) {
            sb = new StringBuilder();
            sb.append(str2);
            str = "Unknown error";
        } else {
            sb = new StringBuilder();
            sb.append(str2);
            str = "Not valid for progressive playback";
        }
        sb.append(str);
        throwError(new Exception(sb.toString()));
        return false;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (isInEditMode()) {
            return;
        }
        initPlayer();
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
        this.isPrepared = true;
        ir.tapsell.sdk.nativeads.views.videoplayer.b bVar = this.callback;
        if (bVar != null) {
            bVar.f(this);
        }
        if (!this.autoPlay) {
            ir.tapsell.sdk.nativeads.views.videoplayer.b bVar2 = this.callback;
            if (bVar2 != null) {
                bVar2.g(this);
            }
            this.player.start();
            this.player.pause();
            return;
        }
        start();
        this.callback.d(this);
        int i8 = this.initialPosition;
        if (i8 > 0) {
            seekTo(i8);
            this.initialPosition = -1;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i8, int i9) {
        this.initialTextureWidth = i8;
        this.initialTextureHeight = i9;
        this.surfaceAvailable = true;
        Surface surface = new Surface(surfaceTexture);
        this.surface = surface;
        if (this.isPrepared) {
            this.player.setSurface(surface);
        } else {
            prepare();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.surfaceAvailable = false;
        this.surface = null;
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i8, int i9) {
        adjustAspectRatio(i8, i9, this.player.getVideoWidth(), this.player.getVideoHeight());
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i8, int i9) {
        adjustAspectRatio(this.initialTextureWidth, this.initialTextureHeight, i8, i9);
    }

    public void pause() throws IllegalStateException {
        if (this.player != null && isPlaying() && this.audioFocusGranted) {
            this.player.pause();
            ir.tapsell.sdk.nativeads.views.videoplayer.b bVar = this.callback;
            if (bVar != null) {
                bVar.g(this);
            }
            Handler handler = this.handler;
            if (handler == null) {
                return;
            }
            handler.removeCallbacks(this.updateCounters);
        }
    }

    public void release() {
        this.isPrepared = false;
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.release();
            } catch (Throwable unused) {
            }
            this.player = null;
        }
        Handler handler = this.handler;
        if (handler != null) {
            handler.removeCallbacks(this.updateCounters);
            this.handler = null;
        }
    }

    public void reset() {
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer == null) {
            return;
        }
        this.isPrepared = false;
        mediaPlayer.reset();
        this.isPrepared = false;
    }

    public void seekTo(int i8) throws IllegalStateException {
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer == null) {
            return;
        }
        mediaPlayer.seekTo(i8);
    }

    public void setAutoFullscreen(boolean z8) {
        this.autoFullscreen = z8;
    }

    public void setAutoPlay(boolean z8) {
        this.autoPlay = z8;
    }

    public void setCallback(ir.tapsell.sdk.nativeads.views.videoplayer.b bVar) {
        this.callback = bVar;
    }

    public void setClickEnabled(boolean z8) {
        this.clickFrame.setEnabled(z8);
    }

    public void setInitialPosition(int i8) {
        this.initialPosition = i8;
    }

    public void setLoop(boolean z8) {
        this.loop = z8;
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(z8);
        }
    }

    public void setMuted(boolean z8) {
        this.isMuted = z8;
    }

    public void setOnAudioFocusChangeListener(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
        this.onAudioFocusChangeListener = onAudioFocusChangeListener;
    }

    public void setProgressCallback(c cVar) {
        this.progressCallback = cVar;
    }

    public void setSource(Uri uri) throws IllegalStateException, SecurityException, IllegalArgumentException {
        boolean z8 = this.source != null;
        if (z8) {
            stop();
        }
        this.source = uri;
        if (this.player != null) {
            if (z8) {
                sourceChanged();
            } else {
                prepare();
            }
        }
    }

    public void setVolume(float f8, float f9) {
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer == null || !this.isPrepared) {
            throw new IllegalStateException("You cannot use setVolume(float, float) until the player is prepared.");
        }
        mediaPlayer.setVolume(f8, f9);
    }

    public void start() throws IllegalStateException {
        if (this.player == null) {
            initPlayer();
        }
        if (!this.audioFocusGranted) {
            requestAudioFocus();
        }
        this.player.start();
        ir.tapsell.sdk.nativeads.views.videoplayer.b bVar = this.callback;
        if (bVar != null) {
            bVar.d(this);
        }
        if (this.handler == null) {
            this.handler = new Handler();
        }
        this.handler.post(this.updateCounters);
    }

    public void stop() {
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer != null && this.audioFocusGranted) {
            try {
                mediaPlayer.stop();
            } catch (Throwable unused) {
            }
            Handler handler = this.handler;
            if (handler == null) {
                return;
            }
            handler.removeCallbacks(this.updateCounters);
        }
    }

    public void unMuteVideo() {
        MediaPlayer mediaPlayer = this.player;
        if (mediaPlayer != null) {
            this.isMuted = false;
            mediaPlayer.setVolume(1.0f, 1.0f);
        }
    }
}

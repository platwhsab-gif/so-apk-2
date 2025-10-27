package ir.tapsell.sdk.advertiser.views;

import android.content.Context;
import android.content.res.Configuration;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.view.ContextMenu;

/* loaded from: classes.dex */
public class b extends ir.tapsell.sdk.advertiser.views.a {
    private MediaPlayer J;
    private boolean K;
    private boolean L;
    private InterfaceC0148b M;
    private MediaPlayer.OnPreparedListener N;

    class a implements MediaPlayer.OnPreparedListener {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ MediaPlayer.OnPreparedListener f13158g;

        /* renamed from: ir.tapsell.sdk.advertiser.views.b$a$a, reason: collision with other inner class name */
        class RunnableC0147a implements Runnable {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ MediaPlayer f13160g;

            RunnableC0147a(MediaPlayer mediaPlayer) {
                this.f13160g = mediaPlayer;
            }

            @Override // java.lang.Runnable
            public void run() {
                MediaPlayer mediaPlayer = this.f13160g;
                if (mediaPlayer != null) {
                    try {
                        b.this.H(mediaPlayer.getVideoWidth(), this.f13160g.getVideoHeight());
                    } catch (Throwable unused) {
                    }
                }
            }
        }

        a(MediaPlayer.OnPreparedListener onPreparedListener) {
            this.f13158g = onPreparedListener;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            MediaPlayer.OnPreparedListener onPreparedListener = this.f13158g;
            if (onPreparedListener != null) {
                onPreparedListener.onPrepared(mediaPlayer);
            }
            b.this.setMediaPlayer(mediaPlayer);
            b.this.post(new RunnableC0147a(mediaPlayer));
        }
    }

    /* renamed from: ir.tapsell.sdk.advertiser.views.b$b, reason: collision with other inner class name */
    public interface InterfaceC0148b {
        void a();

        void b();
    }

    public b(Context context) {
        super(context);
        this.K = false;
        this.L = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(int i8, int i9) {
        int width = getWidth();
        int height = getHeight();
        if (width == 0 || height == 0) {
            width = getMeasuredWidth();
            height = getMeasuredHeight();
        }
        if (height != 0 && width != 0) {
            double d8 = i8;
            double d9 = i9;
            Double.isNaN(d8);
            Double.isNaN(d9);
            double d10 = d8 / d9;
            double d11 = width;
            double d12 = height;
            Double.isNaN(d11);
            Double.isNaN(d12);
            double d13 = d11 / d12;
            if (d10 > d13) {
                Double.isNaN(d12);
                height = (int) (d12 / d10);
            } else if (d13 > d10) {
                Double.isNaN(d11);
                width = (int) (d11 * d10);
            }
        }
        getHolder().setFixedSize(width, height);
        requestLayout();
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMediaPlayer(MediaPlayer mediaPlayer) {
        this.J = mediaPlayer;
        if (!this.L) {
            this.L = true;
            AudioManager audioManager = (AudioManager) getContext().getSystemService("audio");
            if (audioManager == null) {
                return;
            }
            int ringerMode = audioManager.getRingerMode();
            if (ringerMode == 0 || ringerMode == 1) {
                L();
                return;
            } else {
                if (ringerMode != 2) {
                    return;
                }
                M();
                return;
            }
        }
        if (K()) {
            setVolume(0);
            InterfaceC0148b interfaceC0148b = this.M;
            if (interfaceC0148b != null) {
                interfaceC0148b.a();
                return;
            }
            return;
        }
        AudioManager audioManager2 = (AudioManager) getContext().getSystemService("audio");
        if (audioManager2 == null) {
            return;
        }
        setVolume((audioManager2.getStreamVolume(3) * 100) / audioManager2.getStreamMaxVolume(3));
        InterfaceC0148b interfaceC0148b2 = this.M;
        if (interfaceC0148b2 != null) {
            interfaceC0148b2.b();
        }
    }

    private void setVolume(int i8) {
        AudioManager audioManager = (AudioManager) getContext().getSystemService("audio");
        if (audioManager == null) {
            return;
        }
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        int i9 = streamMaxVolume - i8;
        float fLog = (float) (1.0d - ((i9 > 0 ? Math.log(i9) : 0.0d) / Math.log(streamMaxVolume)));
        if (fLog <= 0.001d) {
            this.K = true;
            InterfaceC0148b interfaceC0148b = this.M;
            if (interfaceC0148b != null) {
                interfaceC0148b.a();
            }
        } else {
            this.K = false;
            InterfaceC0148b interfaceC0148b2 = this.M;
            if (interfaceC0148b2 != null) {
                interfaceC0148b2.b();
            }
        }
        MediaPlayer mediaPlayer = this.J;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.setVolume(fLog, fLog);
            } catch (Throwable unused) {
            }
        }
    }

    public boolean K() {
        return this.K;
    }

    public void L() {
        this.K = true;
        setVolume(0);
        InterfaceC0148b interfaceC0148b = this.M;
        if (interfaceC0148b != null) {
            interfaceC0148b.a();
        }
    }

    public void M() {
        AudioManager audioManager = (AudioManager) getContext().getSystemService("audio");
        if (audioManager == null) {
            return;
        }
        int streamVolume = audioManager.getStreamVolume(3);
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        this.K = false;
        int i8 = (streamVolume * 100) / streamMaxVolume;
        if (i8 < 20) {
            i8 = 20;
        }
        setVolume(i8);
        InterfaceC0148b interfaceC0148b = this.M;
        if (interfaceC0148b != null) {
            interfaceC0148b.b();
        }
    }

    public void N() {
        MediaPlayer mediaPlayer = this.J;
        if (mediaPlayer != null) {
            try {
                H(mediaPlayer.getVideoWidth(), this.J.getVideoHeight());
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.view.View
    protected ContextMenu.ContextMenuInfo getContextMenuInfo() {
        return super.getContextMenuInfo();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        N();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i8, int i9, int i10, int i11) {
        super.onSizeChanged(i8, i9, i10, i11);
        N();
    }

    public void setMuteListener(InterfaceC0148b interfaceC0148b) {
        this.M = interfaceC0148b;
    }

    @Override // ir.tapsell.sdk.advertiser.views.a
    public void setOnPreparedListener(MediaPlayer.OnPreparedListener onPreparedListener) {
        a aVar = new a(onPreparedListener);
        this.N = aVar;
        super.setOnPreparedListener(aVar);
    }
}

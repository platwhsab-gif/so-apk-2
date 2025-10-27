package ir.tapsell.sdk.nativeads;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import ir.tapsell.sdk.R;
import ir.tapsell.sdk.advertiser.views.DilatingDotsProgressBar;
import ir.tapsell.sdk.advertiser.views.DonutProgress;
import ir.tapsell.sdk.advertiser.views.b;
import ir.tapsell.sdk.models.suggestions.NativeVideoAdSuggestion;
import ir.tapsell.sdk.models.wrappers.NativeVideoCreativeWrapper;
import ir.tapsell.sdk.utils.h;

/* loaded from: classes.dex */
public class b extends Dialog {

    /* renamed from: g, reason: collision with root package name */
    private final NativeVideoAdSuggestion f13347g;

    /* renamed from: h, reason: collision with root package name */
    private ir.tapsell.sdk.advertiser.views.b f13348h;

    /* renamed from: i, reason: collision with root package name */
    private DonutProgress f13349i;

    /* renamed from: j, reason: collision with root package name */
    private ImageView f13350j;

    /* renamed from: k, reason: collision with root package name */
    private Handler f13351k;

    /* renamed from: l, reason: collision with root package name */
    private RelativeLayout f13352l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f13353m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f13354n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f13355o;

    class a implements MediaPlayer.OnInfoListener {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ DilatingDotsProgressBar f13356g;

        a(DilatingDotsProgressBar dilatingDotsProgressBar) {
            this.f13356g = dilatingDotsProgressBar;
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i8, int i9) {
            if (3 == i8) {
                this.f13356g.hideNow();
            }
            if (701 == i8) {
                this.f13356g.showNow();
            }
            if (702 != i8) {
                return false;
            }
            this.f13356g.hideNow();
            return false;
        }
    }

    /* renamed from: ir.tapsell.sdk.nativeads.b$b, reason: collision with other inner class name */
    class C0156b implements b.InterfaceC0148b {
        C0156b() {
        }

        @Override // ir.tapsell.sdk.advertiser.views.b.InterfaceC0148b
        public void a() {
            b.this.f13350j.setImageResource(R.drawable.ic_sound_off);
        }

        @Override // ir.tapsell.sdk.advertiser.views.b.InterfaceC0148b
        public void b() {
            b.this.f13350j.setImageResource(R.drawable.ic_sound_on);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (b.this.f13348h != null) {
                if (b.this.f13348h.K()) {
                    b.this.f13348h.M();
                } else {
                    b.this.f13348h.L();
                }
            }
        }
    }

    class d implements MediaPlayer.OnPreparedListener {
        d() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            b.this.f13355o = true;
            b.this.k();
        }
    }

    class e implements MediaPlayer.OnCompletionListener {
        e() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            b.this.f13355o = false;
            b.this.dismiss();
        }
    }

    class f implements MediaPlayer.OnErrorListener {
        f() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i8, int i9) {
            b.this.f13355o = false;
            b.this.dismiss();
            return false;
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.f13348h.isPlaying() && b.this.f13348h.getDuration() != 0 && b.this.f13348h.getCurrentPosition() < b.this.f13348h.getDuration()) {
                b.this.f13349i.setProgress((int) ((b.this.f13348h.getCurrentPosition() * b.this.f13349i.getMax()) / b.this.f13348h.getDuration()));
                int currentPosition = (b.this.f13348h.getCurrentPosition() * 100) / b.this.f13348h.getDuration();
                if (!b.this.f13354n) {
                    NativeVideoAdSuggestion unused = b.this.f13347g;
                }
            }
            if (b.this.f13353m) {
                return;
            }
            b.this.f13351k.postDelayed(this, 400L);
        }
    }

    public b(Context context, NativeVideoAdSuggestion nativeVideoAdSuggestion) {
        super(context, android.R.style.Theme.Black.NoTitleBar.Fullscreen);
        this.f13353m = false;
        this.f13354n = false;
        this.f13355o = false;
        this.f13347g = nativeVideoAdSuggestion;
    }

    private void b() {
        this.f13351k = new Handler(Looper.getMainLooper());
    }

    private void e() {
        DonutProgress donutProgress = this.f13349i;
        if (donutProgress != null) {
            donutProgress.setProgress(0);
        }
        Handler handler = this.f13351k;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f13351k.postDelayed(new g(), 400L);
        }
    }

    private void g() {
        ImageView imageView;
        int i8;
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        relativeLayout.setBackgroundColor(-16777216);
        RelativeLayout relativeLayout2 = new RelativeLayout(getContext());
        this.f13352l = relativeLayout2;
        relativeLayout2.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f13352l.setVisibility(4);
        DilatingDotsProgressBar dilatingDotsProgressBar = new DilatingDotsProgressBar(getContext(), null, 0, new DilatingDotsProgressBar.f(null, null, null, null, null, Float.valueOf(h.a(getContext().getResources(), 8.0f)), null, null, null, null, null, null, null, null));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        dilatingDotsProgressBar.setPadding((int) h.a(getContext().getResources(), 8.0f), (int) h.a(getContext().getResources(), 8.0f), (int) h.a(getContext().getResources(), 8.0f), (int) h.a(getContext().getResources(), 8.0f));
        layoutParams.addRule(13);
        dilatingDotsProgressBar.setLayoutParams(layoutParams);
        this.f13348h = new ir.tapsell.sdk.advertiser.views.b(getContext());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(13);
        this.f13348h.setLayoutParams(layoutParams2);
        this.f13348h.setVisibility(0);
        this.f13352l.addView(this.f13348h);
        this.f13352l.addView(dilatingDotsProgressBar);
        dilatingDotsProgressBar.showNow();
        this.f13348h.setOnInfoListener(new a(dilatingDotsProgressBar));
        DonutProgress donutProgress = new DonutProgress(getContext(), null, 0, new DonutProgress.a(0, null, 0, -1, Float.valueOf(h.b(getContext().getResources(), 2.0f)), Float.valueOf(h.b(getContext().getResources(), 2.0f)), Float.valueOf(h.c(getContext().getResources(), 12.0f)), -1, null, null, Integer.valueOf(Color.rgb(35, 31, 32))));
        this.f13349i = donutProgress;
        donutProgress.setProgress(0);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) h.a(getContext().getResources(), 34.0f), (int) h.a(getContext().getResources(), 34.0f));
        layoutParams3.setMargins((int) h.a(getContext().getResources(), 10.0f), (int) h.a(getContext().getResources(), 10.0f), (int) h.a(getContext().getResources(), 10.0f), (int) h.a(getContext().getResources(), 10.0f));
        layoutParams3.addRule(12);
        layoutParams3.addRule(9);
        this.f13349i.setLayoutParams(layoutParams3);
        this.f13352l.addView(this.f13349i);
        this.f13350j = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams((int) h.a(getContext().getResources(), 34.0f), (int) h.a(getContext().getResources(), 34.0f));
        layoutParams4.addRule(11);
        layoutParams4.addRule(10);
        layoutParams4.setMargins((int) h.a(getContext().getResources(), 12.0f), (int) h.a(getContext().getResources(), 12.0f), (int) h.a(getContext().getResources(), 12.0f), (int) h.a(getContext().getResources(), 12.0f));
        this.f13350j.setLayoutParams(layoutParams4);
        this.f13350j.setPadding(0, 0, 0, 0);
        this.f13350j.setScaleType(ImageView.ScaleType.FIT_XY);
        AudioManager audioManager = (AudioManager) getContext().getSystemService("audio");
        if (audioManager == null) {
            return;
        }
        int ringerMode = audioManager.getRingerMode();
        if (ringerMode != 0 && ringerMode != 1) {
            if (ringerMode == 2) {
                imageView = this.f13350j;
                i8 = R.drawable.ic_sound_on;
            }
            this.f13352l.addView(this.f13350j);
            ImageView imageView2 = new ImageView(getContext());
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams((int) h.a(getContext().getResources(), 34.0f), (int) h.a(getContext().getResources(), 34.0f));
            layoutParams5.addRule(9);
            layoutParams5.addRule(10);
            layoutParams5.setMargins((int) h.a(getContext().getResources(), 8.0f), (int) h.a(getContext().getResources(), 8.0f), (int) h.a(getContext().getResources(), 8.0f), (int) h.a(getContext().getResources(), 8.0f));
            imageView2.setLayoutParams(layoutParams5);
            imageView2.setPadding(0, 0, 0, 0);
            imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            ir.tapsell.sdk.nativeads.a.h(imageView2, ir.tapsell.sdk.utils.g.e(), null, true);
            imageView2.setBackgroundColor(0);
            imageView2.setVisibility(0);
            this.f13352l.addView(imageView2);
            relativeLayout.addView(this.f13352l);
            setContentView(relativeLayout);
        }
        imageView = this.f13350j;
        i8 = R.drawable.ic_sound_off;
        imageView.setImageResource(i8);
        this.f13352l.addView(this.f13350j);
        ImageView imageView22 = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams52 = new RelativeLayout.LayoutParams((int) h.a(getContext().getResources(), 34.0f), (int) h.a(getContext().getResources(), 34.0f));
        layoutParams52.addRule(9);
        layoutParams52.addRule(10);
        layoutParams52.setMargins((int) h.a(getContext().getResources(), 8.0f), (int) h.a(getContext().getResources(), 8.0f), (int) h.a(getContext().getResources(), 8.0f), (int) h.a(getContext().getResources(), 8.0f));
        imageView22.setLayoutParams(layoutParams52);
        imageView22.setPadding(0, 0, 0, 0);
        imageView22.setScaleType(ImageView.ScaleType.FIT_XY);
        ir.tapsell.sdk.nativeads.a.h(imageView22, ir.tapsell.sdk.utils.g.e(), null, true);
        imageView22.setBackgroundColor(0);
        imageView22.setVisibility(0);
        this.f13352l.addView(imageView22);
        relativeLayout.addView(this.f13352l);
        setContentView(relativeLayout);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void l() throws IllegalStateException, SecurityException {
        e();
        ir.tapsell.sdk.advertiser.views.b bVar = this.f13348h;
        if (bVar == null || this.f13347g == null) {
            dismiss();
            return;
        }
        bVar.setMuteListener(new C0156b());
        this.f13350j.setOnClickListener(new c());
        this.f13348h.setOnPreparedListener(new d());
        this.f13348h.setVideoURI(Uri.parse(((NativeVideoCreativeWrapper) this.f13347g.getCreative()).getVideoUrl()));
        this.f13348h.setOnCompletionListener(new e());
        this.f13348h.setOnErrorListener(new f());
    }

    public void h() {
        ir.tapsell.sdk.advertiser.views.b bVar = this.f13348h;
        if (bVar != null) {
            try {
                bVar.pause();
            } catch (Exception e8) {
                b6.b.p(e8.getMessage());
            }
        }
    }

    public void k() {
        if (this.f13355o) {
            try {
                this.f13348h.start();
                this.f13348h.N();
                this.f13348h.setOnPreparedListener(null);
                this.f13352l.setVisibility(0);
            } catch (Exception e8) {
                b6.b.p(e8.getMessage());
            }
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) throws IllegalStateException, SecurityException {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setCanceledOnTouchOutside(true);
        g();
        b();
        l();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i8, KeyEvent keyEvent) {
        ir.tapsell.sdk.advertiser.views.b bVar;
        if (i8 == 24 && (bVar = this.f13348h) != null && bVar.K()) {
            this.f13348h.M();
        }
        return super.onKeyDown(i8, keyEvent);
    }
}

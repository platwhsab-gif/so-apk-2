package ir.tapsell.sdk.advertiser;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Vibrator;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;
import ir.tapsell.sdk.R;
import ir.tapsell.sdk.TapsellAd;
import ir.tapsell.sdk.advertiser.views.DilatingDotsProgressBar;
import ir.tapsell.sdk.advertiser.views.DonutProgress;
import ir.tapsell.sdk.advertiser.views.b;
import ir.tapsell.sdk.models.responseModels.subModels.VibrationPattern;
import ir.tapsell.sdk.models.wrappers.DirectCreativeWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class b {

    /* renamed from: e, reason: collision with root package name */
    private DonutProgress f13056e;

    /* renamed from: i, reason: collision with root package name */
    private Handler f13060i;

    /* renamed from: j, reason: collision with root package name */
    private Vibrator f13061j;

    /* renamed from: a, reason: collision with root package name */
    private ir.tapsell.sdk.advertiser.views.b f13052a = null;

    /* renamed from: b, reason: collision with root package name */
    private String f13053b = null;

    /* renamed from: c, reason: collision with root package name */
    private ImageView f13054c = null;

    /* renamed from: d, reason: collision with root package name */
    private ImageView f13055d = null;

    /* renamed from: f, reason: collision with root package name */
    private RelativeLayout f13057f = null;

    /* renamed from: g, reason: collision with root package name */
    private v5.c f13058g = new v5.c();

    /* renamed from: h, reason: collision with root package name */
    private v5.d f13059h = new v5.d();

    /* renamed from: k, reason: collision with root package name */
    private ir.tapsell.sdk.advertiser.d f13062k = new ir.tapsell.sdk.advertiser.d();

    class a implements MediaPlayer.OnInfoListener {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ DilatingDotsProgressBar f13063g;

        a(DilatingDotsProgressBar dilatingDotsProgressBar) {
            this.f13063g = dilatingDotsProgressBar;
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i8, int i9) {
            if (3 == i8) {
                this.f13063g.hideNow();
            }
            if (701 == i8) {
                this.f13063g.showNow();
            }
            if (702 != i8) {
                return false;
            }
            this.f13063g.hideNow();
            return false;
        }
    }

    /* renamed from: ir.tapsell.sdk.advertiser.b$b, reason: collision with other inner class name */
    class RunnableC0145b implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ List f13065g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ TapsellAd f13066h;

        RunnableC0145b(List list, TapsellAd tapsellAd) {
            this.f13065g = list;
            this.f13066h = tapsellAd;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.m(this.f13065g, this.f13066h);
            if (b.this.f13058g.o()) {
                return;
            }
            b.this.f13060i.postDelayed(this, 400L);
        }
    }

    class c implements MediaPlayer.OnSeekCompleteListener {
        c() {
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) throws IllegalStateException {
            b.this.f13052a.start();
        }
    }

    class d implements MediaPlayer.OnPreparedListener {
        d() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
            b.this.G();
        }
    }

    class e implements b.InterfaceC0148b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ TapsellAd f13070a;

        e(TapsellAd tapsellAd) {
            this.f13070a = tapsellAd;
        }

        @Override // ir.tapsell.sdk.advertiser.views.b.InterfaceC0148b
        public void a() {
            b.this.s(this.f13070a);
        }

        @Override // ir.tapsell.sdk.advertiser.views.b.InterfaceC0148b
        public void b() {
            b.this.y(this.f13070a);
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b.this.L();
        }
    }

    class g implements View.OnClickListener {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ ir.tapsell.sdk.advertiser.c f13073g;

        g(ir.tapsell.sdk.advertiser.c cVar) {
            this.f13073g = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f13073g.a();
        }
    }

    class h implements DialogInterface.OnCancelListener {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ DialogInterface.OnClickListener f13075g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ ir.tapsell.sdk.advertiser.e f13076h;

        h(DialogInterface.OnClickListener onClickListener, ir.tapsell.sdk.advertiser.e eVar) {
            this.f13075g = onClickListener;
            this.f13076h = eVar;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            this.f13075g.onClick(this.f13076h, -2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        ir.tapsell.sdk.advertiser.views.b bVar = this.f13052a;
        if (bVar != null) {
            if (bVar.K()) {
                this.f13052a.M();
            } else {
                this.f13052a.L();
            }
        }
    }

    private void c(int i8) {
        this.f13056e.setProgress((int) ((this.f13052a.getCurrentPosition() * this.f13056e.getMax()) / i8));
    }

    @SuppressLint({"MissingPermission"})
    private void e(int i8, List<VibrationPattern> list) {
        if (this.f13061j != null) {
            Iterator<VibrationPattern> it = list.iterator();
            while (it.hasNext()) {
                VibrationPattern next = it.next();
                if (i8 >= next.getVibrationStartMomentInSeconds() && next.getPattern() != null) {
                    long[] jArr = new long[next.getPattern().size()];
                    for (int i9 = 0; i9 < next.getPattern().size(); i9++) {
                        if (next.getPattern().get(i9) != null) {
                            jArr[i9] = next.getPattern().get(i9).longValue();
                        } else {
                            jArr[i9] = 0;
                        }
                    }
                    this.f13061j.vibrate(jArr, -1);
                    it.remove();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(List<VibrationPattern> list, TapsellAd tapsellAd) {
        int duration;
        if (N() && (duration = this.f13052a.getDuration()) != 0) {
            c(duration);
            int currentPosition = (this.f13052a.getCurrentPosition() * 100) / duration;
            e((currentPosition * duration) / 100000, list);
            this.f13062k.b(currentPosition, tapsellAd, duration);
            if (this.f13058g.q() || tapsellAd == null || tapsellAd.getAd() == null) {
                return;
            }
            this.f13058g.i(Integer.valueOf(this.f13052a.getCurrentPosition() / 1000));
            this.f13058g.d(Integer.valueOf(currentPosition));
            d(currentPosition, tapsellAd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void s(TapsellAd tapsellAd) {
        this.f13054c.setImageResource(R.drawable.ic_sound_off);
        if (tapsellAd == null || tapsellAd.getAd() == null || tapsellAd.getAd().getCreative() == 0 || ((DirectCreativeWrapper) tapsellAd.getAd().getCreative()).getVastTrackingData() == null) {
            return;
        }
        this.f13062k.j(((DirectCreativeWrapper) tapsellAd.getAd().getCreative()).getVastTrackingData().getMuteTrackerUrls());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void y(TapsellAd tapsellAd) {
        this.f13054c.setImageResource(R.drawable.ic_sound_on);
        if (tapsellAd == null || tapsellAd.getAd() == null || tapsellAd.getAd().getCreative() == 0 || ((DirectCreativeWrapper) tapsellAd.getAd().getCreative()).getVastTrackingData() == null) {
            return;
        }
        this.f13062k.o(((DirectCreativeWrapper) tapsellAd.getAd().getCreative()).getVastTrackingData().getUnmuteTrackerUrls());
    }

    public v5.c A() {
        return this.f13058g;
    }

    public void B(Context context) {
        ImageView imageView;
        int i8;
        x(context);
        DilatingDotsProgressBar dilatingDotsProgressBar = new DilatingDotsProgressBar(context, null, 0, new DilatingDotsProgressBar.f(null, null, null, null, null, Float.valueOf(ir.tapsell.sdk.utils.h.a(context.getResources(), 8.0f)), null, null, null, null, null, null, null, null));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        dilatingDotsProgressBar.setPadding((int) ir.tapsell.sdk.utils.h.a(context.getResources(), 8.0f), (int) ir.tapsell.sdk.utils.h.a(context.getResources(), 8.0f), (int) ir.tapsell.sdk.utils.h.a(context.getResources(), 8.0f), (int) ir.tapsell.sdk.utils.h.a(context.getResources(), 8.0f));
        layoutParams.addRule(13);
        dilatingDotsProgressBar.setLayoutParams(layoutParams);
        this.f13052a = new ir.tapsell.sdk.advertiser.views.b(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(13);
        this.f13052a.setLayoutParams(layoutParams2);
        this.f13052a.setVisibility(0);
        this.f13057f.addView(this.f13052a);
        this.f13057f.addView(dilatingDotsProgressBar);
        dilatingDotsProgressBar.showNow();
        this.f13052a.setOnInfoListener(new a(dilatingDotsProgressBar));
        q(context);
        this.f13056e.setProgress(0);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) ir.tapsell.sdk.utils.h.a(context.getResources(), 34.0f), (int) ir.tapsell.sdk.utils.h.a(context.getResources(), 34.0f));
        layoutParams3.setMargins((int) ir.tapsell.sdk.utils.h.a(context.getResources(), 10.0f), (int) ir.tapsell.sdk.utils.h.a(context.getResources(), 10.0f), (int) ir.tapsell.sdk.utils.h.a(context.getResources(), 10.0f), (int) ir.tapsell.sdk.utils.h.a(context.getResources(), 10.0f));
        layoutParams3.addRule(12);
        layoutParams3.addRule(9);
        this.f13056e.setLayoutParams(layoutParams3);
        this.f13057f.addView(this.f13056e);
        this.f13054c = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams((int) ir.tapsell.sdk.utils.h.a(context.getResources(), 34.0f), (int) ir.tapsell.sdk.utils.h.a(context.getResources(), 34.0f));
        layoutParams4.addRule(11);
        layoutParams4.addRule(10);
        layoutParams4.setMargins((int) ir.tapsell.sdk.utils.h.a(context.getResources(), 12.0f), (int) ir.tapsell.sdk.utils.h.a(context.getResources(), 12.0f), (int) ir.tapsell.sdk.utils.h.a(context.getResources(), 12.0f), (int) ir.tapsell.sdk.utils.h.a(context.getResources(), 12.0f));
        this.f13054c.setLayoutParams(layoutParams4);
        this.f13054c.setPadding(0, 0, 0, 0);
        this.f13054c.setScaleType(ImageView.ScaleType.FIT_XY);
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            return;
        }
        int ringerMode = audioManager.getRingerMode();
        if (ringerMode != 0 && ringerMode != 1) {
            if (ringerMode == 2) {
                imageView = this.f13054c;
                i8 = R.drawable.ic_sound_on;
            }
            this.f13057f.addView(this.f13054c);
            this.f13055d = new ImageView(context);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams((int) ir.tapsell.sdk.utils.h.a(context.getResources(), 34.0f), (int) ir.tapsell.sdk.utils.h.a(context.getResources(), 34.0f));
            layoutParams5.addRule(11);
            layoutParams5.addRule(12);
            layoutParams5.setMargins((int) ir.tapsell.sdk.utils.h.a(context.getResources(), 12.0f), (int) ir.tapsell.sdk.utils.h.a(context.getResources(), 12.0f), (int) ir.tapsell.sdk.utils.h.a(context.getResources(), 12.0f), (int) ir.tapsell.sdk.utils.h.a(context.getResources(), 12.0f));
            this.f13055d.setLayoutParams(layoutParams5);
            this.f13055d.setPadding(0, 0, 0, 0);
            this.f13055d.setScaleType(ImageView.ScaleType.FIT_XY);
            this.f13055d.setImageResource(R.drawable.ic_skip);
            this.f13055d.setBackgroundColor(0);
            this.f13055d.setVisibility(8);
            this.f13057f.addView(this.f13055d);
            ImageView imageView2 = new ImageView(context);
            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams((int) ir.tapsell.sdk.utils.h.a(context.getResources(), 34.0f), (int) ir.tapsell.sdk.utils.h.a(context.getResources(), 34.0f));
            layoutParams6.addRule(9);
            layoutParams6.addRule(10);
            layoutParams6.setMargins((int) ir.tapsell.sdk.utils.h.a(context.getResources(), 8.0f), (int) ir.tapsell.sdk.utils.h.a(context.getResources(), 8.0f), (int) ir.tapsell.sdk.utils.h.a(context.getResources(), 8.0f), (int) ir.tapsell.sdk.utils.h.a(context.getResources(), 8.0f));
            imageView2.setLayoutParams(layoutParams6);
            imageView2.setPadding(0, 0, 0, 0);
            imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            ir.tapsell.sdk.nativeads.a.h(imageView2, ir.tapsell.sdk.utils.g.e(), null, false);
            imageView2.setBackgroundColor(0);
            imageView2.setVisibility(0);
            this.f13057f.addView(imageView2);
            E();
        }
        imageView = this.f13054c;
        i8 = R.drawable.ic_sound_off;
        imageView.setImageResource(i8);
        this.f13057f.addView(this.f13054c);
        this.f13055d = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams52 = new RelativeLayout.LayoutParams((int) ir.tapsell.sdk.utils.h.a(context.getResources(), 34.0f), (int) ir.tapsell.sdk.utils.h.a(context.getResources(), 34.0f));
        layoutParams52.addRule(11);
        layoutParams52.addRule(12);
        layoutParams52.setMargins((int) ir.tapsell.sdk.utils.h.a(context.getResources(), 12.0f), (int) ir.tapsell.sdk.utils.h.a(context.getResources(), 12.0f), (int) ir.tapsell.sdk.utils.h.a(context.getResources(), 12.0f), (int) ir.tapsell.sdk.utils.h.a(context.getResources(), 12.0f));
        this.f13055d.setLayoutParams(layoutParams52);
        this.f13055d.setPadding(0, 0, 0, 0);
        this.f13055d.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f13055d.setImageResource(R.drawable.ic_skip);
        this.f13055d.setBackgroundColor(0);
        this.f13055d.setVisibility(8);
        this.f13057f.addView(this.f13055d);
        ImageView imageView22 = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams62 = new RelativeLayout.LayoutParams((int) ir.tapsell.sdk.utils.h.a(context.getResources(), 34.0f), (int) ir.tapsell.sdk.utils.h.a(context.getResources(), 34.0f));
        layoutParams62.addRule(9);
        layoutParams62.addRule(10);
        layoutParams62.setMargins((int) ir.tapsell.sdk.utils.h.a(context.getResources(), 8.0f), (int) ir.tapsell.sdk.utils.h.a(context.getResources(), 8.0f), (int) ir.tapsell.sdk.utils.h.a(context.getResources(), 8.0f), (int) ir.tapsell.sdk.utils.h.a(context.getResources(), 8.0f));
        imageView22.setLayoutParams(layoutParams62);
        imageView22.setPadding(0, 0, 0, 0);
        imageView22.setScaleType(ImageView.ScaleType.FIT_XY);
        ir.tapsell.sdk.nativeads.a.h(imageView22, ir.tapsell.sdk.utils.g.e(), null, false);
        imageView22.setBackgroundColor(0);
        imageView22.setVisibility(0);
        this.f13057f.addView(imageView22);
        E();
    }

    public ir.tapsell.sdk.advertiser.views.b D() {
        return this.f13052a;
    }

    protected void E() {
        this.f13060i = new Handler(Looper.getMainLooper());
    }

    public boolean F() {
        ir.tapsell.sdk.advertiser.views.b bVar = this.f13052a;
        return bVar != null && bVar.isPlaying();
    }

    public void G() throws IllegalStateException {
        this.f13058g.l(Integer.valueOf(this.f13052a.getDuration() / 1000));
        this.f13052a.start();
        this.f13052a.N();
        this.f13052a.setOnPreparedListener(null);
    }

    public void H() {
        try {
            this.f13052a.setOnPreparedListener(new d());
            this.f13052a.r();
        } catch (Throwable th) {
            b6.a.a(th);
        }
    }

    public void I() throws IllegalStateException {
        if (this.f13058g.p()) {
            this.f13058g.j(false);
            if (this.f13052a == null || this.f13058g.n() <= 0) {
                return;
            }
            this.f13052a.e(this.f13058g.n(), new c());
        }
    }

    public void J() throws IllegalStateException {
        this.f13052a.start();
    }

    public void K() {
        this.f13052a.v();
    }

    public void M() {
        ir.tapsell.sdk.advertiser.views.b bVar = this.f13052a;
        if (bVar == null || !bVar.K()) {
            return;
        }
        this.f13052a.M();
    }

    public boolean N() {
        return this.f13052a.isPlaying() && this.f13052a.getDuration() != 0 && this.f13052a.getCurrentPosition() < this.f13052a.getDuration();
    }

    public void b() {
        Handler handler = this.f13060i;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f13060i = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void d(int i8, TapsellAd tapsellAd) {
        ir.tapsell.sdk.advertiser.views.b bVar;
        if (this.f13055d.getVisibility() == 0 || tapsellAd.getAd().getCreative() == 0 || ((DirectCreativeWrapper) tapsellAd.getAd().getCreative()).getSkipStartPercentage() == null || ((DirectCreativeWrapper) tapsellAd.getAd().getCreative()).getSkipStartPercentage().getSkipStartPercentage() == null || (bVar = this.f13052a) == null || !bVar.isPlaying() || ((DirectCreativeWrapper) tapsellAd.getAd().getCreative()).getSkipStartPercentage().getSkipStartPercentage().intValue() > i8) {
            return;
        }
        this.f13055d.setVisibility(0);
    }

    public void f(Context context) {
        ir.tapsell.sdk.advertiser.views.b bVar = this.f13052a;
        if (bVar == null || !bVar.isPlaying() || this.f13059h.j() == null) {
            return;
        }
        Toast.makeText(context, this.f13059h.j(), 0).show();
    }

    protected void g(DialogInterface.OnClickListener onClickListener, Context context) {
        ir.tapsell.sdk.advertiser.e eVar = new ir.tapsell.sdk.advertiser.e(context, this.f13059h.d(), this.f13059h.e(), this.f13059h.i(), -1, this.f13059h.h(), this.f13059h.g(), -1, this.f13059h.f(), onClickListener, this.f13059h.a());
        eVar.setOnCancelListener(new h(onClickListener, eVar));
        eVar.show();
    }

    public void h(Bundle bundle) {
        this.f13058g.c(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void i(TapsellAd tapsellAd) {
        DonutProgress donutProgress = this.f13056e;
        if (donutProgress != null) {
            donutProgress.setProgress(0);
        }
        Handler handler = this.f13060i;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            List<VibrationPattern> vibrationPatterns = ((DirectCreativeWrapper) tapsellAd.getAd().getCreative()).getVibrationPatterns();
            this.f13060i.postDelayed(new RunnableC0145b(vibrationPatterns == null ? new ArrayList() : new ArrayList(vibrationPatterns), tapsellAd), 400L);
        }
    }

    public void j(TapsellAd tapsellAd, ir.tapsell.sdk.advertiser.c cVar) {
        this.f13052a.setMuteListener(new e(tapsellAd));
        this.f13054c.setOnClickListener(new f());
        this.f13055d.setOnClickListener(new g(cVar));
    }

    public void n(boolean z8) throws IllegalStateException {
        ir.tapsell.sdk.advertiser.views.b bVar = this.f13052a;
        if (bVar == null || !bVar.isPlaying()) {
            return;
        }
        this.f13052a.pause();
        if (z8) {
            this.f13058g.b(this.f13052a.getCurrentPosition());
            this.f13058g.j(true);
        }
    }

    public RelativeLayout p() {
        return this.f13057f;
    }

    public void q(Context context) {
        this.f13056e = new DonutProgress(context, null, 0, new DonutProgress.a(0, null, 0, -1, Float.valueOf(ir.tapsell.sdk.utils.h.b(context.getResources(), 2.0f)), Float.valueOf(ir.tapsell.sdk.utils.h.b(context.getResources(), 2.0f)), Float.valueOf(ir.tapsell.sdk.utils.h.c(context.getResources(), 12.0f)), -1, null, null, Integer.valueOf(Color.parseColor("#1A000000"))));
    }

    public void r(Bundle bundle) {
        this.f13059h.b(bundle);
    }

    public Bundle u(Bundle bundle) {
        return this.f13058g.g(bundle);
    }

    public ir.tapsell.sdk.advertiser.d v() {
        return this.f13062k;
    }

    public void x(Context context) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        this.f13057f = relativeLayout;
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f13057f.setVisibility(4);
    }

    public Bundle z(Bundle bundle) {
        return this.f13059h.c(bundle);
    }
}

package ir.tapsell.sdk.nativeads;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import ir.tapsell.sdk.R;
import ir.tapsell.sdk.models.responseModels.subModels.KeyValuePair;
import ir.tapsell.sdk.models.responseModels.subModels.VastTrackingData;
import ir.tapsell.sdk.models.tapsellModel.TapsellNativeVideoAdModel;
import ir.tapsell.sdk.models.wrappers.NativeVideoCreativeWrapper;
import ir.tapsell.sdk.nativeads.views.videoplayer.TapsellNativeVideoPlayer;
import ir.tapsell.sdk.nativeads.views.videoplayer.VideoContainer;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private final Context f13366a;

    /* renamed from: b, reason: collision with root package name */
    private final int f13367b = Resources.getSystem().getDisplayMetrics().widthPixels;

    /* renamed from: c, reason: collision with root package name */
    private final Drawable f13368c;

    /* renamed from: d, reason: collision with root package name */
    private final Drawable f13369d;

    /* renamed from: e, reason: collision with root package name */
    private final Drawable f13370e;

    /* renamed from: f, reason: collision with root package name */
    private final Drawable f13371f;

    /* renamed from: g, reason: collision with root package name */
    private final Drawable f13372g;

    /* renamed from: h, reason: collision with root package name */
    private final Drawable f13373h;

    /* renamed from: i, reason: collision with root package name */
    private TextView f13374i;

    /* renamed from: j, reason: collision with root package name */
    private ImageView f13375j;

    /* renamed from: k, reason: collision with root package name */
    private ImageView f13376k;

    /* renamed from: l, reason: collision with root package name */
    private ImageView f13377l;

    /* renamed from: m, reason: collision with root package name */
    private ImageView f13378m;

    /* renamed from: n, reason: collision with root package name */
    private View f13379n;

    /* renamed from: o, reason: collision with root package name */
    private TapsellNativeVideoPlayer f13380o;

    /* renamed from: p, reason: collision with root package name */
    private TapsellNativeVideoAdModel f13381p;

    class a implements AudioManager.OnAudioFocusChangeListener {
        a() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i8) throws IllegalStateException {
            if (i8 == -2 || i8 == -1) {
                d.this.H();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d.this.a();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d.this.m(!r2.f13380o.isMuted());
        }
    }

    /* renamed from: ir.tapsell.sdk.nativeads.d$d, reason: collision with other inner class name */
    class C0157d implements ir.tapsell.sdk.nativeads.views.videoplayer.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ TapsellNativeVideoAdProgressListener f13385a;

        C0157d(TapsellNativeVideoAdProgressListener tapsellNativeVideoAdProgressListener) {
            this.f13385a = tapsellNativeVideoAdProgressListener;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // ir.tapsell.sdk.nativeads.views.videoplayer.c
        public void a(int i8, int i9) throws NumberFormatException {
            int iN = d.this.n();
            TapsellNativeVideoAdProgressListener tapsellNativeVideoAdProgressListener = this.f13385a;
            if (tapsellNativeVideoAdProgressListener != null) {
                tapsellNativeVideoAdProgressListener.onNativeAdProgress(d.this.f13381p.getAdSuggestion().getSuggestionId().toString(), iN);
            }
            if (d.this.f13380o.isPlaying()) {
                d.this.f13381p.setCurrentPercentage(iN);
                if (d.this.f13381p.getAdSuggestion() == null || d.this.f13381p.getAdSuggestion().getCreative() == 0 || ((NativeVideoCreativeWrapper) d.this.f13381p.getAdSuggestion().getCreative()).getVastTrackingData() == null) {
                    return;
                }
                VastTrackingData vastTrackingData = ((NativeVideoCreativeWrapper) d.this.f13381p.getAdSuggestion().getCreative()).getVastTrackingData();
                if (iN >= 0 && !vastTrackingData.isStartTrackerReported() && vastTrackingData.getStartTrackerUrls() != null && vastTrackingData.getStartTrackerUrls().size() > 0) {
                    d.this.C(vastTrackingData.getStartTrackerUrls());
                    ((NativeVideoCreativeWrapper) d.this.f13381p.getAdSuggestion().getCreative()).getVastTrackingData().setStartTrackerReported(true);
                }
                if (iN >= 25 && !vastTrackingData.isFirstQuartileTrackerReported() && vastTrackingData.getFirstQuartileTrackerUrls() != null && vastTrackingData.getFirstQuartileTrackerUrls().size() > 0) {
                    d.this.r(vastTrackingData.getFirstQuartileTrackerUrls());
                    ((NativeVideoCreativeWrapper) d.this.f13381p.getAdSuggestion().getCreative()).getVastTrackingData().setFirstQuartileTrackerReported(true);
                }
                if (iN >= 50 && !vastTrackingData.isMidpointTrackerReported() && vastTrackingData.getMidpointTrackerUrls() != null && vastTrackingData.getMidpointTrackerUrls().size() > 0) {
                    d.this.u(vastTrackingData.getMidpointTrackerUrls());
                    ((NativeVideoCreativeWrapper) d.this.f13381p.getAdSuggestion().getCreative()).getVastTrackingData().setMidpointTrackerReported(true);
                }
                if (iN >= 75 && !vastTrackingData.isThirdQuartileTrackerReported() && vastTrackingData.getThirdQuartileTrackerUrls() != null && vastTrackingData.getThirdQuartileTrackerUrls().size() > 0) {
                    d.this.E(vastTrackingData.getThirdQuartileTrackerUrls());
                    ((NativeVideoCreativeWrapper) d.this.f13381p.getAdSuggestion().getCreative()).getVastTrackingData().setThirdQuartileTrackerReported(true);
                }
                if (vastTrackingData.getProgressTrackingUrls() == null || vastTrackingData.getProgressTrackingUrls().size() <= 0) {
                    return;
                }
                Iterator<KeyValuePair<String, String>> it = vastTrackingData.getProgressTrackingUrls().iterator();
                while (it.hasNext()) {
                    KeyValuePair<String, String> next = it.next();
                    if (next != null && next.getFirst() != null) {
                        if (next.getFirst().matches("[0-9]{2}:[0-9]{2}:[0-9]{2}.[0-9]{3}")) {
                            String[] strArrSplit = next.getFirst().split("\\.");
                            String[] strArrSplit2 = strArrSplit[0].split(":");
                            int i10 = Integer.parseInt(strArrSplit[1]);
                            int i11 = Integer.parseInt(strArrSplit2[0]);
                            if (i8 > i10 + (Integer.parseInt(strArrSplit2[2]) * 1000) + (Integer.parseInt(strArrSplit2[1]) * 60000) + (i11 * 3600000)) {
                                d.this.k(next.getSecond());
                                it.remove();
                            }
                        } else if (next.getFirst().matches("[0-9]{2}:[0-9]{2}:[0-9]{2}")) {
                            String[] strArrSplit3 = next.getFirst().split(":");
                            int i12 = Integer.parseInt(strArrSplit3[0]);
                            if (i8 > (Integer.parseInt(strArrSplit3[2]) * 1000) + (Integer.parseInt(strArrSplit3[1]) * 60000) + (i12 * 3600000)) {
                                d.this.k(next.getSecond());
                                it.remove();
                            }
                        } else if (next.getFirst().matches("[0-9]+%") && iN >= Integer.parseInt(next.getFirst().replace("%", ""))) {
                            d.this.k(next.getSecond());
                            it.remove();
                        }
                    }
                }
            }
        }
    }

    class e implements ir.tapsell.sdk.nativeads.views.videoplayer.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ TapsellNativeVideoAdCompletionListener f13387a;

        e(TapsellNativeVideoAdCompletionListener tapsellNativeVideoAdCompletionListener) {
            this.f13387a = tapsellNativeVideoAdCompletionListener;
        }

        @Override // ir.tapsell.sdk.nativeads.views.videoplayer.b
        public void a(TapsellNativeVideoPlayer tapsellNativeVideoPlayer, Exception exc) {
        }

        @Override // ir.tapsell.sdk.nativeads.views.videoplayer.b
        public void b(TapsellNativeVideoPlayer tapsellNativeVideoPlayer, int i8) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // ir.tapsell.sdk.nativeads.views.videoplayer.b
        public void c(TapsellNativeVideoPlayer tapsellNativeVideoPlayer) throws IllegalStateException {
            if (tapsellNativeVideoPlayer.isPrepared()) {
                if (d.this.D()) {
                    d.this.H();
                    return;
                }
                d.this.I();
                if (d.this.f13381p == null || d.this.f13381p.getAdSuggestion() == null || d.this.f13381p.getAdSuggestion().getCreative() == 0 || ((NativeVideoCreativeWrapper) d.this.f13381p.getAdSuggestion().getCreative()).getVastTrackingData() == null) {
                    return;
                }
                VastTrackingData vastTrackingData = ((NativeVideoCreativeWrapper) d.this.f13381p.getAdSuggestion().getCreative()).getVastTrackingData();
                if (vastTrackingData.getReplayTrackerUrls() == null || vastTrackingData.getReplayTrackerUrls().size() <= 0) {
                    return;
                }
                d.this.z(vastTrackingData.getReplayTrackerUrls());
            }
        }

        @Override // ir.tapsell.sdk.nativeads.views.videoplayer.b
        public void d(TapsellNativeVideoPlayer tapsellNativeVideoPlayer) {
            if (tapsellNativeVideoPlayer.hasPlayer()) {
                d.this.f13381p.setVideoDuration(Integer.valueOf(tapsellNativeVideoPlayer.getDuration()));
                d.this.d(g.PLAYING);
            }
        }

        @Override // ir.tapsell.sdk.nativeads.views.videoplayer.b
        public void e(TapsellNativeVideoPlayer tapsellNativeVideoPlayer) {
            if (!d.this.f13381p.isVideoStarted() || d.this.f13381p.getVideoDuration() == null || d.this.f13381p.getVideoDuration().intValue() <= 0 || d.this.f13381p.getCurrentPercentage() <= 90) {
                return;
            }
            d.this.d(g.REPLAY);
            d.this.f13381p.setPaused(false);
            d.this.f13381p.setShownOnce(true);
            d.this.G();
            TapsellNativeVideoAdCompletionListener tapsellNativeVideoAdCompletionListener = this.f13387a;
            if (tapsellNativeVideoAdCompletionListener != null) {
                tapsellNativeVideoAdCompletionListener.onAdShowFinished(d.this.f13381p.getAdSuggestion().getSuggestionId().toString());
            }
        }

        @Override // ir.tapsell.sdk.nativeads.views.videoplayer.b
        public void f(TapsellNativeVideoPlayer tapsellNativeVideoPlayer) {
            d.this.d(g.PAUSED);
            d.this.f13381p.setVideoDuration(Integer.valueOf(tapsellNativeVideoPlayer.getDuration()));
        }

        @Override // ir.tapsell.sdk.nativeads.views.videoplayer.b
        public void g(TapsellNativeVideoPlayer tapsellNativeVideoPlayer) {
            d.this.d(g.PAUSED);
        }

        @Override // ir.tapsell.sdk.nativeads.views.videoplayer.b
        public void h(TapsellNativeVideoPlayer tapsellNativeVideoPlayer) {
            d.this.d(g.LOADING);
        }
    }

    static /* synthetic */ class f {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13389a;

        static {
            int[] iArr = new int[g.values().length];
            f13389a = iArr;
            try {
                iArr[g.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13389a[g.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13389a[g.PAUSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13389a[g.REPLAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13389a[g.PLAYING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13389a[g.MUTED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13389a[g.UNMUTED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private enum g {
        LOADING,
        PAUSED,
        PLAYING,
        MUTED,
        UNMUTED,
        ERROR,
        REPLAY
    }

    public d(Context context, TapsellNativeVideoAdModel tapsellNativeVideoAdModel, TapsellNativeVideoIconSet tapsellNativeVideoIconSet) {
        this.f13366a = context;
        this.f13381p = tapsellNativeVideoAdModel;
        TapsellNativeVideoBitmapDrawableSet tapsellNativeVideoBitmapDrawableSet = new TapsellNativeVideoBitmapDrawableSet(context, tapsellNativeVideoIconSet);
        this.f13372g = tapsellNativeVideoBitmapDrawableSet.getFullscreenBitmapDrawable() != null ? tapsellNativeVideoBitmapDrawableSet.getFullscreenBitmapDrawable() : context.getResources().getDrawable(R.drawable.ic_fullscreen);
        this.f13368c = tapsellNativeVideoBitmapDrawableSet.getSoundOffBitmapDrawable() != null ? tapsellNativeVideoBitmapDrawableSet.getSoundOffBitmapDrawable() : context.getResources().getDrawable(R.drawable.ic_sound_off);
        this.f13369d = tapsellNativeVideoBitmapDrawableSet.getSoundOnBitmapDrawable() != null ? tapsellNativeVideoBitmapDrawableSet.getSoundOnBitmapDrawable() : context.getResources().getDrawable(R.drawable.ic_sound_on);
        this.f13370e = tapsellNativeVideoBitmapDrawableSet.getPlayBitmapDrawable() != null ? tapsellNativeVideoBitmapDrawableSet.getPlayBitmapDrawable() : context.getResources().getDrawable(R.drawable.ic_play);
        this.f13371f = tapsellNativeVideoBitmapDrawableSet.getReplayBitmapDrawable() != null ? tapsellNativeVideoBitmapDrawableSet.getReplayBitmapDrawable() : context.getResources().getDrawable(R.drawable.ic_replay);
        this.f13373h = tapsellNativeVideoBitmapDrawableSet.getSkipBitmapDrawable() != null ? tapsellNativeVideoBitmapDrawableSet.getSkipBitmapDrawable() : context.getResources().getDrawable(R.drawable.ic_skip);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(List<String> list) {
        if (list != null) {
            for (int i8 = 0; i8 < list.size(); i8++) {
                d6.b.f(list.get(i8));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(List<String> list) {
        if (list != null) {
            for (int i8 = 0; i8 < list.size(); i8++) {
                d6.b.f(list.get(i8));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void G() {
        TapsellNativeVideoAdModel tapsellNativeVideoAdModel = this.f13381p;
        if (tapsellNativeVideoAdModel != null && tapsellNativeVideoAdModel.getAdSuggestion() != null && this.f13381p.getAdSuggestion().getCreative() != 0 && ((NativeVideoCreativeWrapper) this.f13381p.getAdSuggestion().getCreative()).getVastTrackingData() != null) {
            VastTrackingData vastTrackingData = ((NativeVideoCreativeWrapper) this.f13381p.getAdSuggestion().getCreative()).getVastTrackingData();
            if (!vastTrackingData.isCompleteTrackerReported() && vastTrackingData.getCompleteTrackerUrls() != null && vastTrackingData.getCompleteTrackerUrls().size() > 0) {
                l(vastTrackingData.getCompleteTrackerUrls());
                ((NativeVideoCreativeWrapper) this.f13381p.getAdSuggestion().getCreative()).getVastTrackingData().setCompleteTrackerReported(true);
            }
        }
        TapsellNativeVideoAdModel tapsellNativeVideoAdModel2 = this.f13381p;
        if (tapsellNativeVideoAdModel2 == null || tapsellNativeVideoAdModel2.getAdSuggestion() == null) {
            return;
        }
        this.f13381p.getAdSuggestion().reportAdIsDone();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        TapsellNativeVideoAdModel tapsellNativeVideoAdModel;
        Context context;
        TapsellNativeVideoPlayer tapsellNativeVideoPlayer = this.f13380o;
        if (tapsellNativeVideoPlayer == null || (tapsellNativeVideoAdModel = this.f13381p) == null || (context = this.f13366a) == null) {
            return;
        }
        tapsellNativeVideoPlayer.fullscreenVideo(context, tapsellNativeVideoAdModel.getAdSuggestion());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(ir.tapsell.sdk.nativeads.d.g r9) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.tapsell.sdk.nativeads.d.d(ir.tapsell.sdk.nativeads.d$g):void");
    }

    private void j(VideoContainer videoContainer) {
        TextView textView = new TextView(this.f13366a);
        this.f13374i = textView;
        textView.setGravity(17);
        this.f13374i.setTextSize(12.0f);
        this.f13375j = new ImageView(this.f13366a);
        this.f13376k = new ImageView(this.f13366a);
        ImageView imageView = new ImageView(this.f13366a);
        this.f13377l = imageView;
        imageView.setImageDrawable(this.f13372g);
        this.f13377l.setOnClickListener(new b());
        ImageView imageView2 = new ImageView(this.f13366a);
        this.f13378m = imageView2;
        imageView2.setOnClickListener(new c());
        View view = new View(this.f13366a);
        this.f13379n = view;
        view.setBackgroundColor(Color.parseColor("#7F000000"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        layoutParams3.gravity = 8388659;
        layoutParams5.gravity = 8388693;
        layoutParams4.gravity = 8388691;
        videoContainer.addView(this.f13380o, layoutParams);
        videoContainer.addView(this.f13379n, layoutParams);
        videoContainer.addView(this.f13374i, layoutParams);
        videoContainer.addView(this.f13375j, layoutParams2);
        videoContainer.addView(this.f13376k, layoutParams3);
        videoContainer.addView(this.f13377l, layoutParams4);
        videoContainer.addView(this.f13378m, layoutParams5);
        ir.tapsell.sdk.nativeads.a.h(this.f13376k, ir.tapsell.sdk.utils.g.e(), null, true);
        this.f13377l.setVisibility(8);
        this.f13378m.setVisibility(8);
        this.f13380o.initPlayer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(String str) {
        if (str != null) {
            d6.b.f(str);
        }
    }

    private void l(List<String> list) {
        if (list != null) {
            for (int i8 = 0; i8 < list.size(); i8++) {
                d6.b.f(list.get(i8));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(boolean z8) {
        g gVar;
        if (this.f13380o != null) {
            this.f13381p.setMuteVideo(z8);
            if (z8) {
                this.f13380o.muteVideo();
                gVar = g.MUTED;
            } else {
                this.f13380o.unMuteVideo();
                gVar = g.UNMUTED;
            }
            d(gVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int n() {
        TapsellNativeVideoPlayer tapsellNativeVideoPlayer = this.f13380o;
        if (tapsellNativeVideoPlayer == null || !tapsellNativeVideoPlayer.isPrepared() || this.f13380o.getDuration() == 0) {
            return 0;
        }
        return (int) ((this.f13380o.getCurrentPosition() / this.f13380o.getDuration()) * 100.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(List<String> list) {
        if (list != null) {
            for (int i8 = 0; i8 < list.size(); i8++) {
                d6.b.f(list.get(i8));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(List<String> list) {
        if (list != null) {
            for (int i8 = 0; i8 < list.size(); i8++) {
                d6.b.f(list.get(i8));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(List<String> list) {
        if (list != null) {
            for (int i8 = 0; i8 < list.size(); i8++) {
                d6.b.f(list.get(i8));
            }
        }
    }

    public boolean D() {
        TapsellNativeVideoPlayer tapsellNativeVideoPlayer = this.f13380o;
        return tapsellNativeVideoPlayer != null && tapsellNativeVideoPlayer.isPlaying();
    }

    public boolean F() {
        return this.f13380o.isPrepared();
    }

    public void H() throws IllegalStateException {
        TapsellNativeVideoPlayer tapsellNativeVideoPlayer = this.f13380o;
        if (tapsellNativeVideoPlayer != null) {
            tapsellNativeVideoPlayer.pause();
            TapsellNativeVideoAdModel tapsellNativeVideoAdModel = this.f13381p;
            if (tapsellNativeVideoAdModel != null) {
                tapsellNativeVideoAdModel.setPaused(true);
            }
        }
    }

    public void I() throws IllegalStateException {
        TapsellNativeVideoAdModel tapsellNativeVideoAdModel = this.f13381p;
        if (tapsellNativeVideoAdModel != null && tapsellNativeVideoAdModel.getAdSuggestion() != null) {
            this.f13381p.getAdSuggestion().reportAdIsDoing();
        }
        TapsellNativeVideoPlayer tapsellNativeVideoPlayer = this.f13380o;
        if (tapsellNativeVideoPlayer != null) {
            TapsellNativeVideoAdModel tapsellNativeVideoAdModel2 = this.f13381p;
            if (tapsellNativeVideoAdModel2 != null) {
                tapsellNativeVideoPlayer.setAutoPlay(tapsellNativeVideoAdModel2.isAutoStartVideo());
                if (this.f13381p.isMuteVideo()) {
                    this.f13380o.muteVideo();
                    d(g.MUTED);
                }
            }
            this.f13380o.start();
            if (!this.f13381p.isVideoStarted()) {
                this.f13381p.setVideoStarted(true);
            } else if (this.f13381p.isPaused()) {
                this.f13381p.setPaused(false);
            }
        }
    }

    public void b(Uri uri) throws IllegalStateException, SecurityException, IllegalArgumentException {
        TapsellNativeVideoPlayer tapsellNativeVideoPlayer = this.f13380o;
        if (tapsellNativeVideoPlayer != null) {
            tapsellNativeVideoPlayer.setSource(uri);
        }
    }

    public void c(TapsellNativeVideoAdCompletionListener tapsellNativeVideoAdCompletionListener, TapsellNativeVideoAdProgressListener tapsellNativeVideoAdProgressListener) {
        TapsellNativeVideoPlayer tapsellNativeVideoPlayer = this.f13380o;
        if (tapsellNativeVideoPlayer == null) {
            return;
        }
        tapsellNativeVideoPlayer.setProgressCallback(new C0157d(tapsellNativeVideoAdProgressListener));
        this.f13380o.setCallback(new e(tapsellNativeVideoAdCompletionListener));
    }

    public TapsellNativeVideoPlayer p(VideoContainer videoContainer) {
        AudioManager audioManager;
        if (videoContainer == null) {
            return null;
        }
        TapsellNativeVideoPlayer tapsellNativeVideoPlayer = new TapsellNativeVideoPlayer(this.f13366a);
        this.f13380o = tapsellNativeVideoPlayer;
        tapsellNativeVideoPlayer.setOnAudioFocusChangeListener(new a());
        j(videoContainer);
        d(g.LOADING);
        if (this.f13381p.isMuteVideoBtnEnabled() && (audioManager = (AudioManager) this.f13366a.getSystemService("audio")) != null) {
            int ringerMode = audioManager.getRingerMode();
            if (ringerMode == 0 || ringerMode == 1) {
                m(true);
            } else if (ringerMode == 2) {
                m(this.f13381p.isMuteVideo());
            }
        }
        return this.f13380o;
    }

    public boolean v() {
        TapsellNativeVideoPlayer tapsellNativeVideoPlayer = this.f13380o;
        return tapsellNativeVideoPlayer != null && tapsellNativeVideoPlayer.hasPlayer();
    }

    public void x() {
        this.f13380o.initPlayer();
    }
}

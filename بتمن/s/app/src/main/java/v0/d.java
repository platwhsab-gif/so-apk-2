package v0;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;

/* loaded from: classes.dex */
final class d {

    /* renamed from: a, reason: collision with root package name */
    private final AudioManager f17186a;

    /* renamed from: b, reason: collision with root package name */
    private final a f17187b;

    /* renamed from: c, reason: collision with root package name */
    private b f17188c;

    /* renamed from: d, reason: collision with root package name */
    private x0.e f17189d;

    /* renamed from: f, reason: collision with root package name */
    private int f17191f;

    /* renamed from: h, reason: collision with root package name */
    private AudioFocusRequest f17193h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f17194i;

    /* renamed from: g, reason: collision with root package name */
    private float f17192g = 1.0f;

    /* renamed from: e, reason: collision with root package name */
    private int f17190e = 0;

    /* JADX INFO: Access modifiers changed from: private */
    class a implements AudioManager.OnAudioFocusChangeListener {

        /* renamed from: g, reason: collision with root package name */
        private final Handler f17195g;

        public a(Handler handler) {
            this.f17195g = handler;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(int i8) {
            d.this.h(i8);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i8) {
            this.f17195g.post(new Runnable() { // from class: v0.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f17180g.b(i8);
                }
            });
        }
    }

    public interface b {
        void A(float f8);

        void B(int i8);
    }

    public d(Context context, Handler handler, b bVar) {
        this.f17186a = (AudioManager) p2.a.e((AudioManager) context.getApplicationContext().getSystemService("audio"));
        this.f17188c = bVar;
        this.f17187b = new a(handler);
    }

    private void a() {
        this.f17186a.abandonAudioFocus(this.f17187b);
    }

    private void b() {
        if (this.f17190e == 0) {
            return;
        }
        if (p2.m0.f15859a >= 26) {
            c();
        } else {
            a();
        }
        n(0);
    }

    private void c() {
        AudioFocusRequest audioFocusRequest = this.f17193h;
        if (audioFocusRequest != null) {
            this.f17186a.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    private static int e(x0.e eVar) {
        if (eVar == null) {
            return 0;
        }
        switch (eVar.f18446i) {
            case 0:
                p2.r.i("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                return 1;
            case 1:
            case 14:
                return 1;
            case 2:
            case 4:
                return 2;
            case 3:
                return 0;
            case 11:
                if (eVar.f18444g == 1) {
                    return 2;
                }
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
                return 3;
            case 15:
            default:
                p2.r.i("AudioFocusManager", "Unidentified audio usage: " + eVar.f18446i);
                return 0;
            case 16:
                return p2.m0.f15859a >= 19 ? 4 : 2;
        }
    }

    private void f(int i8) {
        b bVar = this.f17188c;
        if (bVar != null) {
            bVar.B(i8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(int i8) {
        int i9;
        if (i8 == -3 || i8 == -2) {
            if (i8 == -2 || q()) {
                f(0);
                i9 = 2;
            } else {
                i9 = 3;
            }
            n(i9);
            return;
        }
        if (i8 == -1) {
            f(-1);
            b();
        } else if (i8 == 1) {
            n(1);
            f(1);
        } else {
            p2.r.i("AudioFocusManager", "Unknown focus change type: " + i8);
        }
    }

    private int j() {
        if (this.f17190e == 1) {
            return 1;
        }
        if ((p2.m0.f15859a >= 26 ? l() : k()) == 1) {
            n(1);
            return 1;
        }
        n(0);
        return -1;
    }

    private int k() {
        return this.f17186a.requestAudioFocus(this.f17187b, p2.m0.f0(((x0.e) p2.a.e(this.f17189d)).f18446i), this.f17191f);
    }

    private int l() {
        AudioFocusRequest audioFocusRequest = this.f17193h;
        if (audioFocusRequest == null || this.f17194i) {
            this.f17193h = (audioFocusRequest == null ? new AudioFocusRequest.Builder(this.f17191f) : new AudioFocusRequest.Builder(this.f17193h)).setAudioAttributes(((x0.e) p2.a.e(this.f17189d)).b().f18450a).setWillPauseWhenDucked(q()).setOnAudioFocusChangeListener(this.f17187b).build();
            this.f17194i = false;
        }
        return this.f17186a.requestAudioFocus(this.f17193h);
    }

    private void n(int i8) {
        if (this.f17190e == i8) {
            return;
        }
        this.f17190e = i8;
        float f8 = i8 == 3 ? 0.2f : 1.0f;
        if (this.f17192g == f8) {
            return;
        }
        this.f17192g = f8;
        b bVar = this.f17188c;
        if (bVar != null) {
            bVar.A(f8);
        }
    }

    private boolean o(int i8) {
        return i8 == 1 || this.f17191f != 1;
    }

    private boolean q() {
        x0.e eVar = this.f17189d;
        return eVar != null && eVar.f18444g == 1;
    }

    public float g() {
        return this.f17192g;
    }

    public void i() {
        this.f17188c = null;
        b();
    }

    public void m(x0.e eVar) {
        if (p2.m0.c(this.f17189d, eVar)) {
            return;
        }
        this.f17189d = eVar;
        int iE = e(eVar);
        this.f17191f = iE;
        boolean z8 = true;
        if (iE != 1 && iE != 0) {
            z8 = false;
        }
        p2.a.b(z8, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    public int p(boolean z8, int i8) {
        if (o(i8)) {
            b();
            return z8 ? 1 : -1;
        }
        if (z8) {
            return j();
        }
        return -1;
    }
}

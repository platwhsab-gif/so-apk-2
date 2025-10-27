package androidx.media;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media.AudioAttributesCompat;

/* loaded from: classes.dex */
public class a {

    /* renamed from: g, reason: collision with root package name */
    static final AudioAttributesCompat f2367g = new AudioAttributesCompat.a().e(1).a();

    /* renamed from: a, reason: collision with root package name */
    private final int f2368a;

    /* renamed from: b, reason: collision with root package name */
    private final AudioManager.OnAudioFocusChangeListener f2369b;

    /* renamed from: c, reason: collision with root package name */
    private final Handler f2370c;

    /* renamed from: d, reason: collision with root package name */
    private final AudioAttributesCompat f2371d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f2372e;

    /* renamed from: f, reason: collision with root package name */
    private final Object f2373f;

    /* renamed from: androidx.media.a$a, reason: collision with other inner class name */
    private static class C0035a {
        static AudioFocusRequest a(int i8, AudioAttributes audioAttributes, boolean z8, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
            return new AudioFocusRequest.Builder(i8).setAudioAttributes(audioAttributes).setWillPauseWhenDucked(z8).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).build();
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private int f2374a;

        /* renamed from: b, reason: collision with root package name */
        private AudioManager.OnAudioFocusChangeListener f2375b;

        /* renamed from: c, reason: collision with root package name */
        private Handler f2376c;

        /* renamed from: d, reason: collision with root package name */
        private AudioAttributesCompat f2377d = a.f2367g;

        /* renamed from: e, reason: collision with root package name */
        private boolean f2378e;

        public b(int i8) {
            d(i8);
        }

        private static boolean b(int i8) {
            return i8 == 1 || i8 == 2 || i8 == 3 || i8 == 4;
        }

        public a a() {
            if (this.f2375b != null) {
                return new a(this.f2374a, this.f2375b, this.f2376c, this.f2377d, this.f2378e);
            }
            throw new IllegalStateException("Can't build an AudioFocusRequestCompat instance without a listener");
        }

        public b c(AudioAttributesCompat audioAttributesCompat) {
            if (audioAttributesCompat == null) {
                throw new NullPointerException("Illegal null AudioAttributes");
            }
            this.f2377d = audioAttributesCompat;
            return this;
        }

        public b d(int i8) {
            if (!b(i8)) {
                throw new IllegalArgumentException("Illegal audio focus gain type " + i8);
            }
            if (Build.VERSION.SDK_INT < 19 && i8 == 4) {
                i8 = 2;
            }
            this.f2374a = i8;
            return this;
        }

        public b e(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
            return f(onAudioFocusChangeListener, new Handler(Looper.getMainLooper()));
        }

        public b f(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
            if (onAudioFocusChangeListener == null) {
                throw new IllegalArgumentException("OnAudioFocusChangeListener must not be null");
            }
            if (handler == null) {
                throw new IllegalArgumentException("Handler must not be null");
            }
            this.f2375b = onAudioFocusChangeListener;
            this.f2376c = handler;
            return this;
        }

        public b g(boolean z8) {
            this.f2378e = z8;
            return this;
        }
    }

    private static class c implements Handler.Callback, AudioManager.OnAudioFocusChangeListener {

        /* renamed from: g, reason: collision with root package name */
        private final Handler f2379g;

        /* renamed from: h, reason: collision with root package name */
        private final AudioManager.OnAudioFocusChangeListener f2380h;

        c(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
            this.f2380h = onAudioFocusChangeListener;
            this.f2379g = new Handler(handler.getLooper(), this);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 2782386) {
                return false;
            }
            this.f2380h.onAudioFocusChange(message.arg1);
            return true;
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i8) {
            Handler handler = this.f2379g;
            handler.sendMessage(Message.obtain(handler, 2782386, i8, 0));
        }
    }

    a(int i8, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, AudioAttributesCompat audioAttributesCompat, boolean z8) {
        this.f2368a = i8;
        this.f2370c = handler;
        this.f2371d = audioAttributesCompat;
        this.f2372e = z8;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 26 || handler.getLooper() == Looper.getMainLooper()) {
            this.f2369b = onAudioFocusChangeListener;
        } else {
            this.f2369b = new c(onAudioFocusChangeListener, handler);
        }
        this.f2373f = i9 >= 26 ? C0035a.a(i8, a(), z8, this.f2369b, handler) : null;
    }

    AudioAttributes a() {
        AudioAttributesCompat audioAttributesCompat = this.f2371d;
        if (audioAttributesCompat != null) {
            return (AudioAttributes) audioAttributesCompat.d();
        }
        return null;
    }

    public AudioAttributesCompat b() {
        return this.f2371d;
    }

    AudioFocusRequest c() {
        return (AudioFocusRequest) this.f2373f;
    }

    public int d() {
        return this.f2368a;
    }

    public AudioManager.OnAudioFocusChangeListener e() {
        return this.f2369b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f2368a == aVar.f2368a && this.f2372e == aVar.f2372e && w.c.a(this.f2369b, aVar.f2369b) && w.c.a(this.f2370c, aVar.f2370c) && w.c.a(this.f2371d, aVar.f2371d);
    }

    public int hashCode() {
        return w.c.b(Integer.valueOf(this.f2368a), this.f2369b, this.f2370c, this.f2371d, Boolean.valueOf(this.f2372e));
    }
}

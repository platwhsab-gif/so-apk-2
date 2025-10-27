package x0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.provider.Settings;
import android.util.Pair;
import com.google.common.collect.q;
import com.google.common.collect.r;
import com.google.common.collect.s0;
import java.util.Arrays;
import p2.m0;
import v0.r1;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: c, reason: collision with root package name */
    public static final f f18470c = new f(new int[]{2}, 8);

    /* renamed from: d, reason: collision with root package name */
    private static final f f18471d = new f(new int[]{2, 5, 6}, 8);

    /* renamed from: e, reason: collision with root package name */
    private static final com.google.common.collect.r<Integer, Integer> f18472e = new r.a().d(5, 6).d(17, 6).d(7, 6).d(18, 6).d(6, 8).d(8, 8).d(14, 8).b();

    /* renamed from: a, reason: collision with root package name */
    private final int[] f18473a;

    /* renamed from: b, reason: collision with root package name */
    private final int f18474b;

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private static final AudioAttributes f18475a = new AudioAttributes.Builder().setUsage(1).setContentType(3).setFlags(0).build();

        /* JADX WARN: Multi-variable type inference failed */
        public static int[] a() {
            q.a aVarL = com.google.common.collect.q.l();
            s0 it = f.f18472e.keySet().iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), f18475a)) {
                    aVarL.a(Integer.valueOf(iIntValue));
                }
            }
            aVarL.a(2);
            return u2.d.k(aVarL.h());
        }

        public static int b(int i8, int i9) {
            for (int i10 = 8; i10 > 0; i10--) {
                if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i8).setSampleRate(i9).setChannelMask(m0.G(i10)).build(), f18475a)) {
                    return i10;
                }
            }
            return 0;
        }
    }

    public f(int[] iArr, int i8) {
        if (iArr != null) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f18473a = iArrCopyOf;
            Arrays.sort(iArrCopyOf);
        } else {
            this.f18473a = new int[0];
        }
        this.f18474b = i8;
    }

    private static boolean b() {
        if (m0.f15859a >= 17) {
            String str = m0.f15861c;
            if ("Amazon".equals(str) || "Xiaomi".equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static f c(Context context) {
        return d(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
    }

    @SuppressLint({"InlinedApi"})
    static f d(Context context, Intent intent) {
        return (b() && Settings.Global.getInt(context.getContentResolver(), "external_surround_sound_enabled", 0) == 1) ? f18471d : (m0.f15859a < 29 || !(m0.w0(context) || m0.r0(context))) ? (intent == null || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 0) ? f18470c : new f(intent.getIntArrayExtra("android.media.extra.ENCODINGS"), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8)) : new f(a.a(), 8);
    }

    private static int e(int i8) {
        int i9 = m0.f15859a;
        if (i9 <= 28) {
            if (i8 == 7) {
                i8 = 8;
            } else if (i8 == 3 || i8 == 4 || i8 == 5) {
                i8 = 6;
            }
        }
        if (i9 <= 26 && "fugu".equals(m0.f15860b) && i8 == 1) {
            i8 = 2;
        }
        return m0.G(i8);
    }

    private static int g(int i8, int i9) {
        return m0.f15859a >= 29 ? a.b(i8, i9) : ((Integer) p2.a.e(f18472e.getOrDefault(Integer.valueOf(i8), 0))).intValue();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Arrays.equals(this.f18473a, fVar.f18473a) && this.f18474b == fVar.f18474b;
    }

    public Pair<Integer, Integer> f(r1 r1Var) {
        int iF = p2.v.f((String) p2.a.e(r1Var.f17538r), r1Var.f17535o);
        if (!f18472e.containsKey(Integer.valueOf(iF))) {
            return null;
        }
        if (iF == 18 && !i(18)) {
            iF = 6;
        } else if (iF == 8 && !i(8)) {
            iF = 7;
        }
        if (!i(iF)) {
            return null;
        }
        int iG = r1Var.E;
        if (iG == -1 || iF == 18) {
            int i8 = r1Var.F;
            if (i8 == -1) {
                i8 = 48000;
            }
            iG = g(iF, i8);
        } else if (iG > this.f18474b) {
            return null;
        }
        int iE = e(iG);
        if (iE == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iF), Integer.valueOf(iE));
    }

    public boolean h(r1 r1Var) {
        return f(r1Var) != null;
    }

    public int hashCode() {
        return this.f18474b + (Arrays.hashCode(this.f18473a) * 31);
    }

    public boolean i(int i8) {
        return Arrays.binarySearch(this.f18473a, i8) >= 0;
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f18474b + ", supportedEncodings=" + Arrays.toString(this.f18473a) + "]";
    }
}

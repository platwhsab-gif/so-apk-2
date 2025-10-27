package m1;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import m1.v;
import p2.m0;
import v0.r1;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final String f14550a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14551b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14552c;

    /* renamed from: d, reason: collision with root package name */
    public final MediaCodecInfo.CodecCapabilities f14553d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f14554e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f14555f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f14556g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f14557h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f14558i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f14559j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f14560k;

    n(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f14550a = (String) p2.a.e(str);
        this.f14551b = str2;
        this.f14552c = str3;
        this.f14553d = codecCapabilities;
        this.f14557h = z8;
        this.f14558i = z9;
        this.f14559j = z10;
        this.f14554e = z11;
        this.f14555f = z12;
        this.f14556g = z13;
        this.f14560k = p2.v.s(str2);
    }

    private static final boolean A(String str) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(m0.f15860b)) ? false : true;
    }

    public static n B(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12) {
        return new n(str, str2, str3, codecCapabilities, z8, z9, z10, (z11 || codecCapabilities == null || !h(codecCapabilities) || z(str)) ? false : true, codecCapabilities != null && s(codecCapabilities), z12 || (codecCapabilities != null && q(codecCapabilities)));
    }

    private static int a(String str, String str2, int i8) {
        if (i8 > 1 || ((m0.f15859a >= 26 && i8 > 0) || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2))) {
            return i8;
        }
        int i9 = "audio/ac3".equals(str2) ? 6 : "audio/eac3".equals(str2) ? 16 : 30;
        p2.r.i("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + i8 + " to " + i9 + "]");
        return i9;
    }

    private static Point c(MediaCodecInfo.VideoCapabilities videoCapabilities, int i8, int i9) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(m0.l(i8, widthAlignment) * widthAlignment, m0.l(i9, heightAlignment) * heightAlignment);
    }

    private static boolean d(MediaCodecInfo.VideoCapabilities videoCapabilities, int i8, int i9, double d8) {
        Point pointC = c(videoCapabilities, i8, i9);
        int i10 = pointC.x;
        int i11 = pointC.y;
        return (d8 == -1.0d || d8 < 1.0d) ? videoCapabilities.isSizeSupported(i10, i11) : videoCapabilities.areSizeAndRateSupported(i10, i11, Math.floor(d8));
    }

    private static MediaCodecInfo.CodecProfileLevel[] f(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int iIntValue = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
        int i8 = iIntValue >= 180000000 ? 1024 : iIntValue >= 120000000 ? 512 : iIntValue >= 60000000 ? 256 : iIntValue >= 30000000 ? 128 : iIntValue >= 18000000 ? 64 : iIntValue >= 12000000 ? 32 : iIntValue >= 7200000 ? 16 : iIntValue >= 3600000 ? 8 : iIntValue >= 1800000 ? 4 : iIntValue >= 800000 ? 2 : 1;
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = 1;
        codecProfileLevel.level = i8;
        return new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
    }

    private static boolean h(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return m0.f15859a >= 19 && i(codecCapabilities);
    }

    private static boolean i(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    private boolean l(r1 r1Var) {
        Pair<Integer, Integer> pairQ;
        if (r1Var.f17535o == null || (pairQ = v.q(r1Var)) == null) {
            return true;
        }
        int iIntValue = ((Integer) pairQ.first).intValue();
        int iIntValue2 = ((Integer) pairQ.second).intValue();
        if ("video/dolby-vision".equals(r1Var.f17538r)) {
            if (!"video/avc".equals(this.f14551b)) {
                iIntValue = "video/hevc".equals(this.f14551b) ? 2 : 8;
            }
            iIntValue2 = 0;
        }
        if (!this.f14560k && iIntValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrG = g();
        if (m0.f15859a <= 23 && "video/x-vnd.on2.vp9".equals(this.f14551b) && codecProfileLevelArrG.length == 0) {
            codecProfileLevelArrG = f(this.f14553d);
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArrG) {
            if (codecProfileLevel.profile == iIntValue && codecProfileLevel.level >= iIntValue2) {
                return true;
            }
        }
        w("codec.profileLevel, " + r1Var.f17535o + ", " + this.f14552c);
        return false;
    }

    private boolean o(r1 r1Var) {
        return this.f14551b.equals(r1Var.f17538r) || this.f14551b.equals(v.m(r1Var));
    }

    private static boolean q(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return m0.f15859a >= 21 && r(codecCapabilities);
    }

    private static boolean r(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    private static boolean s(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return m0.f15859a >= 21 && t(codecCapabilities);
    }

    private static boolean t(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    private void v(String str) {
        p2.r.b("MediaCodecInfo", "AssumedSupport [" + str + "] [" + this.f14550a + ", " + this.f14551b + "] [" + m0.f15863e + "]");
    }

    private void w(String str) {
        p2.r.b("MediaCodecInfo", "NoSupport [" + str + "] [" + this.f14550a + ", " + this.f14551b + "] [" + m0.f15863e + "]");
    }

    private static boolean x(String str) {
        return "audio/opus".equals(str);
    }

    private static boolean y(String str) {
        return m0.f15862d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    private static boolean z(String str) {
        if (m0.f15859a <= 22) {
            String str2 = m0.f15862d;
            if (("ODROID-XU3".equals(str2) || "Nexus 10".equals(str2)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str))) {
                return true;
            }
        }
        return false;
    }

    public Point b(int i8, int i9) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f14553d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return c(videoCapabilities, i8, i9);
    }

    public y0.i e(r1 r1Var, r1 r1Var2) {
        int i8 = !m0.c(r1Var.f17538r, r1Var2.f17538r) ? 8 : 0;
        if (this.f14560k) {
            if (r1Var.f17546z != r1Var2.f17546z) {
                i8 |= 1024;
            }
            if (!this.f14554e && (r1Var.f17543w != r1Var2.f17543w || r1Var.f17544x != r1Var2.f17544x)) {
                i8 |= 512;
            }
            if (!m0.c(r1Var.D, r1Var2.D)) {
                i8 |= 2048;
            }
            if (y(this.f14550a) && !r1Var.g(r1Var2)) {
                i8 |= 2;
            }
            if (i8 == 0) {
                return new y0.i(this.f14550a, r1Var, r1Var2, r1Var.g(r1Var2) ? 3 : 2, 0);
            }
        } else {
            if (r1Var.E != r1Var2.E) {
                i8 |= 4096;
            }
            if (r1Var.F != r1Var2.F) {
                i8 |= 8192;
            }
            if (r1Var.G != r1Var2.G) {
                i8 |= 16384;
            }
            if (i8 == 0 && "audio/mp4a-latm".equals(this.f14551b)) {
                Pair<Integer, Integer> pairQ = v.q(r1Var);
                Pair<Integer, Integer> pairQ2 = v.q(r1Var2);
                if (pairQ != null && pairQ2 != null) {
                    int iIntValue = ((Integer) pairQ.first).intValue();
                    int iIntValue2 = ((Integer) pairQ2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new y0.i(this.f14550a, r1Var, r1Var2, 3, 0);
                    }
                }
            }
            if (!r1Var.g(r1Var2)) {
                i8 |= 32;
            }
            if (x(this.f14551b)) {
                i8 |= 2;
            }
            if (i8 == 0) {
                return new y0.i(this.f14550a, r1Var, r1Var2, 1, 0);
            }
        }
        return new y0.i(this.f14550a, r1Var, r1Var2, 0, i8);
    }

    public MediaCodecInfo.CodecProfileLevel[] g() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f14553d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    public boolean j(int i8) {
        String str;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f14553d;
        if (codecCapabilities == null) {
            str = "channelCount.caps";
        } else {
            MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities == null) {
                str = "channelCount.aCaps";
            } else {
                if (a(this.f14550a, this.f14551b, audioCapabilities.getMaxInputChannelCount()) >= i8) {
                    return true;
                }
                str = "channelCount.support, " + i8;
            }
        }
        w(str);
        return false;
    }

    public boolean k(int i8) {
        String str;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f14553d;
        if (codecCapabilities == null) {
            str = "sampleRate.caps";
        } else {
            MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities == null) {
                str = "sampleRate.aCaps";
            } else {
                if (audioCapabilities.isSampleRateSupported(i8)) {
                    return true;
                }
                str = "sampleRate.support, " + i8;
            }
        }
        w(str);
        return false;
    }

    public boolean m(r1 r1Var) throws v.c {
        int i8;
        if (!o(r1Var) || !l(r1Var)) {
            return false;
        }
        if (!this.f14560k) {
            if (m0.f15859a >= 21) {
                int i9 = r1Var.F;
                if (i9 != -1 && !k(i9)) {
                    return false;
                }
                int i10 = r1Var.E;
                if (i10 != -1 && !j(i10)) {
                    return false;
                }
            }
            return true;
        }
        int i11 = r1Var.f17543w;
        if (i11 <= 0 || (i8 = r1Var.f17544x) <= 0) {
            return true;
        }
        if (m0.f15859a >= 21) {
            return u(i11, i8, r1Var.f17545y);
        }
        boolean z8 = i11 * i8 <= v.N();
        if (!z8) {
            w("legacyFrameSize, " + r1Var.f17543w + "x" + r1Var.f17544x);
        }
        return z8;
    }

    public boolean n() {
        if (m0.f15859a >= 29 && "video/x-vnd.on2.vp9".equals(this.f14551b)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : g()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean p(r1 r1Var) {
        if (this.f14560k) {
            return this.f14554e;
        }
        Pair<Integer, Integer> pairQ = v.q(r1Var);
        return pairQ != null && ((Integer) pairQ.first).intValue() == 42;
    }

    public String toString() {
        return this.f14550a;
    }

    public boolean u(int i8, int i9, double d8) {
        String str;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f14553d;
        if (codecCapabilities == null) {
            str = "sizeAndRate.caps";
        } else {
            MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
            if (videoCapabilities == null) {
                str = "sizeAndRate.vCaps";
            } else {
                if (d(videoCapabilities, i8, i9, d8)) {
                    return true;
                }
                if (i8 < i9 && A(this.f14550a) && d(videoCapabilities, i9, i8, d8)) {
                    v("sizeAndRate.rotated, " + i8 + "x" + i9 + "x" + d8);
                    return true;
                }
                str = "sizeAndRate.support, " + i8 + "x" + i9 + "x" + d8;
            }
        }
        w(str);
        return false;
    }
}

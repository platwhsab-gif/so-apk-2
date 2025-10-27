package m1;

import android.annotation.SuppressLint;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p2.m0;
import v0.r1;

@SuppressLint({"InlinedApi"})
/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    private static final Pattern f14605a = Pattern.compile("^\\D?(\\d+)$");

    /* renamed from: b, reason: collision with root package name */
    private static final HashMap<b, List<n>> f14606b = new HashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private static int f14607c = -1;

    private static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final String f14608a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f14609b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f14610c;

        public b(String str, boolean z8, boolean z9) {
            this.f14608a = str;
            this.f14609b = z8;
            this.f14610c = z9;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != b.class) {
                return false;
            }
            b bVar = (b) obj;
            return TextUtils.equals(this.f14608a, bVar.f14608a) && this.f14609b == bVar.f14609b && this.f14610c == bVar.f14610c;
        }

        public int hashCode() {
            return ((((this.f14608a.hashCode() + 31) * 31) + (this.f14609b ? 1231 : 1237)) * 31) + (this.f14610c ? 1231 : 1237);
        }
    }

    public static class c extends Exception {
        private c(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    private interface d {
        MediaCodecInfo a(int i8);

        boolean b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        int d();

        boolean e();
    }

    private static final class e implements d {
        private e() {
        }

        @Override // m1.v.d
        public MediaCodecInfo a(int i8) {
            return MediaCodecList.getCodecInfoAt(i8);
        }

        @Override // m1.v.d
        public boolean b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "secure-playback".equals(str) && "video/avc".equals(str2);
        }

        @Override // m1.v.d
        public boolean c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        @Override // m1.v.d
        public int d() {
            return MediaCodecList.getCodecCount();
        }

        @Override // m1.v.d
        public boolean e() {
            return false;
        }
    }

    private static final class f implements d {

        /* renamed from: a, reason: collision with root package name */
        private final int f14611a;

        /* renamed from: b, reason: collision with root package name */
        private MediaCodecInfo[] f14612b;

        public f(boolean z8, boolean z9) {
            this.f14611a = (z8 || z9) ? 1 : 0;
        }

        private void f() {
            if (this.f14612b == null) {
                this.f14612b = new MediaCodecList(this.f14611a).getCodecInfos();
            }
        }

        @Override // m1.v.d
        public MediaCodecInfo a(int i8) {
            f();
            return this.f14612b[i8];
        }

        @Override // m1.v.d
        public boolean b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        @Override // m1.v.d
        public boolean c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @Override // m1.v.d
        public int d() {
            f();
            return this.f14612b.length;
        }

        @Override // m1.v.d
        public boolean e() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface g<T> {
        int a(T t8);
    }

    private static boolean A(MediaCodecInfo mediaCodecInfo) {
        return m0.f15859a >= 29 && B(mediaCodecInfo);
    }

    private static boolean B(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isAlias();
    }

    private static boolean C(MediaCodecInfo mediaCodecInfo, String str, boolean z8, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z8 && str.endsWith(".secure"))) {
            return false;
        }
        int i8 = m0.f15859a;
        if (i8 < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i8 < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str)) {
            String str3 = m0.f15860b;
            if ("a70".equals(str3) || ("Xiaomi".equals(m0.f15861c) && str3.startsWith("HM"))) {
                return false;
            }
        }
        if (i8 == 16 && "OMX.qcom.audio.decoder.mp3".equals(str)) {
            String str4 = m0.f15860b;
            if ("dlxu".equals(str4) || "protou".equals(str4) || "ville".equals(str4) || "villeplus".equals(str4) || "villec2".equals(str4) || str4.startsWith("gee") || "C6602".equals(str4) || "C6603".equals(str4) || "C6606".equals(str4) || "C6616".equals(str4) || "L36h".equals(str4) || "SO-02E".equals(str4)) {
                return false;
            }
        }
        if (i8 == 16 && "OMX.qcom.audio.decoder.aac".equals(str)) {
            String str5 = m0.f15860b;
            if ("C1504".equals(str5) || "C1505".equals(str5) || "C1604".equals(str5) || "C1605".equals(str5)) {
                return false;
            }
        }
        if (i8 < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(m0.f15861c))) {
            String str6 = m0.f15860b;
            if (str6.startsWith("zeroflte") || str6.startsWith("zerolte") || str6.startsWith("zenlte") || "SC-05G".equals(str6) || "marinelteatt".equals(str6) || "404SC".equals(str6) || "SC-04G".equals(str6) || "SCV31".equals(str6)) {
                return false;
            }
        }
        if (i8 <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(m0.f15861c)) {
            String str7 = m0.f15860b;
            if (str7.startsWith("d2") || str7.startsWith("serrano") || str7.startsWith("jflte") || str7.startsWith("santos") || str7.startsWith("t0")) {
                return false;
            }
        }
        if (i8 <= 19 && m0.f15860b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        return (i8 <= 23 && "audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }

    private static boolean D(MediaCodecInfo mediaCodecInfo, String str) {
        return m0.f15859a >= 29 ? E(mediaCodecInfo) : !F(mediaCodecInfo, str);
    }

    private static boolean E(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    private static boolean F(MediaCodecInfo mediaCodecInfo, String str) {
        if (m0.f15859a >= 29) {
            return G(mediaCodecInfo);
        }
        if (p2.v.o(str)) {
            return true;
        }
        String strE = s2.b.e(mediaCodecInfo.getName());
        if (strE.startsWith("arc.")) {
            return false;
        }
        if (strE.startsWith("omx.google.") || strE.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((strE.startsWith("omx.sec.") && strE.contains(".sw.")) || strE.equals("omx.qcom.video.decoder.hevcswvdec") || strE.startsWith("c2.android.") || strE.startsWith("c2.google.")) {
            return true;
        }
        return (strE.startsWith("omx.") || strE.startsWith("c2.")) ? false : true;
    }

    private static boolean G(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    private static boolean H(MediaCodecInfo mediaCodecInfo) {
        if (m0.f15859a >= 29) {
            return I(mediaCodecInfo);
        }
        String strE = s2.b.e(mediaCodecInfo.getName());
        return (strE.startsWith("omx.google.") || strE.startsWith("c2.android.") || strE.startsWith("c2.google.")) ? false : true;
    }

    private static boolean I(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isVendor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int J(n nVar) {
        String str = nVar.f14550a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (m0.f15859a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int K(n nVar) {
        return nVar.f14550a.startsWith("OMX.google") ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int L(r1 r1Var, n nVar) {
        try {
            return nVar.m(r1Var) ? 1 : 0;
        } catch (c unused) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int M(g gVar, Object obj, Object obj2) {
        return gVar.a(obj2) - gVar.a(obj);
    }

    public static int N() throws c {
        if (f14607c == -1) {
            int iMax = 0;
            n nVarR = r("video/avc", false, false);
            if (nVarR != null) {
                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrG = nVarR.g();
                int length = codecProfileLevelArrG.length;
                int iMax2 = 0;
                while (iMax < length) {
                    iMax2 = Math.max(h(codecProfileLevelArrG[iMax].level), iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, m0.f15859a >= 21 ? 345600 : 172800);
            }
            f14607c = iMax;
        }
        return f14607c;
    }

    private static int O(int i8) {
        int i9 = 17;
        if (i8 != 17) {
            i9 = 20;
            if (i8 != 20) {
                i9 = 23;
                if (i8 != 23) {
                    i9 = 29;
                    if (i8 != 29) {
                        i9 = 39;
                        if (i8 != 39) {
                            i9 = 42;
                            if (i8 != 42) {
                                switch (i8) {
                                    case 1:
                                        return 1;
                                    case 2:
                                        return 2;
                                    case 3:
                                        return 3;
                                    case 4:
                                        return 4;
                                    case 5:
                                        return 5;
                                    case 6:
                                        return 6;
                                    default:
                                        return -1;
                                }
                            }
                        }
                    }
                }
            }
        }
        return i9;
    }

    private static <T> void P(List<T> list, final g<T> gVar) {
        Collections.sort(list, new Comparator() { // from class: m1.r
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return v.M(gVar, obj, obj2);
            }
        });
    }

    private static int Q(int i8) {
        if (i8 == 10) {
            return 1;
        }
        if (i8 == 11) {
            return 2;
        }
        if (i8 == 20) {
            return 4;
        }
        if (i8 == 21) {
            return 8;
        }
        if (i8 == 30) {
            return 16;
        }
        if (i8 == 31) {
            return 32;
        }
        if (i8 == 40) {
            return 64;
        }
        if (i8 == 41) {
            return 128;
        }
        if (i8 == 50) {
            return 256;
        }
        if (i8 == 51) {
            return 512;
        }
        switch (i8) {
            case 60:
                return 2048;
            case 61:
                return 4096;
            case 62:
                return 8192;
            default:
                return -1;
        }
    }

    private static int R(int i8) {
        if (i8 == 0) {
            return 1;
        }
        if (i8 == 1) {
            return 2;
        }
        if (i8 != 2) {
            return i8 != 3 ? -1 : 8;
        }
        return 4;
    }

    private static void e(String str, List<n> list) {
        if ("audio/raw".equals(str)) {
            if (m0.f15859a < 26 && m0.f15860b.equals("R9") && list.size() == 1 && list.get(0).f14550a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                list.add(n.B("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
            }
            P(list, new g() { // from class: m1.t
                @Override // m1.v.g
                public final int a(Object obj) {
                    return v.J((n) obj);
                }
            });
        }
        int i8 = m0.f15859a;
        if (i8 < 21 && list.size() > 1) {
            String str2 = list.get(0).f14550a;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                P(list, new g() { // from class: m1.u
                    @Override // m1.v.g
                    public final int a(Object obj) {
                        return v.K((n) obj);
                    }
                });
            }
        }
        if (i8 >= 32 || list.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(list.get(0).f14550a)) {
            return;
        }
        list.add(list.remove(0));
    }

    private static int f(int i8) {
        switch (i8) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
                return 128;
            case 8:
                return 256;
            case 9:
                return 512;
            case 10:
                return 1024;
            case 11:
                return 2048;
            case 12:
                return 4096;
            case 13:
                return 8192;
            case 14:
                return 16384;
            case 15:
                return 32768;
            case 16:
                return 65536;
            case 17:
                return 131072;
            case 18:
                return 262144;
            case 19:
                return 524288;
            case 20:
                return 1048576;
            case 21:
                return 2097152;
            case 22:
                return 4194304;
            case 23:
                return 8388608;
            default:
                return -1;
        }
    }

    private static int g(int i8) {
        switch (i8) {
            case 10:
                return 1;
            case 11:
                return 4;
            case 12:
                return 8;
            case 13:
                return 16;
            default:
                switch (i8) {
                    case 20:
                        return 32;
                    case 21:
                        return 64;
                    case 22:
                        return 128;
                    default:
                        switch (i8) {
                            case 30:
                                return 256;
                            case 31:
                                return 512;
                            case 32:
                                return 1024;
                            default:
                                switch (i8) {
                                    case 40:
                                        return 2048;
                                    case 41:
                                        return 4096;
                                    case 42:
                                        return 8192;
                                    default:
                                        switch (i8) {
                                            case 50:
                                                return 16384;
                                            case 51:
                                                return 32768;
                                            case 52:
                                                return 65536;
                                            default:
                                                return -1;
                                        }
                                }
                        }
                }
        }
    }

    private static int h(int i8) {
        if (i8 == 1 || i8 == 2) {
            return 25344;
        }
        switch (i8) {
            case 8:
            case 16:
            case 32:
                return 101376;
            case 64:
                return 202752;
            case 128:
            case 256:
                return 414720;
            case 512:
                return 921600;
            case 1024:
                return 1310720;
            case 2048:
            case 4096:
                return 2097152;
            case 8192:
                return 2228224;
            case 16384:
                return 5652480;
            case 32768:
            case 65536:
                return 9437184;
            case 131072:
            case 262144:
            case 524288:
                return 35651584;
            default:
                return -1;
        }
    }

    private static int i(int i8) {
        if (i8 == 66) {
            return 1;
        }
        if (i8 == 77) {
            return 2;
        }
        if (i8 == 88) {
            return 4;
        }
        if (i8 == 100) {
            return 8;
        }
        if (i8 == 110) {
            return 16;
        }
        if (i8 != 122) {
            return i8 != 244 ? -1 : 64;
        }
        return 32;
    }

    private static Integer j(String str) {
        int i8;
        if (str == null) {
            return null;
        }
        switch (str) {
            case "01":
                return 1;
            case "02":
                return 2;
            case "03":
                return 4;
            case "04":
                return 8;
            case "05":
                i8 = 16;
                break;
            case "06":
                i8 = 32;
                break;
            case "07":
                i8 = 64;
                break;
            case "08":
                i8 = 128;
                break;
            case "09":
                i8 = 256;
                break;
            case "10":
                i8 = 512;
                break;
            case "11":
                i8 = 1024;
                break;
            case "12":
                i8 = 2048;
                break;
            case "13":
                i8 = 4096;
                break;
            default:
                return null;
        }
        return Integer.valueOf(i8);
    }

    private static Integer k(String str) {
        int i8;
        if (str == null) {
            return null;
        }
        switch (str) {
            case "00":
                return 1;
            case "01":
                return 2;
            case "02":
                return 4;
            case "03":
                return 8;
            case "04":
                i8 = 16;
                break;
            case "05":
                i8 = 32;
                break;
            case "06":
                i8 = 64;
                break;
            case "07":
                i8 = 128;
                break;
            case "08":
                i8 = 256;
                break;
            case "09":
                i8 = 512;
                break;
            default:
                return null;
        }
        return Integer.valueOf(i8);
    }

    private static Pair<Integer, Integer> l(String str, String[] strArr) {
        int iO;
        if (strArr.length != 3) {
            p2.r.i("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
            return null;
        }
        try {
            if ("audio/mp4a-latm".equals(p2.v.h(Integer.parseInt(strArr[1], 16))) && (iO = O(Integer.parseInt(strArr[2]))) != -1) {
                return new Pair<>(Integer.valueOf(iO), 0);
            }
        } catch (NumberFormatException unused) {
            p2.r.i("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
        }
        return null;
    }

    public static String m(r1 r1Var) {
        Pair<Integer, Integer> pairQ;
        if ("audio/eac3-joc".equals(r1Var.f17538r)) {
            return "audio/eac3";
        }
        if (!"video/dolby-vision".equals(r1Var.f17538r) || (pairQ = q(r1Var)) == null) {
            return null;
        }
        int iIntValue = ((Integer) pairQ.first).intValue();
        if (iIntValue == 16 || iIntValue == 256) {
            return "video/hevc";
        }
        if (iIntValue == 512) {
            return "video/avc";
        }
        return null;
    }

    private static Pair<Integer, Integer> n(String str, String[] strArr, q2.c cVar) {
        StringBuilder sb;
        int i8;
        int i9;
        int i10;
        StringBuilder sb2;
        int i11;
        String string;
        if (strArr.length >= 4) {
            try {
                i8 = Integer.parseInt(strArr[1]);
                i9 = Integer.parseInt(strArr[2].substring(0, 2));
                i10 = Integer.parseInt(strArr[3]);
            } catch (NumberFormatException unused) {
                sb = new StringBuilder();
            }
            if (i8 != 0) {
                sb2 = new StringBuilder();
                sb2.append("Unknown AV1 profile: ");
                sb2.append(i8);
            } else {
                if (i10 != 8 && i10 != 10) {
                    sb = new StringBuilder();
                    sb.append("Unknown AV1 bit depth: ");
                    sb.append(i10);
                    string = sb.toString();
                    p2.r.i("MediaCodecUtil", string);
                    return null;
                }
                int i12 = i10 != 8 ? (cVar == null || !(cVar.f15990j != null || (i11 = cVar.f15989i) == 7 || i11 == 6)) ? 2 : 4096 : 1;
                int iF = f(i9);
                if (iF != -1) {
                    return new Pair<>(Integer.valueOf(i12), Integer.valueOf(iF));
                }
                sb2 = new StringBuilder();
                sb2.append("Unknown AV1 level: ");
                sb2.append(i9);
            }
            string = sb2.toString();
            p2.r.i("MediaCodecUtil", string);
            return null;
        }
        sb = new StringBuilder();
        sb.append("Ignoring malformed AV1 codec string: ");
        sb.append(str);
        string = sb.toString();
        p2.r.i("MediaCodecUtil", string);
        return null;
    }

    private static Pair<Integer, Integer> o(String str, String[] strArr) {
        StringBuilder sb;
        int i8;
        int i9;
        int i10;
        String string;
        if (strArr.length >= 2) {
            try {
                if (strArr[1].length() == 6) {
                    i9 = Integer.parseInt(strArr[1].substring(0, 2), 16);
                    i8 = Integer.parseInt(strArr[1].substring(4), 16);
                } else {
                    if (strArr.length < 3) {
                        p2.r.i("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
                        return null;
                    }
                    int i11 = Integer.parseInt(strArr[1]);
                    i8 = Integer.parseInt(strArr[2]);
                    i9 = i11;
                }
                i10 = i(i9);
            } catch (NumberFormatException unused) {
                sb = new StringBuilder();
            }
            if (i10 == -1) {
                string = "Unknown AVC profile: " + i9;
                p2.r.i("MediaCodecUtil", string);
                return null;
            }
            int iG = g(i8);
            if (iG != -1) {
                return new Pair<>(Integer.valueOf(i10), Integer.valueOf(iG));
            }
            sb = new StringBuilder();
            sb.append("Unknown AVC level: ");
            sb.append(i8);
            string = sb.toString();
            p2.r.i("MediaCodecUtil", string);
            return null;
        }
        sb = new StringBuilder();
        sb.append("Ignoring malformed AVC codec string: ");
        sb.append(str);
        string = sb.toString();
        p2.r.i("MediaCodecUtil", string);
        return null;
    }

    private static String p(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair<java.lang.Integer, java.lang.Integer> q(v0.r1 r6) {
        /*
            java.lang.String r0 = r6.f17535o
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            java.lang.String r2 = "\\."
            java.lang.String[] r0 = r0.split(r2)
            java.lang.String r2 = r6.f17538r
            java.lang.String r3 = "video/dolby-vision"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L1d
            java.lang.String r6 = r6.f17535o
            android.util.Pair r6 = w(r6, r0)
            return r6
        L1d:
            r2 = 0
            r3 = r0[r2]
            r3.hashCode()
            r4 = -1
            int r5 = r3.hashCode()
            switch(r5) {
                case 3004662: goto L6f;
                case 3006243: goto L64;
                case 3006244: goto L59;
                case 3199032: goto L4e;
                case 3214780: goto L43;
                case 3356560: goto L38;
                case 3624515: goto L2d;
                default: goto L2b;
            }
        L2b:
            r2 = -1
            goto L78
        L2d:
            java.lang.String r2 = "vp09"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L36
            goto L2b
        L36:
            r2 = 6
            goto L78
        L38:
            java.lang.String r2 = "mp4a"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L41
            goto L2b
        L41:
            r2 = 5
            goto L78
        L43:
            java.lang.String r2 = "hvc1"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L4c
            goto L2b
        L4c:
            r2 = 4
            goto L78
        L4e:
            java.lang.String r2 = "hev1"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L57
            goto L2b
        L57:
            r2 = 3
            goto L78
        L59:
            java.lang.String r2 = "avc2"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L62
            goto L2b
        L62:
            r2 = 2
            goto L78
        L64:
            java.lang.String r2 = "avc1"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L6d
            goto L2b
        L6d:
            r2 = 1
            goto L78
        L6f:
            java.lang.String r5 = "av01"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L78
            goto L2b
        L78:
            switch(r2) {
                case 0: goto L98;
                case 1: goto L91;
                case 2: goto L91;
                case 3: goto L8a;
                case 4: goto L8a;
                case 5: goto L83;
                case 6: goto L7c;
                default: goto L7b;
            }
        L7b:
            return r1
        L7c:
            java.lang.String r6 = r6.f17535o
            android.util.Pair r6 = y(r6, r0)
            return r6
        L83:
            java.lang.String r6 = r6.f17535o
            android.util.Pair r6 = l(r6, r0)
            return r6
        L8a:
            java.lang.String r6 = r6.f17535o
            android.util.Pair r6 = x(r6, r0)
            return r6
        L91:
            java.lang.String r6 = r6.f17535o
            android.util.Pair r6 = o(r6, r0)
            return r6
        L98:
            java.lang.String r1 = r6.f17535o
            q2.c r6 = r6.D
            android.util.Pair r6 = n(r1, r0, r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.v.q(v0.r1):android.util.Pair");
    }

    public static n r(String str, boolean z8, boolean z9) throws c {
        List<n> listS = s(str, z8, z9);
        if (listS.isEmpty()) {
            return null;
        }
        return listS.get(0);
    }

    public static synchronized List<n> s(String str, boolean z8, boolean z9) throws c {
        b bVar = new b(str, z8, z9);
        HashMap<b, List<n>> map = f14606b;
        List<n> list = map.get(bVar);
        if (list != null) {
            return list;
        }
        int i8 = m0.f15859a;
        ArrayList<n> arrayListT = t(bVar, i8 >= 21 ? new f(z8, z9) : new e());
        if (z8 && arrayListT.isEmpty() && 21 <= i8 && i8 <= 23) {
            arrayListT = t(bVar, new e());
            if (!arrayListT.isEmpty()) {
                p2.r.i("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + arrayListT.get(0).f14550a);
            }
        }
        e(str, arrayListT);
        com.google.common.collect.q qVarN = com.google.common.collect.q.n(arrayListT);
        map.put(bVar, qVarN);
        return qVarN;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0101 A[Catch: Exception -> 0x014f, TRY_ENTER, TryCatch #1 {Exception -> 0x014f, blocks: (B:3:0x0008, B:5:0x001b, B:60:0x0120, B:8:0x002d, B:11:0x0038, B:54:0x00f9, B:57:0x0101, B:59:0x0107, B:61:0x012a, B:62:0x014d), top: B:70:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x012a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.util.ArrayList<m1.n> t(m1.v.b r24, m1.v.d r25) throws m1.v.c {
        /*
            Method dump skipped, instructions count: 345
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.v.t(m1.v$b, m1.v$d):java.util.ArrayList");
    }

    public static List<n> u(List<n> list, final r1 r1Var) {
        ArrayList arrayList = new ArrayList(list);
        P(arrayList, new g() { // from class: m1.s
            @Override // m1.v.g
            public final int a(Object obj) {
                return v.L(r1Var, (n) obj);
            }
        });
        return arrayList;
    }

    public static n v() throws c {
        return r("audio/raw", false, false);
    }

    private static Pair<Integer, Integer> w(String str, String[] strArr) {
        StringBuilder sb;
        String str2;
        if (strArr.length < 3) {
            sb = new StringBuilder();
        } else {
            Matcher matcher = f14605a.matcher(strArr[1]);
            if (matcher.matches()) {
                str = matcher.group(1);
                Integer numK = k(str);
                if (numK == null) {
                    sb = new StringBuilder();
                    str2 = "Unknown Dolby Vision profile string: ";
                } else {
                    str = strArr[2];
                    Integer numJ = j(str);
                    if (numJ != null) {
                        return new Pair<>(numK, numJ);
                    }
                    sb = new StringBuilder();
                    str2 = "Unknown Dolby Vision level string: ";
                }
                sb.append(str2);
                sb.append(str);
                p2.r.i("MediaCodecUtil", sb.toString());
                return null;
            }
            sb = new StringBuilder();
        }
        sb.append("Ignoring malformed Dolby Vision codec string: ");
        sb.append(str);
        p2.r.i("MediaCodecUtil", sb.toString());
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.util.Pair<java.lang.Integer, java.lang.Integer> x(java.lang.String r6, java.lang.String[] r7) {
        /*
            int r0 = r7.length
            java.lang.String r1 = "Ignoring malformed HEVC codec string: "
            r2 = 0
            java.lang.String r3 = "MediaCodecUtil"
            r4 = 4
            if (r0 >= r4) goto L1c
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
        Le:
            r7.append(r1)
        L11:
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            p2.r.i(r3, r6)
            return r2
        L1c:
            java.util.regex.Pattern r0 = m1.v.f14605a
            r4 = 1
            r5 = r7[r4]
            java.util.regex.Matcher r0 = r0.matcher(r5)
            boolean r5 = r0.matches()
            if (r5 != 0) goto L31
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            goto Le
        L31:
            java.lang.String r6 = r0.group(r4)
            java.lang.String r0 = "1"
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto L3e
            goto L47
        L3e:
            java.lang.String r0 = "2"
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto L65
            r4 = 2
        L47:
            r6 = 3
            r6 = r7[r6]
            java.lang.Integer r7 = z(r6)
            if (r7 != 0) goto L5b
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = "Unknown HEVC level string: "
        L57:
            r7.append(r0)
            goto L11
        L5b:
            android.util.Pair r6 = new android.util.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r6.<init>(r0, r7)
            return r6
        L65:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = "Unknown HEVC profile string: "
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.v.x(java.lang.String, java.lang.String[]):android.util.Pair");
    }

    private static Pair<Integer, Integer> y(String str, String[] strArr) {
        StringBuilder sb;
        int i8;
        int i9;
        int iR;
        String string;
        if (strArr.length >= 3) {
            try {
                i8 = Integer.parseInt(strArr[1]);
                i9 = Integer.parseInt(strArr[2]);
                iR = R(i8);
            } catch (NumberFormatException unused) {
                sb = new StringBuilder();
            }
            if (iR == -1) {
                string = "Unknown VP9 profile: " + i8;
                p2.r.i("MediaCodecUtil", string);
                return null;
            }
            int iQ = Q(i9);
            if (iQ != -1) {
                return new Pair<>(Integer.valueOf(iR), Integer.valueOf(iQ));
            }
            sb = new StringBuilder();
            sb.append("Unknown VP9 level: ");
            sb.append(i9);
            string = sb.toString();
            p2.r.i("MediaCodecUtil", string);
            return null;
        }
        sb = new StringBuilder();
        sb.append("Ignoring malformed VP9 codec string: ");
        sb.append(str);
        string = sb.toString();
        p2.r.i("MediaCodecUtil", string);
        return null;
    }

    private static Integer z(String str) {
        int i8;
        if (str == null) {
            return null;
        }
        switch (str) {
            case "H30":
                return 2;
            case "H60":
                return 8;
            case "H63":
                i8 = 32;
                break;
            case "H90":
                i8 = 128;
                break;
            case "H93":
                i8 = 512;
                break;
            case "L30":
                return 1;
            case "L60":
                return 4;
            case "L63":
                return 16;
            case "L90":
                i8 = 64;
                break;
            case "L93":
                i8 = 256;
                break;
            case "H120":
                i8 = 2048;
                break;
            case "H123":
                i8 = 8192;
                break;
            case "H150":
                i8 = 32768;
                break;
            case "H153":
                i8 = 131072;
                break;
            case "H156":
                i8 = 524288;
                break;
            case "H180":
                i8 = 2097152;
                break;
            case "H183":
                i8 = 8388608;
                break;
            case "H186":
                i8 = 33554432;
                break;
            case "L120":
                i8 = 1024;
                break;
            case "L123":
                i8 = 4096;
                break;
            case "L150":
                i8 = 16384;
                break;
            case "L153":
                i8 = 65536;
                break;
            case "L156":
                i8 = 262144;
                break;
            case "L180":
                i8 = 1048576;
                break;
            case "L183":
                i8 = 4194304;
                break;
            case "L186":
                i8 = 16777216;
                break;
            default:
                return null;
        }
        return Integer.valueOf(i8);
    }
}

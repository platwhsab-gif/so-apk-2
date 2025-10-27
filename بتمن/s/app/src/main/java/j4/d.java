package j4;

import android.content.Context;
import android.media.audiofx.AudioEffect;
import android.media.audiofx.Equalizer;
import android.media.audiofx.LoudnessEnhancer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.metadata.icy.IcyInfo;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import i5.j;
import i5.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import o2.l;
import o2.u;
import o2.v;
import p2.m0;
import q2.y;
import u1.k0;
import u1.r0;
import u1.s0;
import u1.x;
import v0.e2;
import v0.j3;
import v0.k;
import v0.l;
import v0.p;
import v0.q2;
import v0.r;
import v0.r3;
import v0.t2;
import v0.u2;
import v0.w1;
import v0.w2;
import v0.w3;
import v0.x1;
import v0.z1;
import x0.e;

/* loaded from: classes.dex */
public class d implements k.c, u2.d, n1.e {
    private static Random M = new Random();
    private w1 A;
    private List<Object> B;
    private Map<String, Object> F;
    private j3 G;
    private Integer H;
    private x I;
    private Integer J;

    /* renamed from: g, reason: collision with root package name */
    private final Context f13517g;

    /* renamed from: h, reason: collision with root package name */
    private final k f13518h;

    /* renamed from: i, reason: collision with root package name */
    private final e f13519i;

    /* renamed from: j, reason: collision with root package name */
    private final e f13520j;

    /* renamed from: k, reason: collision with root package name */
    private c f13521k;

    /* renamed from: l, reason: collision with root package name */
    private long f13522l;

    /* renamed from: m, reason: collision with root package name */
    private long f13523m;

    /* renamed from: n, reason: collision with root package name */
    private long f13524n;

    /* renamed from: o, reason: collision with root package name */
    private Long f13525o;

    /* renamed from: p, reason: collision with root package name */
    private long f13526p;

    /* renamed from: q, reason: collision with root package name */
    private Integer f13527q;

    /* renamed from: r, reason: collision with root package name */
    private k.d f13528r;

    /* renamed from: s, reason: collision with root package name */
    private k.d f13529s;

    /* renamed from: t, reason: collision with root package name */
    private k.d f13530t;

    /* renamed from: v, reason: collision with root package name */
    private IcyInfo f13532v;

    /* renamed from: w, reason: collision with root package name */
    private IcyHeaders f13533w;

    /* renamed from: x, reason: collision with root package name */
    private int f13534x;

    /* renamed from: y, reason: collision with root package name */
    private x0.e f13535y;

    /* renamed from: z, reason: collision with root package name */
    private x1 f13536z;

    /* renamed from: u, reason: collision with root package name */
    private Map<String, x> f13531u = new HashMap();
    private List<AudioEffect> C = new ArrayList();
    private Map<String, AudioEffect> D = new HashMap();
    private int E = 0;
    private final Handler K = new Handler(Looper.getMainLooper());
    private final Runnable L = new a();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Handler handler;
            long j8;
            if (d.this.G == null) {
                return;
            }
            if (d.this.G.r() != d.this.f13524n) {
                d.this.j0();
            }
            int iQ = d.this.G.q();
            if (iQ == 2) {
                handler = d.this.K;
                j8 = 200;
            } else {
                if (iQ != 3) {
                    return;
                }
                if (d.this.G.j()) {
                    handler = d.this.K;
                    j8 = 500;
                } else {
                    handler = d.this.K;
                    j8 = 1000;
                }
            }
            handler.postDelayed(this, j8);
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13538a;

        static {
            int[] iArr = new int[c.values().length];
            f13538a = iArr;
            try {
                iArr[c.none.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13538a[c.loading.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    enum c {
        none,
        loading,
        buffering,
        ready,
        completed
    }

    public d(Context context, i5.c cVar, String str, Map<?, ?> map, List<Object> list) {
        this.f13517g = context;
        this.B = list;
        k kVar = new k(cVar, "com.ryanheise.just_audio.methods." + str);
        this.f13518h = kVar;
        kVar.e(this);
        this.f13519i = new e(cVar, "com.ryanheise.just_audio.events." + str);
        this.f13520j = new e(cVar, "com.ryanheise.just_audio.data." + str);
        this.f13521k = c.none;
        if (map != null) {
            Map map2 = (Map) map.get("androidLoadControl");
            if (map2 != null) {
                l.a aVarB = new l.a().c((int) (J0(map2.get("minBufferDuration")).longValue() / 1000), (int) (J0(map2.get("maxBufferDuration")).longValue() / 1000), (int) (J0(map2.get("bufferForPlaybackDuration")).longValue() / 1000), (int) (J0(map2.get("bufferForPlaybackAfterRebufferDuration")).longValue() / 1000)).d(((Boolean) map2.get("prioritizeTimeOverSizeThresholds")).booleanValue()).b((int) (J0(map2.get("backBufferDuration")).longValue() / 1000), false);
                if (map2.get("targetBufferBytes") != null) {
                    aVarB.e(((Integer) map2.get("targetBufferBytes")).intValue());
                }
                this.f13536z = aVarB.a();
            }
            Map map3 = (Map) map.get("androidLivePlaybackSpeedControl");
            if (map3 != null) {
                this.A = new k.b().c((float) ((Double) map3.get("fallbackMinPlaybackSpeed")).doubleValue()).b((float) ((Double) map3.get("fallbackMaxPlaybackSpeed")).doubleValue()).f((int) (J0(map3.get("minUpdateInterval")).longValue() / 1000)).g((float) ((Double) map3.get("proportionalControlFactor")).doubleValue()).d((int) (J0(map3.get("maxLiveOffsetErrorForUnitSpeed")).longValue() / 1000)).h((int) (J0(map3.get("targetLiveOffsetIncrementOnRebuffer")).longValue() / 1000)).e((float) ((Double) map3.get("minPossibleLiveOffsetSmoothingFactor")).doubleValue()).a();
            }
        }
    }

    private void B0() throws IllegalStateException, UnsupportedOperationException, IllegalArgumentException {
        if (this.G == null) {
            j3.a aVar = new j3.a(this.f13517g);
            x1 x1Var = this.f13536z;
            if (x1Var != null) {
                aVar.c(x1Var);
            }
            w1 w1Var = this.A;
            if (w1Var != null) {
                aVar.b(w1Var);
            }
            j3 j3VarA = aVar.a();
            this.G = j3VarA;
            W0(j3VarA.Q());
            this.G.C(this);
        }
    }

    private Map<String, Object> C0() {
        Equalizer equalizer = (Equalizer) this.D.get("AndroidEqualizer");
        ArrayList arrayList = new ArrayList();
        for (short s8 = 0; s8 < equalizer.getNumberOfBands(); s8 = (short) (s8 + 1)) {
            double d8 = equalizer.getBandFreqRange(s8)[0];
            Double.isNaN(d8);
            double d9 = equalizer.getBandFreqRange(s8)[1];
            Double.isNaN(d9);
            double centerFreq = equalizer.getCenterFreq(s8);
            Double.isNaN(centerFreq);
            double bandLevel = equalizer.getBandLevel(s8);
            Double.isNaN(bandLevel);
            arrayList.add(Q0("index", Short.valueOf(s8), "lowerFrequency", Double.valueOf(d8 / 1000.0d), "upperFrequency", Double.valueOf(d9 / 1000.0d), "centerFrequency", Double.valueOf(centerFreq / 1000.0d), "gain", Double.valueOf(bandLevel / 1000.0d)));
        }
        double d10 = equalizer.getBandLevelRange()[0];
        Double.isNaN(d10);
        double d11 = equalizer.getBandLevelRange()[1];
        Double.isNaN(d11);
        return Q0("parameters", Q0("minDecibels", Double.valueOf(d10 / 1000.0d), "maxDecibels", Double.valueOf(d11 / 1000.0d), "bands", arrayList));
    }

    private void D0(int i8, double d8) throws IllegalStateException, UnsupportedOperationException, IllegalArgumentException {
        ((Equalizer) this.D.get("AndroidEqualizer")).setBandLevel((short) i8, (short) Math.round(d8 * 1000.0d));
    }

    private x E0(Object obj) {
        Map map = (Map) obj;
        String str = (String) map.get("id");
        x xVar = this.f13531u.get(str);
        if (xVar != null) {
            return xVar;
        }
        x xVarW0 = w0(map);
        this.f13531u.put(str, xVarW0);
        return xVarW0;
    }

    private List<x> F0(Object obj) {
        if (!(obj instanceof List)) {
            throw new RuntimeException("List expected: " + obj);
        }
        List list = (List) obj;
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < list.size(); i8++) {
            arrayList.add(E0(list.get(i8)));
        }
        return arrayList;
    }

    private x[] G0(Object obj) {
        List<x> listF0 = F0(obj);
        x[] xVarArr = new x[listF0.size()];
        listF0.toArray(xVarArr);
        return xVarArr;
    }

    private long H0() {
        long j8 = this.f13526p;
        if (j8 != -9223372036854775807L) {
            return j8;
        }
        c cVar = this.f13521k;
        if (cVar != c.none && cVar != c.loading) {
            Long l8 = this.f13525o;
            return (l8 == null || l8.longValue() == -9223372036854775807L) ? this.G.getCurrentPosition() : this.f13525o.longValue();
        }
        long currentPosition = this.G.getCurrentPosition();
        if (currentPosition < 0) {
            return 0L;
        }
        return currentPosition;
    }

    private long I0() {
        c cVar = this.f13521k;
        if (cVar == c.none || cVar == c.loading) {
            return -9223372036854775807L;
        }
        return this.G.getDuration();
    }

    public static Long J0(Object obj) {
        return (obj == null || (obj instanceof Long)) ? (Long) obj : new Long(((Integer) obj).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void K0(k.d dVar) {
        dVar.a(new HashMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void L0(k.d dVar) {
        dVar.a(new HashMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void M0(k.d dVar) {
        dVar.a(new HashMap());
    }

    private void N0(x xVar, long j8, Integer num, k.d dVar) {
        this.f13526p = j8;
        this.f13527q = num;
        this.J = Integer.valueOf(num != null ? num.intValue() : 0);
        int i8 = b.f13538a[this.f13521k.ordinal()];
        if (i8 != 1) {
            if (i8 == 2) {
                R();
            }
            this.G.stop();
        }
        this.f13534x = 0;
        this.f13528r = dVar;
        g1();
        this.f13521k = c.loading;
        z0();
        this.I = xVar;
        this.G.c(xVar);
        this.G.D();
    }

    private void O0(double d8) throws IllegalStateException, UnsupportedOperationException, IllegalArgumentException {
        ((LoudnessEnhancer) this.D.get("AndroidLoudnessEnhancer")).setTargetGain((int) Math.round(d8 * 1000.0d));
    }

    static <T> T P0(Object obj, String str) {
        if (obj instanceof Map) {
            return (T) ((Map) obj).get(str);
        }
        return null;
    }

    static Map<String, Object> Q0(Object... objArr) {
        HashMap map = new HashMap();
        for (int i8 = 0; i8 < objArr.length; i8 += 2) {
            map.put((String) objArr[i8], objArr[i8 + 1]);
        }
        return map;
    }

    private void R() {
        U0("abort", "Connection aborted");
    }

    private void S() {
        k.d dVar = this.f13530t;
        if (dVar != null) {
            try {
                dVar.a(new HashMap());
            } catch (RuntimeException unused) {
            }
            this.f13530t = null;
            this.f13525o = null;
        }
    }

    private void U0(String str, String str2) {
        k.d dVar = this.f13528r;
        if (dVar != null) {
            dVar.b(str, str2, null);
            this.f13528r = null;
        }
        this.f13519i.b(str, str2, null);
    }

    private void V0(int i8, int i9, int i10) {
        e.C0223e c0223e = new e.C0223e();
        c0223e.c(i8);
        c0223e.d(i9);
        c0223e.f(i10);
        x0.e eVarA = c0223e.a();
        if (this.f13521k == c.loading) {
            this.f13535y = eVarA;
        } else {
            this.G.d(eVarA, false);
        }
    }

    private void W0(int i8) throws IllegalStateException, UnsupportedOperationException, IllegalArgumentException {
        this.H = i8 == 0 ? null : Integer.valueOf(i8);
        q0();
        if (this.H != null) {
            for (Object obj : this.B) {
                Map map = (Map) obj;
                AudioEffect audioEffectV0 = v0(obj, this.H.intValue());
                if (((Boolean) map.get("enabled")).booleanValue()) {
                    audioEffectV0.setEnabled(true);
                }
                this.C.add(audioEffectV0);
                this.D.put((String) map.get("type"), audioEffectV0);
            }
        }
        z0();
    }

    private void a1(Object obj) {
        Map map = (Map) obj;
        x xVar = this.f13531u.get((String) P0(map, "id"));
        if (xVar == null) {
            return;
        }
        String str = (String) P0(map, "type");
        str.hashCode();
        if (!str.equals("concatenating")) {
            if (str.equals("looping")) {
                a1(P0(map, "child"));
            }
        } else {
            ((u1.k) xVar).u0(x0((List) P0(map, "shuffleOrder")));
            Iterator it = ((List) P0(map, "children")).iterator();
            while (it.hasNext()) {
                a1(it.next());
            }
        }
    }

    private void e1() {
        this.K.removeCallbacks(this.L);
        this.K.post(this.L);
    }

    private boolean f1() {
        Integer numValueOf = Integer.valueOf(this.G.G());
        if (numValueOf.equals(this.J)) {
            return false;
        }
        this.J = numValueOf;
        return true;
    }

    private void g1() {
        this.f13522l = H0();
        this.f13523m = System.currentTimeMillis();
    }

    private boolean h1() {
        if (H0() == this.f13522l) {
            return false;
        }
        this.f13522l = H0();
        this.f13523m = System.currentTimeMillis();
        return true;
    }

    private void i0(String str, boolean z8) throws IllegalStateException {
        this.D.get(str).setEnabled(z8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0() {
        z0();
        k0();
    }

    private void k0() {
        Map<String, Object> map = this.F;
        if (map != null) {
            this.f13519i.a(map);
            this.F = null;
        }
    }

    private l.a p0() {
        return new u(this.f13517g, new v.b().e(m0.l0(this.f13517g, "just_audio")).c(true));
    }

    private void q0() {
        Iterator<AudioEffect> it = this.C.iterator();
        while (it.hasNext()) {
            it.next().release();
            it.remove();
        }
        this.D.clear();
    }

    private Map<String, Object> r0() {
        HashMap map = new HashMap();
        if (this.f13532v != null) {
            HashMap map2 = new HashMap();
            map2.put("title", this.f13532v.f4578h);
            map2.put("url", this.f13532v.f4579i);
            map.put("info", map2);
        }
        if (this.f13533w != null) {
            HashMap map3 = new HashMap();
            map3.put("bitrate", Integer.valueOf(this.f13533w.f4571g));
            map3.put("genre", this.f13533w.f4572h);
            map3.put("name", this.f13533w.f4573i);
            map3.put("metadataInterval", Integer.valueOf(this.f13533w.f4576l));
            map3.put("url", this.f13533w.f4574j);
            map3.put("isPublic", Boolean.valueOf(this.f13533w.f4575k));
            map.put("headers", map3);
        }
        return map;
    }

    private void s0() {
        this.f13525o = null;
        this.f13530t.a(new HashMap());
        this.f13530t = null;
    }

    private u1.k t0(Object obj) {
        return (u1.k) this.f13531u.get((String) obj);
    }

    private Map<String, Object> u0() {
        HashMap map = new HashMap();
        Long lValueOf = I0() == -9223372036854775807L ? null : Long.valueOf(I0() * 1000);
        j3 j3Var = this.G;
        this.f13524n = j3Var != null ? j3Var.r() : 0L;
        map.put("processingState", Integer.valueOf(this.f13521k.ordinal()));
        map.put("updatePosition", Long.valueOf(this.f13522l * 1000));
        map.put("updateTime", Long.valueOf(this.f13523m));
        map.put("bufferedPosition", Long.valueOf(Math.max(this.f13522l, this.f13524n) * 1000));
        map.put("icyMetadata", r0());
        map.put("duration", lValueOf);
        map.put("currentIndex", this.J);
        map.put("androidAudioSessionId", this.H);
        return map;
    }

    private AudioEffect v0(Object obj, int i8) throws IllegalStateException, UnsupportedOperationException, IllegalArgumentException {
        Map map = (Map) obj;
        String str = (String) map.get("type");
        str.hashCode();
        if (str.equals("AndroidEqualizer")) {
            return new Equalizer(0, i8);
        }
        if (!str.equals("AndroidLoudnessEnhancer")) {
            throw new IllegalArgumentException("Unknown AudioEffect type: " + map.get("type"));
        }
        if (Build.VERSION.SDK_INT < 19) {
            throw new RuntimeException("AndroidLoudnessEnhancer requires minSdkVersion >= 19");
        }
        int iRound = (int) Math.round(((Double) map.get("targetGain")).doubleValue() * 1000.0d);
        LoudnessEnhancer loudnessEnhancer = new LoudnessEnhancer(i8);
        loudnessEnhancer.setTargetGain(iRound);
        return loudnessEnhancer;
    }

    private x w0(Object obj) {
        Map map;
        String str;
        int i8;
        map = (Map) obj;
        str = (String) map.get("id");
        String str2 = (String) map.get("type");
        str2.hashCode();
        switch (str2) {
            case "concatenating":
                return new u1.k(false, ((Boolean) map.get("useLazyPreparation")).booleanValue(), x0((List) P0(map, "shuffleOrder")), G0(map.get("children")));
            case "hls":
                return new HlsMediaSource.Factory(p0()).a(new z1.c().f(Uri.parse((String) map.get("uri"))).d("application/x-mpegURL").a());
            case "dash":
                return new DashMediaSource.Factory(p0()).a(new z1.c().f(Uri.parse((String) map.get("uri"))).d("application/dash+xml").e(str).a());
            case "looping":
                Integer num = (Integer) map.get("count");
                x xVarE0 = E0(map.get("child"));
                int iIntValue = num.intValue();
                x[] xVarArr = new x[iIntValue];
                for (i8 = 0; i8 < iIntValue; i8++) {
                    xVarArr[i8] = xVarE0;
                }
                return new u1.k(xVarArr);
            case "clipping":
                Long lJ0 = J0(map.get("start"));
                Long lJ02 = J0(map.get("end"));
                return new u1.e(E0(map.get("child")), lJ0 != null ? lJ0.longValue() : 0L, lJ02 != null ? lJ02.longValue() : Long.MIN_VALUE);
            case "progressive":
                return new k0.b(p0()).b(new z1.c().f(Uri.parse((String) map.get("uri"))).e(str).a());
            case "silence":
                return new s0.b().b(J0(map.get("duration")).longValue()).c(str).a();
            default:
                throw new IllegalArgumentException("Unknown AudioSource type: " + map.get("type"));
        }
    }

    private r0 x0(List<Integer> list) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i8 = 0; i8 < size; i8++) {
            iArr[i8] = list.get(i8).intValue();
        }
        return new r0.a(iArr, M.nextLong());
    }

    private void z0() {
        new HashMap();
        this.F = u0();
    }

    @Override // v0.u2.d
    public /* synthetic */ void A(boolean z8) {
        w2.j(this, z8);
    }

    @Override // v0.u2.d
    public /* synthetic */ void A0(int i8) {
        w2.v(this, i8);
    }

    @Override // v0.u2.d
    public /* synthetic */ void B(int i8) {
        w2.s(this, i8);
    }

    @Override // v0.u2.d
    public /* synthetic */ void D(boolean z8) {
        w2.h(this, z8);
    }

    @Override // v0.u2.d
    public /* synthetic */ void E() {
        w2.w(this);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // i5.k.c
    public void F(j jVar, final k.d dVar) throws IllegalStateException, UnsupportedOperationException, IllegalArgumentException {
        String str;
        Object map;
        u1.k kVarT0;
        r0 r0VarX0;
        B0();
        try {
            try {
                String str2 = jVar.f12313a;
                char c8 = 65535;
                switch (str2.hashCode()) {
                    case -2058172951:
                        if (str2.equals("androidEqualizerBandSetGain")) {
                            c8 = 21;
                            break;
                        }
                        break;
                    case -1987605894:
                        if (str2.equals("setShuffleMode")) {
                            c8 = '\b';
                            break;
                        }
                        break;
                    case -1875704736:
                        if (str2.equals("setSkipSilence")) {
                            c8 = 6;
                            break;
                        }
                        break;
                    case -1540835818:
                        if (str2.equals("concatenatingInsertAll")) {
                            c8 = 14;
                            break;
                        }
                        break;
                    case -1484304041:
                        if (str2.equals("setShuffleOrder")) {
                            c8 = '\t';
                            break;
                        }
                        break;
                    case -704119678:
                        if (str2.equals("setCanUseNetworkResourcesForLiveStreamingWhilePaused")) {
                            c8 = 11;
                            break;
                        }
                        break;
                    case -345307082:
                        if (str2.equals("androidLoudnessEnhancerSetTargetGain")) {
                            c8 = 19;
                            break;
                        }
                        break;
                    case -104999328:
                        if (str2.equals("setAndroidAudioAttributes")) {
                            c8 = 17;
                            break;
                        }
                        break;
                    case -48357143:
                        if (str2.equals("setLoopMode")) {
                            c8 = 7;
                            break;
                        }
                        break;
                    case 3327206:
                        if (str2.equals("load")) {
                            c8 = 0;
                            break;
                        }
                        break;
                    case 3443508:
                        if (str2.equals("play")) {
                            c8 = 1;
                            break;
                        }
                        break;
                    case 3526264:
                        if (str2.equals("seek")) {
                            c8 = '\r';
                            break;
                        }
                        break;
                    case 106440182:
                        if (str2.equals("pause")) {
                            c8 = 2;
                            break;
                        }
                        break;
                    case 670514716:
                        if (str2.equals("setVolume")) {
                            c8 = 3;
                            break;
                        }
                        break;
                    case 845471111:
                        if (str2.equals("concatenatingRemoveRange")) {
                            c8 = 15;
                            break;
                        }
                        break;
                    case 986980643:
                        if (str2.equals("concatenatingMove")) {
                            c8 = 16;
                            break;
                        }
                        break;
                    case 1401390078:
                        if (str2.equals("setPitch")) {
                            c8 = 5;
                            break;
                        }
                        break;
                    case 1404354821:
                        if (str2.equals("setSpeed")) {
                            c8 = 4;
                            break;
                        }
                        break;
                    case 1454606831:
                        if (str2.equals("setPreferredPeakBitRate")) {
                            c8 = '\f';
                            break;
                        }
                        break;
                    case 1624925565:
                        if (str2.equals("androidEqualizerGetParameters")) {
                            c8 = 20;
                            break;
                        }
                        break;
                    case 1631191096:
                        if (str2.equals("setAutomaticallyWaitsToMinimizeStalling")) {
                            c8 = '\n';
                            break;
                        }
                        break;
                    case 2117606630:
                        if (str2.equals("audioEffectSetEnabled")) {
                            c8 = 18;
                            break;
                        }
                        break;
                }
                long jLongValue = -9223372036854775807L;
                switch (c8) {
                    case 0:
                        Long lJ0 = J0(jVar.a("initialPosition"));
                        Integer num = (Integer) jVar.a("initialIndex");
                        x xVarE0 = E0(jVar.a("audioSource"));
                        if (lJ0 != null) {
                            jLongValue = lJ0.longValue() / 1000;
                        }
                        N0(xVarE0, jLongValue, num, dVar);
                        break;
                    case 1:
                        S0(dVar);
                        break;
                    case 2:
                        R0();
                        map = new HashMap();
                        dVar.a(map);
                        break;
                    case 3:
                        d1((float) ((Double) jVar.a("volume")).doubleValue());
                        map = new HashMap();
                        dVar.a(map);
                        break;
                    case 4:
                        c1((float) ((Double) jVar.a("speed")).doubleValue());
                        map = new HashMap();
                        dVar.a(map);
                        break;
                    case 5:
                        Y0((float) ((Double) jVar.a("pitch")).doubleValue());
                        map = new HashMap();
                        dVar.a(map);
                        break;
                    case 6:
                        b1(((Boolean) jVar.a("enabled")).booleanValue());
                        map = new HashMap();
                        dVar.a(map);
                        break;
                    case 7:
                        X0(((Integer) jVar.a("loopMode")).intValue());
                        map = new HashMap();
                        dVar.a(map);
                        break;
                    case '\b':
                        Z0(((Integer) jVar.a("shuffleMode")).intValue() == 1);
                        map = new HashMap();
                        dVar.a(map);
                        break;
                    case '\t':
                        a1(jVar.a("audioSource"));
                        map = new HashMap();
                        dVar.a(map);
                        break;
                    case '\n':
                        map = new HashMap();
                        dVar.a(map);
                        break;
                    case 11:
                        map = new HashMap();
                        dVar.a(map);
                        break;
                    case '\f':
                        map = new HashMap();
                        dVar.a(map);
                        break;
                    case '\r':
                        Long lJ02 = J0(jVar.a("position"));
                        Integer num2 = (Integer) jVar.a("index");
                        if (lJ02 != null) {
                            jLongValue = lJ02.longValue() / 1000;
                        }
                        T0(jLongValue, num2, dVar);
                        break;
                    case 14:
                        t0(jVar.a("id")).S(((Integer) jVar.a("index")).intValue(), F0(jVar.a("children")), this.K, new Runnable() { // from class: j4.b
                            @Override // java.lang.Runnable
                            public final void run() {
                                d.K0(dVar);
                            }
                        });
                        kVarT0 = t0(jVar.a("id"));
                        r0VarX0 = x0((List) jVar.a("shuffleOrder"));
                        kVarT0.u0(r0VarX0);
                        break;
                    case 15:
                        t0(jVar.a("id")).p0(((Integer) jVar.a("startIndex")).intValue(), ((Integer) jVar.a("endIndex")).intValue(), this.K, new Runnable() { // from class: j4.c
                            @Override // java.lang.Runnable
                            public final void run() {
                                d.L0(dVar);
                            }
                        });
                        kVarT0 = t0(jVar.a("id"));
                        r0VarX0 = x0((List) jVar.a("shuffleOrder"));
                        kVarT0.u0(r0VarX0);
                        break;
                    case 16:
                        t0(jVar.a("id")).k0(((Integer) jVar.a("currentIndex")).intValue(), ((Integer) jVar.a("newIndex")).intValue(), this.K, new Runnable() { // from class: j4.a
                            @Override // java.lang.Runnable
                            public final void run() {
                                d.M0(dVar);
                            }
                        });
                        kVarT0 = t0(jVar.a("id"));
                        r0VarX0 = x0((List) jVar.a("shuffleOrder"));
                        kVarT0.u0(r0VarX0);
                        break;
                    case 17:
                        V0(((Integer) jVar.a("contentType")).intValue(), ((Integer) jVar.a("flags")).intValue(), ((Integer) jVar.a("usage")).intValue());
                        map = new HashMap();
                        dVar.a(map);
                        break;
                    case 18:
                        i0((String) jVar.a("type"), ((Boolean) jVar.a("enabled")).booleanValue());
                        map = new HashMap();
                        dVar.a(map);
                        break;
                    case 19:
                        O0(((Double) jVar.a("targetGain")).doubleValue());
                        map = new HashMap();
                        dVar.a(map);
                        break;
                    case 20:
                        map = C0();
                        dVar.a(map);
                        break;
                    case 21:
                        D0(((Integer) jVar.a("bandIndex")).intValue(), ((Double) jVar.a("gain")).doubleValue());
                        map = new HashMap();
                        dVar.a(map);
                        break;
                    default:
                        dVar.c();
                        break;
                }
            } catch (IllegalStateException e8) {
                e8.printStackTrace();
                str = "Illegal state: " + e8.getMessage();
                dVar.b(str, null, null);
                k0();
            } catch (Exception e9) {
                e9.printStackTrace();
                str = "Error: " + e9;
                dVar.b(str, null, null);
                k0();
            }
            k0();
        } catch (Throwable th) {
            k0();
            throw th;
        }
    }

    @Override // v0.u2.d
    public /* synthetic */ void H(float f8) {
        w2.D(this, f8);
    }

    @Override // v0.u2.d
    public void I(int i8) {
        if (i8 == 2) {
            h1();
            c cVar = this.f13521k;
            c cVar2 = c.buffering;
            if (cVar != cVar2 && cVar != c.loading) {
                this.f13521k = cVar2;
                j0();
            }
            e1();
            return;
        }
        if (i8 == 3) {
            if (this.G.j()) {
                g1();
            }
            this.f13521k = c.ready;
            j0();
            if (this.f13528r != null) {
                HashMap map = new HashMap();
                map.put("duration", I0() == -9223372036854775807L ? null : Long.valueOf(I0() * 1000));
                this.f13528r.a(map);
                this.f13528r = null;
                x0.e eVar = this.f13535y;
                if (eVar != null) {
                    this.G.d(eVar, false);
                    this.f13535y = null;
                }
            }
            if (this.f13530t != null) {
                s0();
                return;
            }
            return;
        }
        if (i8 != 4) {
            return;
        }
        c cVar3 = this.f13521k;
        c cVar4 = c.completed;
        if (cVar3 != cVar4) {
            g1();
            this.f13521k = cVar4;
            j0();
        }
        if (this.f13528r != null) {
            this.f13528r.a(new HashMap());
            this.f13528r = null;
            x0.e eVar2 = this.f13535y;
            if (eVar2 != null) {
                this.G.d(eVar2, false);
                this.f13535y = null;
            }
        }
        k.d dVar = this.f13529s;
        if (dVar != null) {
            dVar.a(new HashMap());
            this.f13529s = null;
        }
    }

    @Override // v0.u2.d
    public /* synthetic */ void J(x0.e eVar) {
        w2.a(this, eVar);
    }

    @Override // v0.u2.d
    public /* synthetic */ void M(boolean z8) {
        w2.x(this, z8);
    }

    @Override // v0.u2.d
    public /* synthetic */ void N(w3 w3Var) {
        w2.B(this, w3Var);
    }

    @Override // v0.u2.d
    public /* synthetic */ void P(int i8, boolean z8) {
        w2.f(this, i8, z8);
    }

    @Override // v0.u2.d
    public /* synthetic */ void Q(boolean z8, int i8) {
        w2.r(this, z8, i8);
    }

    public void R0() {
        if (this.G.j()) {
            this.G.o(false);
            g1();
            k.d dVar = this.f13529s;
            if (dVar != null) {
                dVar.a(new HashMap());
                this.f13529s = null;
            }
        }
    }

    public void S0(k.d dVar) {
        k.d dVar2;
        if (this.G.j()) {
            dVar.a(new HashMap());
            return;
        }
        k.d dVar3 = this.f13529s;
        if (dVar3 != null) {
            dVar3.a(new HashMap());
        }
        this.f13529s = dVar;
        this.G.o(true);
        g1();
        if (this.f13521k != c.completed || (dVar2 = this.f13529s) == null) {
            return;
        }
        dVar2.a(new HashMap());
        this.f13529s = null;
    }

    @Override // v0.u2.d
    public /* synthetic */ void T(p pVar) {
        w2.e(this, pVar);
    }

    public void T0(long j8, Integer num, k.d dVar) {
        c cVar = this.f13521k;
        if (cVar == c.none || cVar == c.loading) {
            dVar.a(new HashMap());
            return;
        }
        S();
        this.f13525o = Long.valueOf(j8);
        this.f13530t = dVar;
        try {
            this.G.i(num != null ? num.intValue() : this.G.G(), j8);
        } catch (RuntimeException e8) {
            this.f13530t = null;
            this.f13525o = null;
            throw e8;
        }
    }

    @Override // v0.u2.d
    public void X(q2 q2Var) {
        int i8;
        q2 q2Var2;
        Integer num;
        int iIntValue;
        StringBuilder sb;
        String message;
        String str;
        if (q2Var instanceof r) {
            r rVar = (r) q2Var;
            int i9 = rVar.f17519j;
            if (i9 == 0) {
                sb = new StringBuilder();
                sb.append("TYPE_SOURCE: ");
                message = rVar.m().getMessage();
            } else if (i9 != 1) {
                if (i9 != 2) {
                    sb = new StringBuilder();
                    str = "default ExoPlaybackException: ";
                } else {
                    sb = new StringBuilder();
                    str = "TYPE_UNEXPECTED: ";
                }
                sb.append(str);
                message = rVar.n().getMessage();
            } else {
                sb = new StringBuilder();
                sb.append("TYPE_RENDERER: ");
                message = rVar.l().getMessage();
            }
            sb.append(message);
            u4.b.b("AudioPlayer", sb.toString());
            i8 = rVar.f17519j;
            q2Var2 = rVar;
        } else {
            u4.b.b("AudioPlayer", "default PlaybackException: " + q2Var.getMessage());
            i8 = q2Var.f17515g;
            q2Var2 = q2Var;
        }
        U0(String.valueOf(i8), q2Var2.getMessage());
        this.f13534x++;
        if (!this.G.L() || (num = this.J) == null || this.f13534x > 5 || (iIntValue = num.intValue() + 1) >= this.G.A().t()) {
            return;
        }
        this.G.c(this.I);
        this.G.D();
        this.G.i(iIntValue, 0L);
    }

    public void X0(int i8) {
        this.G.W(i8);
    }

    @Override // v0.u2.d
    public /* synthetic */ void Y(u2 u2Var, u2.c cVar) {
        w2.g(this, u2Var, cVar);
    }

    public void Y0(float f8) {
        t2 t2VarR = this.G.R();
        if (t2VarR.f17663h == f8) {
            return;
        }
        this.G.b(new t2(t2VarR.f17662g, f8));
        z0();
    }

    @Override // v0.u2.d
    public /* synthetic */ void Z() {
        w2.u(this);
    }

    public void Z0(boolean z8) {
        this.G.T(z8);
    }

    @Override // v0.u2.d
    public /* synthetic */ void b(boolean z8) {
        w2.y(this, z8);
    }

    @Override // v0.u2.d
    public void b0(r3 r3Var, int i8) {
        if (this.f13526p != -9223372036854775807L || this.f13527q != null) {
            Integer num = this.f13527q;
            this.G.i(num != null ? num.intValue() : 0, this.f13526p);
            this.f13527q = null;
            this.f13526p = -9223372036854775807L;
        }
        if (f1()) {
            j0();
        }
        if (this.G.q() == 4) {
            try {
                if (this.G.j()) {
                    if (this.G.L()) {
                        this.G.O();
                    } else if (this.E == 0 && this.G.H() > 0) {
                        this.G.i(0, 0L);
                    }
                } else if (this.G.G() < this.G.H()) {
                    j3 j3Var = this.G;
                    j3Var.i(j3Var.G(), 0L);
                }
            } catch (Exception e8) {
                e8.printStackTrace();
            }
        }
        this.E = this.G.H();
    }

    public void b1(boolean z8) {
        this.G.U(z8);
    }

    @Override // v0.u2.d
    public /* synthetic */ void c0(boolean z8, int i8) {
        w2.n(this, z8, i8);
    }

    public void c1(float f8) {
        t2 t2VarR = this.G.R();
        if (t2VarR.f17662g == f8) {
            return;
        }
        this.G.b(new t2(f8, t2VarR.f17663h));
        if (this.G.j()) {
            g1();
        }
        z0();
    }

    @Override // v0.u2.d
    public void d0(u2.e eVar, u2.e eVar2, int i8) {
        g1();
        if (i8 == 0 || i8 == 1) {
            f1();
        }
        j0();
    }

    public void d1(float f8) {
        this.G.e(f8);
    }

    @Override // v0.u2.d
    public /* synthetic */ void e0(int i8, int i9) {
        w2.z(this, i8, i9);
    }

    @Override // v0.u2.d
    public /* synthetic */ void f0(q2 q2Var) {
        w2.q(this, q2Var);
    }

    @Override // v0.u2.d
    public /* synthetic */ void h(y yVar) {
        w2.C(this, yVar);
    }

    @Override // v0.u2.d, n1.e
    public void k(Metadata metadata) {
        for (int i8 = 0; i8 < metadata.d(); i8++) {
            Metadata.Entry entryC = metadata.c(i8);
            if (entryC instanceof IcyInfo) {
                this.f13532v = (IcyInfo) entryC;
                j0();
            }
        }
    }

    @Override // v0.u2.d
    public /* synthetic */ void l0(e2 e2Var) {
        w2.l(this, e2Var);
    }

    @Override // v0.u2.d
    public /* synthetic */ void m(d2.e eVar) {
        w2.c(this, eVar);
    }

    @Override // v0.u2.d
    public /* synthetic */ void m0(z1 z1Var, int i8) {
        w2.k(this, z1Var, i8);
    }

    @Override // v0.u2.d
    public /* synthetic */ void n0(u2.b bVar) {
        w2.b(this, bVar);
    }

    @Override // v0.u2.d
    public /* synthetic */ void o(t2 t2Var) {
        w2.o(this, t2Var);
    }

    @Override // v0.u2.d
    public /* synthetic */ void o0(boolean z8) {
        w2.i(this, z8);
    }

    @Override // v0.u2.d
    public /* synthetic */ void q(List list) {
        w2.d(this, list);
    }

    public void y0() {
        if (this.f13521k == c.loading) {
            R();
        }
        k.d dVar = this.f13529s;
        if (dVar != null) {
            dVar.a(new HashMap());
            this.f13529s = null;
        }
        this.f13531u.clear();
        this.I = null;
        q0();
        j3 j3Var = this.G;
        if (j3Var != null) {
            j3Var.a();
            this.G = null;
            this.f13521k = c.none;
            j0();
        }
        this.f13519i.c();
        this.f13520j.c();
    }

    @Override // v0.u2.d
    public /* synthetic */ void z(int i8) {
        w2.p(this, i8);
    }
}

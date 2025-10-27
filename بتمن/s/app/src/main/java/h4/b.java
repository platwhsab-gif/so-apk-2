package h4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.MicrophoneInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.KeyEvent;
import androidx.media.AudioAttributesCompat;
import androidx.media.a;
import i5.j;
import i5.k;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class b implements k.c {

    /* renamed from: i, reason: collision with root package name */
    private static a f11965i;

    /* renamed from: g, reason: collision with root package name */
    private i5.c f11966g;

    /* renamed from: h, reason: collision with root package name */
    private k f11967h;

    /* JADX INFO: Access modifiers changed from: private */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        private final Handler f11968a = new Handler(Looper.getMainLooper());

        /* renamed from: b, reason: collision with root package name */
        private List<b> f11969b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        private androidx.media.a f11970c;

        /* renamed from: d, reason: collision with root package name */
        private BroadcastReceiver f11971d;

        /* renamed from: e, reason: collision with root package name */
        private Context f11972e;

        /* renamed from: f, reason: collision with root package name */
        private AudioManager f11973f;

        /* renamed from: g, reason: collision with root package name */
        private Object f11974g;

        /* renamed from: h4.b$a$a, reason: collision with other inner class name */
        class C0122a extends AudioDeviceCallback {
            C0122a() {
            }

            @Override // android.media.AudioDeviceCallback
            public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
                a.this.o0("onAudioDevicesAdded", a.a0(audioDeviceInfoArr));
            }

            @Override // android.media.AudioDeviceCallback
            public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
                a.this.o0("onAudioDevicesRemoved", a.a0(audioDeviceInfoArr));
            }
        }

        /* renamed from: h4.b$a$b, reason: collision with other inner class name */
        class C0123b extends BroadcastReceiver {
            C0123b() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    a.this.o0("onBecomingNoisy", new Object[0]);
                }
            }
        }

        public a(Context context) {
            this.f11972e = context;
            this.f11973f = (AudioManager) context.getSystemService("audio");
            if (Build.VERSION.SDK_INT >= 23) {
                n0();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object A0(int i8, Double d8) {
            if (d8 != null) {
                this.f11973f.playSoundEffect(i8, (float) d8.doubleValue());
                return null;
            }
            this.f11973f.playSoundEffect(i8);
            return null;
        }

        private void B0() {
            if (this.f11971d != null) {
                return;
            }
            C0123b c0123b = new C0123b();
            this.f11971d = c0123b;
            this.f11972e.registerReceiver(c0123b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean D0(List<?> list) {
            if (this.f11970c != null) {
                return true;
            }
            Map map = (Map) list.get(0);
            a.b bVar = new a.b(((Integer) map.get("gainType")).intValue());
            bVar.e(new AudioManager.OnAudioFocusChangeListener() { // from class: h4.a
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final void onAudioFocusChange(int i8) {
                    this.f11964g.y0(i8);
                }
            });
            if (map.get("audioAttributes") != null) {
                bVar.c(V((Map) map.get("audioAttributes")));
            }
            if (map.get("willPauseWhenDucked") != null) {
                bVar.g(((Boolean) map.get("willPauseWhenDucked")).booleanValue());
            }
            androidx.media.a aVarA = bVar.a();
            this.f11970c = aVarA;
            boolean z8 = androidx.media.b.b(this.f11973f, aVarA) == 1;
            if (z8) {
                B0();
            }
            return z8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object E0(int i8) {
            b.g(29);
            this.f11973f.setAllowedCapturePolicy(i8);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object F0(boolean z8) {
            this.f11973f.setBluetoothScoOn(z8);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object G0(boolean z8) {
            this.f11973f.setMicrophoneMute(z8);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object H0(int i8) {
            this.f11973f.setMode(i8);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object I0(String str) {
            this.f11973f.setParameters(str);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object J0(int i8) {
            this.f11973f.setRingerMode(i8);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object K0(boolean z8) {
            this.f11973f.setSpeakerphoneOn(z8);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object L0(int i8, int i9, int i10) {
            this.f11973f.setStreamVolume(i8, i9, i10);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object M0() {
            this.f11973f.startBluetoothSco();
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object N0() {
            this.f11973f.stopBluetoothSco();
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object O0() {
            this.f11973f.unloadSoundEffects();
            return null;
        }

        private void P0() {
            Context context;
            BroadcastReceiver broadcastReceiver = this.f11971d;
            if (broadcastReceiver == null || (context = this.f11972e) == null) {
                return;
            }
            context.unregisterReceiver(broadcastReceiver);
            this.f11971d = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object S(int i8, int i9, int i10) {
            this.f11973f.adjustStreamVolume(i8, i9, i10);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object T(int i8, int i9, int i10) {
            this.f11973f.adjustSuggestedStreamVolume(i8, i9, i10);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object U(int i8, int i9) {
            this.f11973f.adjustVolume(i8, i9);
            return null;
        }

        private AudioAttributesCompat V(Map<?, ?> map) {
            AudioAttributesCompat.a aVar = new AudioAttributesCompat.a();
            if (map.get("contentType") != null) {
                aVar.b(((Integer) map.get("contentType")).intValue());
            }
            if (map.get("flags") != null) {
                aVar.c(((Integer) map.get("flags")).intValue());
            }
            if (map.get("usage") != null) {
                aVar.e(((Integer) map.get("usage")).intValue());
            }
            return aVar.a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object W(Map<?, ?> map) {
            b.g(19);
            this.f11973f.dispatchMediaKeyEvent(new KeyEvent(b.d(map.get("downTime")).longValue(), b.d(map.get("eventTime")).longValue(), ((Integer) map.get("action")).intValue(), ((Integer) map.get("code")).intValue(), ((Integer) map.get("repeat")).intValue(), ((Integer) map.get("metaState")).intValue(), ((Integer) map.get("deviceId")).intValue(), ((Integer) map.get("scancode")).intValue(), ((Integer) map.get("flags")).intValue(), ((Integer) map.get("source")).intValue()));
            return null;
        }

        private void Y() {
            this.f11973f.unregisterAudioDeviceCallback((AudioDeviceCallback) this.f11974g);
        }

        private static Map<String, Object> Z(AudioDeviceInfo audioDeviceInfo) {
            return b.f("id", Integer.valueOf(audioDeviceInfo.getId()), "productName", audioDeviceInfo.getProductName(), "address", audioDeviceInfo.getAddress(), "isSource", Boolean.valueOf(audioDeviceInfo.isSource()), "isSink", Boolean.valueOf(audioDeviceInfo.isSink()), "sampleRates", audioDeviceInfo.getSampleRates(), "channelMasks", audioDeviceInfo.getChannelMasks(), "channelIndexMasks", audioDeviceInfo.getChannelIndexMasks(), "channelCounts", audioDeviceInfo.getChannelCounts(), "encodings", audioDeviceInfo.getEncodings(), "type", Integer.valueOf(audioDeviceInfo.getType()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static List<?> a0(AudioDeviceInfo[] audioDeviceInfoArr) {
            ArrayList arrayList = new ArrayList();
            for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                arrayList.add(Z(audioDeviceInfo));
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean b() {
            if (this.f11972e == null) {
                return false;
            }
            P0();
            androidx.media.a aVar = this.f11970c;
            if (aVar == null) {
                return true;
            }
            int iA = androidx.media.b.a(this.f11973f, aVar);
            this.f11970c = null;
            return iA == 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object b0() {
            b.g(21);
            return Integer.valueOf(this.f11973f.generateAudioSessionId());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object c0() {
            b.g(29);
            return Integer.valueOf(this.f11973f.getAllowedCapturePolicy());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object d0(int i8) {
            b.g(23);
            ArrayList arrayList = new ArrayList();
            for (AudioDeviceInfo audioDeviceInfo : this.f11973f.getDevices(i8)) {
                String address = null;
                if (Build.VERSION.SDK_INT >= 28) {
                    address = audioDeviceInfo.getAddress();
                }
                arrayList.add(b.f("id", Integer.valueOf(audioDeviceInfo.getId()), "productName", audioDeviceInfo.getProductName(), "address", address, "isSource", Boolean.valueOf(audioDeviceInfo.isSource()), "isSink", Boolean.valueOf(audioDeviceInfo.isSink()), "sampleRates", b.e(audioDeviceInfo.getSampleRates()), "channelMasks", b.e(audioDeviceInfo.getChannelMasks()), "channelIndexMasks", b.e(audioDeviceInfo.getChannelIndexMasks()), "channelCounts", b.e(audioDeviceInfo.getChannelCounts()), "encodings", b.e(audioDeviceInfo.getEncodings()), "type", Integer.valueOf(audioDeviceInfo.getType())));
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object e0() throws IOException {
            b.g(28);
            ArrayList arrayList = new ArrayList();
            for (MicrophoneInfo microphoneInfo : this.f11973f.getMicrophones()) {
                ArrayList arrayList2 = new ArrayList();
                for (Pair<Float, Float> pair : microphoneInfo.getFrequencyResponse()) {
                    arrayList2.add(new ArrayList(Arrays.asList(Double.valueOf(((Float) pair.first).floatValue()), Double.valueOf(((Float) pair.second).floatValue()))));
                }
                ArrayList arrayList3 = new ArrayList();
                for (Pair<Integer, Integer> pair2 : microphoneInfo.getChannelMapping()) {
                    arrayList3.add(new ArrayList(Arrays.asList((Integer) pair2.first, (Integer) pair2.second)));
                }
                arrayList.add(b.f("description", microphoneInfo.getDescription(), "id", Integer.valueOf(microphoneInfo.getId()), "type", Integer.valueOf(microphoneInfo.getType()), "address", microphoneInfo.getAddress(), "location", Integer.valueOf(microphoneInfo.getLocation()), "group", Integer.valueOf(microphoneInfo.getGroup()), "indexInTheGroup", Integer.valueOf(microphoneInfo.getIndexInTheGroup()), "position", b.b(microphoneInfo.getPosition()), "orientation", b.b(microphoneInfo.getOrientation()), "frequencyResponse", arrayList2, "channelMapping", arrayList3, "sensitivity", Float.valueOf(microphoneInfo.getSensitivity()), "maxSpl", Float.valueOf(microphoneInfo.getMaxSpl()), "minSpl", Float.valueOf(microphoneInfo.getMinSpl()), "directionality", Integer.valueOf(microphoneInfo.getDirectionality())));
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object f0() {
            return Integer.valueOf(this.f11973f.getMode());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object g0(String str) {
            return this.f11973f.getParameters(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object h0(String str) {
            b.g(17);
            return this.f11973f.getProperty(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object i0() {
            return Integer.valueOf(this.f11973f.getRingerMode());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object j0(int i8) {
            return Integer.valueOf(this.f11973f.getStreamMaxVolume(i8));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object k0(int i8) {
            b.g(28);
            return Integer.valueOf(this.f11973f.getStreamMinVolume(i8));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object l0(int i8) {
            return Integer.valueOf(this.f11973f.getStreamVolume(i8));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object m0(int i8, int i9, int i10) {
            b.g(28);
            return Float.valueOf(this.f11973f.getStreamVolumeDb(i8, i9, i10));
        }

        private void n0() {
            C0122a c0122a = new C0122a();
            this.f11974g = c0122a;
            this.f11973f.registerAudioDeviceCallback(c0122a, this.f11968a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o0(String str, Object... objArr) {
            for (b bVar : this.f11969b) {
                bVar.f11967h.c(str, new ArrayList(Arrays.asList(objArr)));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object p0() {
            return Boolean.valueOf(this.f11973f.isBluetoothScoAvailableOffCall());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object q0() {
            return Boolean.valueOf(this.f11973f.isBluetoothScoOn());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object s0() {
            b.g(29);
            return Boolean.valueOf(AudioManager.isHapticPlaybackSupported());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object t0() {
            return Boolean.valueOf(this.f11973f.isMicrophoneMute());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object u0() {
            return Boolean.valueOf(this.f11973f.isMusicActive());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object v0() {
            return Boolean.valueOf(this.f11973f.isSpeakerphoneOn());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object w0(int i8) {
            b.g(23);
            return Boolean.valueOf(this.f11973f.isStreamMute(i8));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object x0() {
            b.g(21);
            return Boolean.valueOf(this.f11973f.isVolumeFixed());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void y0(int i8) {
            if (i8 == -1) {
                b();
            }
            o0("onAudioFocusChanged", Integer.valueOf(i8));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object z0() {
            this.f11973f.loadSoundEffects();
            return null;
        }

        public void C0(b bVar) {
            this.f11969b.remove(bVar);
        }

        public void R(b bVar) {
            this.f11969b.add(bVar);
        }

        public void X() {
            b();
            if (Build.VERSION.SDK_INT >= 23) {
                Y();
            }
            this.f11972e = null;
            this.f11973f = null;
        }

        public boolean r0() {
            return this.f11969b.size() == 0;
        }
    }

    public b(Context context, i5.c cVar) {
        if (f11965i == null) {
            f11965i = new a(context);
        }
        this.f11966g = cVar;
        this.f11967h = new k(cVar, "com.ryanheise.android_audio_manager");
        f11965i.R(this);
        this.f11967h.e(this);
    }

    static ArrayList<Double> b(MicrophoneInfo.Coordinate3F coordinate3F) {
        ArrayList<Double> arrayList = new ArrayList<>();
        arrayList.add(Double.valueOf(coordinate3F.x));
        arrayList.add(Double.valueOf(coordinate3F.y));
        arrayList.add(Double.valueOf(coordinate3F.z));
        return arrayList;
    }

    static Long d(Object obj) {
        return (obj == null || (obj instanceof Long)) ? (Long) obj : Long.valueOf(((Integer) obj).intValue());
    }

    static ArrayList<Integer> e(int[] iArr) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (int i8 : iArr) {
            arrayList.add(Integer.valueOf(i8));
        }
        return arrayList;
    }

    static Map<String, Object> f(Object... objArr) {
        HashMap map = new HashMap();
        for (int i8 = 0; i8 < objArr.length; i8 += 2) {
            map.put((String) objArr[i8], objArr[i8 + 1]);
        }
        return map;
    }

    static void g(int i8) {
        if (Build.VERSION.SDK_INT >= i8) {
            return;
        }
        throw new RuntimeException("Requires API level " + i8);
    }

    @Override // i5.k.c
    public void F(j jVar, k.d dVar) {
        List list;
        Object objValueOf;
        try {
            list = (List) jVar.f12314b;
            switch (jVar.f12313a) {
                case "requestAudioFocus":
                    objValueOf = Boolean.valueOf(f11965i.D0(list));
                    break;
                case "abandonAudioFocus":
                    objValueOf = Boolean.valueOf(f11965i.b());
                    break;
                case "dispatchMediaKeyEvent":
                    objValueOf = f11965i.W((Map) list.get(0));
                    break;
                case "isVolumeFixed":
                    objValueOf = f11965i.x0();
                    break;
                case "adjustStreamVolume":
                    objValueOf = f11965i.S(((Integer) list.get(0)).intValue(), ((Integer) list.get(1)).intValue(), ((Integer) list.get(2)).intValue());
                    break;
                case "adjustVolume":
                    objValueOf = f11965i.U(((Integer) list.get(0)).intValue(), ((Integer) list.get(1)).intValue());
                    break;
                case "adjustSuggestedStreamVolume":
                    objValueOf = f11965i.T(((Integer) list.get(0)).intValue(), ((Integer) list.get(1)).intValue(), ((Integer) list.get(2)).intValue());
                    break;
                case "getRingerMode":
                    objValueOf = f11965i.i0();
                    break;
                case "getStreamMaxVolume":
                    objValueOf = f11965i.j0(((Integer) list.get(0)).intValue());
                    break;
                case "getStreamMinVolume":
                    objValueOf = f11965i.k0(((Integer) list.get(0)).intValue());
                    break;
                case "getStreamVolume":
                    objValueOf = f11965i.l0(((Integer) list.get(0)).intValue());
                    break;
                case "getStreamVolumeDb":
                    objValueOf = f11965i.m0(((Integer) list.get(0)).intValue(), ((Integer) list.get(1)).intValue(), ((Integer) list.get(2)).intValue());
                    break;
                case "setRingerMode":
                    objValueOf = f11965i.J0(((Integer) list.get(0)).intValue());
                    break;
                case "setStreamVolume":
                    objValueOf = f11965i.L0(((Integer) list.get(0)).intValue(), ((Integer) list.get(1)).intValue(), ((Integer) list.get(2)).intValue());
                    break;
                case "isStreamMute":
                    objValueOf = f11965i.w0(((Integer) list.get(0)).intValue());
                    break;
                case "setSpeakerphoneOn":
                    objValueOf = f11965i.K0(((Boolean) list.get(0)).booleanValue());
                    break;
                case "isSpeakerphoneOn":
                    objValueOf = f11965i.v0();
                    break;
                case "setAllowedCapturePolicy":
                    objValueOf = f11965i.E0(((Integer) list.get(0)).intValue());
                    break;
                case "getAllowedCapturePolicy":
                    objValueOf = f11965i.c0();
                    break;
                case "isBluetoothScoAvailableOffCall":
                    objValueOf = f11965i.p0();
                    break;
                case "startBluetoothSco":
                    objValueOf = f11965i.M0();
                    break;
                case "stopBluetoothSco":
                    objValueOf = f11965i.N0();
                    break;
                case "setBluetoothScoOn":
                    objValueOf = f11965i.F0(((Boolean) list.get(0)).booleanValue());
                    break;
                case "isBluetoothScoOn":
                    objValueOf = f11965i.q0();
                    break;
                case "setMicrophoneMute":
                    objValueOf = f11965i.G0(((Boolean) list.get(0)).booleanValue());
                    break;
                case "isMicrophoneMute":
                    objValueOf = f11965i.t0();
                    break;
                case "setMode":
                    objValueOf = f11965i.H0(((Integer) list.get(0)).intValue());
                    break;
                case "getMode":
                    objValueOf = f11965i.f0();
                    break;
                case "isMusicActive":
                    objValueOf = f11965i.u0();
                    break;
                case "generateAudioSessionId":
                    objValueOf = f11965i.b0();
                    break;
                case "setParameters":
                    objValueOf = f11965i.I0((String) list.get(0));
                    break;
                case "getParameters":
                    objValueOf = f11965i.g0((String) list.get(0));
                    break;
                case "playSoundEffect":
                    objValueOf = f11965i.A0(((Integer) list.get(0)).intValue(), (Double) list.get(1));
                    break;
                case "loadSoundEffects":
                    objValueOf = f11965i.z0();
                    break;
                case "unloadSoundEffects":
                    objValueOf = f11965i.O0();
                    break;
                case "getProperty":
                    objValueOf = f11965i.h0((String) list.get(0));
                    break;
                case "getDevices":
                    objValueOf = f11965i.d0(((Integer) list.get(0)).intValue());
                    break;
                case "getMicrophones":
                    objValueOf = f11965i.e0();
                    break;
                case "isHapticPlaybackSupported":
                    objValueOf = f11965i.s0();
                    break;
                default:
                    dVar.c();
                    return;
            }
            dVar.a(objValueOf);
        } catch (Exception e8) {
            e8.printStackTrace();
            dVar.b("Error: " + e8, null, null);
        }
    }

    public void c() {
        this.f11967h.e(null);
        f11965i.C0(this);
        if (f11965i.r0()) {
            f11965i.X();
            f11965i = null;
        }
        this.f11967h = null;
        this.f11966g = null;
    }
}

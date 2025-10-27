package io.flutter.embedding.engine.systemchannels;

import android.os.Build;
import android.view.InputDevice;
import android.view.KeyEvent;
import i5.a;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final i5.a<Object> f12505a;

    public interface a {
        void a(boolean z8);
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final KeyEvent f12506a;

        /* renamed from: b, reason: collision with root package name */
        public final Character f12507b;

        public b(KeyEvent keyEvent, Character ch) {
            this.f12506a = keyEvent;
            this.f12507b = ch;
        }
    }

    public d(i5.c cVar) {
        this.f12505a = new i5.a<>(cVar, "flutter/keyevent", i5.f.f12311a);
    }

    private static a.e<Object> b(final a aVar) {
        return new a.e() { // from class: io.flutter.embedding.engine.systemchannels.c
            @Override // i5.a.e
            public final void a(Object obj) throws JSONException {
                d.d(aVar, obj);
            }
        };
    }

    private Map<String, Object> c(b bVar, boolean z8) {
        int productId;
        HashMap map = new HashMap();
        map.put("type", z8 ? "keyup" : "keydown");
        map.put("keymap", "android");
        map.put("flags", Integer.valueOf(bVar.f12506a.getFlags()));
        int vendorId = 0;
        map.put("plainCodePoint", Integer.valueOf(bVar.f12506a.getUnicodeChar(0)));
        map.put("codePoint", Integer.valueOf(bVar.f12506a.getUnicodeChar()));
        map.put("keyCode", Integer.valueOf(bVar.f12506a.getKeyCode()));
        map.put("scanCode", Integer.valueOf(bVar.f12506a.getScanCode()));
        map.put("metaState", Integer.valueOf(bVar.f12506a.getMetaState()));
        Character ch = bVar.f12507b;
        if (ch != null) {
            map.put("character", ch.toString());
        }
        map.put("source", Integer.valueOf(bVar.f12506a.getSource()));
        InputDevice device = InputDevice.getDevice(bVar.f12506a.getDeviceId());
        if (device == null || Build.VERSION.SDK_INT < 19) {
            productId = 0;
        } else {
            vendorId = device.getVendorId();
            productId = device.getProductId();
        }
        map.put("vendorId", Integer.valueOf(vendorId));
        map.put("productId", Integer.valueOf(productId));
        map.put("deviceId", Integer.valueOf(bVar.f12506a.getDeviceId()));
        map.put("repeatCount", Integer.valueOf(bVar.f12506a.getRepeatCount()));
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(a aVar, Object obj) throws JSONException {
        boolean z8 = false;
        if (obj != null) {
            try {
                z8 = ((JSONObject) obj).getBoolean("handled");
            } catch (JSONException e8) {
                u4.b.b("KeyEventChannel", "Unable to unpack JSON message: " + e8);
            }
        }
        aVar.a(z8);
    }

    public void e(b bVar, boolean z8, a aVar) {
        this.f12505a.d(c(bVar, z8), b(aVar));
    }
}

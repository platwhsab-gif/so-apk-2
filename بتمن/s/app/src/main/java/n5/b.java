package n5;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.pm.FeatureInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import i5.j;
import i5.k;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
class b implements k.c {

    /* renamed from: i, reason: collision with root package name */
    private static final String[] f15040i = new String[0];

    /* renamed from: g, reason: collision with root package name */
    private final ContentResolver f15041g;

    /* renamed from: h, reason: collision with root package name */
    private final PackageManager f15042h;

    b(ContentResolver contentResolver, PackageManager packageManager) {
        this.f15041g = contentResolver;
        this.f15042h = packageManager;
    }

    @SuppressLint({"HardwareIds"})
    private String a() {
        return Settings.Secure.getString(this.f15041g, "android_id");
    }

    private String[] b() {
        FeatureInfo[] systemAvailableFeatures = this.f15042h.getSystemAvailableFeatures();
        if (systemAvailableFeatures == null) {
            return f15040i;
        }
        String[] strArr = new String[systemAvailableFeatures.length];
        for (int i8 = 0; i8 < systemAvailableFeatures.length; i8++) {
            strArr[i8] = systemAvailableFeatures[i8].name;
        }
        return strArr;
    }

    private boolean c() {
        if (!Build.BRAND.startsWith("generic") || !Build.DEVICE.startsWith("generic")) {
            String str = Build.FINGERPRINT;
            if (!str.startsWith("generic") && !str.startsWith("unknown")) {
                String str2 = Build.HARDWARE;
                if (!str2.contains("goldfish") && !str2.contains("ranchu")) {
                    String str3 = Build.MODEL;
                    if (!str3.contains("google_sdk") && !str3.contains("Emulator") && !str3.contains("Android SDK built for x86") && !Build.MANUFACTURER.contains("Genymotion")) {
                        String str4 = Build.PRODUCT;
                        if (!str4.contains("sdk_google") && !str4.contains("google_sdk") && !str4.contains("sdk") && !str4.contains("sdk_x86") && !str4.contains("vbox86p") && !str4.contains("emulator") && !str4.contains("simulator")) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // i5.k.c
    public void F(j jVar, k.d dVar) {
        List listAsList;
        if (!jVar.f12313a.equals("getAndroidDeviceInfo")) {
            dVar.c();
            return;
        }
        HashMap map = new HashMap();
        map.put("board", Build.BOARD);
        map.put("bootloader", Build.BOOTLOADER);
        map.put("brand", Build.BRAND);
        map.put("device", Build.DEVICE);
        map.put("display", Build.DISPLAY);
        map.put("fingerprint", Build.FINGERPRINT);
        map.put("hardware", Build.HARDWARE);
        map.put("host", Build.HOST);
        map.put("id", Build.ID);
        map.put("manufacturer", Build.MANUFACTURER);
        map.put("model", Build.MODEL);
        map.put("product", Build.PRODUCT);
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 21) {
            map.put("supported32BitAbis", Arrays.asList(Build.SUPPORTED_32_BIT_ABIS));
            map.put("supported64BitAbis", Arrays.asList(Build.SUPPORTED_64_BIT_ABIS));
            listAsList = Arrays.asList(Build.SUPPORTED_ABIS);
        } else {
            String[] strArr = f15040i;
            map.put("supported32BitAbis", Arrays.asList(strArr));
            map.put("supported64BitAbis", Arrays.asList(strArr));
            listAsList = Arrays.asList(strArr);
        }
        map.put("supportedAbis", listAsList);
        map.put("tags", Build.TAGS);
        map.put("type", Build.TYPE);
        map.put("isPhysicalDevice", Boolean.valueOf(!c()));
        map.put("androidId", a());
        map.put("systemFeatures", Arrays.asList(b()));
        HashMap map2 = new HashMap();
        if (i8 >= 23) {
            map2.put("baseOS", Build.VERSION.BASE_OS);
            map2.put("previewSdkInt", Integer.valueOf(Build.VERSION.PREVIEW_SDK_INT));
            map2.put("securityPatch", Build.VERSION.SECURITY_PATCH);
        }
        map2.put("codename", Build.VERSION.CODENAME);
        map2.put("incremental", Build.VERSION.INCREMENTAL);
        map2.put("release", Build.VERSION.RELEASE);
        map2.put("sdkInt", Integer.valueOf(i8));
        map.put("version", map2);
        dVar.a(map);
    }
}

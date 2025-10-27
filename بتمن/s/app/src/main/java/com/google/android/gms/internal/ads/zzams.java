package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.util.Range;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@zzadh
/* loaded from: classes.dex */
public final class zzams {

    /* renamed from: b, reason: collision with root package name */
    private static List<MediaCodecInfo> f8129b;

    /* renamed from: a, reason: collision with root package name */
    private static Map<String, List<Map<String, Object>>> f8128a = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private static final Object f8130c = new Object();

    @TargetApi(21)
    private static Integer[] a(Range<Integer> range) {
        return new Integer[]{(Integer) range.getLower(), (Integer) range.getUpper()};
    }

    @TargetApi(16)
    public static List<Map<String, Object>> b(String str) {
        List<MediaCodecInfo> listEmptyList;
        ArrayList arrayList;
        Object obj = f8130c;
        synchronized (obj) {
            if (f8128a.containsKey(str)) {
                return f8128a.get(str);
            }
            try {
                synchronized (obj) {
                    if (f8129b == null) {
                        int i8 = Build.VERSION.SDK_INT;
                        if (i8 >= 21) {
                            listEmptyList = Arrays.asList(new MediaCodecList(0).getCodecInfos());
                        } else if (i8 >= 16) {
                            int codecCount = MediaCodecList.getCodecCount();
                            f8129b = new ArrayList(codecCount);
                            for (int i9 = 0; i9 < codecCount; i9++) {
                                f8129b.add(MediaCodecList.getCodecInfoAt(i9));
                            }
                        } else {
                            listEmptyList = Collections.emptyList();
                        }
                        f8129b = listEmptyList;
                    }
                    arrayList = new ArrayList();
                    for (MediaCodecInfo mediaCodecInfo : f8129b) {
                        if (!mediaCodecInfo.isEncoder() && Arrays.asList(mediaCodecInfo.getSupportedTypes()).contains(str)) {
                            HashMap map = new HashMap();
                            map.put("codecName", mediaCodecInfo.getName());
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
                            ArrayList arrayList2 = new ArrayList();
                            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : capabilitiesForType.profileLevels) {
                                arrayList2.add(new Integer[]{Integer.valueOf(codecProfileLevel.profile), Integer.valueOf(codecProfileLevel.level)});
                            }
                            map.put("profileLevels", arrayList2);
                            int i10 = Build.VERSION.SDK_INT;
                            if (i10 >= 21) {
                                MediaCodecInfo.VideoCapabilities videoCapabilities = capabilitiesForType.getVideoCapabilities();
                                map.put("bitRatesBps", a(videoCapabilities.getBitrateRange()));
                                map.put("widthAlignment", Integer.valueOf(videoCapabilities.getWidthAlignment()));
                                map.put("heightAlignment", Integer.valueOf(videoCapabilities.getHeightAlignment()));
                                map.put("frameRates", a(videoCapabilities.getSupportedFrameRates()));
                                map.put("widths", a(videoCapabilities.getSupportedWidths()));
                                map.put("heights", a(videoCapabilities.getSupportedHeights()));
                            }
                            if (i10 >= 23) {
                                map.put("instancesLimit", Integer.valueOf(capabilitiesForType.getMaxSupportedInstances()));
                            }
                            arrayList.add(map);
                        }
                    }
                    f8128a.put(str, arrayList);
                }
                return arrayList;
            } catch (LinkageError | RuntimeException e8) {
                HashMap map2 = new HashMap();
                map2.put("error", e8.getClass().getSimpleName());
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(map2);
                f8128a.put(str, arrayList3);
                return arrayList3;
            }
        }
    }
}

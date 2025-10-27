package com.google.android.gms.ads.internal;

import android.location.Location;
import android.os.Bundle;
import com.google.android.gms.internal.ads.zzadh;
import com.google.android.gms.internal.ads.zzjj;
import com.google.android.gms.internal.ads.zzjn;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

@zzadh
/* loaded from: classes.dex */
public final class zzp {
    private static String a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = new TreeSet(bundle.keySet()).iterator();
        while (it.hasNext()) {
            Object obj = bundle.get((String) it.next());
            sb.append(obj == null ? "null" : obj instanceof Bundle ? a((Bundle) obj) : obj.toString());
        }
        return sb.toString();
    }

    public static Object[] b(String str, zzjj zzjjVar, String str2, int i8, zzjn zzjnVar) {
        HashSet hashSet = new HashSet(Arrays.asList(str.split(",")));
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        arrayList.add(str2);
        if (hashSet.contains("formatString")) {
            arrayList.add(null);
        }
        if (hashSet.contains("networkType")) {
            arrayList.add(Integer.valueOf(i8));
        }
        if (hashSet.contains("birthday")) {
            arrayList.add(Long.valueOf(zzjjVar.f9280h));
        }
        if (hashSet.contains("extras")) {
            arrayList.add(a(zzjjVar.f9281i));
        }
        if (hashSet.contains("gender")) {
            arrayList.add(Integer.valueOf(zzjjVar.f9282j));
        }
        if (hashSet.contains("keywords")) {
            List<String> list = zzjjVar.f9283k;
            if (list != null) {
                arrayList.add(list.toString());
            } else {
                arrayList.add(null);
            }
        }
        if (hashSet.contains("isTestDevice")) {
            arrayList.add(Boolean.valueOf(zzjjVar.f9284l));
        }
        if (hashSet.contains("tagForChildDirectedTreatment")) {
            arrayList.add(Integer.valueOf(zzjjVar.f9285m));
        }
        if (hashSet.contains("manualImpressionsEnabled")) {
            arrayList.add(Boolean.valueOf(zzjjVar.f9286n));
        }
        if (hashSet.contains("publisherProvidedId")) {
            arrayList.add(zzjjVar.f9287o);
        }
        if (hashSet.contains("location")) {
            Location location = zzjjVar.f9289q;
            if (location != null) {
                arrayList.add(location.toString());
            } else {
                arrayList.add(null);
            }
        }
        if (hashSet.contains("contentUrl")) {
            arrayList.add(zzjjVar.f9290r);
        }
        if (hashSet.contains("networkExtras")) {
            arrayList.add(a(zzjjVar.f9291s));
        }
        if (hashSet.contains("customTargeting")) {
            arrayList.add(a(zzjjVar.f9292t));
        }
        if (hashSet.contains("categoryExclusions")) {
            List<String> list2 = zzjjVar.f9293u;
            if (list2 != null) {
                arrayList.add(list2.toString());
            } else {
                arrayList.add(null);
            }
        }
        if (hashSet.contains("requestAgent")) {
            arrayList.add(zzjjVar.f9294v);
        }
        if (hashSet.contains("requestPackage")) {
            arrayList.add(zzjjVar.f9295w);
        }
        if (hashSet.contains("isDesignedForFamilies")) {
            arrayList.add(Boolean.valueOf(zzjjVar.f9296x));
        }
        return arrayList.toArray();
    }
}

package g4;

import android.os.Bundle;
import com.pushpole.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class k {
    public static Bundle a(j jVar) {
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        for (String str : jVar.keySet()) {
            Object obj = jVar.get(str);
            bundle.putString(str, obj instanceof j ? ((j) obj).i().toString() : obj instanceof d ? ((d) obj).g() : String.valueOf(obj));
            if (str != null) {
                try {
                    if (!str.isEmpty()) {
                        Integer.parseInt(str.substring(1));
                        arrayList.add(str);
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        bundle.putString(Constants.a("\u0087\u008c\u0083x\u0086"), new d(arrayList).g());
        return bundle;
    }

    public static j b(Bundle bundle) {
        Cloneable cloneableC;
        j jVar = new j();
        for (String str : bundle.keySet()) {
            String strValueOf = String.valueOf(bundle.get(str));
            try {
            } catch (a unused) {
                jVar.put(str, strValueOf);
            }
            if (strValueOf.trim().startsWith("{") && strValueOf.trim().endsWith("}")) {
                cloneableC = j.d(strValueOf);
            } else if (strValueOf.trim().startsWith("[") && strValueOf.trim().endsWith("]")) {
                cloneableC = d.c(strValueOf);
            } else {
                jVar.put(str, strValueOf);
            }
            jVar.put(str, cloneableC);
        }
        return jVar;
    }

    public static j c(Map<String, String> map) {
        Cloneable cloneableC;
        j jVar = new j();
        for (String str : map.keySet()) {
            String strValueOf = String.valueOf(map.get(str));
            try {
            } catch (a unused) {
                jVar.put(str, strValueOf);
            }
            if (strValueOf.trim().startsWith("{") && strValueOf.trim().endsWith("}")) {
                cloneableC = j.d(strValueOf);
            } else if (strValueOf.trim().startsWith("[") && strValueOf.trim().endsWith("]")) {
                cloneableC = d.c(strValueOf);
            } else {
                jVar.put(str, strValueOf);
            }
            jVar.put(str, cloneableC);
        }
        return jVar;
    }

    public static Map<String, String> d(j jVar) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (String str : jVar.keySet()) {
            Object obj = jVar.get(str);
            map.put(str, obj instanceof j ? ((j) obj).i().toString() : obj instanceof d ? ((d) obj).g() : String.valueOf(obj));
            if (str != null) {
                try {
                    if (!str.isEmpty()) {
                        Integer.parseInt(str.substring(1));
                        arrayList.add(str);
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        map.put(Constants.a("\u0087\u008c\u0083x\u0086"), new d(arrayList).g());
        return map;
    }
}

package l4;

import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private final String f14338a;

    /* renamed from: b, reason: collision with root package name */
    private final List<Object> f14339b;

    public d(String str, List<Object> list) {
        this.f14338a = str;
        this.f14339b = list == null ? new ArrayList<>() : list;
    }

    private static Map<String, Object> a(Map<Object, Object> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            map2.put(j(entry.getKey()), value instanceof Map ? a((Map) value) : j(value));
        }
        return map2;
    }

    private String[] c(List<Object> list) {
        return (String[]) h(list).toArray(new String[0]);
    }

    private Object[] g(List<Object> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<Object> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(k(it.next()));
            }
        }
        return arrayList.toArray(new Object[0]);
    }

    private List<String> h(List<Object> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<Object> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(j(it.next()));
            }
        }
        return arrayList;
    }

    private static String j(Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof byte[])) {
            return obj instanceof Map ? a((Map) obj).toString() : obj.toString();
        }
        ArrayList arrayList = new ArrayList();
        for (byte b8 : (byte[]) obj) {
            arrayList.add(Integer.valueOf(b8));
        }
        return arrayList.toString();
    }

    private static Object k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (m4.a.f14681c) {
            Log.d("Sqflite", "arg " + obj.getClass().getCanonicalName() + " " + j(obj));
        }
        if (obj instanceof List) {
            List list = (List) obj;
            byte[] bArr = new byte[list.size()];
            for (int i8 = 0; i8 < list.size(); i8++) {
                bArr[i8] = (byte) ((Integer) list.get(i8)).intValue();
            }
            obj = bArr;
        }
        if (m4.a.f14681c) {
            Log.d("Sqflite", "arg " + obj.getClass().getCanonicalName() + " " + j(obj));
        }
        return obj;
    }

    public String[] b() {
        return c(this.f14339b);
    }

    public List<Object> d() {
        return this.f14339b;
    }

    public String e() {
        return this.f14338a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str = this.f14338a;
        if (str != null) {
            if (!str.equals(dVar.f14338a)) {
                return false;
            }
        } else if (dVar.f14338a != null) {
            return false;
        }
        if (this.f14339b.size() != dVar.f14339b.size()) {
            return false;
        }
        for (int i8 = 0; i8 < this.f14339b.size(); i8++) {
            if ((this.f14339b.get(i8) instanceof byte[]) && (dVar.f14339b.get(i8) instanceof byte[])) {
                if (!Arrays.equals((byte[]) this.f14339b.get(i8), (byte[]) dVar.f14339b.get(i8))) {
                    return false;
                }
            } else if (!this.f14339b.get(i8).equals(dVar.f14339b.get(i8))) {
                return false;
            }
        }
        return true;
    }

    public Object[] f() {
        return g(this.f14339b);
    }

    public int hashCode() {
        String str = this.f14338a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public d i() {
        if (this.f14339b.size() == 0) {
            return this;
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        int length = this.f14338a.length();
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = this.f14338a.charAt(i10);
            if (cCharAt != '?') {
                sb.append(cCharAt);
            } else {
                int i11 = i10 + 1;
                if (i11 < length && Character.isDigit(this.f14338a.charAt(i11))) {
                    return this;
                }
                i8++;
                if (i9 >= this.f14339b.size()) {
                    return this;
                }
                int i12 = i9 + 1;
                Object obj = this.f14339b.get(i9);
                if ((obj instanceof Integer) || (obj instanceof Long)) {
                    sb.append(obj.toString());
                    i9 = i12;
                } else {
                    arrayList.add(obj);
                    i9 = i12;
                    sb.append(cCharAt);
                }
            }
        }
        return i8 != this.f14339b.size() ? this : new d(sb.toString(), arrayList);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f14338a);
        List<Object> list = this.f14339b;
        if (list == null || list.isEmpty()) {
            str = "";
        } else {
            str = " " + h(this.f14339b);
        }
        sb.append(str);
        return sb.toString();
    }
}

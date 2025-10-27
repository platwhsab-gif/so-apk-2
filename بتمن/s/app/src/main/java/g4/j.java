package g4;

import com.pushpole.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class j extends HashMap<String, Object> {
    public j() {
    }

    public j(Map<String, Object> map) {
        super(map);
    }

    public static j d(String str) throws a {
        try {
            return g(new JSONObject(str));
        } catch (NullPointerException | JSONException e8) {
            throw new a(e8);
        }
    }

    public static j g(JSONObject jSONObject) throws a {
        try {
            j jVar = new j();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objD = jSONObject.get(next);
                if (objD instanceof JSONObject) {
                    objD = g((JSONObject) objD);
                } else if (objD instanceof JSONArray) {
                    objD = d.d((JSONArray) objD);
                }
                jVar.put(next, objD);
            }
            return jVar;
        } catch (NullPointerException | JSONException e8) {
            throw new a(e8);
        }
    }

    public final int c(String str, int i8) {
        Object obj = get(str);
        return obj == null ? i8 : obj instanceof String ? Integer.parseInt((String) obj) : ((Integer) obj).intValue();
    }

    public final j f(String str, j jVar) {
        Object obj = get(str);
        if (obj == null) {
            return jVar;
        }
        if ((obj instanceof String) && ((String) obj).length() == 0) {
            return jVar;
        }
        try {
            return (j) obj;
        } catch (Exception unused) {
            com.pushpole.sdk.internal.log.f.t("getPack raised ClassCastException. key is " + str + " value is " + obj, new Object[0]);
            return null;
        }
    }

    public final String h(String str, String str2) {
        Object obj = get(str);
        if (obj == null) {
            return str2;
        }
        if (!(obj instanceof String) && (!str.equals(Constants.a("\u0086\u0087t\u0087\u0088\u0086")) || !obj.toString().equals("0"))) {
            com.pushpole.sdk.internal.log.f.q("attempt to use getString on non-string value. key=" + str + " string.valueOf(value): " + obj, new Object[0]);
        }
        return String.valueOf(obj);
    }

    public final JSONObject i() {
        JSONObject jSONObject = new JSONObject();
        for (String str : keySet()) {
            Object objK = get(str);
            try {
                if (objK instanceof j) {
                    objK = ((j) objK).i();
                } else if (objK instanceof d) {
                    objK = ((d) objK).k();
                }
                jSONObject.put(str, objK);
            } catch (JSONException unused) {
                com.pushpole.sdk.internal.log.f.q(null, "Error rendering json string from pack");
            }
        }
        return jSONObject;
    }

    public final void j(String str, long j8) {
        put(str, Long.valueOf(j8));
    }

    public final boolean k(String str, boolean z8) {
        Object obj = get(str);
        return obj == null ? z8 : obj instanceof String ? Boolean.parseBoolean((String) obj) : ((Boolean) obj).booleanValue();
    }

    public final long m(String str) {
        Object obj = get(str);
        if (obj == null) {
            return 0L;
        }
        return obj instanceof String ? Long.parseLong((String) obj) : ((Long) obj).longValue();
    }

    public final void n(String str, int i8) {
        put(str, Integer.valueOf(i8));
    }

    public final void p(String str, boolean z8) {
        put(str, Boolean.valueOf(z8));
    }

    public final d q(String str) {
        Object obj = get(str);
        if (obj == null) {
            return null;
        }
        try {
            return (d) obj;
        } catch (Exception unused) {
            com.pushpole.sdk.internal.log.f.t("getListPack raised ClassCastException. key is " + str + " value is " + obj, new Object[0]);
            return null;
        }
    }
}

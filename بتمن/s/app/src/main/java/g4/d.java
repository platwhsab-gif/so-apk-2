package g4;

import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class d extends ArrayList<Object> {
    public d() {
    }

    public d(Collection<String> collection) {
        super(collection);
    }

    public static d c(String str) throws a {
        try {
            return d(new JSONArray(str));
        } catch (NullPointerException | JSONException e8) {
            throw new a(e8);
        }
    }

    public static d d(JSONArray jSONArray) throws a {
        try {
            d dVar = new d();
            for (int i8 = 0; i8 < jSONArray.length(); i8++) {
                Object objD = jSONArray.get(i8);
                if (objD instanceof JSONObject) {
                    objD = j.g((JSONObject) objD);
                } else if (objD instanceof JSONArray) {
                    objD = d((JSONArray) objD);
                }
                dVar.add(objD);
            }
            return dVar;
        } catch (NullPointerException | JSONException e8) {
            throw new a(e8);
        }
    }

    public final String g() {
        return k().toString();
    }

    public final String i(int i8) {
        return String.valueOf(get(i8));
    }

    public final j j(int i8) {
        return (j) get(i8);
    }

    public final JSONArray k() {
        JSONArray jSONArray = new JSONArray();
        for (int i8 = 0; i8 < size(); i8++) {
            Object objI = get(i8);
            if (objI instanceof d) {
                objI = ((d) objI).k();
            } else if (objI instanceof j) {
                objI = ((j) objI).i();
            }
            jSONArray.put(objI);
        }
        return jSONArray;
    }
}

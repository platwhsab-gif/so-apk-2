package anywheresoftware.b4a.objects.collections;

import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.collections.Map;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

@BA.Version(1.1f)
@BA.ShortName("JSONParser")
/* loaded from: classes.dex */
public class JSONParser extends AbsObjectWrapper<JSONTokener> {
    public void Initialize(String Text) {
        JSONTokener j = new JSONTokener(Text);
        setObject(j);
    }

    public Map NextObject() throws JSONException {
        Object o = getObject().nextValue();
        if (!(o instanceof JSONObject)) {
            throw new RuntimeException("JSON Object expected.");
        }
        Map m = new Map();
        m.setObject(convertObjToMap((JSONObject) o));
        return m;
    }

    public List NextArray() throws JSONException {
        Object o = getObject().nextValue();
        if (!(o instanceof JSONArray)) {
            throw new RuntimeException("JSON Array expected.");
        }
        List l = new List();
        l.setObject(convertObjToList((JSONArray) o));
        return l;
    }

    public Object NextValue() throws JSONException {
        Object o = getObject().nextValue();
        if ((o instanceof JSONObject) || (o instanceof JSONArray)) {
            throw new RuntimeException("Simple value expected.");
        }
        return o;
    }

    private Map.MyMap convertObjToMap(JSONObject j) throws JSONException {
        Map.MyMap m = new Map.MyMap();
        Iterator<String> it = j.keys();
        while (it.hasNext()) {
            String key = it.next();
            Object value = j.get(key);
            if (JSONObject.NULL.equals(value)) {
                m.put(key, null);
            } else if (value instanceof JSONObject) {
                m.put(key, convertObjToMap((JSONObject) value));
            } else if (value instanceof JSONArray) {
                m.put(key, convertObjToList((JSONArray) value));
            } else {
                m.put(key, value);
            }
        }
        return m;
    }

    private ArrayList<Object> convertObjToList(JSONArray ja) throws JSONException {
        ArrayList<Object> a = new ArrayList<>(ja.length());
        for (int i = 0; i < ja.length(); i++) {
            Object value = ja.get(i);
            if (JSONObject.NULL.equals(value)) {
                a.add(null);
            } else if (value instanceof JSONObject) {
                a.add(convertObjToMap((JSONObject) value));
            } else if (value instanceof JSONArray) {
                a.add(convertObjToList((JSONArray) value));
            } else {
                a.add(value);
            }
        }
        return a;
    }

    @BA.ShortName("JSONGenerator")
    public static class JSONGenerator {
        Object json;

        public void Initialize(Map Map) throws Exception {
            this.json = convertMapToJO(Map.getObject());
        }

        public void Initialize2(List List) throws Exception {
            this.json = convertListToJA(List.getObject());
        }

        public String ToString() {
            if (this.json == null) {
                throw new RuntimeException("JSON was not initialized.");
            }
            return this.json instanceof JSONObject ? ((JSONObject) this.json).toString() : ((JSONArray) this.json).toString();
        }

        public String ToPrettyString(int Indent) throws JSONException {
            if (this.json == null) {
                throw new RuntimeException("JSON was not initialized.");
            }
            return this.json instanceof JSONObject ? ((JSONObject) this.json).toString(Indent) : ((JSONArray) this.json).toString(Indent);
        }

        private JSONObject convertMapToJO(Map.MyMap map) throws JSONException, IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            JSONObject j = new JSONObject();
            for (Map.Entry<Object, Object> e : map.entrySet()) {
                String key = String.valueOf(e.getKey());
                Object o = e.getValue();
                if (o instanceof Map.MyMap) {
                    j.put(key, convertMapToJO((Map.MyMap) o));
                } else if (o instanceof Map) {
                    j.put(key, convertMapToJO(((Map) o).getObject()));
                } else if (o instanceof java.util.List) {
                    j.put(key, convertListToJA((java.util.List) o));
                } else if (o instanceof List) {
                    j.put(key, convertListToJA(((List) o).getObject()));
                } else if (o == null) {
                    j.put(key, JSONObject.NULL);
                } else if (o.getClass().isArray()) {
                    j.put(key, convertListToJA(arrayToList(o).getObject()));
                } else {
                    j.put(key, o);
                }
            }
            return j;
        }

        private JSONArray convertListToJA(java.util.List<Object> list) throws JSONException, IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            JSONArray ja = new JSONArray();
            for (Object o : list) {
                if (o instanceof Map.MyMap) {
                    ja.put(convertMapToJO((Map.MyMap) o));
                } else if (o instanceof Map) {
                    ja.put(convertMapToJO(((Map) o).getObject()));
                } else if (o instanceof java.util.List) {
                    ja.put(convertListToJA((java.util.List) o));
                } else if (o instanceof List) {
                    ja.put(convertListToJA(((List) o).getObject()));
                } else if (o == null) {
                    ja.put(JSONObject.NULL);
                } else if (o.getClass().isArray()) {
                    ja.put(convertListToJA(arrayToList(o).getObject()));
                } else {
                    ja.put(o);
                }
            }
            return ja;
        }

        private List arrayToList(Object o) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            if (!o.getClass().getComponentType().isPrimitive()) {
                List l = Common.ArrayToList((Object[]) o);
                return l;
            }
            List l2 = (List) Common.class.getMethod("ArrayToList", o.getClass()).invoke(null, o);
            return l2;
        }
    }
}

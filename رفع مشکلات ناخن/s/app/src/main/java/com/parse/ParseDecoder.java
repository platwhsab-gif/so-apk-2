package com.parse;

import com.parse.codec.binary.Base64;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
class ParseDecoder {
    ParseDecoder() {
    }

    List<Object> convertJSONArrayToList(JSONArray array) {
        List<Object> list = new ArrayList<>();
        for (int i = 0; i < array.length(); i++) {
            list.add(decode(array.opt(i)));
        }
        return list;
    }

    Map<String, Object> convertJSONObjectToMap(JSONObject object) {
        Map<String, Object> outputMap = new HashMap<>();
        Iterator<String> it = object.keys();
        while (it.hasNext()) {
            String key = it.next();
            Object value = object.opt(key);
            outputMap.put(key, decode(value));
        }
        return outputMap;
    }

    protected ParseObject decodePointer(String className, String objectId) {
        return ParseObject.createWithoutData(className, objectId);
    }

    public Object decode(Object object) {
        if (object instanceof JSONArray) {
            return convertJSONArrayToList((JSONArray) object);
        }
        if (object instanceof JSONObject) {
            JSONObject jsonObject = (JSONObject) object;
            String opString = jsonObject.optString("__op", null);
            if (opString != null) {
                try {
                    return ParseFieldOperations.decode(jsonObject, this);
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
            String typeString = jsonObject.optString("__type", null);
            if (typeString == null) {
                return convertJSONObjectToMap(jsonObject);
            }
            if (typeString.equals("Date")) {
                String iso = jsonObject.optString("iso");
                return Parse.stringToDate(iso);
            }
            if (typeString.equals("Bytes")) {
                String base64 = jsonObject.optString("base64");
                return Base64.decodeBase64(base64);
            }
            if (typeString.equals("Pointer")) {
                return decodePointer(jsonObject.optString("className"), jsonObject.optString("objectId"));
            }
            if (typeString.equals("File")) {
                return new ParseFile(jsonObject.optString("name"), jsonObject.optString("url"));
            }
            if (typeString.equals("GeoPoint")) {
                try {
                    double latitude = jsonObject.getDouble("latitude");
                    double longitude = jsonObject.getDouble("longitude");
                    return new ParseGeoPoint(latitude, longitude);
                } catch (JSONException e2) {
                    throw new RuntimeException(e2);
                }
            }
            if (typeString.equals("Object")) {
                JSONObject nested = new JSONObject();
                try {
                    nested.put("data", jsonObject);
                    String className = jsonObject.optString("className", null);
                    String objectId = jsonObject.optString("objectId", null);
                    ParseObject output = ParseObject.createWithoutData(className, objectId);
                    output.mergeAfterFetch(nested, this, true);
                    return output;
                } catch (JSONException e3) {
                    throw new RuntimeException(e3);
                }
            }
            if (typeString.equals("Relation")) {
                return new ParseRelation(jsonObject, this);
            }
            if (typeString.equals("OfflineObject")) {
                throw new RuntimeException("An unexpected offline pointer was encountered.");
            }
            return null;
        }
        return object;
    }
}

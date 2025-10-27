package com.parse;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
class ParseAddUniqueOperation implements ParseFieldOperation {
    protected LinkedHashSet<Object> objects = new LinkedHashSet<>();

    public ParseAddUniqueOperation(Collection<?> coll) {
        this.objects.addAll(coll);
    }

    public ParseAddUniqueOperation(Object o) {
        this.objects.add(o);
    }

    @Override // com.parse.ParseFieldOperation
    public JSONObject encode(ParseObjectEncodingStrategy objectEncoder) throws JSONException {
        JSONObject output = new JSONObject();
        output.put("__op", "AddUnique");
        output.put("objects", Parse.encode(new ArrayList(this.objects), objectEncoder));
        return output;
    }

    @Override // com.parse.ParseFieldOperation
    public ParseFieldOperation mergeWithPrevious(ParseFieldOperation previous) {
        if (previous != null) {
            if (previous instanceof ParseDeleteOperation) {
                return new ParseSetOperation(this.objects);
            }
            if (previous instanceof ParseSetOperation) {
                Object value = ((ParseSetOperation) previous).getValue();
                if ((value instanceof JSONArray) || (value instanceof List)) {
                    return new ParseSetOperation(apply(value, null, null));
                }
                throw new IllegalArgumentException("You can only add an item to a List or JSONArray.");
            }
            if (previous instanceof ParseAddUniqueOperation) {
                List<Object> previousResult = new ArrayList<>(((ParseAddUniqueOperation) previous).objects);
                return new ParseAddUniqueOperation((Collection<?>) apply(previousResult, null, null));
            }
            throw new IllegalArgumentException("Operation is invalid after previous operation.");
        }
        return this;
    }

    @Override // com.parse.ParseFieldOperation
    public Object apply(Object oldValue, ParseObject object, String key) {
        if (oldValue == null) {
            return new ArrayList(this.objects);
        }
        if (oldValue instanceof JSONArray) {
            ArrayList<Object> old = ParseFieldOperations.jsonArrayAsArrayList((JSONArray) oldValue);
            ArrayList<Object> newValue = (ArrayList) apply(old, object, key);
            return new JSONArray((Collection) newValue);
        }
        if (oldValue instanceof List) {
            ArrayList<Object> result = new ArrayList<>((List) oldValue);
            HashMap<String, Integer> existingObjectIds = new HashMap<>();
            for (int i = 0; i < result.size(); i++) {
                if (result.get(i) instanceof ParseObject) {
                    existingObjectIds.put(((ParseObject) result.get(i)).getObjectId(), Integer.valueOf(i));
                }
            }
            Iterator i$ = this.objects.iterator();
            while (i$.hasNext()) {
                Object obj = i$.next();
                if (obj instanceof ParseObject) {
                    Integer index = existingObjectIds.get(((ParseObject) obj).getObjectId());
                    if (index != null) {
                        result.set(index.intValue(), obj);
                    } else {
                        result.add(obj);
                    }
                } else if (!result.contains(obj)) {
                    result.add(obj);
                }
            }
            return result;
        }
        throw new IllegalArgumentException("Operation is invalid after previous operation.");
    }
}

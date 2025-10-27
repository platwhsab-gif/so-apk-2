package com.parse;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
class ParseRemoveOperation implements ParseFieldOperation {
    protected HashSet<Object> objects = new HashSet<>();

    public ParseRemoveOperation(Collection<?> coll) {
        this.objects.addAll(coll);
    }

    public ParseRemoveOperation(Object o) {
        this.objects.add(o);
    }

    @Override // com.parse.ParseFieldOperation
    public JSONObject encode(ParseObjectEncodingStrategy objectEncoder) throws JSONException {
        JSONObject output = new JSONObject();
        output.put("__op", "Remove");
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
            if (previous instanceof ParseRemoveOperation) {
                HashSet<Object> result = new HashSet<>(((ParseRemoveOperation) previous).objects);
                result.addAll(this.objects);
                return new ParseRemoveOperation((Collection<?>) result);
            }
            throw new IllegalArgumentException("Operation is invalid after previous operation.");
        }
        return this;
    }

    @Override // com.parse.ParseFieldOperation
    public Object apply(Object oldValue, ParseObject object, String key) {
        if (oldValue == null) {
            return new ArrayList();
        }
        if (oldValue instanceof JSONArray) {
            ArrayList<Object> old = ParseFieldOperations.jsonArrayAsArrayList((JSONArray) oldValue);
            ArrayList<Object> newValue = (ArrayList) apply(old, object, key);
            return new JSONArray((Collection) newValue);
        }
        if (oldValue instanceof List) {
            ArrayList<Object> result = new ArrayList<>((List) oldValue);
            result.removeAll(this.objects);
            ArrayList<Object> objectsToBeRemoved = new ArrayList<>(this.objects);
            objectsToBeRemoved.removeAll(result);
            HashSet<String> objectIds = new HashSet<>();
            Iterator i$ = objectsToBeRemoved.iterator();
            while (i$.hasNext()) {
                Object obj = i$.next();
                if (obj instanceof ParseObject) {
                    objectIds.add(((ParseObject) obj).getObjectId());
                }
            }
            Iterator<Object> resultIterator = result.iterator();
            while (resultIterator.hasNext()) {
                Object obj2 = resultIterator.next();
                if ((obj2 instanceof ParseObject) && objectIds.contains(((ParseObject) obj2).getObjectId())) {
                    resultIterator.remove();
                }
            }
            return result;
        }
        throw new IllegalArgumentException("Operation is invalid after previous operation.");
    }
}

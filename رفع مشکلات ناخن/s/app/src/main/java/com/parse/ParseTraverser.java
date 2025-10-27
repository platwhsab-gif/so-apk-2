package com.parse;

import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
abstract class ParseTraverser {
    private boolean traverseParseObjects = false;
    private boolean yieldRoot = false;

    protected abstract boolean visit(Object obj);

    private void traverseInternal(Object root, boolean yieldRoot, IdentityHashMap<Object, Object> seen) {
        if (root != null && !seen.containsKey(root)) {
            if (!yieldRoot || visit(root)) {
                seen.put(root, root);
                if (root instanceof JSONObject) {
                    JSONObject json = (JSONObject) root;
                    Iterator<String> keys = json.keys();
                    while (keys.hasNext()) {
                        String key = keys.next();
                        try {
                            traverseInternal(json.get(key), true, seen);
                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }
                    }
                    return;
                }
                if (root instanceof JSONArray) {
                    JSONArray array = (JSONArray) root;
                    for (int i = 0; i < array.length(); i++) {
                        try {
                            traverseInternal(array.get(i), true, seen);
                        } catch (JSONException e2) {
                            throw new RuntimeException(e2);
                        }
                    }
                    return;
                }
                if (root instanceof Map) {
                    Map<?, ?> map = (Map) root;
                    for (Object value : map.values()) {
                        traverseInternal(value, true, seen);
                    }
                    return;
                }
                if (root instanceof List) {
                    List<?> list = (List) root;
                    for (Object value2 : list) {
                        traverseInternal(value2, true, seen);
                    }
                    return;
                }
                if (root instanceof ParseObject) {
                    if (this.traverseParseObjects) {
                        ParseObject object = (ParseObject) root;
                        for (String key2 : object.keySet()) {
                            traverseInternal(object.get(key2), true, seen);
                        }
                        return;
                    }
                    return;
                }
                if (root instanceof ParseACL) {
                    ParseACL acl = (ParseACL) root;
                    if (acl.hasUnresolvedUser()) {
                        traverseInternal(ParseUser.getCurrentUser(), true, seen);
                    }
                }
            }
        }
    }

    public ParseTraverser setTraverseParseObjects(boolean newValue) {
        this.traverseParseObjects = newValue;
        return this;
    }

    public ParseTraverser setYieldRoot(boolean newValue) {
        this.yieldRoot = newValue;
        return this;
    }

    public void traverse(Object root) {
        IdentityHashMap<Object, Object> seen = new IdentityHashMap<>();
        traverseInternal(root, this.yieldRoot, seen);
    }
}

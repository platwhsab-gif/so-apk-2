package com.parse;

import android.net.http.AndroidHttpClient;
import com.parse.codec.digest.DigestUtils;
import com.parse.signpost.OAuthConsumer;
import com.parse.signpost.commonshttp.CommonsHttpOAuthConsumer;
import com.parse.signpost.exception.OAuthCommunicationException;
import com.parse.signpost.exception.OAuthExpectationFailedException;
import com.parse.signpost.exception.OAuthMessageSignerException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.UUID;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.entity.StringEntity;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;
import org.json.JSONTokener;

/* loaded from: classes.dex */
class ParseCommand extends ParseRequest<JSONObject, Object> {
    private String localId;
    private String op;
    JSONObject params;
    private final String sessionToken;

    private static String generateUrl(String op) {
        return String.format("%s/%s/%s", ParseObject.server, "2", op);
    }

    ParseCommand(String op, String sessionToken) {
        this(op, new JSONObject(), null, sessionToken);
    }

    ParseCommand(JSONObject json) throws JSONException {
        this(json.getString("op"), json.getJSONObject("params"), json.optString("localId", null), json.has("session_token") ? json.getString("session_token") : ParseUser.getCurrentSessionToken());
    }

    private ParseCommand(String op, JSONObject params, String localId, String sessionToken) {
        super(1, generateUrl(op));
        this.op = op;
        this.params = params;
        this.localId = localId;
        this.sessionToken = sessionToken;
        this.maxRetries = 0;
    }

    void put(String key, String value) {
        try {
            this.params.put(key, value);
        } catch (JSONException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    void put(String key, int value) {
        try {
            this.params.put(key, value);
        } catch (JSONException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    void put(String key, long value) {
        try {
            this.params.put(key, value);
        } catch (JSONException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    void put(String key, JSONArray value) {
        try {
            this.params.put(key, value);
        } catch (JSONException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    void put(String key, JSONObject value) {
        try {
            this.params.put(key, value);
        } catch (JSONException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    String getOp() {
        return this.op;
    }

    void setOp(String op) {
        this.op = op;
        setUrl(generateUrl(op));
    }

    String getLocalId() {
        return this.localId;
    }

    void setLocalId(String theLocalId) {
        this.localId = theLocalId;
    }

    void enableRetrying() {
        this.maxRetries = 4;
    }

    JSONObject toJSONObject() {
        try {
            JSONObject answer = new JSONObject();
            answer.put("op", this.op);
            answer.put("params", this.params);
            if (this.localId != null) {
                answer.put("localId", this.localId);
            }
            answer.put("session_token", this.sessionToken != null ? this.sessionToken : JSONObject.NULL);
            return answer;
        } catch (JSONException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    String getCacheKey() {
        try {
            String json = toDeterministicString(this.params);
            if (this.sessionToken != null) {
                json = json + this.sessionToken;
            }
            return "ParseCommand." + this.op + ".2." + DigestUtils.md5Hex(json);
        } catch (JSONException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    static String toDeterministicString(Object o) throws JSONException {
        JSONStringer stringer = new JSONStringer();
        addToStringer(stringer, o);
        return stringer.toString();
    }

    static void addToStringer(JSONStringer stringer, Object o) throws JSONException {
        if (o instanceof JSONObject) {
            stringer.object();
            JSONObject object = (JSONObject) o;
            Iterator<String> keyIterator = object.keys();
            ArrayList<String> keys = new ArrayList<>();
            while (keyIterator.hasNext()) {
                keys.add(keyIterator.next());
            }
            Collections.sort(keys);
            Iterator i$ = keys.iterator();
            while (i$.hasNext()) {
                String key = i$.next();
                stringer.key(key);
                addToStringer(stringer, object.opt(key));
            }
            stringer.endObject();
            return;
        }
        if (o instanceof JSONArray) {
            JSONArray array = (JSONArray) o;
            stringer.array();
            for (int i = 0; i < array.length(); i++) {
                addToStringer(stringer, array.get(i));
            }
            stringer.endArray();
            return;
        }
        stringer.value(o);
    }

    @Override // com.parse.ParseRequest
    protected HttpEntity newEntity() {
        Iterator<String> keys = this.params.keys();
        JSONObject fullParams = new JSONObject();
        while (keys.hasNext()) {
            try {
                String key = keys.next();
                fullParams.put(key, this.params.get(key));
            } catch (JSONException e) {
                throw new RuntimeException(e.getMessage());
            }
        }
        fullParams.put("v", "a1.4.3");
        fullParams.put("iid", ParseInstallation.getOrCreateCurrentInstallationId());
        fullParams.put("uuid", UUID.randomUUID().toString());
        if (this.sessionToken != null) {
            fullParams.put("session_token", this.sessionToken);
        }
        try {
            StringEntity entity = new StringEntity(fullParams.toString(), "UTF8");
            entity.setContentType("application/json");
            return entity;
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException(e2.getMessage());
        }
    }

    @Override // com.parse.ParseRequest
    protected HttpUriRequest newRequest() throws ParseException {
        HttpUriRequest request = super.newRequest();
        try {
            OAuthConsumer consumer = new CommonsHttpOAuthConsumer(Parse.applicationId, Parse.clientKey);
            consumer.setTokenWithSecret(null, "");
            consumer.sign(request);
            return request;
        } catch (OAuthCommunicationException e) {
            throw new ParseException(ParseException.NOT_INITIALIZED, e.getMessage());
        } catch (OAuthExpectationFailedException e2) {
            throw new ParseException(ParseException.NOT_INITIALIZED, e2.getMessage());
        } catch (OAuthMessageSignerException e3) {
            throw new ParseException(ParseException.NOT_INITIALIZED, e3.getMessage());
        }
    }

    @Override // com.parse.ParseRequest
    protected Task<Void> onPreExecute(Task<Void> task) {
        Parse.checkInit();
        resolveLocalIds();
        return task;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.parse.ParseRequest
    public JSONObject onResponse(HttpResponse response, ProgressCallback progressCallback) throws ParseException, IOException {
        try {
            InputStream is = AndroidHttpClient.getUngzippedContent(response.getEntity());
            String content = new String(ParseIOUtils.toByteArray(is));
            JSONTokener tokener = new JSONTokener(content);
            JSONObject json = new JSONObject(tokener);
            return json;
        } catch (JSONException e) {
            throw connectionFailed("bad json response", e);
        }
    }

    @Override // com.parse.ParseRequest
    protected Task<Object> onPostExecute(Task<JSONObject> task) throws ParseException {
        JSONObject json = task.getResult();
        try {
            if (json.has("error")) {
                throw new ParseException(json.getInt("code"), json.getString("error"));
            }
            Object result = json.get("result");
            return Task.forResult(result);
        } catch (JSONException e) {
            throw connectionFailed("corrupted json", e);
        }
    }

    private static void getLocalPointersIn(Object container, ArrayList<JSONObject> localPointers) throws JSONException {
        if (container instanceof JSONObject) {
            JSONObject object = (JSONObject) container;
            if ("Pointer".equals(object.opt("__type")) && object.has("localId")) {
                localPointers.add((JSONObject) container);
                return;
            }
            Iterator<String> keyIterator = object.keys();
            while (keyIterator.hasNext()) {
                String key = keyIterator.next();
                getLocalPointersIn(object.get(key), localPointers);
            }
        }
        if (container instanceof JSONArray) {
            JSONArray array = (JSONArray) container;
            for (int i = 0; i < array.length(); i++) {
                getLocalPointersIn(array.get(i), localPointers);
            }
        }
    }

    public void maybeChangeServerOperation() throws JSONException {
        String objectId;
        if (this.localId != null && (objectId = LocalIdManager.getDefaultInstance().getObjectId(this.localId)) != null) {
            this.localId = null;
            JSONObject data = this.params.optJSONObject("data");
            if (data != null) {
                data.put("objectId", objectId);
            }
            if (this.op.equals("create")) {
                setOp("update");
            }
        }
    }

    public void resolveLocalIds() {
        try {
            Object data = this.params.get("data");
            ArrayList<JSONObject> localPointers = new ArrayList<>();
            getLocalPointersIn(data, localPointers);
            Iterator i$ = localPointers.iterator();
            while (i$.hasNext()) {
                JSONObject pointer = i$.next();
                String localId = (String) pointer.get("localId");
                String objectId = LocalIdManager.getDefaultInstance().getObjectId(localId);
                if (objectId == null) {
                    throw new IllegalStateException("Tried to serialize a command referencing a new, unsaved object.");
                }
                pointer.put("objectId", objectId);
                pointer.remove("localId");
            }
            maybeChangeServerOperation();
        } catch (JSONException e) {
        }
    }

    public void retainLocalIds() {
        if (this.localId != null) {
            LocalIdManager.getDefaultInstance().retainLocalIdOnDisk(this.localId);
        }
        try {
            Object data = this.params.get("data");
            ArrayList<JSONObject> localPointers = new ArrayList<>();
            getLocalPointersIn(data, localPointers);
            Iterator i$ = localPointers.iterator();
            while (i$.hasNext()) {
                JSONObject pointer = i$.next();
                String localId = (String) pointer.get("localId");
                LocalIdManager.getDefaultInstance().retainLocalIdOnDisk(localId);
            }
        } catch (JSONException e) {
        }
    }

    public void releaseLocalIds() {
        if (this.localId != null) {
            LocalIdManager.getDefaultInstance().releaseLocalIdOnDisk(this.localId);
        }
        try {
            Object data = this.params.get("data");
            ArrayList<JSONObject> localPointers = new ArrayList<>();
            getLocalPointersIn(data, localPointers);
            Iterator i$ = localPointers.iterator();
            while (i$.hasNext()) {
                JSONObject pointer = i$.next();
                String localId = (String) pointer.get("localId");
                LocalIdManager.getDefaultInstance().releaseLocalIdOnDisk(localId);
            }
        } catch (JSONException e) {
        }
    }
}

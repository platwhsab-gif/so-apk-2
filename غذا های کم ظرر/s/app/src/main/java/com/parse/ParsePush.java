package com.parse;

import com.parse.ParseQuery;
import com.parse.gdata.Preconditions;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class ParsePush {
    private static final String TAG = "com.parse.ParsePush";
    private JSONObject data;
    private Set<String> channelSet = null;
    private ParseQuery<ParseInstallation> query = null;
    private Long expirationTime = null;
    private Long expirationTimeInterval = null;
    private Boolean pushToIOS = null;
    private Boolean pushToAndroid = null;

    public static void sendMessageInBackground(String message, ParseQuery<ParseInstallation> query) {
        sendMessageInBackground(message, query, null);
    }

    public static void sendMessageInBackground(String message, ParseQuery<ParseInstallation> query, SendCallback callback) {
        ParsePush push = new ParsePush();
        push.setQuery(query);
        push.setMessage(message);
        push.sendInBackground(callback);
    }

    public static void sendDataInBackground(JSONObject data, ParseQuery<ParseInstallation> query) {
        sendDataInBackground(data, query, null);
    }

    public static void sendDataInBackground(JSONObject data, ParseQuery<ParseInstallation> query, SendCallback callback) {
        ParsePush push = new ParsePush();
        push.setQuery(query);
        push.setData(data);
        push.sendInBackground(callback);
    }

    public void setChannel(String channel) {
        Preconditions.checkArgument(channel != null, "channel cannot be null");
        this.channelSet = new HashSet();
        this.channelSet.add(channel);
        this.query = null;
    }

    public void setChannels(Collection<String> channels) {
        Preconditions.checkArgument(channels != null, "channels collection cannot be null");
        Iterator i$ = channels.iterator();
        while (i$.hasNext()) {
            String channel = i$.next();
            Preconditions.checkArgument(channel != null, "channel cannot be null");
        }
        this.channelSet = new HashSet();
        this.channelSet.addAll(channels);
        this.query = null;
    }

    public void setQuery(ParseQuery<ParseInstallation> query) {
        Preconditions.checkArgument(query != null, "Cannot target a null query");
        Preconditions.checkArgument(this.pushToIOS == null && this.pushToAndroid == null, "Cannot set push targets (i.e. setPushToAndroid or setPushToIOS) when pushing to a query");
        Preconditions.checkArgument(query.getClassName().equals(ParseObject.getClassName(ParseInstallation.class)), "Can only push to a query for Installations");
        this.channelSet = null;
        this.query = query;
    }

    public void setExpirationTime(long time) {
        this.expirationTime = Long.valueOf(time);
        this.expirationTimeInterval = null;
    }

    public void setExpirationTimeInterval(long timeInterval) {
        this.expirationTime = null;
        this.expirationTimeInterval = Long.valueOf(timeInterval);
    }

    public void clearExpiration() {
        this.expirationTime = null;
        this.expirationTimeInterval = null;
    }

    @Deprecated
    public void setPushToIOS(boolean pushToIOS) {
        Preconditions.checkArgument(this.query == null, "Cannot set push targets (i.e. setPushToAndroid or setPushToIOS) when pushing to a query");
        this.pushToIOS = Boolean.valueOf(pushToIOS);
    }

    @Deprecated
    public void setPushToAndroid(boolean pushToAndroid) {
        Preconditions.checkArgument(this.query == null, "Cannot set push targets (i.e. setPushToAndroid or setPushToIOS) when pushing to a query");
        this.pushToAndroid = Boolean.valueOf(pushToAndroid);
    }

    public void setData(JSONObject data) {
        this.data = data;
    }

    public void setMessage(String message) {
        JSONObject data = new JSONObject();
        try {
            data.put("alert", message);
        } catch (JSONException e) {
            Parse.logE(TAG, "JSONException in setMessage", e);
        }
        setData(data);
    }

    private Task<Void> sendAsync() {
        return buildCommand(ParseUser.getCurrentSessionToken()).executeAsync().continueWith(new Continuation<Object, Void>() { // from class: com.parse.ParsePush.1
            @Override // com.parse.Continuation
            public Void then(Task<Object> task) throws Exception {
                return null;
            }
        });
    }

    public void send() throws Exception {
        Parse.waitForTask(sendAsync());
    }

    public void sendInBackground(SendCallback callback) {
        Parse.callbackOnMainThreadAsync(sendAsync(), callback);
    }

    public void sendInBackground() {
        sendInBackground(null);
    }

    ParseCommand buildCommand(String sessionToken) {
        ParseCommand command = new ParseCommand("client_push", sessionToken);
        if (this.data == null) {
            throw new IllegalArgumentException("Cannot send a push without calling either setMessage or setData");
        }
        command.put("data", this.data);
        if (this.query != null) {
            ParseQuery.QueryConstraints where = this.query.getConstraints();
            JSONObject whereJSON = (JSONObject) Parse.encode(where, PointerEncodingStrategy.get());
            command.put("where", whereJSON);
        } else if (this.channelSet == null) {
            command.put("channel", "");
        } else {
            command.put("channels", new JSONArray((Collection) this.channelSet));
        }
        if (this.expirationTime != null) {
            command.put("expiration_time", this.expirationTime.longValue());
        } else if (this.expirationTimeInterval != null) {
            command.put("expiration_time_interval", this.expirationTimeInterval.longValue());
        }
        if (this.query == null && (this.pushToAndroid != null || this.pushToIOS != null)) {
            boolean willPushToAndroid = this.pushToAndroid == null || this.pushToAndroid.booleanValue();
            boolean willPushToIOS = this.pushToIOS != null && this.pushToIOS.booleanValue();
            if (!willPushToIOS || !willPushToAndroid) {
                if (willPushToIOS) {
                    command.put("type", "ios");
                } else if (willPushToAndroid) {
                    command.put("type", "android");
                } else {
                    throw new IllegalArgumentException("Cannot push if both pushToIOS and pushToAndroid are false");
                }
            }
        }
        return command;
    }
}

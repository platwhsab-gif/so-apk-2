package com.parse;

import android.content.Intent;
import java.util.Date;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class ParseAnalytics {
    private static final String TAG = "com.parse.ParseAnalytics";

    public static void trackAppOpened(Intent intent) {
        String parseData = null;
        if (intent != null && intent.getExtras() != null) {
            parseData = intent.getExtras().getString("com.parse.Data");
        }
        trackAppOpened(parseData);
    }

    public static void trackEvent(String name) {
        trackEvent(name, null);
    }

    public static void trackEvent(String name, Map<String, String> dimensions) {
        if (name == null || name.trim().length() == 0) {
            throw new RuntimeException("A name for the custom event must be provided.");
        }
        ParseCommand command = new ParseCommand("client_events", ParseUser.getCurrentSessionToken());
        command.put("at", Parse.encodeDate(new Date()));
        command.put("name", name);
        if (dimensions != null) {
            JSONObject jsonDimensions = (JSONObject) Parse.encode(dimensions, NoObjectsEncodingStrategy.get());
            command.put("dimensions", jsonDimensions);
        }
        Parse.getCommandCache().runEventuallyAsync(command, null);
    }

    private static void trackAppOpened(String pushData) {
        ParseCommand command = new ParseCommand("client_app_opened", ParseUser.getCurrentSessionToken());
        command.put("at", Parse.encodeDate(new Date()));
        if (pushData != null) {
            try {
                JSONObject payload = new JSONObject(pushData);
                String pushHash = payload.optString("push_hash");
                if (pushHash.length() > 0) {
                    command.put("push_hash", pushHash);
                }
            } catch (JSONException e) {
                Parse.logE(TAG, "Failed to parse push data: " + e.getMessage());
            }
        }
        Parse.getCommandCache().runEventuallyAsync(command, null);
    }
}

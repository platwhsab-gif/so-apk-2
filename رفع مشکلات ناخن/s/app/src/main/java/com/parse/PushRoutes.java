package com.parse;

import android.app.Activity;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
class PushRoutes {
    private static final Pattern CHANNEL_PATTERN = Pattern.compile("^$|^[a-zA-Z][A-Za-z0-9_-]*$");
    private static final String TAG = "com.parse.PushRoutes";
    private final HashMap<String, Route> channels = new HashMap<>();

    public static synchronized boolean isValidChannelName(String channel) {
        return CHANNEL_PATTERN.matcher(channel).matches();
    }

    public PushRoutes(JSONObject json) {
        Route route;
        if (json != null) {
            JSONObject jsonRoutes = json.optJSONObject("routes");
            if (jsonRoutes != null) {
                Iterator<String> it = jsonRoutes.keys();
                while (it.hasNext()) {
                    String channel = it.next();
                    Route route2 = Route.newFromJSON(jsonRoutes.optJSONObject(channel));
                    if (channel != null && route2 != null) {
                        put(channel, route2);
                    }
                }
            }
            JSONObject defaultRoute = json.optJSONObject("defaultRoute");
            if (defaultRoute != null && (route = Route.newFromJSON(defaultRoute)) != null) {
                put(null, route);
            }
        }
    }

    public JSONObject toJSON() throws JSONException {
        JSONObject json = new JSONObject();
        JSONObject namedRoutes = new JSONObject();
        for (Map.Entry<String, Route> channelRoute : this.channels.entrySet()) {
            String channel = channelRoute.getKey();
            Route route = channelRoute.getValue();
            if (channel == null) {
                json.put("defaultRoute", route.toJSON());
            } else {
                namedRoutes.put(channel, route.toJSON());
            }
        }
        json.put("routes", namedRoutes);
        return json;
    }

    public Set<String> getChannels() {
        return Collections.unmodifiableSet(this.channels.keySet());
    }

    public Route get(String channel) {
        return this.channels.get(channel);
    }

    public Route put(String channel, Route route) {
        if (route == null) {
            throw new IllegalArgumentException("Can't insert null route");
        }
        if (channel != null && !isValidChannelName(channel)) {
            throw new IllegalArgumentException("invalid channel name: " + channel);
        }
        return this.channels.put(channel, route);
    }

    public Route remove(String channel) {
        return this.channels.remove(channel);
    }

    public static final class Route {
        private final String activityClassName;
        private final int iconId;

        public static Route newFromJSON(JSONObject json) {
            JSONObject data;
            String activityClassName = null;
            int iconId = 0;
            if (json != null && (data = json.optJSONObject("data")) != null) {
                activityClassName = data.optString("activityClass", null);
                iconId = data.optInt("icon", 0);
            }
            if (activityClassName == null || iconId == 0) {
                return null;
            }
            Route route = new Route(activityClassName, iconId);
            return route;
        }

        public Route(String activityClassName, int iconId) {
            if (activityClassName == null) {
                throw new IllegalArgumentException("activityClassName can't be null");
            }
            if (iconId == 0) {
                throw new IllegalArgumentException("iconId can't be 0");
            }
            this.activityClassName = activityClassName;
            this.iconId = iconId;
        }

        public boolean equals(Object other) {
            if (other == null || !(other instanceof Route)) {
                return false;
            }
            Route that = (Route) other;
            return this.activityClassName.equals(that.activityClassName) && this.iconId == that.iconId;
        }

        public int hashCode() {
            return ((this.activityClassName.hashCode() + 31) * 31) + this.iconId;
        }

        public String toString() {
            return super.toString() + " (activityClassName: " + this.activityClassName + " iconId: " + this.iconId + ")";
        }

        public JSONObject toJSON() throws JSONException {
            JSONObject json = new JSONObject();
            JSONObject data = new JSONObject();
            data.put("appName", ManifestInfo.getDisplayName());
            data.put("activityPackage", Parse.applicationContext.getPackageName());
            data.put("activityClass", this.activityClassName);
            data.put("icon", this.iconId);
            json.put("data", data);
            json.put("name", "com.parse.StandardPushCallback");
            return json;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Class<? extends Activity> getActivityClass() {
            Class cls = null;
            try {
                cls = Class.forName(this.activityClassName);
            } catch (ClassNotFoundException e) {
            }
            if (cls != null && !Activity.class.isAssignableFrom(cls)) {
                cls = null;
            }
            if (cls == null) {
                Parse.logE(PushRoutes.TAG, "Activity class " + this.activityClassName + " registered to handle push no longer exists. Call PushService.subscribe with an activity class that does exist.");
            }
            return cls;
        }

        public int getIconId() {
            return this.iconId;
        }
    }
}

package com.parse;

import org.json.JSONObject;

/* loaded from: classes.dex */
interface ParseAuthenticationProvider {

    public interface ParseAuthenticationCallback {
        void onCancel();

        void onError(Throwable th);

        void onSuccess(JSONObject jSONObject);
    }

    void authenticate(ParseAuthenticationCallback parseAuthenticationCallback);

    void cancel();

    void deauthenticate();

    String getAuthType();

    boolean restoreAuthentication(JSONObject jSONObject);
}

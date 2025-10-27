package com.parse;

import com.parse.ParseAuthenticationProvider;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
class AnonymousAuthenticationProvider implements ParseAuthenticationProvider {
    AnonymousAuthenticationProvider() {
    }

    @Override // com.parse.ParseAuthenticationProvider
    public void authenticate(ParseAuthenticationProvider.ParseAuthenticationCallback callback) {
        try {
            callback.onSuccess(getAuthData());
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public JSONObject getAuthData() throws JSONException {
        JSONObject authData = new JSONObject();
        authData.put("id", UUID.randomUUID());
        return authData;
    }

    @Override // com.parse.ParseAuthenticationProvider
    public void deauthenticate() {
    }

    @Override // com.parse.ParseAuthenticationProvider
    public boolean restoreAuthentication(JSONObject authData) {
        return true;
    }

    @Override // com.parse.ParseAuthenticationProvider
    public void cancel() {
    }

    @Override // com.parse.ParseAuthenticationProvider
    public String getAuthType() {
        return "anonymous";
    }
}

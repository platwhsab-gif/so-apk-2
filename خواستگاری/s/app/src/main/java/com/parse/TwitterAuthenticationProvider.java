package com.parse;

import android.content.Context;
import com.parse.ParseAuthenticationProvider;
import com.parse.internal.AsyncCallback;
import com.parse.twitter.Twitter;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
class TwitterAuthenticationProvider implements ParseAuthenticationProvider {
    private static final String AUTH_TOKEN_KEY = "auth_token";
    private static final String AUTH_TOKEN_SECRET_KEY = "auth_token_secret";
    private static final String CONSUMER_KEY_KEY = "consumer_key";
    private static final String CONSUMER_SECRET_KEY = "consumer_secret";
    private static final String ID_KEY = "id";
    private static final String SCREEN_NAME_KEY = "screen_name";
    private WeakReference<Context> baseContext;
    private ParseAuthenticationProvider.ParseAuthenticationCallback currentOperationCallback;
    private final Twitter twitter;

    public TwitterAuthenticationProvider(Twitter twitter) {
        this.twitter = twitter;
    }

    @Override // com.parse.ParseAuthenticationProvider
    public void authenticate(final ParseAuthenticationProvider.ParseAuthenticationCallback callback) {
        if (this.currentOperationCallback != null) {
            cancel();
        }
        this.currentOperationCallback = callback;
        Context context = this.baseContext == null ? null : this.baseContext.get();
        if (context == null) {
            throw new IllegalStateException("Context must be non-null for Twitter authentication to proceed.");
        }
        this.twitter.authorize(context, new AsyncCallback() { // from class: com.parse.TwitterAuthenticationProvider.1
            @Override // com.parse.internal.AsyncCallback
            public void onCancel() {
                TwitterAuthenticationProvider.this.handleCancel(callback);
            }

            @Override // com.parse.internal.AsyncCallback
            public void onFailure(Throwable error) {
                if (TwitterAuthenticationProvider.this.currentOperationCallback == callback) {
                    try {
                        callback.onError(error);
                    } finally {
                        TwitterAuthenticationProvider.this.currentOperationCallback = null;
                    }
                }
            }

            @Override // com.parse.internal.AsyncCallback
            public void onSuccess(Object result) {
                try {
                } catch (JSONException e) {
                    callback.onError(e);
                } finally {
                    TwitterAuthenticationProvider.this.currentOperationCallback = null;
                }
                if (TwitterAuthenticationProvider.this.currentOperationCallback == callback) {
                    JSONObject authData = TwitterAuthenticationProvider.this.getAuthData(TwitterAuthenticationProvider.this.twitter.getUserId(), TwitterAuthenticationProvider.this.twitter.getScreenName(), TwitterAuthenticationProvider.this.twitter.getAuthToken(), TwitterAuthenticationProvider.this.twitter.getAuthTokenSecret());
                    callback.onSuccess(authData);
                }
            }
        });
    }

    public JSONObject getAuthData(String userId, String screenName, String authToken, String authTokenSecret) throws JSONException {
        JSONObject authData = new JSONObject();
        authData.put(AUTH_TOKEN_KEY, authToken);
        authData.put(AUTH_TOKEN_SECRET_KEY, authTokenSecret);
        authData.put(ID_KEY, userId);
        authData.put(SCREEN_NAME_KEY, screenName);
        authData.put(CONSUMER_KEY_KEY, this.twitter.getConsumerKey());
        authData.put(CONSUMER_SECRET_KEY, this.twitter.getConsumerSecret());
        return authData;
    }

    @Override // com.parse.ParseAuthenticationProvider
    public void cancel() {
        handleCancel(this.currentOperationCallback);
    }

    @Override // com.parse.ParseAuthenticationProvider
    public void deauthenticate() {
        this.twitter.setAuthToken(null);
        this.twitter.setAuthTokenSecret(null);
        this.twitter.setScreenName(null);
        this.twitter.setUserId(null);
    }

    @Override // com.parse.ParseAuthenticationProvider
    public String getAuthType() {
        return "twitter";
    }

    public Twitter getTwitter() {
        return this.twitter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleCancel(ParseAuthenticationProvider.ParseAuthenticationCallback callback) {
        if (this.currentOperationCallback == callback && callback != null) {
            try {
                callback.onCancel();
            } finally {
                this.currentOperationCallback = null;
            }
        }
    }

    @Override // com.parse.ParseAuthenticationProvider
    public boolean restoreAuthentication(JSONObject authData) {
        if (authData == null) {
            this.twitter.setAuthToken(null);
            this.twitter.setAuthTokenSecret(null);
            this.twitter.setScreenName(null);
            this.twitter.setUserId(null);
            return true;
        }
        try {
            this.twitter.setAuthToken(authData.getString(AUTH_TOKEN_KEY));
            this.twitter.setAuthTokenSecret(authData.getString(AUTH_TOKEN_SECRET_KEY));
            this.twitter.setUserId(authData.getString(ID_KEY));
            this.twitter.setScreenName(authData.getString(SCREEN_NAME_KEY));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void setContext(Context context) {
        this.baseContext = new WeakReference<>(context);
    }
}

package com.parse.twitter;

import android.app.ProgressDialog;
import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.webkit.CookieSyncManager;
import com.parse.internal.AsyncCallback;
import com.parse.oauth.OAuth1FlowDialog;
import com.parse.oauth.OAuth1FlowException;
import com.parse.signpost.OAuthConsumer;
import com.parse.signpost.OAuthProvider;
import com.parse.signpost.commonshttp.CommonsHttpOAuthConsumer;
import com.parse.signpost.commonshttp.CommonsHttpOAuthProvider;
import com.parse.signpost.http.HttpParameters;
import org.apache.http.client.methods.HttpUriRequest;

/* loaded from: classes.dex */
public class Twitter {
    private static final String CALLBACK_URL = "twitter-oauth://complete";
    private static final String SCREEN_NAME_PARAM = "screen_name";
    private static final String USER_ID_PARAM = "user_id";
    private static final String VERIFIER_PARAM = "oauth_verifier";
    private String authToken;
    private String authTokenSecret;
    private String consumerKey;
    private String consumerSecret;
    private String screenName;
    private String userId;
    static final String REQUEST_TOKEN_URL = "https://api.twitter.com/oauth/request_token";
    static final String ACCESS_TOKEN_URL = "https://api.twitter.com/oauth/access_token";
    static final String AUTHORIZE_URL = "https://api.twitter.com/oauth/authorize";
    private static final OAuthProvider PROVIDER = new CommonsHttpOAuthProvider(REQUEST_TOKEN_URL, ACCESS_TOKEN_URL, AUTHORIZE_URL);

    public Twitter(String consumerKey, String consumerSecret) {
        this.consumerKey = consumerKey;
        this.consumerSecret = consumerSecret;
    }

    public String getConsumerKey() {
        return this.consumerKey;
    }

    public void setConsumerKey(String consumerKey) {
        this.consumerKey = consumerKey;
    }

    public String getConsumerSecret() {
        return this.consumerSecret;
    }

    public void setConsumerSecret(String consumerSecret) {
        this.consumerSecret = consumerSecret;
    }

    public String getAuthToken() {
        return this.authToken;
    }

    public void setAuthToken(String authToken) {
        this.authToken = authToken;
    }

    public String getAuthTokenSecret() {
        return this.authTokenSecret;
    }

    public void setAuthTokenSecret(String authTokenSecret) {
        this.authTokenSecret = authTokenSecret;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getScreenName() {
        return this.screenName;
    }

    public void setScreenName(String screenName) {
        this.screenName = screenName;
    }

    public void signRequest(HttpUriRequest request) {
        OAuthConsumer consumer = new CommonsHttpOAuthConsumer(getConsumerKey(), getConsumerSecret());
        consumer.setTokenWithSecret(getAuthToken(), getAuthTokenSecret());
        try {
            consumer.sign(request);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void authorize(Context context, AsyncCallback callback) {
        if (getConsumerKey() == null || getConsumerKey().length() == 0 || getConsumerSecret() == null || getConsumerSecret().length() == 0) {
            throw new IllegalStateException("Twitter must be initialized with a consumer key and secret before authorization.");
        }
        OAuthConsumer consumer = new CommonsHttpOAuthConsumer(getConsumerKey(), getConsumerSecret());
        ProgressDialog progress = new ProgressDialog(context);
        progress.setMessage("Loading...");
        AsyncTask<Void, Void, String> task = new AnonymousClass1(callback, context, consumer, progress);
        task.execute(new Void[0]);
    }

    /* renamed from: com.parse.twitter.Twitter$1, reason: invalid class name */
    class AnonymousClass1 extends AsyncTask<Void, Void, String> {
        private Throwable error;
        final /* synthetic */ AsyncCallback val$callback;
        final /* synthetic */ OAuthConsumer val$consumer;
        final /* synthetic */ Context val$context;
        final /* synthetic */ ProgressDialog val$progress;

        AnonymousClass1(AsyncCallback asyncCallback, Context context, OAuthConsumer oAuthConsumer, ProgressDialog progressDialog) {
            this.val$callback = asyncCallback;
            this.val$context = context;
            this.val$consumer = oAuthConsumer;
            this.val$progress = progressDialog;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(String result) {
            super.onPostExecute((AnonymousClass1) result);
            try {
                if (this.error != null) {
                    this.val$callback.onFailure(this.error);
                    return;
                }
                CookieSyncManager.createInstance(this.val$context);
                OAuth1FlowDialog dialog = new OAuth1FlowDialog(this.val$context, result, Twitter.CALLBACK_URL, "api.twitter", new OAuth1FlowDialog.FlowResultHandler() { // from class: com.parse.twitter.Twitter.1.1
                    @Override // com.parse.oauth.OAuth1FlowDialog.FlowResultHandler
                    public void onError(int errorCode, String description, String failingUrl) {
                        AnonymousClass1.this.val$callback.onFailure(new OAuth1FlowException(errorCode, description, failingUrl));
                    }

                    @Override // com.parse.oauth.OAuth1FlowDialog.FlowResultHandler
                    public void onComplete(String callbackUrl) {
                        CookieSyncManager.getInstance().sync();
                        Uri uri = Uri.parse(callbackUrl);
                        final String verifier = uri.getQueryParameter("oauth_verifier");
                        if (verifier == null) {
                            AnonymousClass1.this.val$callback.onCancel();
                        } else {
                            AsyncTask<Void, Void, HttpParameters> getTokenTask = new AsyncTask<Void, Void, HttpParameters>() { // from class: com.parse.twitter.Twitter.1.1.1
                                private Throwable error;

                                /* JADX INFO: Access modifiers changed from: protected */
                                @Override // android.os.AsyncTask
                                public HttpParameters doInBackground(Void... params) {
                                    try {
                                        Twitter.PROVIDER.retrieveAccessToken(AnonymousClass1.this.val$consumer, verifier);
                                    } catch (Throwable e) {
                                        this.error = e;
                                    }
                                    return Twitter.PROVIDER.getResponseParameters();
                                }

                                @Override // android.os.AsyncTask
                                protected void onPreExecute() {
                                    super.onPreExecute();
                                    AnonymousClass1.this.val$progress.show();
                                }

                                /* JADX INFO: Access modifiers changed from: protected */
                                @Override // android.os.AsyncTask
                                public void onPostExecute(HttpParameters result2) {
                                    super.onPostExecute((AsyncTaskC00071) result2);
                                    try {
                                        if (this.error != null) {
                                            AnonymousClass1.this.val$callback.onFailure(this.error);
                                            return;
                                        }
                                        Twitter.this.setAuthToken(AnonymousClass1.this.val$consumer.getToken());
                                        Twitter.this.setAuthTokenSecret(AnonymousClass1.this.val$consumer.getTokenSecret());
                                        Twitter.this.setScreenName(result2.getFirst(Twitter.SCREEN_NAME_PARAM));
                                        Twitter.this.setUserId(result2.getFirst(Twitter.USER_ID_PARAM));
                                        AnonymousClass1.this.val$callback.onSuccess(Twitter.this);
                                    } catch (Throwable e) {
                                        AnonymousClass1.this.val$callback.onFailure(e);
                                    } finally {
                                        AnonymousClass1.this.val$progress.dismiss();
                                    }
                                }
                            };
                            getTokenTask.execute(new Void[0]);
                        }
                    }

                    @Override // com.parse.oauth.OAuth1FlowDialog.FlowResultHandler
                    public void onCancel() {
                        AnonymousClass1.this.val$callback.onCancel();
                    }
                });
                dialog.show();
            } finally {
                this.val$progress.dismiss();
            }
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            super.onPreExecute();
            this.val$progress.show();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public String doInBackground(Void... params) {
            try {
                return Twitter.PROVIDER.retrieveRequestToken(this.val$consumer, Twitter.CALLBACK_URL);
            } catch (Throwable e) {
                this.error = e;
                return null;
            }
        }
    }
}

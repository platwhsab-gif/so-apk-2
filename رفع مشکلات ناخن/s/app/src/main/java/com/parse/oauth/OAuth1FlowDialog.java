package com.parse.oauth;

import android.R;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import anywheresoftware.b4a.objects.IntentWrapper;

/* loaded from: classes.dex */
public class OAuth1FlowDialog extends Dialog {
    private static final FrameLayout.LayoutParams FILL = new FrameLayout.LayoutParams(-1, -1);
    private final String callbackUrl;
    private ImageView closeImage;
    private FrameLayout content;
    private final FlowResultHandler handler;
    private ProgressDialog progressDialog;
    private final String requestUrl;
    private final String serviceUrlIdentifier;
    private WebView webView;

    public interface FlowResultHandler {
        void onCancel();

        void onComplete(String str);

        void onError(int i, String str, String str2);
    }

    public OAuth1FlowDialog(Context context, String requestUrl, String callbackUrl, String serviceUrlIdentifier, FlowResultHandler resultHandler) {
        super(context, R.style.Theme.Translucent.NoTitleBar);
        this.requestUrl = requestUrl;
        this.callbackUrl = callbackUrl;
        this.serviceUrlIdentifier = serviceUrlIdentifier;
        this.handler = resultHandler;
        setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.parse.oauth.OAuth1FlowDialog.1
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialog) {
                OAuth1FlowDialog.this.handler.onCancel();
            }
        });
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onCreate(savedInstanceState);
        this.progressDialog = new ProgressDialog(getContext());
        this.progressDialog.requestWindowFeature(1);
        this.progressDialog.setMessage("Loading...");
        requestWindowFeature(1);
        this.content = new FrameLayout(getContext());
        createCloseImage();
        int webViewMargin = this.closeImage.getDrawable().getIntrinsicWidth() / 2;
        setUpWebView(webViewMargin);
        this.content.addView(this.closeImage, new ViewGroup.LayoutParams(-2, -2));
        addContentView(this.content, new ViewGroup.LayoutParams(-1, -1));
    }

    private void createCloseImage() throws Resources.NotFoundException {
        this.closeImage = new ImageView(getContext());
        this.closeImage.setOnClickListener(new View.OnClickListener() { // from class: com.parse.oauth.OAuth1FlowDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                OAuth1FlowDialog.this.cancel();
            }
        });
        Drawable closeDrawable = getContext().getResources().getDrawable(R.drawable.btn_dialog);
        this.closeImage.setImageDrawable(closeDrawable);
        this.closeImage.setVisibility(4);
    }

    private void setUpWebView(int margin) {
        LinearLayout webViewContainer = new LinearLayout(getContext());
        this.webView = new WebView(getContext());
        this.webView.setVerticalScrollBarEnabled(false);
        this.webView.setHorizontalScrollBarEnabled(false);
        this.webView.setWebViewClient(new OAuth1WebViewClient());
        this.webView.getSettings().setJavaScriptEnabled(true);
        this.webView.loadUrl(this.requestUrl);
        this.webView.setLayoutParams(FILL);
        this.webView.setVisibility(4);
        webViewContainer.setPadding(margin, margin, margin, margin);
        webViewContainer.addView(this.webView);
        this.content.addView(webViewContainer);
    }

    private class OAuth1WebViewClient extends WebViewClient {
        private OAuth1WebViewClient() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            if (!url.startsWith(OAuth1FlowDialog.this.callbackUrl)) {
                if (url.contains(OAuth1FlowDialog.this.serviceUrlIdentifier)) {
                    return false;
                }
                OAuth1FlowDialog.this.getContext().startActivity(new Intent(IntentWrapper.ACTION_VIEW, Uri.parse(url)));
                return true;
            }
            OAuth1FlowDialog.this.dismiss();
            OAuth1FlowDialog.this.handler.onComplete(url);
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            super.onReceivedError(view, errorCode, description, failingUrl);
            OAuth1FlowDialog.this.dismiss();
            OAuth1FlowDialog.this.handler.onError(errorCode, description, failingUrl);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
            OAuth1FlowDialog.this.progressDialog.show();
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            super.onPageFinished(view, url);
            try {
                OAuth1FlowDialog.this.progressDialog.dismiss();
            } catch (IllegalArgumentException e) {
            }
            OAuth1FlowDialog.this.content.setBackgroundColor(0);
            OAuth1FlowDialog.this.webView.setVisibility(0);
            OAuth1FlowDialog.this.closeImage.setVisibility(0);
        }
    }
}

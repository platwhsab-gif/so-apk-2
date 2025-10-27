package uk.co.martinpearman.b4a.webviewextras;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.IOnActivityResult;

@BA.ActivityObject
@BA.Version(1.41f)
@BA.Author("Martin Pearman")
@BA.ShortName("WebViewExtras")
/* loaded from: classes.dex */
public class WebViewExtras {
    public static final int GEOLOCATION_PERMISSION_ALLOW = 0;
    public static final int GEOLOCATION_PERMISSION_ALLOW_AND_REMEMBER = 1;
    public static final int GEOLOCATION_PERMISSION_DISALLOW = 2;
    public static final int GEOLOCATION_PERMISSION_DISALLOW_AND_REMEMBER = 3;

    public static final void addJavascriptInterface(BA pBA, WebView WebView1, String InterfaceName) {
        WebView1.addJavascriptInterface(new Object(pBA) { // from class: uk.co.martinpearman.b4a.webviewextras.WebViewExtras.1B4AJavascriptInterface
            private final BA mBA;
            private int mTaskId = 0;

            {
                this.mBA = pBA;
            }

            @JavascriptInterface
            public String CallSub(String pSubName, boolean pCallUIThread) {
                String subName2 = pSubName.toLowerCase();
                if (this.mBA.subExists(subName2)) {
                    if (pCallUIThread) {
                        BA ba = this.mBA;
                        int i = this.mTaskId;
                        this.mTaskId = i + 1;
                        return (String) ba.raiseEventFromDifferentThread(this, this, i, subName2, false, new Object[0]);
                    }
                    return (String) this.mBA.raiseEvent(this, subName2, new Object[0]);
                }
                return "JavascriptInterface error: " + pSubName + " does not exist";
            }

            @JavascriptInterface
            public String CallSub(String pSubName, boolean pCallUIThread, String parameter1) {
                String subName2 = pSubName.toLowerCase();
                if (this.mBA.subExists(subName2)) {
                    Object[] parameters = {parameter1};
                    if (pCallUIThread) {
                        BA ba = this.mBA;
                        int i = this.mTaskId;
                        this.mTaskId = i + 1;
                        return (String) ba.raiseEventFromDifferentThread(this, this, i, subName2, false, parameters);
                    }
                    return (String) this.mBA.raiseEvent(this, subName2, parameters);
                }
                return "JavascriptInterface error: " + pSubName + " does not exist";
            }

            @JavascriptInterface
            public String CallSub(String pSubName, boolean pCallUIThread, String parameter1, String parameter2) {
                String subName2 = pSubName.toLowerCase();
                if (this.mBA.subExists(subName2)) {
                    Object[] parameters = {parameter1, parameter2};
                    if (pCallUIThread) {
                        BA ba = this.mBA;
                        int i = this.mTaskId;
                        this.mTaskId = i + 1;
                        return (String) ba.raiseEventFromDifferentThread(this, this, i, subName2, false, parameters);
                    }
                    return (String) this.mBA.raiseEvent(this, subName2, parameters);
                }
                return "JavascriptInterface error: " + pSubName + " does not exist";
            }

            @JavascriptInterface
            public String CallSub(String pSubName, boolean pCallUIThread, String parameter1, String parameter2, String parameter3) {
                String subName2 = pSubName.toLowerCase();
                if (this.mBA.subExists(subName2)) {
                    Object[] parameters = {parameter1, parameter2, parameter3};
                    if (pCallUIThread) {
                        BA ba = this.mBA;
                        int i = this.mTaskId;
                        this.mTaskId = i + 1;
                        return (String) ba.raiseEventFromDifferentThread(this, this, i, subName2, false, parameters);
                    }
                    return (String) this.mBA.raiseEvent(this, subName2, parameters);
                }
                return "JavascriptInterface error: " + pSubName + " does not exist";
            }
        }, InterfaceName);
    }

    public static final void addWebChromeClient(final BA pBA, WebView WebView1, final String EventName) {
        WebView1.setWebChromeClient(new WebChromeClient() { // from class: uk.co.martinpearman.b4a.webviewextras.WebViewExtras.1
            private IOnActivityResult mIOnActivityResult = null;

            @Override // android.webkit.WebChromeClient
            public boolean onConsoleMessage(ConsoleMessage consoleMessage1) {
                String logMessage = String.valueOf(consoleMessage1.message()) + " in " + consoleMessage1.sourceId() + " (Line: " + consoleMessage1.lineNumber() + ")";
                BA.Log(logMessage);
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public void onExceededDatabaseQuota(String url, String databaseIdentifier, long currentQuota, long estimatedSize, long totalUsedQuota, WebStorage.QuotaUpdater quotaUpdater) {
                quotaUpdater.updateQuota(2 * estimatedSize);
            }

            @Override // android.webkit.WebChromeClient
            public void onGeolocationPermissionsShowPrompt(String pOrigin, GeolocationPermissions.Callback pCallback) {
                int permission = ((Integer) pBA.raiseEvent(this, String.valueOf(EventName.toLowerCase(BA.cul)) + "_geolocationpermissionsrequest", new Object[0])).intValue();
                switch (permission) {
                    case 0:
                        pCallback.invoke(pOrigin, true, false);
                        break;
                    case 1:
                        pCallback.invoke(pOrigin, true, true);
                        break;
                    case 2:
                        pCallback.invoke(pOrigin, false, false);
                        break;
                    case 3:
                        pCallback.invoke(pOrigin, false, true);
                        break;
                }
            }

            public void openFileChooser(final ValueCallback<Uri> pUploadMessage, String pAcceptType, String pCapture) {
                Intent i = new Intent("android.intent.action.GET_CONTENT");
                i.addCategory("android.intent.category.OPENABLE");
                if (pAcceptType.equals("")) {
                    pAcceptType = "*/*";
                }
                i.setType(pAcceptType);
                this.mIOnActivityResult = new IOnActivityResult() { // from class: uk.co.martinpearman.b4a.webviewextras.WebViewExtras.1.1
                    @Override // anywheresoftware.b4a.IOnActivityResult
                    public void ResultArrived(int pResultCode, Intent pIntent) {
                        if (pIntent == null) {
                            pUploadMessage.onReceiveValue(null);
                        } else {
                            pUploadMessage.onReceiveValue(pIntent.getData());
                        }
                        AnonymousClass1.this.mIOnActivityResult = null;
                    }
                };
                pBA.startActivityForResult(this.mIOnActivityResult, Intent.createChooser(i, "Select a file"));
            }

            public void openFileChooser(ValueCallback<Uri> pUploadMessage, String pAcceptType) {
                openFileChooser(pUploadMessage, pAcceptType, "");
            }

            public void openFileChooser(ValueCallback<Uri> pUploadMessage) {
                openFileChooser(pUploadMessage, "*/*", "");
            }

            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView pWebView, int pNewProgress) {
                pBA.raiseEvent(this, String.valueOf(EventName.toLowerCase(BA.cul)) + "_progresschanged", Integer.valueOf(pNewProgress));
            }
        });
    }

    public static final void clearCache(WebView WebView1, boolean IncludeDiskFiles) {
        WebView1.clearCache(IncludeDiskFiles);
    }

    public static final void executeJavascript(WebView WebView1, String JavascriptStatement) {
        if (Build.VERSION.SDK_INT >= 19) {
            WebView1.evaluateJavascript(JavascriptStatement, null);
        } else {
            WebView1.loadUrl("javascript:" + JavascriptStatement);
        }
    }

    public static void flingScroll(WebView webView1, int vx, int vy) {
        webView1.flingScroll(vx, vy);
    }

    public static int GetContentHeight(WebView WebView1) {
        return WebView1.getContentHeight();
    }

    public static float GetScale(WebView WebView1) {
        return WebView1.getScale();
    }

    public static boolean pageDown(WebView webView1, boolean scrollToBottom) {
        return webView1.pageDown(scrollToBottom);
    }

    public static boolean pageUp(WebView webView1, boolean scrollToTop) {
        return webView1.pageUp(scrollToTop);
    }

    public static boolean zoomIn(WebView webView1) {
        return webView1.zoomIn();
    }

    public static boolean zoomOut(WebView webView1) {
        return webView1.zoomOut();
    }
}

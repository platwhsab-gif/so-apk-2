package anywheresoftware.b4a.objects;

import android.content.Context;
import android.graphics.Picture;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.HttpAuthHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.drawable.CanvasWrapper;
import java.io.InputStream;
import java.util.HashMap;

@BA.ActivityObject
@BA.ShortName("WebView")
/* loaded from: classes.dex */
public class WebViewWrapper extends ViewWrapper<WebView> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.objects.ViewWrapper
    @BA.Hide
    public void innerInitialize(final BA ba, final String eventName, boolean keepOldObject) {
        if (!keepOldObject) {
            setObject(new WebView(ba.context));
            ((WebView) getObject()).getSettings().setJavaScriptEnabled(true);
            ((WebView) getObject()).getSettings().setBuiltInZoomControls(true);
        }
        super.innerInitialize(ba, eventName, true);
        ((WebView) getObject()).setWebViewClient(new WebViewClient() { // from class: anywheresoftware.b4a.objects.WebViewWrapper.1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                ba.raiseEvent(WebViewWrapper.this.getObject(), String.valueOf(eventName) + "_pagefinished", url);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                Boolean b = (Boolean) ba.raiseEvent(WebViewWrapper.this.getObject(), String.valueOf(eventName) + "_overrideurl", url);
                if (b != null) {
                    return b.booleanValue();
                }
                return false;
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedHttpAuthRequest(WebView view, HttpAuthHandler handler, String host, String realm) {
                Object o = ba.raiseEvent(WebViewWrapper.this.getObject(), String.valueOf(eventName) + "_userandpasswordrequired", host, realm);
                if (o == null) {
                    handler.cancel();
                } else {
                    String[] s = (String[]) o;
                    handler.proceed(s[0], s[1]);
                }
            }
        });
        ((WebView) getObject()).setOnTouchListener(new View.OnTouchListener() { // from class: anywheresoftware.b4a.objects.WebViewWrapper.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getAction()) {
                    case 0:
                    case 1:
                        if (!v.hasFocus()) {
                            v.requestFocus();
                            break;
                        }
                        break;
                }
                return false;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LoadUrl(String Url) {
        ((WebView) getObject()).loadUrl(Url);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LoadHtml(String Html) {
        ((WebView) getObject()).loadDataWithBaseURL("file:///", Html, "text/html", "UTF8", null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void StopLoading() {
        ((WebView) getObject()).stopLoading();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CanvasWrapper.BitmapWrapper CaptureBitmap() {
        Picture pic = ((WebView) getObject()).capturePicture();
        CanvasWrapper.BitmapWrapper bw = new CanvasWrapper.BitmapWrapper();
        bw.InitializeMutable(pic.getWidth(), pic.getHeight());
        CanvasWrapper cw = new CanvasWrapper();
        cw.Initialize2(bw.getObject());
        pic.draw(cw.canvas);
        return bw;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String getUrl() {
        return ((WebView) getObject()).getUrl();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean getJavaScriptEnabled() {
        return ((WebView) getObject()).getSettings().getJavaScriptEnabled();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setJavaScriptEnabled(boolean value) {
        ((WebView) getObject()).getSettings().setJavaScriptEnabled(value);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setZoomEnabled(boolean v) {
        ((WebView) getObject()).getSettings().setBuiltInZoomControls(v);
        if (Build.VERSION.SDK_INT >= 11) {
            ((WebView) getObject()).getSettings().setDisplayZoomControls(v);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean getZoomEnabled() {
        return ((WebView) getObject()).getSettings().getBuiltInZoomControls();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean Zoom(boolean In) {
        return In ? ((WebView) getObject()).zoomIn() : ((WebView) getObject()).zoomOut();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Back() {
        ((WebView) getObject()).goBack();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Forward() {
        ((WebView) getObject()).goForward();
    }

    @BA.Hide
    public static View build(Object prev, HashMap<String, Object> props, boolean designer, Object tag) throws Exception {
        if (prev == null) {
            if (designer) {
                View v = new View((Context) tag);
                InputStream in = ((Context) tag).getAssets().open("webview.jpg");
                BitmapDrawable bd = new BitmapDrawable(in);
                in.close();
                v.setBackgroundDrawable(bd);
                prev = v;
            } else {
                WebView wv = (WebView) ViewWrapper.buildNativeView((Context) tag, WebView.class, props, designer);
                wv.getSettings().setJavaScriptEnabled(((Boolean) props.get("javaScriptEnabled")).booleanValue());
                wv.getSettings().setBuiltInZoomControls(((Boolean) props.get("zoomEnabled")).booleanValue());
                prev = wv;
            }
        }
        ViewWrapper.build(prev, props, designer);
        return (View) prev;
    }
}

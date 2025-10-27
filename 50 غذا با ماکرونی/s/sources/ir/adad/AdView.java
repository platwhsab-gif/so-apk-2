package ir.adad;

import android.annotation.SuppressLint;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;

@SuppressLint({"SetJavaScriptEnabled"})
/* loaded from: classes.dex */
public class AdView extends WebView implements NoProguard, o {
    private Handler a;
    private String b;
    private String c;
    private boolean d;

    public AdView(Context context) {
        super(context);
        init(context, null);
    }

    public AdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    public AdView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            try {
                this.b = attributeSet.getAttributeValue(null, "token");
            } catch (Exception e) {
                Log.e("Adad Client", "Error in initializing Adad", e);
            }
        }
        if (this.b == null) {
            this.b = p.b(context, "ir.adad.token");
        }
        l.INSTANCE.a(context);
        l.INSTANCE.a(this);
        this.a = new Handler();
        setFocusable(false);
        setFocusableInTouchMode(false);
        setVisibility(8);
        setScrollBarStyle(0);
        getSettings().setCacheMode(-1);
        getSettings().setUserAgentString("ADAD");
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        getSettings().setJavaScriptEnabled(true);
        addJavascriptInterface(new AdadJavascriptInterfaceImpl(this, context), "adad");
        Context context2 = getContext();
        this.d = context2.getPackageManager().queryIntentActivities(new Intent(context2, (Class<?>) AdadActivity.class), 65536).size() > 0;
        setWebViewClient(new a(this));
        getViewTreeObserver().addOnGlobalLayoutListener(new b(this));
    }

    @Override // ir.adad.o
    public String getAdId() {
        return this.c;
    }

    @Override // ir.adad.o
    public String getToken() {
        return this.b;
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        if (this.b == null) {
            throw new RuntimeException("It seems you have forgotten to provide Adad token");
        }
        if (l.INSTANCE.g()) {
            setVisible(false);
            return;
        }
        try {
            setVisible(false);
            if (this.d) {
                String strA = l.INSTANCE.a(str, this.b, this.c);
                super.loadUrl("about:blank");
                super.loadUrl(strA);
                l.INSTANCE.d();
            } else {
                Log.w("Adad Client", "AdadActivity has not been included in manifest file. See developers guide for details.");
            }
        } catch (Exception e) {
            Log.e("Adad Client", "Error in showing ad", e);
        }
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        try {
            super.onAttachedToWindow();
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            float f = getContext().getResources().getDisplayMetrics().density;
            layoutParams.width = (int) (320.0f * f);
            layoutParams.height = (int) (f * 48.0f);
            setMeasuredDimension(layoutParams.width, layoutParams.height);
            setLayoutParams(layoutParams);
        } catch (Exception e) {
            Log.e("Adad Client", "Error while calling onAttachedToWindow()", e);
        }
    }

    @Override // android.webkit.WebView, android.view.ViewGroup.OnHierarchyChangeListener
    @Deprecated
    public void onChildViewAdded(View view, View view2) {
        super.onChildViewAdded(view, view2);
    }

    @Override // ir.adad.o
    public void refresh() {
        try {
            this.a.post(new c(this));
        } catch (Exception e) {
            Log.e("Adad Client", "Error while refreshing adview", e);
        }
    }

    @Override // ir.adad.o
    public void refreshIfActive() {
        try {
            if (getVisibility() == 0) {
                KeyguardManager keyguardManager = (KeyguardManager) getContext().getSystemService("keyguard");
                if (!isShown() || keyguardManager.inKeyguardRestrictedInputMode()) {
                    return;
                }
            }
            refresh();
        } catch (Exception e) {
            Log.e("Adad Client", "Error while refreshing adview", e);
        }
    }

    @Override // ir.adad.o
    public void setAdId(String str) {
        this.c = str;
    }

    public void setToken(String str) {
        this.b = str;
    }

    @Override // ir.adad.o
    public void setVisible(boolean z) {
        this.a.post(new d(this, z));
    }
}

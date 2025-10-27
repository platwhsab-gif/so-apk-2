package ir.tapsell.sdk.nativeads.views.videoplayer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import ir.tapsell.sdk.NoProguard;

/* loaded from: classes.dex */
public class VideoContainer extends FrameLayout implements NoProguard {
    private float aspectRatio;
    a listener;

    public VideoContainer(Context context) {
        super(context);
        this.aspectRatio = 0.5625f;
        initialize();
    }

    public VideoContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.aspectRatio = 0.5625f;
        initialize();
    }

    public VideoContainer(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.aspectRatio = 0.5625f;
        initialize();
    }

    private void initialize() {
        setAspectRatio(0.5625f);
    }

    public a getListener() {
        return this.listener;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i8, int i9) {
        super.onMeasure(i8, i9);
        int size = View.MeasureSpec.getSize(i8);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.round(this.aspectRatio * size), 1073741824));
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i8) {
        super.onVisibilityChanged(view, i8);
        a aVar = this.listener;
        if (i8 == 0) {
            if (aVar != null) {
                aVar.b();
            }
        } else if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z8) {
        super.onWindowFocusChanged(z8);
        if (z8) {
            a aVar = this.listener;
            if (aVar != null) {
                aVar.b();
                return;
            }
            return;
        }
        a aVar2 = this.listener;
        if (aVar2 != null) {
            aVar2.a();
        }
    }

    public void setAspectRatio(float f8) {
        this.aspectRatio = f8;
        requestLayout();
    }

    public void setListener(a aVar) {
        this.listener = aVar;
    }
}

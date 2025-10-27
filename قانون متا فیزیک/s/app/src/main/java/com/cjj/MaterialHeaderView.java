package com.cjj;

import android.content.Context;
import android.support.v4.view.ViewCompat;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public class MaterialHeaderView extends FrameLayout implements MaterialHeadListener {
    private static final String Tag = MaterialHeaderView.class.getSimpleName();
    private static float density;
    private CircleProgressBar circleProgressBar;
    private boolean isShowArrow;
    private boolean isShowProgressBg;
    private MaterialWaveView materialWaveView;
    private int progressBg;
    private int progressSize;
    private int progressStokeWidth;
    private int progressTextColor;
    private int progressValue;
    private int progressValueMax;
    private int[] progress_colors;
    private int textType;
    private int waveColor;

    public MaterialHeaderView(Context context) {
        this(context, null);
    }

    public MaterialHeaderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaterialHeaderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(attributeSet, i);
    }

    protected void init(AttributeSet attributeSet, int i) {
        if (!isInEditMode()) {
            setClipToPadding(false);
            setWillNotDraw(false);
        }
    }

    public int getWaveColor() {
        return this.waveColor;
    }

    public void setWaveColor(int i) {
        this.waveColor = i;
        if (this.materialWaveView != null) {
            this.materialWaveView.setColor(this.waveColor);
        }
    }

    public void setProgressSize(int i) {
        this.progressSize = i;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(((int) density) * i, ((int) density) * i);
        layoutParams.gravity = 17;
        if (this.circleProgressBar != null) {
            this.circleProgressBar.setLayoutParams(layoutParams);
        }
    }

    public void setProgressBg(int i) {
        this.progressBg = i;
        if (this.circleProgressBar != null) {
            this.circleProgressBar.setProgressBackGroundColor(i);
        }
    }

    public void setIsProgressBg(boolean z) {
        this.isShowProgressBg = z;
        if (this.circleProgressBar != null) {
            this.circleProgressBar.setCircleBackgroundEnabled(z);
        }
    }

    public void setProgressTextColor(int i) {
        this.progressTextColor = i;
    }

    public void setProgressColors(int[] iArr) {
        this.progress_colors = iArr;
        if (this.circleProgressBar != null) {
            this.circleProgressBar.setColorSchemeColors(this.progress_colors);
        }
    }

    public void setTextType(int i) {
        this.textType = i;
    }

    public void setProgressValue(int i) {
        this.progressValue = i;
        post(new Runnable() { // from class: com.cjj.MaterialHeaderView.1
            @Override // java.lang.Runnable
            public void run() {
                if (MaterialHeaderView.this.circleProgressBar != null) {
                    MaterialHeaderView.this.circleProgressBar.setProgress(MaterialHeaderView.this.progressValue);
                }
            }
        });
    }

    public void setProgressValueMax(int i) {
        this.progressValueMax = i;
    }

    public void setProgressStokeWidth(int i) {
        this.progressStokeWidth = i;
        if (this.circleProgressBar != null) {
            this.circleProgressBar.setProgressStokeWidth(this.progressStokeWidth);
        }
    }

    public void showProgressArrow(boolean z) {
        this.isShowArrow = z;
        if (this.circleProgressBar != null) {
            this.circleProgressBar.setShowArrow(z);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        density = getContext().getResources().getDisplayMetrics().density;
        this.materialWaveView = new MaterialWaveView(getContext());
        this.materialWaveView.setColor(this.waveColor);
        addView(this.materialWaveView);
        this.circleProgressBar = new CircleProgressBar(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(((int) density) * this.progressSize, ((int) density) * this.progressSize);
        layoutParams.gravity = 17;
        this.circleProgressBar.setLayoutParams(layoutParams);
        this.circleProgressBar.setColorSchemeColors(this.progress_colors);
        this.circleProgressBar.setProgressStokeWidth(this.progressStokeWidth);
        this.circleProgressBar.setShowArrow(this.isShowArrow);
        this.circleProgressBar.setShowProgressText(this.textType == 0);
        this.circleProgressBar.setTextColor(this.progressTextColor);
        this.circleProgressBar.setProgress(this.progressValue);
        this.circleProgressBar.setMax(this.progressValueMax);
        this.circleProgressBar.setCircleBackgroundEnabled(this.isShowProgressBg);
        this.circleProgressBar.setProgressBackGroundColor(this.progressBg);
        addView(this.circleProgressBar);
    }

    @Override // com.cjj.MaterialHeadListener
    public void onComlete(MaterialRefreshLayout materialRefreshLayout) {
        if (this.materialWaveView != null) {
            this.materialWaveView.onComlete(materialRefreshLayout);
        }
        if (this.circleProgressBar != null) {
            this.circleProgressBar.onComlete(materialRefreshLayout);
            ViewCompat.setTranslationY(this.circleProgressBar, 0.0f);
            ViewCompat.setScaleX(this.circleProgressBar, 0.0f);
            ViewCompat.setScaleY(this.circleProgressBar, 0.0f);
        }
    }

    @Override // com.cjj.MaterialHeadListener
    public void onBegin(MaterialRefreshLayout materialRefreshLayout) {
        if (this.materialWaveView != null) {
            this.materialWaveView.onBegin(materialRefreshLayout);
        }
        if (this.circleProgressBar != null) {
            ViewCompat.setScaleX(this.circleProgressBar, 0.001f);
            ViewCompat.setScaleY(this.circleProgressBar, 0.001f);
            this.circleProgressBar.onBegin(materialRefreshLayout);
        }
    }

    @Override // com.cjj.MaterialHeadListener
    public void onPull(MaterialRefreshLayout materialRefreshLayout, float f) {
        if (this.materialWaveView != null) {
            this.materialWaveView.onPull(materialRefreshLayout, f);
        }
        if (this.circleProgressBar != null) {
            this.circleProgressBar.onPull(materialRefreshLayout, f);
            float fLimitValue = Util.limitValue(1.0f, f);
            ViewCompat.setScaleX(this.circleProgressBar, fLimitValue);
            ViewCompat.setScaleY(this.circleProgressBar, fLimitValue);
            ViewCompat.setAlpha(this.circleProgressBar, fLimitValue);
        }
    }

    @Override // com.cjj.MaterialHeadListener
    public void onRelease(MaterialRefreshLayout materialRefreshLayout, float f) {
    }

    @Override // com.cjj.MaterialHeadListener
    public void onRefreshing(MaterialRefreshLayout materialRefreshLayout) {
        if (this.materialWaveView != null) {
            this.materialWaveView.onRefreshing(materialRefreshLayout);
        }
        if (this.circleProgressBar != null) {
            this.circleProgressBar.onRefreshing(materialRefreshLayout);
        }
    }
}

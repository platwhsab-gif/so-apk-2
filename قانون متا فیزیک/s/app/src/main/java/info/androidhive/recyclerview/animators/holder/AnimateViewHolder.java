package info.androidhive.recyclerview.animators.holder;

import android.support.v4.view.ViewPropertyAnimatorListener;
import android.support.v7.widget.RecyclerView;
import android.view.View;

/* loaded from: classes.dex */
public abstract class AnimateViewHolder extends RecyclerView.ViewHolder {
    public abstract void animateAddImpl(ViewPropertyAnimatorListener viewPropertyAnimatorListener);

    public abstract void animateRemoveImpl(ViewPropertyAnimatorListener viewPropertyAnimatorListener);

    public AnimateViewHolder(View view) {
        super(view);
    }

    public void preAnimateAddImpl() {
    }

    public void preAnimateRemoveImpl() {
    }
}

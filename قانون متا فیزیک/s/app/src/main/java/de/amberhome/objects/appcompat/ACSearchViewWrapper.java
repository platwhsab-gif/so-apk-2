package de.amberhome.objects.appcompat;

import android.os.Build;
import android.support.v7.widget.SearchView;
import android.view.ContextThemeWrapper;
import android.view.View;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.R;

@BA.ActivityObject
@BA.ShortName("ACSearchView")
/* loaded from: classes.dex */
public class ACSearchViewWrapper {
    public static final int THEME_DARK = 1;
    public static final int THEME_LIGHT = 2;
    private BA mBa;
    private String mEventName;
    protected SearchView mSearchView;

    public void Initialize(BA ba, String EventName) {
        Initialize2(ba, EventName, 0);
    }

    public void Initialize2(BA ba, String EventName, int Theme) {
        ContextThemeWrapper wrapper;
        this.mBa = ba;
        this.mEventName = EventName.toLowerCase(BA.cul);
        if (Theme == 1) {
            wrapper = new ContextThemeWrapper(ba.context, R.style.ThemeOverlay_AppCompat_Dark);
        } else if (Theme == 2) {
            wrapper = new ContextThemeWrapper(ba.context, R.style.ThemeOverlay_AppCompat);
        } else {
            wrapper = ba.activity;
        }
        this.mSearchView = new SearchView(wrapper);
        this.mSearchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: de.amberhome.objects.appcompat.ACSearchViewWrapper.1
            @Override // android.support.v7.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextChange(String queryText) {
                if (!ACSearchViewWrapper.this.mBa.subExists(ACSearchViewWrapper.this.mEventName + "_querychanged")) {
                    return false;
                }
                ACSearchViewWrapper.this.mBa.raiseEventFromUI(this, ACSearchViewWrapper.this.mEventName + "_querychanged", queryText);
                return true;
            }

            @Override // android.support.v7.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextSubmit(String queryText) {
                if (!ACSearchViewWrapper.this.mBa.subExists(ACSearchViewWrapper.this.mEventName + "_querysubmitted")) {
                    return false;
                }
                ACSearchViewWrapper.this.mBa.raiseEventFromUI(this, ACSearchViewWrapper.this.mEventName + "_querysubmitted", queryText);
                return true;
            }
        });
        if (Build.VERSION.SDK_INT >= 12 && this.mBa.subExists(this.mEventName + "_closed")) {
            this.mSearchView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: de.amberhome.objects.appcompat.ACSearchViewWrapper.2
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View arg0) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View arg0) {
                    ACSearchViewWrapper.this.mBa.raiseEvent(this, ACSearchViewWrapper.this.mEventName + "_closed", new Object[0]);
                }
            });
        }
    }

    public void setIconifiedByDefault(boolean Iconified) {
        this.mSearchView.setIconifiedByDefault(Iconified);
    }

    public boolean getIconifiedByDefault() {
        return this.mSearchView.isIconfiedByDefault();
    }

    public void setIconfied(boolean Iconified) {
        this.mSearchView.setIconified(Iconified);
    }

    public boolean getIconfied() {
        return this.mSearchView.isIconified();
    }

    public void Submit() {
        this.mSearchView.setQuery(this.mSearchView.getQuery(), true);
    }

    public void setQuery(CharSequence Query) {
        this.mSearchView.setQuery(Query, false);
    }

    public String getQuery() {
        return String.valueOf(this.mSearchView.getQuery());
    }

    public void setQueryHint(CharSequence Hint) {
        this.mSearchView.setQueryHint(Hint);
    }

    public String getQueryHint() {
        return String.valueOf(this.mSearchView.getQueryHint());
    }

    public void setSubmitButtonEnabled(boolean Enabled) {
        this.mSearchView.setSubmitButtonEnabled(Enabled);
    }

    public boolean getSubmitButtonEnabled() {
        return this.mSearchView.isSubmitButtonEnabled();
    }
}

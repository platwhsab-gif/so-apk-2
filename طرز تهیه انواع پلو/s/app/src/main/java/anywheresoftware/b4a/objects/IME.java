package anywheresoftware.b4a.objects;

import android.content.Context;
import android.text.InputFilter;
import android.text.method.NumberKeyListener;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;

@BA.Version(1.1f)
@BA.ActivityObject
@BA.ShortName("IME")
/* loaded from: classes.dex */
public class IME {
    private String eventName;

    public void Initialize(String EventName) {
        this.eventName = EventName.toLowerCase(BA.cul);
    }

    public void HideKeyboard(BA ba) {
        InputMethodManager imm = (InputMethodManager) BA.applicationContext.getSystemService("input_method");
        imm.hideSoftInputFromWindow(ba.vg.getWindowToken(), 0);
    }

    public void ShowKeyboard(View View) {
        View.requestFocus();
        InputMethodManager imm = (InputMethodManager) BA.applicationContext.getSystemService("input_method");
        imm.showSoftInput(View, 0);
    }

    public void AddHandleActionEvent(final EditText EditText, final BA ba) {
        EditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: anywheresoftware.b4a.objects.IME.1
            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                Boolean b = (Boolean) ba.raiseEvent(EditText, String.valueOf(IME.this.eventName) + "_handleaction", new Object[0]);
                return b != null && b.booleanValue();
            }
        });
    }

    public void SetLengthFilter(EditText EditText, int MaxLength) {
        EditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(MaxLength)});
    }

    public void SetCustomFilter(EditText EditText, final int DefaultInputType, final String AcceptedCharacters) {
        EditText.setKeyListener(new NumberKeyListener() { // from class: anywheresoftware.b4a.objects.IME.2
            @Override // android.text.method.NumberKeyListener
            protected char[] getAcceptedChars() {
                return AcceptedCharacters.toCharArray();
            }

            @Override // android.text.method.KeyListener
            public int getInputType() {
                return DefaultInputType;
            }
        });
    }

    public void AddHeightChangedEvent(BA ba) {
        if (!(ba.vg.getParent() instanceof BALayout)) {
            ExtendedBALayout e = new ExtendedBALayout(ba.context, this.eventName, ba);
            ba.activity.setContentView(e);
            BALayout.LayoutParams lp = new BALayout.LayoutParams();
            lp.height = ba.vg.getLayoutParams().height;
            lp.width = ba.vg.getLayoutParams().width;
            ba.vg.setLayoutParams(lp);
            e.addView(ba.vg);
            ba.activity.getWindow().setSoftInputMode(ba.activity.getWindow().getAttributes().softInputMode | 16);
        }
    }

    static class ExtendedBALayout extends BALayout {
        private final BA ba;
        private final String eventName;
        private int lastHeight;

        public ExtendedBALayout(Context context, String EventName, BA ba) {
            super(context);
            this.lastHeight = -1;
            this.eventName = EventName.toLowerCase(BA.cul);
            this.ba = ba;
        }

        @Override // anywheresoftware.b4a.BALayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            int height = View.MeasureSpec.getSize(heightMeasureSpec);
            if (height != this.lastHeight && this.lastHeight != -1) {
                this.ba.raiseEventFromUI(null, String.valueOf(this.eventName) + "_heightchanged", Integer.valueOf(height), Integer.valueOf(this.lastHeight));
            }
            this.lastHeight = height;
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }
}

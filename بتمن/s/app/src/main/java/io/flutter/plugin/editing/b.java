package io.flutter.plugin.editing;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Build;
import android.os.Bundle;
import android.text.DynamicLayout;
import android.text.Editable;
import android.text.Layout;
import android.text.Selection;
import android.text.TextPaint;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputMethodManager;
import io.flutter.embedding.android.m;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.systemchannels.n;
import io.flutter.plugin.editing.c;

/* loaded from: classes.dex */
class b extends BaseInputConnection implements c.b {

    /* renamed from: a, reason: collision with root package name */
    private final View f12612a;

    /* renamed from: b, reason: collision with root package name */
    private final int f12613b;

    /* renamed from: c, reason: collision with root package name */
    private final n f12614c;

    /* renamed from: d, reason: collision with root package name */
    private final c f12615d;

    /* renamed from: e, reason: collision with root package name */
    private final EditorInfo f12616e;

    /* renamed from: f, reason: collision with root package name */
    private ExtractedTextRequest f12617f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f12618g;

    /* renamed from: h, reason: collision with root package name */
    private CursorAnchorInfo.Builder f12619h;

    /* renamed from: i, reason: collision with root package name */
    private ExtractedText f12620i;

    /* renamed from: j, reason: collision with root package name */
    private InputMethodManager f12621j;

    /* renamed from: k, reason: collision with root package name */
    private final Layout f12622k;

    /* renamed from: l, reason: collision with root package name */
    private a f12623l;

    /* renamed from: m, reason: collision with root package name */
    private final m f12624m;

    /* renamed from: n, reason: collision with root package name */
    private int f12625n;

    public b(View view, int i8, n nVar, m mVar, c cVar, EditorInfo editorInfo) {
        this(view, i8, nVar, mVar, cVar, editorInfo, new FlutterJNI());
    }

    public b(View view, int i8, n nVar, m mVar, c cVar, EditorInfo editorInfo, FlutterJNI flutterJNI) {
        super(view, true);
        this.f12618g = false;
        this.f12620i = new ExtractedText();
        this.f12625n = 0;
        this.f12612a = view;
        this.f12613b = i8;
        this.f12614c = nVar;
        this.f12615d = cVar;
        cVar.a(this);
        this.f12616e = editorInfo;
        this.f12624m = mVar;
        this.f12623l = new a(flutterJNI);
        this.f12622k = new DynamicLayout(cVar, new TextPaint(), Integer.MAX_VALUE, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.f12621j = (InputMethodManager) view.getContext().getSystemService("input_method");
    }

    private boolean b(int i8) {
        if (i8 == 16908319) {
            setSelection(0, this.f12615d.length());
            return true;
        }
        if (i8 == 16908320) {
            int selectionStart = Selection.getSelectionStart(this.f12615d);
            int selectionEnd = Selection.getSelectionEnd(this.f12615d);
            if (selectionStart != selectionEnd) {
                int iMin = Math.min(selectionStart, selectionEnd);
                int iMax = Math.max(selectionStart, selectionEnd);
                ((ClipboardManager) this.f12612a.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text label?", this.f12615d.subSequence(iMin, iMax)));
                this.f12615d.delete(iMin, iMax);
                setSelection(iMin, iMin);
            }
            return true;
        }
        if (i8 == 16908321) {
            int selectionStart2 = Selection.getSelectionStart(this.f12615d);
            int selectionEnd2 = Selection.getSelectionEnd(this.f12615d);
            if (selectionStart2 != selectionEnd2) {
                ((ClipboardManager) this.f12612a.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text label?", this.f12615d.subSequence(Math.min(selectionStart2, selectionEnd2), Math.max(selectionStart2, selectionEnd2))));
            }
            return true;
        }
        if (i8 != 16908322) {
            return false;
        }
        ClipData primaryClip = ((ClipboardManager) this.f12612a.getContext().getSystemService("clipboard")).getPrimaryClip();
        if (primaryClip != null) {
            CharSequence charSequenceCoerceToText = primaryClip.getItemAt(0).coerceToText(this.f12612a.getContext());
            int iMax2 = Math.max(0, Selection.getSelectionStart(this.f12615d));
            int iMax3 = Math.max(0, Selection.getSelectionEnd(this.f12615d));
            int iMin2 = Math.min(iMax2, iMax3);
            int iMax4 = Math.max(iMax2, iMax3);
            if (iMin2 != iMax4) {
                this.f12615d.delete(iMin2, iMax4);
            }
            this.f12615d.insert(iMin2, charSequenceCoerceToText);
            int length = iMin2 + charSequenceCoerceToText.length();
            setSelection(length, length);
        }
        return true;
    }

    private CursorAnchorInfo c() {
        if (Build.VERSION.SDK_INT < 21) {
            return null;
        }
        CursorAnchorInfo.Builder builder = this.f12619h;
        if (builder == null) {
            this.f12619h = new CursorAnchorInfo.Builder();
        } else {
            builder.reset();
        }
        this.f12619h.setSelectionRange(this.f12615d.i(), this.f12615d.h());
        int iG = this.f12615d.g();
        int iF = this.f12615d.f();
        if (iG < 0 || iF <= iG) {
            this.f12619h.setComposingText(-1, "");
        } else {
            this.f12619h.setComposingText(iG, this.f12615d.toString().subSequence(iG, iF));
        }
        return this.f12619h.build();
    }

    private ExtractedText d(ExtractedTextRequest extractedTextRequest) {
        ExtractedText extractedText = this.f12620i;
        extractedText.startOffset = 0;
        extractedText.partialStartOffset = -1;
        extractedText.partialEndOffset = -1;
        extractedText.selectionStart = this.f12615d.i();
        this.f12620i.selectionEnd = this.f12615d.h();
        this.f12620i.text = (extractedTextRequest == null || (extractedTextRequest.flags & 1) == 0) ? this.f12615d.toString() : this.f12615d;
        return this.f12620i;
    }

    private boolean e(boolean z8, boolean z9) {
        int selectionStart = Selection.getSelectionStart(this.f12615d);
        int selectionEnd = Selection.getSelectionEnd(this.f12615d);
        boolean z10 = false;
        if (selectionStart < 0 || selectionEnd < 0) {
            return false;
        }
        int iMax = z8 ? Math.max(this.f12623l.b(this.f12615d, selectionEnd), 0) : Math.min(this.f12623l.a(this.f12615d, selectionEnd), this.f12615d.length());
        if (selectionStart == selectionEnd && !z9) {
            z10 = true;
        }
        if (z10) {
            setSelection(iMax, iMax);
        } else {
            setSelection(selectionStart, iMax);
        }
        return true;
    }

    private boolean g(boolean z8, boolean z9) {
        int selectionStart = Selection.getSelectionStart(this.f12615d);
        int selectionEnd = Selection.getSelectionEnd(this.f12615d);
        boolean z10 = false;
        if (selectionStart < 0 || selectionEnd < 0) {
            return false;
        }
        if (selectionStart == selectionEnd && !z9) {
            z10 = true;
        }
        beginBatchEdit();
        if (z10) {
            if (z8) {
                Selection.moveUp(this.f12615d, this.f12622k);
            } else {
                Selection.moveDown(this.f12615d, this.f12622k);
            }
            int selectionStart2 = Selection.getSelectionStart(this.f12615d);
            setSelection(selectionStart2, selectionStart2);
        } else {
            if (z8) {
                Selection.extendUp(this.f12615d, this.f12622k);
            } else {
                Selection.extendDown(this.f12615d, this.f12622k);
            }
            setSelection(Selection.getSelectionStart(this.f12615d), Selection.getSelectionEnd(this.f12615d));
        }
        endBatchEdit();
        return true;
    }

    @Override // io.flutter.plugin.editing.c.b
    public void a(boolean z8, boolean z9, boolean z10) {
        this.f12621j.updateSelection(this.f12612a, this.f12615d.i(), this.f12615d.h(), this.f12615d.g(), this.f12615d.f());
        if (Build.VERSION.SDK_INT < 21) {
            return;
        }
        ExtractedTextRequest extractedTextRequest = this.f12617f;
        if (extractedTextRequest != null) {
            this.f12621j.updateExtractedText(this.f12612a, extractedTextRequest.token, d(extractedTextRequest));
        }
        if (this.f12618g) {
            this.f12621j.updateCursorAnchorInfo(this.f12612a, c());
        }
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean beginBatchEdit() {
        this.f12615d.b();
        this.f12625n++;
        return super.beginBatchEdit();
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean clearMetaKeyStates(int i8) {
        return super.clearMetaKeyStates(i8);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public void closeConnection() {
        super.closeConnection();
        this.f12615d.l(this);
        while (this.f12625n > 0) {
            endBatchEdit();
            this.f12625n--;
        }
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence charSequence, int i8) {
        return super.commitText(charSequence, i8);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i8, int i9) {
        if (this.f12615d.i() == -1) {
            return true;
        }
        return super.deleteSurroundingText(i8, i9);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i8, int i9) {
        return super.deleteSurroundingTextInCodePoints(i8, i9);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
        boolean zEndBatchEdit = super.endBatchEdit();
        this.f12625n--;
        this.f12615d.d();
        return zEndBatchEdit;
    }

    public boolean f(KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0) {
            if (keyEvent.getAction() != 1 || (keyEvent.getKeyCode() != 59 && keyEvent.getKeyCode() != 60)) {
                return false;
            }
            int selectionEnd = Selection.getSelectionEnd(this.f12615d);
            setSelection(selectionEnd, selectionEnd);
            return true;
        }
        if (keyEvent.getKeyCode() == 21) {
            return e(true, keyEvent.isShiftPressed());
        }
        if (keyEvent.getKeyCode() == 22) {
            return e(false, keyEvent.isShiftPressed());
        }
        if (keyEvent.getKeyCode() == 19) {
            return g(true, keyEvent.isShiftPressed());
        }
        if (keyEvent.getKeyCode() == 20) {
            return g(false, keyEvent.isShiftPressed());
        }
        if (keyEvent.getKeyCode() == 66 || keyEvent.getKeyCode() == 160) {
            EditorInfo editorInfo = this.f12616e;
            if ((131072 & editorInfo.inputType) == 0) {
                performEditorAction(editorInfo.imeOptions & 255);
                return true;
            }
        }
        int selectionStart = Selection.getSelectionStart(this.f12615d);
        int selectionEnd2 = Selection.getSelectionEnd(this.f12615d);
        int unicodeChar = keyEvent.getUnicodeChar();
        if (selectionStart < 0 || selectionEnd2 < 0 || unicodeChar == 0) {
            return false;
        }
        int iMin = Math.min(selectionStart, selectionEnd2);
        int iMax = Math.max(selectionStart, selectionEnd2);
        beginBatchEdit();
        if (iMin != iMax) {
            this.f12615d.delete(iMin, iMax);
        }
        this.f12615d.insert(iMin, (CharSequence) String.valueOf((char) unicodeChar));
        int i8 = iMin + 1;
        setSelection(i8, i8);
        endBatchEdit();
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean finishComposingText() {
        return super.finishComposingText();
    }

    @Override // android.view.inputmethod.BaseInputConnection
    public Editable getEditable() {
        return this.f12615d;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i8) {
        boolean z8 = (i8 & 1) != 0;
        if (z8 == (this.f12617f == null)) {
            StringBuilder sb = new StringBuilder();
            sb.append("The input method toggled text monitoring ");
            sb.append(z8 ? "on" : "off");
            u4.b.a("InputConnectionAdaptor", sb.toString());
        }
        this.f12617f = z8 ? extractedTextRequest : null;
        return d(extractedTextRequest);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean performContextMenuAction(int i8) {
        beginBatchEdit();
        boolean zB = b(i8);
        endBatchEdit();
        return zB;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean performEditorAction(int i8) {
        if (i8 == 0) {
            this.f12614c.n(this.f12613b);
        } else if (i8 == 1) {
            this.f12614c.f(this.f12613b);
        } else if (i8 == 2) {
            this.f12614c.e(this.f12613b);
        } else if (i8 == 3) {
            this.f12614c.k(this.f12613b);
        } else if (i8 == 4) {
            this.f12614c.l(this.f12613b);
        } else if (i8 == 5) {
            this.f12614c.g(this.f12613b);
        } else if (i8 != 7) {
            this.f12614c.d(this.f12613b);
        } else {
            this.f12614c.i(this.f12613b);
        }
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(String str, Bundle bundle) {
        this.f12614c.h(this.f12613b, str, bundle);
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean requestCursorUpdates(int i8) {
        if (Build.VERSION.SDK_INT < 21) {
            return false;
        }
        if ((i8 & 1) != 0) {
            this.f12621j.updateCursorAnchorInfo(this.f12612a, c());
        }
        boolean z8 = (i8 & 2) != 0;
        if (z8 != this.f12618g) {
            StringBuilder sb = new StringBuilder();
            sb.append("The input method toggled cursor monitoring ");
            sb.append(z8 ? "on" : "off");
            u4.b.a("InputConnectionAdaptor", sb.toString());
        }
        this.f12618g = z8;
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent keyEvent) {
        return this.f12624m.c(keyEvent);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean setComposingRegion(int i8, int i9) {
        return super.setComposingRegion(i8, i9);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean setComposingText(CharSequence charSequence, int i8) {
        beginBatchEdit();
        boolean zCommitText = charSequence.length() == 0 ? super.commitText(charSequence, i8) : super.setComposingText(charSequence, i8);
        endBatchEdit();
        return zCommitText;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean setSelection(int i8, int i9) {
        beginBatchEdit();
        boolean selection = super.setSelection(i8, i9);
        endBatchEdit();
        return selection;
    }
}

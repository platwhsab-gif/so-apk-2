package b4a.example;

import android.view.View;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Bit;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.DateTime;
import anywheresoftware.b4a.objects.EditTextWrapper;
import anywheresoftware.b4a.objects.IME;
import anywheresoftware.b4a.objects.ListViewWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.SimpleListAdapter;
import anywheresoftware.b4a.objects.collections.List;
import anywheresoftware.b4a.objects.collections.Map;
import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes.dex */
public class abc_searchview extends B4AClass.ImplB4AClass implements BA.SubDelegator {
    private static HashMap<String, Method> htSubs;
    public Common __c = null;
    public Map _prefixlist = null;
    public Map _substringlist = null;
    public EditTextWrapper _edittext = null;
    public ListViewWrapper _listview = null;
    public int _min_limit = 0;
    public int _max_limit = 0;
    public Object _mcallback = null;
    public String _meventname = "";
    public httputils2service _httputils2service = null;

    private void innerInitialize(BA ba) throws Exception {
        if (this.ba == null) {
            this.ba = new BA(ba, this, htSubs, "b4a.example.abc_searchview");
            if (htSubs == null) {
                this.ba.loadHtSubs(getClass());
                htSubs = this.ba.htSubs;
            }
        }
        if (BA.isShellModeRuntimeCheck(this.ba)) {
            getClass().getMethod("_class_globals", abc_searchview.class).invoke(this, null);
        } else {
            this.ba.raiseEvent2(null, true, "class_globals", false, new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String _additemstolist(anywheresoftware.b4a.objects.collections.List r6, java.lang.String r7) throws java.lang.Exception {
        /*
            r5 = this;
            java.lang.String r0 = ""
            boolean r0 = r6.IsInitialized()
            anywheresoftware.b4a.keywords.Common r1 = r5.__c
            if (r0 != 0) goto Ld
            java.lang.String r0 = ""
        Lc:
            return r0
        Ld:
            int r0 = r6.getSize()
            int r1 = r0 + (-1)
            r0 = 0
        L14:
            if (r0 <= r1) goto L19
            java.lang.String r0 = ""
            goto Lc
        L19:
            java.lang.String r2 = ""
            java.lang.Object r2 = r6.Get(r0)
            java.lang.String r2 = anywheresoftware.b4a.BA.ObjectToString(r2)
            int r3 = r7.length()
            int r4 = r5._max_limit
            if (r3 <= r4) goto L3c
            java.lang.String r2 = r2.toLowerCase()
            boolean r2 = r2.contains(r7)
            anywheresoftware.b4a.keywords.Common r3 = r5.__c
            if (r2 != 0) goto L3c
        L37:
            int r0 = r0 + 0
            int r0 = r0 + 1
            goto L14
        L3c:
            anywheresoftware.b4a.objects.ListViewWrapper r2 = r5._listview
            java.lang.Object r3 = r6.Get(r0)
            java.lang.CharSequence r3 = anywheresoftware.b4a.BA.ObjectToCharSequence(r3)
            r2.AddSingleLine(r3)
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: b4a.example.abc_searchview._additemstolist(anywheresoftware.b4a.objects.collections.List, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String _addtoparent(PanelWrapper panelWrapper, int i, int i2, int i3, int i4) throws Exception {
        View view = (View) this._edittext.getObject();
        Common common = this.__c;
        panelWrapper.AddView(view, i, i2, i3, Common.DipToCurrent(60));
        panelWrapper.AddView((View) this._listview.getObject(), i, i2 + this._edittext.getHeight(), i3, i4 - this._edittext.getHeight());
        return "";
    }

    public String _class_globals() throws Exception {
        this._prefixlist = new Map();
        this._substringlist = new Map();
        this._edittext = new EditTextWrapper();
        this._listview = new ListViewWrapper();
        this._min_limit = 0;
        this._max_limit = 0;
        this._min_limit = 1;
        this._max_limit = 4;
        this._mcallback = new Object();
        this._meventname = "";
        return "";
    }

    public String _edittext_textchanged(String str, String str2) throws Exception {
        this._listview.Clear();
        boolean visible = this._listview.getVisible();
        Common common = this.__c;
        if (!visible) {
            ListViewWrapper listViewWrapper = this._listview;
            Common common2 = this.__c;
            listViewWrapper.setVisible(true);
        }
        if (str2.length() < this._min_limit) {
            return "";
        }
        String lowerCase = str2.toLowerCase();
        String strSubstring = lowerCase.length() > this._max_limit ? lowerCase.substring(0, this._max_limit) : lowerCase;
        _additemstolist((List) AbsObjectWrapper.ConvertToWrapper(new List(), (java.util.List) this._prefixlist.Get(strSubstring)), lowerCase);
        _additemstolist((List) AbsObjectWrapper.ConvertToWrapper(new List(), (java.util.List) this._substringlist.Get(strSubstring)), lowerCase);
        return "";
    }

    public String _initialize(BA ba, Object obj, String str) throws Exception {
        innerInitialize(ba);
        this._edittext.Initialize(this.ba, "editText");
        EditTextWrapper editTextWrapper = this._edittext;
        Common common = this.__c;
        Bit bit = Common.Bit;
        EditTextWrapper editTextWrapper2 = this._edittext;
        editTextWrapper.setInputType(Bit.Or(1, 524288));
        this._listview.Initialize(this.ba, "listView");
        SimpleListAdapter.SingleLineLayout singleLineLayout = this._listview.getSingleLineLayout();
        Common common2 = this.__c;
        singleLineLayout.setItemHeight(Common.DipToCurrent(50));
        this._listview.getSingleLineLayout().Label.setTextSize(14.0f);
        ListViewWrapper listViewWrapper = this._listview;
        Common common3 = this.__c;
        listViewWrapper.setVisible(false);
        this._prefixlist.Initialize();
        this._substringlist.Initialize();
        this._mcallback = obj;
        this._meventname = str;
        return "";
    }

    public String _isinitialized() throws Exception {
        return "";
    }

    public String _listview_itemclick(int i, Object obj) throws Exception {
        this._edittext.setText(BA.ObjectToCharSequence(obj));
        this._edittext.setSelectionStart(this._edittext.getText().length());
        new IME().HideKeyboard(this.ba);
        ListViewWrapper listViewWrapper = this._listview;
        Common common = this.__c;
        listViewWrapper.setVisible(false);
        Common common2 = this.__c;
        if (Common.SubExists(this.ba, this._mcallback, this._meventname + "_ItemClick")) {
            Common common3 = this.__c;
            Common.CallSubNew2(this.ba, this._mcallback, this._meventname + "_ItemClick", obj);
            return "";
        }
        return "";
    }

    public String _setindex(Object obj) throws Exception {
        Object[] objArr = new Object[0];
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            objArr[i] = new Object();
        }
        Object[] objArr2 = (Object[]) obj;
        this._prefixlist.setObject((Map.MyMap) objArr2[0]);
        this._substringlist.setObject((Map.MyMap) objArr2[1]);
        return "";
    }

    public Object _setitems(List list) throws Exception {
        Map map;
        Common common = this.__c;
        DateTime dateTime = Common.DateTime;
        long now = DateTime.getNow();
        Common common2 = this.__c;
        BA ba = this.ba;
        CharSequence charSequenceObjectToCharSequence = BA.ObjectToCharSequence("Building index...");
        Common common3 = this.__c;
        Common.ProgressDialogShow2(ba, charSequenceObjectToCharSequence, false);
        Map map2 = new Map();
        map2.Initialize();
        this._prefixlist.Clear();
        this._substringlist.Clear();
        new Map();
        List list2 = new List();
        int size = list.getSize() - 1;
        for (int i = 0; i <= size; i = i + 0 + 1) {
            if (i % 100 == 0) {
                Common common4 = this.__c;
                Common.DoEvents();
            }
            String lowerCase = BA.ObjectToString(list.Get(i)).toLowerCase();
            map2.Clear();
            int length = lowerCase.length();
            for (int i2 = 0; i2 <= length; i2 = i2 + 0 + 1) {
                int i3 = this._min_limit;
                while (true) {
                    int i4 = i3;
                    if (i4 > this._max_limit || i2 + i4 > lowerCase.length()) {
                        break;
                    }
                    String strSubstring = lowerCase.substring(i2, i2 + i4);
                    boolean zContainsKey = map2.ContainsKey(strSubstring);
                    Common common5 = this.__c;
                    if (!zContainsKey) {
                        map2.Put(strSubstring, "");
                        if (i2 == 0) {
                            map = this._prefixlist;
                        } else {
                            map = this._substringlist;
                        }
                        list2.setObject((java.util.List) map.Get(strSubstring));
                        boolean zIsInitialized = list2.IsInitialized();
                        Common common6 = this.__c;
                        if (!zIsInitialized) {
                            list2.Initialize();
                            map.Put(strSubstring, list2.getObject());
                        }
                        list2.Add(list.Get(i));
                    }
                    i3 = i4 + 1;
                }
            }
        }
        Common common7 = this.__c;
        Common.ProgressDialogHide();
        Common common8 = this.__c;
        StringBuilder sbAppend = new StringBuilder().append("Index time: ");
        Common common9 = this.__c;
        DateTime dateTime2 = Common.DateTime;
        Common.Log(sbAppend.append(BA.NumberToString(DateTime.getNow() - now)).append(" ms (").append(BA.NumberToString(list.getSize())).append(" Items)").toString());
        return new Object[]{this._prefixlist.getObject(), this._substringlist.getObject()};
    }

    @Override // anywheresoftware.b4a.BA.SubDelegator
    public Object callSub(String str, Object obj, Object[] objArr) throws Exception {
        BA.senderHolder.set(obj);
        return BA.SubDelegator.SubNotFound;
    }
}

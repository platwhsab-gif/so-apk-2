package ir.Radan.MetaP;

import anywheresoftware.b4a.B4AClass;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.ListViewWrapper;
import anywheresoftware.b4a.objects.streams.File;
import anywheresoftware.b4a.sql.SQL;
import b4a.example.httputils2service;
import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes.dex */
public class database extends B4AClass.ImplB4AClass implements BA.SubDelegator {
    private static HashMap<String, Method> htSubs;
    public Common __c = null;
    public SQL _sql = null;
    public SQL.CursorWrapper _cur = null;
    public httputils2service _httputils2service = null;
    public main _main = null;
    public starter _starter = null;
    public list _list = null;
    public content _content = null;
    public list2 _list2 = null;
    public list3 _list3 = null;

    private void innerInitialize(BA ba) throws Exception {
        if (this.ba == null) {
            this.ba = new BA(ba, this, htSubs, "ir.Radan.MetaP.database");
            if (htSubs == null) {
                this.ba.loadHtSubs(getClass());
                htSubs = this.ba.htSubs;
            }
        }
        if (BA.isShellModeRuntimeCheck(this.ba)) {
            getClass().getMethod("_class_globals", database.class).invoke(this, null);
        } else {
            this.ba.raiseEvent2(null, true, "class_globals", false, new Object[0]);
        }
    }

    public String _class_globals() throws Exception {
        this._sql = new SQL();
        this._cur = new SQL.CursorWrapper();
        return "";
    }

    public String _getcontextm(int i) throws Exception {
        this._cur.setObject(this._sql.ExecQuery("SELECT content FROM tbl WHERE id =" + BA.NumberToString(i)));
        this._cur.setPosition(0);
        String strGetString = this._cur.GetString("content");
        this._cur.Close();
        return strGetString;
    }

    public String _getcontextmed(int i) throws Exception {
        this._cur.setObject(this._sql.ExecQuery("SELECT content FROM medi WHERE id =" + BA.NumberToString(i)));
        this._cur.setPosition(0);
        String strGetString = this._cur.GetString("content");
        this._cur.Close();
        return strGetString;
    }

    public String _getman(int i) throws Exception {
        this._cur.setObject(this._sql.ExecQuery("SELECT content FROM manabe WHERE id =" + BA.NumberToString(i)));
        this._cur.setPosition(0);
        String strGetString = this._cur.GetString("content");
        this._cur.Close();
        return strGetString;
    }

    public String _gettitlem(int i) throws Exception {
        this._cur.setObject(this._sql.ExecQuery("SELECT title FROM tbl WHERE id =" + BA.NumberToString(i)));
        this._cur.setPosition(0);
        String strGetString = this._cur.GetString("title");
        this._cur.Close();
        return strGetString;
    }

    public String _gettitlemed(int i) throws Exception {
        this._cur.setObject(this._sql.ExecQuery("SELECT title FROM medi WHERE id =" + BA.NumberToString(i)));
        this._cur.setPosition(0);
        String strGetString = this._cur.GetString("title");
        this._cur.Close();
        return strGetString;
    }

    public String _init() throws Exception {
        Common common = this.__c;
        File file = Common.File;
        Common common2 = this.__c;
        File file2 = Common.File;
        String dirAssets = File.getDirAssets();
        Common common3 = this.__c;
        File file3 = Common.File;
        File.Copy(dirAssets, "meta.db", File.getDirInternal(), "meta.db");
        SQL sql = this._sql;
        Common common4 = this.__c;
        File file4 = Common.File;
        String dirInternal = File.getDirInternal();
        Common common5 = this.__c;
        sql.Initialize(dirInternal, "meta.db", true);
        return "";
    }

    public String _initialize(BA ba) throws Exception {
        innerInitialize(ba);
        _init();
        return "";
    }

    public String _isinitialized() throws Exception {
        return "";
    }

    public String _setmed(ListViewWrapper listViewWrapper) throws Exception {
        this._cur.setObject(this._sql.ExecQuery("SELECT * FROM medi"));
        int rowCount = this._cur.getRowCount() - 1;
        for (int i = 0; i <= rowCount; i = i + 0 + 1) {
            this._cur.setPosition(i);
            listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence(this._cur.GetString("title")), Integer.valueOf(this._cur.GetInt("id")));
        }
        this._cur.Close();
        return "";
    }

    public String _setmeta(ListViewWrapper listViewWrapper) throws Exception {
        this._cur.setObject(this._sql.ExecQuery("SELECT * FROM tbl"));
        int rowCount = this._cur.getRowCount() - 1;
        for (int i = 0; i <= rowCount; i = i + 0 + 1) {
            this._cur.setPosition(i);
            listViewWrapper.AddSingleLine2(BA.ObjectToCharSequence(this._cur.GetString("title")), Integer.valueOf(this._cur.GetInt("id")));
        }
        this._cur.Close();
        return "";
    }

    @Override // anywheresoftware.b4a.BA.SubDelegator
    public Object callSub(String str, Object obj, Object[] objArr) throws Exception {
        BA.senderHolder.set(obj);
        return BA.SubDelegator.SubNotFound;
    }
}

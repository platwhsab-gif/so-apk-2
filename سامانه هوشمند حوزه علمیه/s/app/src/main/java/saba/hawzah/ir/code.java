package saba.hawzah.ir;

import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.collections.Map;
import anywheresoftware.b4a.objects.streams.File;
import anywheresoftware.b4a.samples.httputils2.httputils2service;

/* loaded from: classes.dex */
public class code {
    private static code mostCurrent = new code();
    public Common __c = null;
    public httputils2service _httputils2service = null;
    public main _main = null;
    public starter _starter = null;
    public homefree _homefree = null;
    public home _home = null;
    public p9 _p9 = null;
    public p3 _p3 = null;
    public p10 _p10 = null;
    public samin _samin = null;
    public p4 _p4 = null;
    public p1 _p1 = null;
    public p5 _p5 = null;
    public p8 _p8 = null;
    public p2 _p2 = null;
    public p6 _p6 = null;
    public p7 _p7 = null;
    public mataleb _mataleb = null;
    public call _call = null;
    public search _search = null;
    public nemonesoal _nemonesoal = null;
    public maraje _maraje = null;
    public amozesh _amozesh = null;
    public fav _fav = null;
    public manteghspinner _manteghspinner = null;
    public sarfspinner _sarfspinner = null;
    public nahvspinner _nahvspinner = null;
    public ahkamspinner _ahkamspinner = null;
    public otherspinner _otherspinner = null;
    public setting1 _setting1 = null;
    public ganjine _ganjine = null;

    public static Object getObject() {
        throw new RuntimeException("Code module does not support this method.");
    }

    public static String _getdata(BA ba, String str, String str2) throws Exception {
        new Map().Initialize();
        File file = Common.File;
        File file2 = Common.File;
        if (File.Exists(File.getDirInternal(), str)) {
            File file3 = Common.File;
            File file4 = Common.File;
            Map mapReadMap = File.ReadMap(File.getDirInternal(), str);
            if (mapReadMap.ContainsKey(str2)) {
                return BA.ObjectToString(mapReadMap.Get(str2));
            }
            return "";
        }
        return "";
    }

    public static String _process_globals() throws Exception {
        return "";
    }

    public static String _savedata(BA ba, String str, String str2, String str3) throws Exception {
        Map map = new Map();
        map.Initialize();
        File file = Common.File;
        File file2 = Common.File;
        if (File.Exists(File.getDirInternal(), str)) {
            File file3 = Common.File;
            File file4 = Common.File;
            map = File.ReadMap(File.getDirInternal(), str);
        }
        map.Put(str2, str3);
        File file5 = Common.File;
        File file6 = Common.File;
        File.WriteMap(File.getDirInternal(), str, map);
        return "";
    }
}

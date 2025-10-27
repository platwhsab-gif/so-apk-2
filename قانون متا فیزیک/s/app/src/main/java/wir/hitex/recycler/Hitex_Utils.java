package wir.hitex.recycler;

import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.view.View;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.ConcreteViewWrapper;
import anywheresoftware.b4a.objects.PanelWrapper;
import anywheresoftware.b4a.objects.streams.File;
import com.copy.CopyFile;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@BA.ActivityObject
@BA.ShortName("Hitex_Utils")
/* loaded from: classes.dex */
public class Hitex_Utils {
    private CopyFile Copy;
    private String Desk;
    public boolean Ends;
    Map<String, String> imageFolders;
    private Uri uri;
    public String DATE_ADDED = "date_added";
    public String DATE_MODIFIED = "date_modified";
    public String DATE_TAKEN = "datetaken";
    public String BUCKET_DISPLAY_NAME = "bucket_display_name";
    public String BUCKET_ID = "bucket_id";
    public String DISPLAY_NAME = "_display_name";
    public String DESCRIPTION = "description";
    public String IS_PRIVATE = "isprivate";
    public String SIZE = "_size";
    public String MIME_TYPE = "mime_type";

    public List<String> getImagePaths(BA ba, String str, boolean z, boolean z2) throws IllegalArgumentException {
        if (z) {
            this.Desk = " DESC";
        } else {
            this.Desk = " ASC";
        }
        if (z2) {
            this.uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        } else {
            this.uri = MediaStore.Images.Media.INTERNAL_CONTENT_URI;
        }
        String[] strArr = {"_data", str};
        Cursor cursorQuery = ba.context.getContentResolver().query(this.uri, null, null, null, str + this.Desk);
        for (String str2 : cursorQuery.getColumnNames()) {
            BA.Log(str2);
        }
        ArrayList arrayList = new ArrayList(cursorQuery.getCount());
        if (cursorQuery.moveToFirst()) {
            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_data");
            do {
                arrayList.add(cursorQuery.getString(columnIndexOrThrow));
            } while (cursorQuery.moveToNext());
        }
        if (cursorQuery.moveToFirst()) {
            String string = cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
            do {
                BA.Log(string.substring(0, string.lastIndexOf(cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"))) - 1));
            } while (cursorQuery.moveToNext());
        }
        cursorQuery.close();
        return arrayList;
    }

    public anywheresoftware.b4a.objects.collections.Map getFolders(BA ba) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        anywheresoftware.b4a.objects.collections.Map map = new anywheresoftware.b4a.objects.collections.Map();
        map.Initialize();
        Cursor cursorQuery = ba.context.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, null, null, null, "bucket_display_name");
        if (cursorQuery != null) {
            cursorQuery.moveToFirst();
            int columnIndex = cursorQuery.getColumnIndex("_data");
            int columnIndex2 = cursorQuery.getColumnIndex("_display_name");
            this.imageFolders = new HashMap();
            do {
                String string = cursorQuery.getString(columnIndex);
                String strSubstring = string.substring(0, string.lastIndexOf(cursorQuery.getString(columnIndex2)) - 1);
                if (!this.imageFolders.containsKey(strSubstring)) {
                    this.imageFolders.put(strSubstring, string);
                }
            } while (cursorQuery.moveToNext());
            for (String str : this.imageFolders.keySet()) {
                arrayList.add(String.format("%s", str));
                arrayList2.add(String.format("%s", this.imageFolders.get(str)));
            }
        }
        map.Put("Folder", arrayList);
        map.Put("Image", arrayList2);
        return map;
    }

    public anywheresoftware.b4a.objects.collections.List getAllMusic(BA ba) {
        anywheresoftware.b4a.objects.collections.List list = new anywheresoftware.b4a.objects.collections.List();
        list.Initialize();
        Cursor cursorQuery = ba.activity.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, null, "is_music!= 0", null, "title ASC");
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            while (cursorQuery.moveToNext()) {
                list.Add(cursorQuery.getString(cursorQuery.getColumnIndex("_data")));
            }
        }
        cursorQuery.close();
        return list;
    }

    public void CopyFiles1(String str, String str2, String str3, String str4) {
        this.Copy = new CopyFile(str, str2, str3, str4);
    }

    public void CopyFiles2(String str, String str2) {
        this.Copy = new CopyFile(str, str2);
    }

    public String LongConvertor(long j, boolean z) {
        int i = z ? 1000 : 1024;
        if (j < i) {
            return j + " B";
        }
        int iLog = (int) (Math.log(j) / Math.log(i));
        return String.format("%.1f %sB", Double.valueOf(j / Math.pow(i, iLog)), (z ? "kMGTPE" : "KMGTPE").charAt(iLog - 1) + (z ? "" : "i"));
    }

    public ArrayList<String> GetAllFolderImages(BA ba) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        Cursor cursorQuery = ba.activity.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{"_data", "_id", "bucket_display_name", "datetaken"}, null, null, "datetaken DESC");
        ArrayList<String> arrayList2 = new ArrayList<>();
        if (cursorQuery.moveToFirst()) {
            int columnIndex = cursorQuery.getColumnIndex("bucket_display_name");
            int columnIndex2 = cursorQuery.getColumnIndex("datetaken");
            do {
                String string = cursorQuery.getString(columnIndex);
                cursorQuery.getString(columnIndex2);
                if (!arrayList.contains(string)) {
                    arrayList.add(string);
                }
                arrayList2 = (ArrayList) map.get(string);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                }
                arrayList2.add(cursorQuery.getString(cursorQuery.getColumnIndex("_data")));
                map.put(string, arrayList2);
            } while (cursorQuery.moveToNext());
        }
        return arrayList2;
    }

    public ConcreteViewWrapper GetViewByTag(PanelWrapper panelWrapper, Object obj) {
        ConcreteViewWrapper concreteViewWrapper;
        ConcreteViewWrapper concreteViewWrapper2 = new ConcreteViewWrapper();
        ConcreteViewWrapper concreteViewWrapper3 = null;
        int i = 0;
        while (i < panelWrapper.GetAllViewsRecursive().getSize()) {
            concreteViewWrapper2.setObject((View) panelWrapper.GetAllViewsRecursive().Get(i));
            if (concreteViewWrapper2.getTag().equals(obj)) {
                concreteViewWrapper = new ConcreteViewWrapper();
                concreteViewWrapper.setObject(concreteViewWrapper2.getObject());
            } else {
                concreteViewWrapper = concreteViewWrapper3;
            }
            i++;
            concreteViewWrapper3 = concreteViewWrapper;
        }
        return concreteViewWrapper3;
    }

    @BA.Hide
    public static String getRealPath(String str, String str2) throws IOException {
        if (!str.equals(File.getDirAssets())) {
            return !str.equals("http") ? File.Combine(str, str2) : str2;
        }
        if (File.virtualAssetsFolder != null) {
            return File.Combine(File.virtualAssetsFolder, File.getUnpackedVirtualAssetFile(str2));
        }
        return "file:///android_asset/" + str2;
    }

    public static Object getRealPath(Object obj) throws IOException {
        if (obj != null && (obj instanceof String)) {
            String str = (String) obj;
            if (str.startsWith(File.getDirAssets())) {
                String strReplace = str.replace(File.getDirAssets(), "");
                if (File.virtualAssetsFolder != null) {
                    return File.Combine(File.virtualAssetsFolder, File.getUnpackedVirtualAssetFile(strReplace));
                }
                return "file:///android_asset" + strReplace;
            }
            return obj;
        }
        return obj;
    }
}

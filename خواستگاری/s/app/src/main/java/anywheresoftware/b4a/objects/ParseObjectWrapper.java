package anywheresoftware.b4a.objects;

import android.app.Application;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.Log;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;
import com.parse.CountCallback;
import com.parse.DeleteCallback;
import com.parse.FindCallback;
import com.parse.GetCallback;
import com.parse.GetDataCallback;
import com.parse.Parse;
import com.parse.ParseAnalytics;
import com.parse.ParseException;
import com.parse.ParseFile;
import com.parse.ParseGeoPoint;
import com.parse.ParseInstallation;
import com.parse.ParseObject;
import com.parse.ParsePush;
import com.parse.ParseQuery;
import com.parse.ParseRelation;
import com.parse.PushService;
import com.parse.RefreshCallback;
import com.parse.SaveCallback;
import com.parse.SendCallback;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;

@BA.Version(1.2f)
@BA.ShortName("ParseObject")
/* loaded from: classes.dex */
public class ParseObjectWrapper extends AbsObjectWrapper<ParseObject> {
    private static final double version = 1.4d;

    public double getVersion() {
        return version;
    }

    public void LIBRARY_DOC() {
    }

    public void Initialize(String ClassName) {
        setObject(new ParseObject(ClassName));
    }

    public void Add(String Key, Object Value) {
        getObject().add(Key, Value);
    }

    public boolean ContainsKey(String Key) {
        return getObject().containsKey(Key);
    }

    public void Put(String Key, Object Value) {
        getObject().put(Key, Value);
    }

    public ParseObject CreateWithoutData(String ClassName, String ObjectID) {
        return ParseObject.createWithoutData(ClassName, ObjectID);
    }

    public String[] GetKeys() {
        Set<String> keys = getObject().keySet();
        String[] akeys = new String[0];
        return (String[]) keys.toArray(akeys);
    }

    public String GetJSONArray(String Key) {
        JSONArray arr = getObject().getJSONArray(Key);
        return arr == null ? "" : arr.toString();
    }

    public String GetString(String Key) {
        return getObject().getString(Key);
    }

    public double GetDouble(String Key) {
        return getObject().getDouble(Key);
    }

    public long GetLong(String Key) {
        return getObject().getLong(Key);
    }

    public boolean GetBoolean(String Key) {
        return getObject().getBoolean(Key);
    }

    public int GetInt(String Key) {
        return getObject().getInt(Key);
    }

    public long getCreatedAt() {
        return getObject().getCreatedAt().getTime();
    }

    public boolean getIsDataAvailable() {
        return getObject().isDataAvailable();
    }

    public long getUpdatedAt() {
        return getObject().getUpdatedAt().getTime();
    }

    public Object GetObject(String Key) {
        return getObject().get(Key);
    }

    public String GetObjectType(String Key) {
        Object o = getObject().get(Key);
        return o == null ? "null" : o.getClass().getName();
    }

    public String getObjectId() {
        return getObject().getObjectId();
    }

    public ParseRelationWrapper GetRelation(String Key) {
        ParseRelationWrapper prw = new ParseRelationWrapper();
        prw.setObject(getObject().getRelation(Key));
        return prw;
    }

    public void Increment(String Key, Double Number) {
        getObject().increment(Key, Number);
    }

    public void Save(final BA ba, final String EventName, final int TaskID) {
        if (EventName.length() == 0) {
            getObject().saveInBackground();
        } else {
            getObject().saveInBackground(new SaveCallback() { // from class: anywheresoftware.b4a.objects.ParseObjectWrapper.1
                @Override // com.parse.SaveCallback
                public void done(ParseException e) {
                    ParseObjectWrapper.setLastException(ba, e);
                    BA ba2 = ba;
                    ParseObject object = ParseObjectWrapper.this.getObject();
                    String str = String.valueOf(EventName.toLowerCase(BA.cul)) + "_donesave";
                    Object[] objArr = new Object[2];
                    objArr[0] = Boolean.valueOf(e == null);
                    objArr[1] = Integer.valueOf(TaskID);
                    ba2.raiseEventFromDifferentThread(object, null, 0, str, true, objArr);
                }
            });
        }
    }

    public void Delete(final BA ba, final String EventName, final int TaskID) {
        if (EventName.length() == 0) {
            getObject().deleteInBackground();
        } else {
            getObject().deleteInBackground(new DeleteCallback() { // from class: anywheresoftware.b4a.objects.ParseObjectWrapper.2
                @Override // com.parse.DeleteCallback
                public void done(ParseException e) {
                    ParseObjectWrapper.setLastException(ba, e);
                    BA ba2 = ba;
                    ParseObject object = ParseObjectWrapper.this.getObject();
                    String str = String.valueOf(EventName.toLowerCase(BA.cul)) + "_donedelete";
                    Object[] objArr = new Object[2];
                    objArr[0] = Boolean.valueOf(e == null);
                    objArr[1] = Integer.valueOf(TaskID);
                    ba2.raiseEventFromDifferentThread(object, null, 0, str, true, objArr);
                }
            });
        }
    }

    public void Refresh(final BA ba, final String EventName, final int TaskID) {
        getObject().refreshInBackground(new RefreshCallback() { // from class: anywheresoftware.b4a.objects.ParseObjectWrapper.3
            @Override // com.parse.RefreshCallback
            public void done(ParseObject object, ParseException e) {
                ParseObjectWrapper.setLastException(ba, e);
                BA ba2 = ba;
                ParseObject object2 = ParseObjectWrapper.this.getObject();
                String str = String.valueOf(EventName.toLowerCase(BA.cul)) + "_donerefresh";
                Object[] objArr = new Object[2];
                objArr[0] = Boolean.valueOf(e == null);
                objArr[1] = Integer.valueOf(TaskID);
                ba2.raiseEventFromDifferentThread(object2, null, 0, str, true, objArr);
            }
        });
    }

    static void setLastException(BA ba, Exception e) {
        if (e != null) {
            BA b = ba;
            if (ba.processBA != null) {
                b = ba.processBA;
            }
            b.setLastException(e);
            e.printStackTrace();
        }
    }

    @BA.ShortName("Parse")
    public static class ParseWrapper {
        public double getVersion() {
            return ParseObjectWrapper.version;
        }

        public void TrackOpening() {
            Intent i = new Intent();
            i.putExtra("Data", "B4a_App");
            ParseAnalytics.trackAppOpened(i);
        }

        public void EnableNotifications(BA ba, Class ActivityName) {
            PushService.setDefaultPushCallback(ba.context, ActivityName);
            ParseInstallation.getCurrentInstallation().saveInBackground();
        }

        public void DisableNotifications(BA ba) {
            PushService.setDefaultPushCallback(ba.context, null);
        }

        public void Subscribe(BA ba, String Channel, Class ActivityName) {
            PushService.subscribe(ba.context, Channel, ActivityName);
        }

        public void Subscribe2(BA ba, String Channel, Class ActivityName, String Icon) {
            int icon = BA.applicationContext.getResources().getIdentifier(Icon, "drawable", BA.packageName);
            PushService.subscribe(ba.context, Channel, ActivityName, icon);
        }

        public void Unsubscribe(BA ba, String Channel) {
            PushService.unsubscribe(ba.context, Channel);
        }

        public String[] Subscriptions(BA ba) {
            Set<String> subset = PushService.getSubscriptions(ba.context);
            return (String[]) subset.toArray(new String[0]);
        }

        public void SetLoggingLevel(int LogLevel) {
            Parse.setLogLevel(LogLevel);
        }
    }

    @BA.ShortName("ParseQuery")
    public static class ParseQueryWrapper extends AbsObjectWrapper<ParseQuery> {
        public double getVersion() {
            return ParseObjectWrapper.version;
        }

        public void Initialize(String ClassName) {
            setObject(new ParseQuery(ClassName));
        }

        public void GetById(final BA ba, final String EventName, String ObjectId, final int TaskId) {
            getObject().getInBackground(ObjectId, new GetCallback() { // from class: anywheresoftware.b4a.objects.ParseObjectWrapper.ParseQueryWrapper.1
                @Override // com.parse.GetCallback
                public void done(ParseObject object, ParseException e) {
                    ParseObjectWrapper.setLastException(ba, e);
                    BA ba2 = ba;
                    ParseQuery object2 = ParseQueryWrapper.this.getObject();
                    String str = String.valueOf(EventName.toLowerCase(BA.cul)) + "_doneget";
                    Object[] objArr = new Object[3];
                    objArr[0] = Boolean.valueOf(e == null);
                    objArr[1] = object;
                    objArr[2] = Integer.valueOf(TaskId);
                    ba2.raiseEventFromDifferentThread(object2, null, 0, str, true, objArr);
                }
            });
        }

        public void Find(final BA ba, final String EventName, final int TaskId) {
            getObject().findInBackground(new FindCallback() { // from class: anywheresoftware.b4a.objects.ParseObjectWrapper.ParseQueryWrapper.2
                @Override // com.parse.FindCallback
                public void done(List<ParseObject> objects, ParseException e) {
                    ParseObjectWrapper.setLastException(ba, e);
                    anywheresoftware.b4a.objects.collections.List l = new anywheresoftware.b4a.objects.collections.List();
                    if (objects != null) {
                        l.Initialize();
                        l.getObject().addAll(objects);
                    }
                    BA ba2 = ba;
                    ParseQuery object = ParseQueryWrapper.this.getObject();
                    String str = String.valueOf(EventName.toLowerCase(BA.cul)) + "_donefind";
                    Object[] objArr = new Object[3];
                    objArr[0] = Boolean.valueOf(e == null);
                    objArr[1] = l;
                    objArr[2] = Integer.valueOf(TaskId);
                    ba2.raiseEventFromDifferentThread(object, null, 0, str, true, objArr);
                }
            });
        }

        public void Count(final BA ba, final String EventName, final int TaskId) {
            getObject().countInBackground(new CountCallback() { // from class: anywheresoftware.b4a.objects.ParseObjectWrapper.ParseQueryWrapper.3
                @Override // com.parse.CountCallback
                public void done(int count, ParseException e) {
                    ParseObjectWrapper.setLastException(ba, e);
                    BA ba2 = ba;
                    ParseQuery object = ParseQueryWrapper.this.getObject();
                    String str = String.valueOf(EventName.toLowerCase(BA.cul)) + "_donecount";
                    Object[] objArr = new Object[3];
                    objArr[0] = Boolean.valueOf(e == null);
                    objArr[1] = Integer.valueOf(count);
                    objArr[2] = Integer.valueOf(TaskId);
                    ba2.raiseEventFromDifferentThread(object, null, 0, str, true, objArr);
                }
            });
        }

        public void OrderBy(String Key, boolean Ascending) {
            if (Ascending) {
                getObject().orderByAscending(Key);
            } else {
                getObject().orderByDescending(Key);
            }
        }

        public ParseQueryWrapper WhereEqualTo(String Key, Object Value) {
            getObject().whereEqualTo(Key, Value);
            return this;
        }

        public ParseQueryWrapper WhereGreaterThan(String Key, Object Value) {
            getObject().whereGreaterThan(Key, Value);
            return this;
        }

        public ParseQueryWrapper WhereLessThan(String Key, Object Value) {
            getObject().whereLessThan(Key, Value);
            return this;
        }

        public ParseQueryWrapper WhereNotEqualTo(String Key, Object Value) {
            getObject().whereNotEqualTo(Key, Value);
            return this;
        }

        public ParseQueryWrapper WhereNear(String Key, ParseGeoPoint GeoPoint) {
            getObject().whereNear(Key, GeoPoint);
            return this;
        }

        public ParseQueryWrapper WhereWithinKilometers(String Key, ParseGeoPoint GeoPoint, double Distance) {
            getObject().whereWithinKilometers(Key, GeoPoint, Distance);
            return this;
        }

        public ParseQueryWrapper WhereWithinMiles(String Key, ParseGeoPoint GeoPoint, double Distance) {
            getObject().whereWithinMiles(Key, GeoPoint, Distance);
            return this;
        }

        public void setLimit(int v) {
            getObject().setLimit(v);
        }
    }

    @BA.ShortName("ParseFile")
    public static class ParseFileWrapper extends AbsObjectWrapper<ParseFile> {
        public double getVersion() {
            return ParseObjectWrapper.version;
        }

        public void Initialize(String SaveName, byte[] Data) {
            setObject(new ParseFile(SaveName, Data));
        }

        public void Initialize2(String Path, String Name, String SaveName) throws Exception {
            int numRead;
            File file = new File(Path, Name);
            byte[] bytes = new byte[(int) file.length()];
            InputStream ins = new FileInputStream(file);
            int offset = 0;
            while (offset < bytes.length && (numRead = ins.read(bytes, offset, bytes.length - offset)) >= 0) {
                offset += numRead;
            }
            ins.close();
            setObject(new ParseFile(SaveName, bytes));
        }

        public String getName() {
            return getObject().getName();
        }

        public boolean getIsDirty() {
            return getObject().isDirty();
        }

        public boolean getIsDataAvailable() {
            return getObject().isDataAvailable();
        }

        public String getURL() {
            return getObject().getUrl();
        }

        public void Save(final BA ba, final String EventName, final int TaskID) {
            if (EventName.length() == 0) {
                getObject().saveInBackground();
            } else {
                getObject().saveInBackground(new SaveCallback() { // from class: anywheresoftware.b4a.objects.ParseObjectWrapper.ParseFileWrapper.1
                    @Override // com.parse.SaveCallback
                    public void done(ParseException e) {
                        ParseObjectWrapper.setLastException(ba, e);
                        BA ba2 = ba;
                        ParseFile object = ParseFileWrapper.this.getObject();
                        String str = String.valueOf(EventName.toLowerCase(BA.cul)) + "_donesave";
                        Object[] objArr = new Object[2];
                        objArr[0] = Boolean.valueOf(e == null);
                        objArr[1] = Integer.valueOf(TaskID);
                        ba2.raiseEventFromDifferentThread(object, null, 0, str, true, objArr);
                    }
                });
            }
        }

        public void Get(final BA ba, final String EventName, final int TaskID) {
            getObject().getDataInBackground(new GetDataCallback() { // from class: anywheresoftware.b4a.objects.ParseObjectWrapper.ParseFileWrapper.2
                @Override // com.parse.GetDataCallback
                public void done(byte[] data, ParseException e) {
                    ParseObjectWrapper.setLastException(ba, e);
                    BA ba2 = ba;
                    ParseFile object = ParseFileWrapper.this.getObject();
                    String str = String.valueOf(EventName.toLowerCase(BA.cul)) + "_doneget";
                    Object[] objArr = new Object[3];
                    objArr[0] = Boolean.valueOf(e == null);
                    objArr[1] = data;
                    objArr[2] = Integer.valueOf(TaskID);
                    ba2.raiseEventFromDifferentThread(object, null, 0, str, true, objArr);
                }
            });
        }
    }

    @BA.ShortName("ParseGeoPoint")
    public static class ParseGeoPointWrapper extends AbsObjectWrapper<ParseGeoPoint> {
        public double getVersion() {
            return ParseObjectWrapper.version;
        }

        public void Initialize(double latitude, double longitude) {
            setObject(new ParseGeoPoint(latitude, longitude));
        }

        public void Initialize2() {
            setObject(new ParseGeoPoint());
        }

        public double getLatitude() {
            return getObject().getLatitude();
        }

        public void setLatitude(double latitude) {
            getObject().setLatitude(latitude);
        }

        public double getLongitude() {
            return getObject().getLongitude();
        }

        public void setLongitude(double longitude) {
            getObject().setLongitude(longitude);
        }

        public double DistanceInKilometersTo(ParseGeoPoint GeoPoint) {
            return getObject().distanceInKilometersTo(GeoPoint);
        }

        public double DistanceInMilesTo(ParseGeoPoint GeoPoint) {
            return getObject().distanceInMilesTo(GeoPoint);
        }

        public double DistanceInRadiansTo(ParseGeoPoint GeoPoint) {
            return getObject().distanceInRadiansTo(GeoPoint);
        }
    }

    @BA.ShortName("ParseRelation")
    public static class ParseRelationWrapper extends AbsObjectWrapper<ParseRelation> {
        public double getVersion() {
            return ParseObjectWrapper.version;
        }

        public void Add(ParseObject Object) {
            getObject().add(Object);
        }

        public void Remove(ParseObject Object) {
            getObject().remove(Object);
        }

        public ParseQueryWrapper GetQuery() {
            ParseQueryWrapper pqw = new ParseQueryWrapper();
            pqw.setObject(getObject().getQuery());
            return pqw;
        }
    }

    @BA.ShortName("ParsePush")
    public static class ParsePushWrapper extends AbsObjectWrapper<ParsePush> {
        public double getVersion() {
            return ParseObjectWrapper.version;
        }

        public void Initialize() {
            setObject(new ParsePush());
        }

        public void ClearExpiration() {
            getObject().clearExpiration();
        }

        public void SetChannel(String Channel) {
            getObject().setChannel(Channel);
        }

        public void SetExpirationTime(long TimeTicks) {
            getObject().setExpirationTime(TimeTicks / 1000);
        }

        public void SetExpirationTimeInterval(long Interval) {
            getObject().setExpirationTimeInterval(Interval);
        }

        public void SetMessage(String Message) {
            getObject().setMessage(Message);
        }

        public void Send(final BA ba, final String EventName, final int TaskID) {
            if (EventName.length() == 0) {
                getObject().sendInBackground();
            } else {
                getObject().sendInBackground(new SendCallback() { // from class: anywheresoftware.b4a.objects.ParseObjectWrapper.ParsePushWrapper.1
                    @Override // com.parse.SendCallback
                    public void done(ParseException e) {
                        ParseObjectWrapper.setLastException(ba, e);
                        BA ba2 = ba;
                        ParsePush object = ParsePushWrapper.this.getObject();
                        String str = String.valueOf(EventName.toLowerCase(BA.cul)) + "_donesend";
                        Object[] objArr = new Object[2];
                        objArr[0] = Boolean.valueOf(e == null);
                        objArr[1] = Integer.valueOf(TaskID);
                        ba2.raiseEventFromDifferentThread(object, null, 0, str, true, objArr);
                    }
                });
            }
        }
    }

    public static class ParseApplication extends Application {
        @Override // android.app.Application
        public void onCreate() throws Resources.NotFoundException {
            String appID = "";
            String clientKey = "";
            super.onCreate();
            Resources res = getResources();
            int id = res.getIdentifier("res", "xml", getPackageName());
            Log.v("B4A", "ParseApplication.onCreate xml Id = " + id);
            XmlResourceParser xml = res.getXml(id);
            try {
                for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                    if (eventType == 2) {
                        Log.v("B4A", String.valueOf(xml.getName()) + " " + xml.getAttributeValue(null, "value"));
                        if (xml.getName().equals("data1")) {
                            appID = xml.getAttributeValue(null, "value");
                        }
                        if (xml.getName().equals("data2")) {
                            clientKey = xml.getAttributeValue(null, "value");
                        }
                    }
                }
            } catch (Exception e) {
                Log.v("B4A", "ParseApplication exception: " + e.getMessage());
            }
            xml.close();
            Parse.initialize(this, appID, clientKey);
        }
    }
}

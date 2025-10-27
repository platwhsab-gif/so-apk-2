package anywheresoftware.b4a.objects;

import android.content.ContentUris;
import android.content.ContentValues;
import android.database.ContentObserver;
import android.net.Uri;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.sql.SQL;
import java.util.HashMap;

@BA.Version(1.5f)
@BA.ShortName("ContentResolver")
/* loaded from: classes.dex */
public class ContentResolverWrapper {
    private String eventName;
    private HashMap<Uri, ContentObserver> observers = new HashMap<>();

    public void Initialize(String EventName) {
        this.eventName = EventName.toLowerCase(BA.cul);
    }

    public SQL.CursorWrapper Query(UriWrapper Uri, String[] Projection, String Selection, String[] SelectionArgs, String SortOrder) {
        SQL.CursorWrapper cw = new SQL.CursorWrapper();
        cw.setObject(BA.applicationContext.getContentResolver().query(Uri.getObject(), Projection, Selection, SelectionArgs, SortOrder));
        return cw;
    }

    public void QueryAsync(final BA ba, final UriWrapper Uri, final String[] Projection, final String Selection, final String[] SelectionArgs, final String SortOrder) {
        BA.submitRunnable(new Runnable() { // from class: anywheresoftware.b4a.objects.ContentResolverWrapper.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    SQL.CursorWrapper cw = ContentResolverWrapper.this.Query(Uri, Projection, Selection, SelectionArgs, SortOrder);
                    ba.raiseEventFromDifferentThread(ContentResolverWrapper.this, null, 0, String.valueOf(ContentResolverWrapper.this.eventName) + "_querycompleted", true, new Object[]{true, cw});
                } catch (Exception e) {
                    ba.setLastException(e);
                    ba.raiseEventFromDifferentThread(ContentResolverWrapper.this, null, 0, String.valueOf(ContentResolverWrapper.this.eventName) + "_querycompleted", true, new Object[]{false, new SQL.CursorWrapper()});
                }
            }
        }, null, 0);
    }

    public UriWrapper Insert(UriWrapper Uri, ContentValues Values) {
        UriWrapper uw = new UriWrapper();
        uw.setObject(BA.applicationContext.getContentResolver().insert(Uri.getObject(), Values));
        return uw;
    }

    public void InsertAsync(final BA ba, final UriWrapper Uri, final ContentValues Values) {
        BA.submitRunnable(new Runnable() { // from class: anywheresoftware.b4a.objects.ContentResolverWrapper.2
            UriWrapper uw;

            @Override // java.lang.Runnable
            public void run() {
                boolean success;
                try {
                    this.uw = ContentResolverWrapper.this.Insert(Uri, Values);
                    success = true;
                } catch (Exception e) {
                    this.uw = new UriWrapper();
                    ba.setLastException(e);
                    success = false;
                }
                ba.raiseEventFromDifferentThread(ContentResolverWrapper.this, null, 0, String.valueOf(ContentResolverWrapper.this.eventName) + "_insertcompleted", true, new Object[]{Boolean.valueOf(success), this.uw});
            }
        }, null, 0);
    }

    public int Update(Uri Uri, ContentValues Values, String Where, String[] SelectionArgs) {
        return BA.applicationContext.getContentResolver().update(Uri, Values, Where, SelectionArgs);
    }

    public void UpdateAsync(final BA ba, final Uri Uri, final ContentValues Values, final String Where, final String[] SelectionArgs) {
        BA.submitRunnable(new Runnable() { // from class: anywheresoftware.b4a.objects.ContentResolverWrapper.3
            int rows;

            @Override // java.lang.Runnable
            public void run() {
                boolean success;
                try {
                    this.rows = ContentResolverWrapper.this.Update(Uri, Values, Where, SelectionArgs);
                    success = true;
                } catch (Exception e) {
                    ba.setLastException(e);
                    success = false;
                }
                ba.raiseEventFromDifferentThread(ContentResolverWrapper.this, null, 0, String.valueOf(ContentResolverWrapper.this.eventName) + "_updatecompleted", true, new Object[]{Boolean.valueOf(success), Integer.valueOf(this.rows)});
            }
        }, null, 0);
    }

    public int Delete(Uri Uri, String Where, String[] SelectionArgs) {
        return BA.applicationContext.getContentResolver().delete(Uri, Where, SelectionArgs);
    }

    public void UpdateDelete(final BA ba, final Uri Uri, final String Where, final String[] SelectionArgs) {
        BA.submitRunnable(new Runnable() { // from class: anywheresoftware.b4a.objects.ContentResolverWrapper.4
            int rows;

            @Override // java.lang.Runnable
            public void run() {
                boolean success;
                try {
                    this.rows = ContentResolverWrapper.this.Delete(Uri, Where, SelectionArgs);
                    success = true;
                } catch (Exception e) {
                    ba.setLastException(e);
                    success = false;
                }
                ba.raiseEventFromDifferentThread(ContentResolverWrapper.this, null, 0, String.valueOf(ContentResolverWrapper.this.eventName) + "_deletecompleted", true, new Object[]{Boolean.valueOf(success), Integer.valueOf(this.rows)});
            }
        }, null, 0);
    }

    public void RegisterObserver(BA ba, UriWrapper Uri, boolean NotifyForDescendents) {
        ContentObserver co = new ContentObserverWrapper(ba, this.eventName);
        this.observers.put(Uri.getObject(), co);
        BA.applicationContext.getContentResolver().registerContentObserver(Uri.getObject(), NotifyForDescendents, co);
    }

    public void UnregisterObserver(UriWrapper Uri) {
        ContentObserver co = this.observers.get(Uri.getObject());
        if (co != null) {
            BA.applicationContext.getContentResolver().unregisterContentObserver(co);
        }
    }

    @BA.ShortName("Uri")
    public static class UriWrapper extends AbsObjectWrapper<Uri> {
        public void Parse(String UriString) {
            setObject(Uri.parse(UriString));
        }

        public void FromParts(String Scheme, String SSP, String Fragment) {
            setObject(Uri.fromParts(Scheme, SSP, Fragment));
        }

        public void WithAppendedPath(Uri BaseUri, String PathSegment) {
            setObject(Uri.withAppendedPath(BaseUri, PathSegment));
        }

        public void WithAppendedId(Uri BaseUri, long Id) {
            setObject(ContentUris.withAppendedId(BaseUri, Id));
        }

        public long ParseId() {
            return ContentUris.parseId(getObject());
        }
    }

    @BA.ShortName("ContentValues")
    public static class ContentValuesWrapper extends AbsObjectWrapper<ContentValues> {
        public void Initialize() {
            setObject(new ContentValues());
        }

        public void PutString(String Key, String Value) {
            getObject().put(Key, Value);
        }

        public void PutInteger(String Key, int Value) {
            getObject().put(Key, Integer.valueOf(Value));
        }

        public void PutLong(String Key, Long Value) {
            getObject().put(Key, Value);
        }

        public void PutShort(String Key, Short Value) {
            getObject().put(Key, Value);
        }

        public void PutFloat(String Key, Float Value) {
            getObject().put(Key, Value);
        }

        public void PutDouble(String Key, Double Value) {
            getObject().put(Key, Value);
        }

        public void PutByte(String Key, Byte Value) {
            getObject().put(Key, Value);
        }

        public void PutBytes(String Key, byte[] Value) {
            getObject().put(Key, Value);
        }

        public void PutBoolean(String Key, boolean Value) {
            getObject().put(Key, Boolean.valueOf(Value));
        }

        public void PutNull(String Key) {
            getObject().putNull(Key);
        }

        public void Remove(String Key) {
            getObject().remove(Key);
        }
    }

    private static class ContentObserverWrapper extends ContentObserver {
        private BA ba;
        private String eventName;

        public ContentObserverWrapper(BA ba, String EventName) {
            super(BA.handler);
            this.ba = ba;
            this.eventName = EventName.toLowerCase(BA.cul);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange) {
            onChange(selfChange, null);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange, Uri uri) {
            this.ba.raiseEvent(this, String.valueOf(this.eventName) + "_observerchange", AbsObjectWrapper.ConvertToWrapper(new UriWrapper(), uri));
        }
    }
}

package anywheresoftware.b4a.phone;

import android.content.ContentResolver;
import android.database.Cursor;
import android.provider.ContactsContract;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.collections.List;
import anywheresoftware.b4a.objects.collections.Map;
import anywheresoftware.b4a.objects.drawable.CanvasWrapper;
import anywheresoftware.b4a.phone.ContactsWrapper;
import java.io.ByteArrayInputStream;
import java.util.HashMap;

@BA.ShortName("Contacts2")
/* loaded from: classes.dex */
public class Contacts2Wrapper {
    private static final String[] people_projection = {"times_contacted", "last_time_contacted", "display_name", "has_phone_number", "starred", "_id", "photo_id"};
    private static final String[] phone_projection = {"is_primary", "data1", "contact_id"};

    public List GetAll(boolean IncludePhoneNumber, boolean IncludeNotes) {
        return getAllContacts(null, null, IncludePhoneNumber, IncludeNotes);
    }

    public ContactsWrapper.Contact GetById(int Id, boolean IncludePhoneNumber, boolean IncludeNotes) {
        List l = getAllContacts("_id = ?", new String[]{String.valueOf(Id)}, IncludePhoneNumber, IncludeNotes);
        if (l.getSize() == 0) {
            return null;
        }
        return (ContactsWrapper.Contact) l.Get(0);
    }

    public List FindByMail(String Email, boolean Exact, boolean IncludePhoneNumber, boolean IncludeNotes) {
        String sel;
        String args;
        ContentResolver cr = BA.applicationContext.getContentResolver();
        if (!Exact) {
            sel = " LIKE ?";
            args = "%" + Email + "%";
        } else {
            sel = " = ?";
            args = Email;
        }
        Cursor crsr = cr.query(ContactsContract.CommonDataKinds.Email.CONTENT_URI, new String[]{"contact_id"}, "data1" + sel, new String[]{args}, null);
        StringBuilder sb = new StringBuilder();
        while (crsr.moveToNext()) {
            for (int i = 0; i < crsr.getColumnCount(); i++) {
                sb.append(crsr.getString(0)).append(",");
            }
        }
        int count = crsr.getCount();
        crsr.close();
        if (count == 0) {
            List l = new List();
            l.Initialize();
            return l;
        }
        sb.setLength(sb.length() - 1);
        String selection = "_id IN (" + sb.toString() + ")";
        return getAllContacts(selection, null, IncludePhoneNumber, IncludeNotes);
    }

    public List FindByName(String Name, boolean Exact, boolean IncludePhoneNumber, boolean IncludeNotes) {
        return !Exact ? getAllContacts("display_name LIKE ?", new String[]{"%" + Name + "%"}, IncludePhoneNumber, IncludeNotes) : getAllContacts("display_name = ?", new String[]{Name}, IncludePhoneNumber, IncludeNotes);
    }

    public void GetContactsAsync(final BA ba, final String EventName, final String Query, final String[] Arguments, final boolean IncludePhoneNumber, final boolean IncludeNotes) {
        BA.submitRunnable(new Runnable() { // from class: anywheresoftware.b4a.phone.Contacts2Wrapper.1
            @Override // java.lang.Runnable
            public void run() {
                List res = Contacts2Wrapper.this.GetContactsByQuery(Query, Arguments, IncludePhoneNumber, IncludeNotes);
                ba.raiseEventFromDifferentThread(this, this, 0, String.valueOf(EventName.toLowerCase(BA.cul)) + "_complete", true, new Object[]{res});
            }
        }, this, 0);
    }

    public List GetContactsByQuery(String Query, String[] Arguments, boolean IncludePhoneNumber, boolean IncludeNotes) {
        if (Query.length() == 0) {
            Query = null;
        }
        return getAllContacts(Query, Arguments, IncludePhoneNumber, IncludeNotes);
    }

    private List getAllContacts(String selection, String[] args, boolean includePhone, boolean includeNotes) {
        String notes;
        ContentResolver cr = BA.applicationContext.getContentResolver();
        Cursor crsr = cr.query(ContactsContract.Contacts.CONTENT_URI, people_projection, selection, args, null);
        List l = new List();
        l.Initialize();
        HashMap<String, Integer> m = new HashMap<>();
        for (int col = 0; col < crsr.getColumnCount(); col++) {
            m.put(crsr.getColumnName(col), Integer.valueOf(col));
        }
        while (crsr.moveToNext()) {
            String phoneNumber = "";
            int id = crsr.getInt(m.get("_id").intValue());
            if (includePhone && crsr.getInt(m.get("has_phone_number").intValue()) != 0) {
                Cursor phones = BA.applicationContext.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, phone_projection, "contact_id = " + id, null, null);
                while (phones.moveToNext()) {
                    phoneNumber = phones.getString(phones.getColumnIndex("data1"));
                    if (phones.getInt(phones.getColumnIndex("is_primary")) != 0) {
                        break;
                    }
                }
                phones.close();
            }
            if (!includeNotes) {
                notes = "";
            } else {
                Cursor notesC = BA.applicationContext.getContentResolver().query(ContactsContract.Data.CONTENT_URI, new String[]{"data1"}, "contact_id = " + id + " AND mimetype = ?", new String[]{"vnd.android.cursor.item/note"}, null);
                notes = "";
                while (notesC.moveToNext()) {
                    notes = notesC.getString(0);
                }
                notesC.close();
            }
            ContactsWrapper.Contact contact = new Contact2(crsr.getString(m.get("display_name").intValue()), phoneNumber, crsr.getInt(m.get("starred").intValue()) > 0, id, notes, crsr.getInt(m.get("times_contacted").intValue()), crsr.getLong(m.get("last_time_contacted").intValue()), crsr.getString(m.get("display_name").intValue()), crsr.getInt(m.get("photo_id").intValue()));
            l.Add(contact);
        }
        crsr.close();
        return l;
    }

    protected static class Contact2 extends ContactsWrapper.Contact {
        private int photoId;

        Contact2(String displayName, String phoneNumber, boolean starred, int id, String notes, int timesContacted, long lastTimeContacted, String name, int photoId) {
            super(displayName, phoneNumber, starred, id, notes, timesContacted, lastTimeContacted, name);
            this.photoId = photoId;
        }

        @Override // anywheresoftware.b4a.phone.ContactsWrapper.Contact
        public CanvasWrapper.BitmapWrapper GetPhoto() {
            byte[] b;
            Cursor photo = BA.applicationContext.getContentResolver().query(ContactsContract.Data.CONTENT_URI, null, "_id=" + this.photoId, null, null);
            CanvasWrapper.BitmapWrapper bw = null;
            if (photo.moveToNext() && (b = photo.getBlob(photo.getColumnIndex("data15"))) != null) {
                bw = new CanvasWrapper.BitmapWrapper();
                ByteArrayInputStream in = new ByteArrayInputStream(b);
                bw.Initialize2(in);
            }
            photo.close();
            return bw;
        }

        @Override // anywheresoftware.b4a.phone.ContactsWrapper.Contact
        public Map GetEmails() {
            Cursor emails = BA.applicationContext.getContentResolver().query(ContactsContract.CommonDataKinds.Email.CONTENT_URI, new String[]{"data1", "data2"}, "contact_id = " + this.Id, null, null);
            Map m = new Map();
            m.Initialize();
            while (emails.moveToNext()) {
                m.Put(emails.getString(0), Integer.valueOf(emails.getInt(1)));
            }
            emails.close();
            return m;
        }

        @Override // anywheresoftware.b4a.phone.ContactsWrapper.Contact
        public Map GetPhones() {
            Cursor phones = BA.applicationContext.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, new String[]{"data1", "data2"}, "contact_id = " + this.Id, null, null);
            Map m = new Map();
            m.Initialize();
            while (phones.moveToNext()) {
                m.Put(phones.getString(0), Integer.valueOf(phones.getInt(1)));
            }
            phones.close();
            return m;
        }
    }
}

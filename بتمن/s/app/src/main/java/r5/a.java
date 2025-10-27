package r5;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import i5.j;
import i5.k;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
class a implements k.c {

    /* renamed from: g, reason: collision with root package name */
    private final SharedPreferences f16379g;

    /* renamed from: h, reason: collision with root package name */
    private final ExecutorService f16380h = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* renamed from: i, reason: collision with root package name */
    private final Handler f16381i = new Handler(Looper.getMainLooper());

    /* renamed from: r5.a$a, reason: collision with other inner class name */
    class RunnableC0193a implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ SharedPreferences.Editor f16382g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ k.d f16383h;

        /* renamed from: r5.a$a$a, reason: collision with other inner class name */
        class RunnableC0194a implements Runnable {

            /* renamed from: g, reason: collision with root package name */
            final /* synthetic */ boolean f16385g;

            RunnableC0194a(boolean z8) {
                this.f16385g = z8;
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC0193a.this.f16383h.a(Boolean.valueOf(this.f16385g));
            }
        }

        RunnableC0193a(SharedPreferences.Editor editor, k.d dVar) {
            this.f16382g = editor;
            this.f16383h = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f16381i.post(new RunnableC0194a(this.f16382g.commit()));
        }
    }

    a(Context context) {
        this.f16379g = context.getSharedPreferences("FlutterSharedPreferences", 0);
    }

    private void b(SharedPreferences.Editor editor, k.d dVar) {
        this.f16380h.execute(new RunnableC0193a(editor, dVar));
    }

    private List<String> c(String str) throws Throwable {
        ObjectInputStream objectInputStream = null;
        try {
            try {
                ObjectInputStream objectInputStream2 = new ObjectInputStream(new ByteArrayInputStream(Base64.decode(str, 0)));
                try {
                    List<String> list = (List) objectInputStream2.readObject();
                    objectInputStream2.close();
                    return list;
                } catch (ClassNotFoundException e8) {
                    e = e8;
                    throw new IOException(e);
                } catch (Throwable th) {
                    th = th;
                    objectInputStream = objectInputStream2;
                    if (objectInputStream != null) {
                        objectInputStream.close();
                    }
                    throw th;
                }
            } catch (ClassNotFoundException e9) {
                e = e9;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private String d(List<String> list) throws Throwable {
        ObjectOutputStream objectOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream2.writeObject(list);
                objectOutputStream2.flush();
                String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
                objectOutputStream2.close();
                return strEncodeToString;
            } catch (Throwable th) {
                th = th;
                objectOutputStream = objectOutputStream2;
                if (objectOutputStream != null) {
                    objectOutputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private Map<String, Object> e() throws Throwable {
        Object bigInteger;
        Map<String, ?> all = this.f16379g.getAll();
        HashMap map = new HashMap();
        for (String str : all.keySet()) {
            if (str.startsWith("flutter.")) {
                Object objValueOf = all.get(str);
                if (objValueOf instanceof String) {
                    String str2 = (String) objValueOf;
                    if (str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu")) {
                        objValueOf = c(str2.substring(40));
                    } else if (str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBCaWdJbnRlZ2Vy")) {
                        bigInteger = new BigInteger(str2.substring(44), 36);
                        objValueOf = bigInteger;
                    } else if (str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu")) {
                        objValueOf = Double.valueOf(str2.substring(40));
                    }
                    map.put(str, objValueOf);
                } else {
                    if (objValueOf instanceof Set) {
                        ArrayList arrayList = new ArrayList((Set) objValueOf);
                        bigInteger = arrayList;
                        if (!this.f16379g.edit().remove(str).putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + d(arrayList)).commit()) {
                            throw new IOException("Could not migrate set to list");
                        }
                        objValueOf = bigInteger;
                    }
                    map.put(str, objValueOf);
                }
            }
        }
        return map;
    }

    @Override // i5.k.c
    public void F(j jVar, k.d dVar) {
        SharedPreferences.Editor editorPutBoolean;
        String str = (String) jVar.a("key");
        try {
            switch (jVar.f12313a) {
                case "setBool":
                    editorPutBoolean = this.f16379g.edit().putBoolean(str, ((Boolean) jVar.a("value")).booleanValue());
                    break;
                case "setDouble":
                    String string = Double.toString(((Number) jVar.a("value")).doubleValue());
                    editorPutBoolean = this.f16379g.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string);
                    break;
                case "setInt":
                    Number number = (Number) jVar.a("value");
                    if (!(number instanceof BigInteger)) {
                        editorPutBoolean = this.f16379g.edit().putLong(str, number.longValue());
                        break;
                    } else {
                        editorPutBoolean = this.f16379g.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBCaWdJbnRlZ2Vy" + ((BigInteger) number).toString(36));
                        break;
                    }
                case "setString":
                    String str2 = (String) jVar.a("value");
                    if (!str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") && !str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBCaWdJbnRlZ2Vy") && !str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu")) {
                        editorPutBoolean = this.f16379g.edit().putString(str, str2);
                        break;
                    }
                    dVar.b("StorageError", "This string cannot be stored as it clashes with special identifier prefixes.", null);
                    return;
                case "setStringList":
                    List<String> list = (List) jVar.a("value");
                    editorPutBoolean = this.f16379g.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + d(list));
                    break;
                case "commit":
                    dVar.a(Boolean.TRUE);
                    return;
                case "getAll":
                    dVar.a(e());
                    return;
                case "remove":
                    editorPutBoolean = this.f16379g.edit().remove(str);
                    break;
                case "clear":
                    Set<String> setKeySet = e().keySet();
                    SharedPreferences.Editor editorEdit = this.f16379g.edit();
                    Iterator<String> it = setKeySet.iterator();
                    while (it.hasNext()) {
                        editorEdit.remove(it.next());
                    }
                    b(editorEdit, dVar);
                    return;
                default:
                    dVar.c();
                    return;
            }
            b(editorPutBoolean, dVar);
        } catch (IOException e8) {
            dVar.b("IOException encountered", jVar.f12313a, e8);
        }
    }

    public void f() {
        this.f16381i.removeCallbacksAndMessages(null);
        this.f16380h.shutdown();
    }
}

package io.flutter.embedding.engine.systemchannels;

import android.os.Bundle;
import i5.k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    public final i5.k f12583a;

    /* renamed from: b, reason: collision with root package name */
    private f f12584b;

    /* renamed from: c, reason: collision with root package name */
    final k.c f12585c;

    class a implements k.c {
        a() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // i5.k.c
        public void F(i5.j jVar, k.d dVar) {
            String message;
            Bundle bundle;
            if (n.this.f12584b == null) {
            }
            String str = jVar.f12313a;
            Object obj = jVar.f12314b;
            u4.b.e("TextInputChannel", "Received '" + str + "' message.");
            str.hashCode();
            char c8 = 65535;
            switch (str.hashCode()) {
                case -1779068172:
                    if (str.equals("TextInput.setPlatformViewClient")) {
                        c8 = 0;
                        break;
                    }
                    break;
                case -1015421462:
                    if (str.equals("TextInput.setEditingState")) {
                        c8 = 1;
                        break;
                    }
                    break;
                case -37561188:
                    if (str.equals("TextInput.setClient")) {
                        c8 = 2;
                        break;
                    }
                    break;
                case 270476819:
                    if (str.equals("TextInput.hide")) {
                        c8 = 3;
                        break;
                    }
                    break;
                case 270803918:
                    if (str.equals("TextInput.show")) {
                        c8 = 4;
                        break;
                    }
                    break;
                case 649192816:
                    if (str.equals("TextInput.sendAppPrivateCommand")) {
                        c8 = 5;
                        break;
                    }
                    break;
                case 1204752139:
                    if (str.equals("TextInput.setEditableSizeAndTransform")) {
                        c8 = 6;
                        break;
                    }
                    break;
                case 1727570905:
                    if (str.equals("TextInput.finishAutofillContext")) {
                        c8 = 7;
                        break;
                    }
                    break;
                case 1904427655:
                    if (str.equals("TextInput.clearClient")) {
                        c8 = '\b';
                        break;
                    }
                    break;
                case 2113369584:
                    if (str.equals("TextInput.requestAutofill")) {
                        c8 = '\t';
                        break;
                    }
                    break;
            }
            try {
                switch (c8) {
                    case 0:
                        n.this.f12584b.h(((JSONObject) obj).getInt("platformViewId"));
                        dVar.a(null);
                        break;
                    case 1:
                        n.this.f12584b.b(e.a((JSONObject) obj));
                        dVar.a(null);
                        break;
                    case 2:
                        try {
                            JSONArray jSONArray = (JSONArray) obj;
                            n.this.f12584b.a(jSONArray.getInt(0), b.a(jSONArray.getJSONObject(1)));
                            dVar.a(null);
                            break;
                        } catch (NoSuchFieldException | JSONException e8) {
                            message = e8.getMessage();
                            dVar.b("error", message, null);
                            return;
                        }
                    case 3:
                        n.this.f12584b.i();
                        dVar.a(null);
                        break;
                    case 4:
                        n.this.f12584b.K();
                        dVar.a(null);
                        break;
                    case 5:
                        JSONObject jSONObject = (JSONObject) obj;
                        String string = jSONObject.getString("action");
                        String string2 = jSONObject.getString("data");
                        if (string2 == null || string2.isEmpty()) {
                            bundle = null;
                        } else {
                            bundle = new Bundle();
                            bundle.putString("data", string2);
                        }
                        n.this.f12584b.c(string, bundle);
                        dVar.a(null);
                        break;
                    case 6:
                        JSONObject jSONObject2 = (JSONObject) obj;
                        double d8 = jSONObject2.getDouble("width");
                        double d9 = jSONObject2.getDouble("height");
                        JSONArray jSONArray2 = jSONObject2.getJSONArray("transform");
                        double[] dArr = new double[16];
                        for (int i8 = 0; i8 < 16; i8++) {
                            dArr[i8] = jSONArray2.getDouble(i8);
                        }
                        n.this.f12584b.d(d8, d9, dArr);
                        dVar.a(null);
                        break;
                    case 7:
                        n.this.f12584b.f(((Boolean) obj).booleanValue());
                        dVar.a(null);
                        break;
                    case '\b':
                        n.this.f12584b.g();
                        dVar.a(null);
                        break;
                    case '\t':
                        n.this.f12584b.e();
                        dVar.a(null);
                        break;
                    default:
                        dVar.c();
                        break;
                }
            } catch (JSONException e9) {
                message = e9.getMessage();
            }
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final boolean f12587a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f12588b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f12589c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f12590d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f12591e;

        /* renamed from: f, reason: collision with root package name */
        public final d f12592f;

        /* renamed from: g, reason: collision with root package name */
        public final c f12593g;

        /* renamed from: h, reason: collision with root package name */
        public final Integer f12594h;

        /* renamed from: i, reason: collision with root package name */
        public final String f12595i;

        /* renamed from: j, reason: collision with root package name */
        public final a f12596j;

        /* renamed from: k, reason: collision with root package name */
        public final b[] f12597k;

        public static class a {

            /* renamed from: a, reason: collision with root package name */
            public final String f12598a;

            /* renamed from: b, reason: collision with root package name */
            public final String[] f12599b;

            /* renamed from: c, reason: collision with root package name */
            public final e f12600c;

            /* renamed from: d, reason: collision with root package name */
            public final String f12601d;

            public a(String str, String[] strArr, String str2, e eVar) {
                this.f12598a = str;
                this.f12599b = strArr;
                this.f12601d = str2;
                this.f12600c = eVar;
            }

            public static a a(JSONObject jSONObject) throws JSONException, NoSuchFieldException {
                String string = jSONObject.getString("uniqueIdentifier");
                JSONArray jSONArray = jSONObject.getJSONArray("hints");
                String string2 = jSONObject.isNull("hintText") ? null : jSONObject.getString("hintText");
                JSONObject jSONObject2 = jSONObject.getJSONObject("editingValue");
                String[] strArr = new String[jSONArray.length()];
                for (int i8 = 0; i8 < jSONArray.length(); i8++) {
                    strArr[i8] = b(jSONArray.getString(i8));
                }
                return new a(string, strArr, string2, e.a(jSONObject2));
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:7:0x002d  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private static java.lang.String b(java.lang.String r16) {
                /*
                    Method dump skipped, instructions count: 802
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: io.flutter.embedding.engine.systemchannels.n.b.a.b(java.lang.String):java.lang.String");
            }
        }

        public b(boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, d dVar, c cVar, Integer num, String str, a aVar, b[] bVarArr) {
            this.f12587a = z8;
            this.f12588b = z9;
            this.f12589c = z10;
            this.f12590d = z11;
            this.f12591e = z12;
            this.f12592f = dVar;
            this.f12593g = cVar;
            this.f12594h = num;
            this.f12595i = str;
            this.f12596j = aVar;
            this.f12597k = bVarArr;
        }

        public static b a(JSONObject jSONObject) throws JSONException, NoSuchFieldException {
            b[] bVarArr;
            String string = jSONObject.getString("inputAction");
            if (string == null) {
                throw new JSONException("Configuration JSON missing 'inputAction' property.");
            }
            if (jSONObject.isNull("fields")) {
                bVarArr = null;
            } else {
                JSONArray jSONArray = jSONObject.getJSONArray("fields");
                int length = jSONArray.length();
                b[] bVarArr2 = new b[length];
                for (int i8 = 0; i8 < length; i8++) {
                    bVarArr2[i8] = a(jSONArray.getJSONObject(i8));
                }
                bVarArr = bVarArr2;
            }
            return new b(jSONObject.optBoolean("obscureText"), jSONObject.optBoolean("autocorrect", true), jSONObject.optBoolean("enableSuggestions"), jSONObject.optBoolean("enableIMEPersonalizedLearning"), jSONObject.optBoolean("enableDeltaModel"), d.fromValue(jSONObject.getString("textCapitalization")), c.a(jSONObject.getJSONObject("inputType")), b(string), jSONObject.isNull("actionLabel") ? null : jSONObject.getString("actionLabel"), jSONObject.isNull("autofill") ? null : a.a(jSONObject.getJSONObject("autofill")), bVarArr);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:4:0x001b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.Integer b(java.lang.String r12) {
            /*
                r12.hashCode()
                int r0 = r12.hashCode()
                r1 = 7
                r2 = 6
                r3 = 5
                r4 = 4
                r5 = 3
                r6 = 2
                r7 = 1
                java.lang.Integer r8 = java.lang.Integer.valueOf(r7)
                r9 = 0
                java.lang.Integer r10 = java.lang.Integer.valueOf(r9)
                r11 = -1
                switch(r0) {
                    case -810971940: goto L75;
                    case -737377923: goto L6c;
                    case -737089298: goto L61;
                    case -737080013: goto L56;
                    case -736940669: goto L4b;
                    case 469250275: goto L40;
                    case 1241689507: goto L35;
                    case 1539450297: goto L2a;
                    case 2110497650: goto L1e;
                    default: goto L1b;
                }
            L1b:
                r7 = -1
                goto L7f
            L1e:
                java.lang.String r0 = "TextInputAction.previous"
                boolean r12 = r12.equals(r0)
                if (r12 != 0) goto L27
                goto L1b
            L27:
                r7 = 8
                goto L7f
            L2a:
                java.lang.String r0 = "TextInputAction.newline"
                boolean r12 = r12.equals(r0)
                if (r12 != 0) goto L33
                goto L1b
            L33:
                r7 = 7
                goto L7f
            L35:
                java.lang.String r0 = "TextInputAction.go"
                boolean r12 = r12.equals(r0)
                if (r12 != 0) goto L3e
                goto L1b
            L3e:
                r7 = 6
                goto L7f
            L40:
                java.lang.String r0 = "TextInputAction.search"
                boolean r12 = r12.equals(r0)
                if (r12 != 0) goto L49
                goto L1b
            L49:
                r7 = 5
                goto L7f
            L4b:
                java.lang.String r0 = "TextInputAction.send"
                boolean r12 = r12.equals(r0)
                if (r12 != 0) goto L54
                goto L1b
            L54:
                r7 = 4
                goto L7f
            L56:
                java.lang.String r0 = "TextInputAction.none"
                boolean r12 = r12.equals(r0)
                if (r12 != 0) goto L5f
                goto L1b
            L5f:
                r7 = 3
                goto L7f
            L61:
                java.lang.String r0 = "TextInputAction.next"
                boolean r12 = r12.equals(r0)
                if (r12 != 0) goto L6a
                goto L1b
            L6a:
                r7 = 2
                goto L7f
            L6c:
                java.lang.String r0 = "TextInputAction.done"
                boolean r12 = r12.equals(r0)
                if (r12 != 0) goto L7f
                goto L1b
            L75:
                java.lang.String r0 = "TextInputAction.unspecified"
                boolean r12 = r12.equals(r0)
                if (r12 != 0) goto L7e
                goto L1b
            L7e:
                r7 = 0
            L7f:
                switch(r7) {
                    case 0: goto La3;
                    case 1: goto L9e;
                    case 2: goto L99;
                    case 3: goto L98;
                    case 4: goto L93;
                    case 5: goto L8e;
                    case 6: goto L89;
                    case 7: goto L88;
                    case 8: goto L83;
                    default: goto L82;
                }
            L82:
                return r10
            L83:
                java.lang.Integer r12 = java.lang.Integer.valueOf(r1)
                return r12
            L88:
                return r8
            L89:
                java.lang.Integer r12 = java.lang.Integer.valueOf(r6)
                return r12
            L8e:
                java.lang.Integer r12 = java.lang.Integer.valueOf(r5)
                return r12
            L93:
                java.lang.Integer r12 = java.lang.Integer.valueOf(r4)
                return r12
            L98:
                return r8
            L99:
                java.lang.Integer r12 = java.lang.Integer.valueOf(r3)
                return r12
            L9e:
                java.lang.Integer r12 = java.lang.Integer.valueOf(r2)
                return r12
            La3:
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: io.flutter.embedding.engine.systemchannels.n.b.b(java.lang.String):java.lang.Integer");
        }
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public final g f12602a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f12603b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f12604c;

        public c(g gVar, boolean z8, boolean z9) {
            this.f12602a = gVar;
            this.f12603b = z8;
            this.f12604c = z9;
        }

        public static c a(JSONObject jSONObject) throws JSONException, NoSuchFieldException {
            return new c(g.fromValue(jSONObject.getString("name")), jSONObject.optBoolean("signed", false), jSONObject.optBoolean("decimal", false));
        }
    }

    public enum d {
        CHARACTERS("TextCapitalization.characters"),
        WORDS("TextCapitalization.words"),
        SENTENCES("TextCapitalization.sentences"),
        NONE("TextCapitalization.none");

        private final String encodedName;

        d(String str) {
            this.encodedName = str;
        }

        static d fromValue(String str) throws NoSuchFieldException {
            for (d dVar : values()) {
                if (dVar.encodedName.equals(str)) {
                    return dVar;
                }
            }
            throw new NoSuchFieldException("No such TextCapitalization: " + str);
        }
    }

    public static class e {

        /* renamed from: a, reason: collision with root package name */
        public final String f12605a;

        /* renamed from: b, reason: collision with root package name */
        public final int f12606b;

        /* renamed from: c, reason: collision with root package name */
        public final int f12607c;

        /* renamed from: d, reason: collision with root package name */
        public final int f12608d;

        /* renamed from: e, reason: collision with root package name */
        public final int f12609e;

        public e(String str, int i8, int i9, int i10, int i11) throws IndexOutOfBoundsException {
            if (!(i8 == -1 && i9 == -1) && (i8 < 0 || i9 < 0)) {
                throw new IndexOutOfBoundsException("invalid selection: (" + String.valueOf(i8) + ", " + String.valueOf(i9) + ")");
            }
            if (!(i10 == -1 && i11 == -1) && (i10 < 0 || i10 > i11)) {
                throw new IndexOutOfBoundsException("invalid composing range: (" + String.valueOf(i10) + ", " + String.valueOf(i11) + ")");
            }
            if (i11 > str.length()) {
                throw new IndexOutOfBoundsException("invalid composing start: " + String.valueOf(i10));
            }
            if (i8 > str.length()) {
                throw new IndexOutOfBoundsException("invalid selection start: " + String.valueOf(i8));
            }
            if (i9 > str.length()) {
                throw new IndexOutOfBoundsException("invalid selection end: " + String.valueOf(i9));
            }
            this.f12605a = str;
            this.f12606b = i8;
            this.f12607c = i9;
            this.f12608d = i10;
            this.f12609e = i11;
        }

        public static e a(JSONObject jSONObject) throws JSONException {
            return new e(jSONObject.getString("text"), jSONObject.getInt("selectionBase"), jSONObject.getInt("selectionExtent"), jSONObject.getInt("composingBase"), jSONObject.getInt("composingExtent"));
        }

        public boolean b() {
            int i8 = this.f12608d;
            return i8 >= 0 && this.f12609e > i8;
        }

        public boolean c() {
            return this.f12606b >= 0;
        }
    }

    public interface f {
        void K();

        void a(int i8, b bVar);

        void b(e eVar);

        void c(String str, Bundle bundle);

        void d(double d8, double d9, double[] dArr);

        void e();

        void f(boolean z8);

        void g();

        void h(int i8);

        void i();
    }

    public enum g {
        TEXT("TextInputType.text"),
        DATETIME("TextInputType.datetime"),
        NAME("TextInputType.name"),
        POSTAL_ADDRESS("TextInputType.address"),
        NUMBER("TextInputType.number"),
        PHONE("TextInputType.phone"),
        MULTILINE("TextInputType.multiline"),
        EMAIL_ADDRESS("TextInputType.emailAddress"),
        URL("TextInputType.url"),
        VISIBLE_PASSWORD("TextInputType.visiblePassword"),
        NONE("TextInputType.none");

        private final String encodedName;

        g(String str) {
            this.encodedName = str;
        }

        static g fromValue(String str) throws NoSuchFieldException {
            for (g gVar : values()) {
                if (gVar.encodedName.equals(str)) {
                    return gVar;
                }
            }
            throw new NoSuchFieldException("No such TextInputType: " + str);
        }
    }

    public n(w4.a aVar) {
        a aVar2 = new a();
        this.f12585c = aVar2;
        i5.k kVar = new i5.k(aVar, "flutter/textinput", i5.g.f12312a);
        this.f12583a = kVar;
        kVar.e(aVar2);
    }

    private static HashMap<Object, Object> b(ArrayList<io.flutter.plugin.editing.d> arrayList) {
        HashMap<Object, Object> map = new HashMap<>();
        JSONArray jSONArray = new JSONArray();
        Iterator<io.flutter.plugin.editing.d> it = arrayList.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().b());
        }
        map.put("deltas", jSONArray);
        return map;
    }

    private static HashMap<Object, Object> c(String str, int i8, int i9, int i10, int i11) {
        HashMap<Object, Object> map = new HashMap<>();
        map.put("text", str);
        map.put("selectionBase", Integer.valueOf(i8));
        map.put("selectionExtent", Integer.valueOf(i9));
        map.put("composingBase", Integer.valueOf(i10));
        map.put("composingExtent", Integer.valueOf(i11));
        return map;
    }

    public void d(int i8) {
        u4.b.e("TextInputChannel", "Sending 'done' message.");
        this.f12583a.c("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i8), "TextInputAction.done"));
    }

    public void e(int i8) {
        u4.b.e("TextInputChannel", "Sending 'go' message.");
        this.f12583a.c("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i8), "TextInputAction.go"));
    }

    public void f(int i8) {
        u4.b.e("TextInputChannel", "Sending 'newline' message.");
        this.f12583a.c("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i8), "TextInputAction.newline"));
    }

    public void g(int i8) {
        u4.b.e("TextInputChannel", "Sending 'next' message.");
        this.f12583a.c("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i8), "TextInputAction.next"));
    }

    public void h(int i8, String str, Bundle bundle) {
        HashMap map = new HashMap();
        map.put("action", str);
        if (bundle != null) {
            HashMap map2 = new HashMap();
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj instanceof byte[]) {
                    map2.put(str2, bundle.getByteArray(str2));
                } else if (obj instanceof Byte) {
                    map2.put(str2, Byte.valueOf(bundle.getByte(str2)));
                } else if (obj instanceof char[]) {
                    map2.put(str2, bundle.getCharArray(str2));
                } else if (obj instanceof Character) {
                    map2.put(str2, Character.valueOf(bundle.getChar(str2)));
                } else if (obj instanceof CharSequence[]) {
                    map2.put(str2, bundle.getCharSequenceArray(str2));
                } else if (obj instanceof CharSequence) {
                    map2.put(str2, bundle.getCharSequence(str2));
                } else if (obj instanceof float[]) {
                    map2.put(str2, bundle.getFloatArray(str2));
                } else if (obj instanceof Float) {
                    map2.put(str2, Float.valueOf(bundle.getFloat(str2)));
                }
            }
            map.put("data", map2);
        }
        this.f12583a.c("TextInputClient.performPrivateCommand", Arrays.asList(Integer.valueOf(i8), map));
    }

    public void i(int i8) {
        u4.b.e("TextInputChannel", "Sending 'previous' message.");
        this.f12583a.c("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i8), "TextInputAction.previous"));
    }

    public void j() {
        this.f12583a.c("TextInputClient.requestExistingInputState", null);
    }

    public void k(int i8) {
        u4.b.e("TextInputChannel", "Sending 'search' message.");
        this.f12583a.c("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i8), "TextInputAction.search"));
    }

    public void l(int i8) {
        u4.b.e("TextInputChannel", "Sending 'send' message.");
        this.f12583a.c("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i8), "TextInputAction.send"));
    }

    public void m(f fVar) {
        this.f12584b = fVar;
    }

    public void n(int i8) {
        u4.b.e("TextInputChannel", "Sending 'unspecified' message.");
        this.f12583a.c("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i8), "TextInputAction.unspecified"));
    }

    public void o(int i8, String str, int i9, int i10, int i11, int i12) {
        u4.b.e("TextInputChannel", "Sending message to update editing state: \nText: " + str + "\nSelection start: " + i9 + "\nSelection end: " + i10 + "\nComposing start: " + i11 + "\nComposing end: " + i12);
        this.f12583a.c("TextInputClient.updateEditingState", Arrays.asList(Integer.valueOf(i8), c(str, i9, i10, i11, i12)));
    }

    public void p(int i8, ArrayList<io.flutter.plugin.editing.d> arrayList) {
        u4.b.e("TextInputChannel", "Sending message to update editing state with deltas: \nNumber of deltas: " + arrayList.size());
        this.f12583a.c("TextInputClient.updateEditingStateWithDeltas", Arrays.asList(Integer.valueOf(i8), b(arrayList)));
    }

    public void q(int i8, HashMap<String, e> map) {
        u4.b.e("TextInputChannel", "Sending message to update editing state for " + String.valueOf(map.size()) + " field(s).");
        HashMap map2 = new HashMap();
        for (Map.Entry<String, e> entry : map.entrySet()) {
            e value = entry.getValue();
            map2.put(entry.getKey(), c(value.f12605a, value.f12606b, value.f12607c, -1, -1));
        }
        this.f12583a.c("TextInputClient.updateEditingStateWithTag", Arrays.asList(Integer.valueOf(i8), map2));
    }
}

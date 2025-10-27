package i5;

import java.nio.ByteBuffer;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* loaded from: classes.dex */
public final class f implements i<Object> {

    /* renamed from: a, reason: collision with root package name */
    public static final f f12311a = new f();

    private f() {
    }

    @Override // i5.i
    public ByteBuffer a(Object obj) {
        t tVar;
        String string;
        if (obj == null) {
            return null;
        }
        Object objA = h.a(obj);
        if (objA instanceof String) {
            tVar = t.f12331b;
            string = JSONObject.quote((String) objA);
        } else {
            tVar = t.f12331b;
            string = objA.toString();
        }
        return tVar.a(string);
    }

    @Override // i5.i
    public Object b(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        try {
            JSONTokener jSONTokener = new JSONTokener(t.f12331b.b(byteBuffer));
            Object objNextValue = jSONTokener.nextValue();
            if (jSONTokener.more()) {
                throw new IllegalArgumentException("Invalid JSON");
            }
            return objNextValue;
        } catch (JSONException e8) {
            throw new IllegalArgumentException("Invalid JSON", e8);
        }
    }
}

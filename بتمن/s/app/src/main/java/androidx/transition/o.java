package androidx.transition;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class o {

    /* renamed from: b, reason: collision with root package name */
    public View f2764b;

    /* renamed from: a, reason: collision with root package name */
    public final Map<String, Object> f2763a = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    final ArrayList<j> f2765c = new ArrayList<>();

    @Deprecated
    public o() {
    }

    public o(View view) {
        this.f2764b = view;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f2764b == oVar.f2764b && this.f2763a.equals(oVar.f2763a);
    }

    public int hashCode() {
        return (this.f2764b.hashCode() * 31) + this.f2763a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f2764b + "\n") + "    values:";
        for (String str2 : this.f2763a.keySet()) {
            str = str + "    " + str2 + ": " + this.f2763a.get(str2) + "\n";
        }
        return str;
    }
}

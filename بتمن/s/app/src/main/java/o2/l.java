package o2;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public interface l extends i {

    public interface a {
        l a();
    }

    Uri U0();

    void c(q0 q0Var);

    void close() throws IOException;

    Map<String, List<String>> i();

    long j(p pVar) throws IOException;
}

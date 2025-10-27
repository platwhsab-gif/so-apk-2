package n4;

import java.util.List;

/* loaded from: classes.dex */
public abstract class b implements f {
    private Boolean g(String str) {
        Object objC = c(str);
        if (objC instanceof Boolean) {
            return (Boolean) objC;
        }
        return null;
    }

    private String i() {
        return (String) c("sql");
    }

    private List<Object> j() {
        return (List) c("arguments");
    }

    @Override // n4.f
    public l4.d d() {
        return new l4.d(i(), j());
    }

    @Override // n4.f
    public boolean e() {
        return Boolean.TRUE.equals(c("noResult"));
    }

    @Override // n4.f
    public Boolean f() {
        return g("inTransaction");
    }

    public boolean h() {
        return Boolean.TRUE.equals(c("continueOnError"));
    }
}

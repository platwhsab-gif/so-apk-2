package ir.tapsell.sdk.models.responseModels;

import e3.c;
import java.io.Serializable;

/* loaded from: classes.dex */
public class TokenModel implements Serializable {

    @c("token")
    private String token;

    public String getToken() {
        return this.token;
    }

    public void setToken(String str) {
        this.token = str;
    }
}

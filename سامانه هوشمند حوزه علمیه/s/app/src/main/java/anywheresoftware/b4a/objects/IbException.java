package anywheresoftware.b4a.objects;

import anywheresoftware.b4a.BA;

@BA.Hide
/* loaded from: classes.dex */
public class IbException extends Exception {
    IbResult mResult;

    public IbException(IbResult r) {
        this(r, (Exception) null);
    }

    public IbException(int response, String message) {
        this(new IbResult(response, message));
    }

    public IbException(IbResult r, Exception cause) {
        super(r.getMessage(), cause);
        this.mResult = r;
    }

    public IbException(int response, String message, Exception cause) {
        this(new IbResult(response, message), cause);
    }

    public IbResult getResult() {
        return this.mResult;
    }
}

package anywheresoftware.b4a.objects;

import anywheresoftware.b4a.BA;

@BA.Hide
/* loaded from: classes.dex */
public class IbResult {
    String mMessage;
    int mResponse;

    public IbResult(int response, String message) {
        this.mResponse = response;
        if (message != null && message.trim().length() != 0) {
            this.mMessage = String.valueOf(message) + " (response: " + IbHelper.getResponseDesc(response) + ")";
        } else {
            this.mMessage = IbHelper.getResponseDesc(response);
        }
    }

    public int getResponse() {
        return this.mResponse;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public boolean isSuccess() {
        return this.mResponse == 0;
    }

    public boolean isFailure() {
        return !isSuccess();
    }

    public String toString() {
        return "IabResult: " + getMessage();
    }
}

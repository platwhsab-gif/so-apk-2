package com.parse;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class ParseCloud {
    private static ParseCommand constructCallCommand(String name, Map<String, ?> params) {
        ParseCommand command = new ParseCommand("client_function", ParseUser.getCurrentSessionToken());
        command.put("data", (JSONObject) Parse.encode(params, NoObjectsEncodingStrategy.get()));
        command.put("function", name);
        return command;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object convertCloudResponse(Object result) {
        ParseDecoder decoder = new ParseDecoder();
        Object finalResult = decoder.decode(result);
        return finalResult == null ? result : finalResult;
    }

    private static <T> Task<T> callFunctionAsync(String str, Map<String, ?> map) {
        return (Task<T>) constructCallCommand(str, map).executeAsync().onSuccess(new Continuation<Object, T>() { // from class: com.parse.ParseCloud.1
            @Override // com.parse.Continuation
            public T then(Task<Object> task) throws Exception {
                return (T) ParseCloud.convertCloudResponse(task.getResult());
            }
        });
    }

    public static <T> T callFunction(String str, Map<String, ?> map) throws ParseException {
        return (T) Parse.waitForTask(callFunctionAsync(str, map));
    }

    public static <T> void callFunctionInBackground(String name, Map<String, ?> params, FunctionCallback<T> callback) {
        Parse.callbackOnMainThreadAsync(callFunctionAsync(name, params), callback);
    }
}

package com.parse;

import org.json.JSONException;

/* loaded from: classes.dex */
interface ParseFieldOperation {
    Object apply(Object obj, ParseObject parseObject, String str);

    Object encode(ParseObjectEncodingStrategy parseObjectEncodingStrategy) throws JSONException;

    ParseFieldOperation mergeWithPrevious(ParseFieldOperation parseFieldOperation);
}

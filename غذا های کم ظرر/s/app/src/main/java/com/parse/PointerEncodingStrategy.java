package com.parse;

import org.json.JSONObject;

/* loaded from: classes.dex */
class PointerEncodingStrategy extends PointerOrLocalIdEncodingStrategy {
    private static final PointerEncodingStrategy instance = new PointerEncodingStrategy();

    PointerEncodingStrategy() {
    }

    public static PointerEncodingStrategy get() {
        return instance;
    }

    @Override // com.parse.PointerOrLocalIdEncodingStrategy, com.parse.ParseObjectEncodingStrategy
    public JSONObject encodeRelatedObject(ParseObject object) {
        if (object.getObjectId() == null) {
            throw new IllegalStateException("unable to encode an association with an unsaved ParseObject");
        }
        return super.encodeRelatedObject(object);
    }
}

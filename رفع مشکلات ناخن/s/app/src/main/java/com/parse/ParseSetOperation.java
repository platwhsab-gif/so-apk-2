package com.parse;

/* loaded from: classes.dex */
class ParseSetOperation implements ParseFieldOperation {
    private Object value;

    public ParseSetOperation(Object newValue) {
        this.value = newValue;
    }

    public Object getValue() {
        return this.value;
    }

    @Override // com.parse.ParseFieldOperation
    public Object encode(ParseObjectEncodingStrategy objectEncoder) {
        return Parse.encode(this.value, objectEncoder);
    }

    @Override // com.parse.ParseFieldOperation
    public ParseFieldOperation mergeWithPrevious(ParseFieldOperation previous) {
        return this;
    }

    @Override // com.parse.ParseFieldOperation
    public Object apply(Object oldValue, ParseObject object, String key) {
        return this.value;
    }
}

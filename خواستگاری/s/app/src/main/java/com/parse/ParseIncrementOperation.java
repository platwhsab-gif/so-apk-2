package com.parse;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
class ParseIncrementOperation implements ParseFieldOperation {
    private Number amount;

    public ParseIncrementOperation(Number amount) {
        this.amount = amount;
    }

    @Override // com.parse.ParseFieldOperation
    public JSONObject encode(ParseObjectEncodingStrategy objectEncoder) throws JSONException {
        JSONObject output = new JSONObject();
        output.put("__op", "Increment");
        output.put("amount", this.amount);
        return output;
    }

    @Override // com.parse.ParseFieldOperation
    public ParseFieldOperation mergeWithPrevious(ParseFieldOperation previous) {
        if (previous != null) {
            if (previous instanceof ParseDeleteOperation) {
                return new ParseSetOperation(this.amount);
            }
            if (previous instanceof ParseSetOperation) {
                Object oldValue = ((ParseSetOperation) previous).getValue();
                if (oldValue instanceof Number) {
                    return new ParseSetOperation(Parse.addNumbers((Number) oldValue, this.amount));
                }
                throw new IllegalArgumentException("You cannot increment a non-number.");
            }
            if (previous instanceof ParseIncrementOperation) {
                Number oldAmount = ((ParseIncrementOperation) previous).amount;
                return new ParseIncrementOperation(Parse.addNumbers(oldAmount, this.amount));
            }
            throw new IllegalArgumentException("Operation is invalid after previous operation.");
        }
        return this;
    }

    @Override // com.parse.ParseFieldOperation
    public Object apply(Object oldValue, ParseObject object, String key) {
        if (oldValue == null) {
            return this.amount;
        }
        if (oldValue instanceof Number) {
            return Parse.addNumbers((Number) oldValue, this.amount);
        }
        throw new IllegalArgumentException("You cannot increment a non-number.");
    }
}

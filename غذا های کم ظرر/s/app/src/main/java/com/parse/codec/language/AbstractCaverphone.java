package com.parse.codec.language;

import com.parse.codec.EncoderException;
import com.parse.codec.StringEncoder;

/* loaded from: classes.dex */
public abstract class AbstractCaverphone implements StringEncoder {
    @Override // com.parse.codec.Encoder
    public Object encode(Object source) throws EncoderException {
        if (!(source instanceof String)) {
            throw new EncoderException("Parameter supplied to Caverphone encode is not of type java.lang.String");
        }
        return encode((String) source);
    }

    public boolean isEncodeEqual(String str1, String str2) throws EncoderException {
        return encode(str1).equals(encode(str2));
    }
}

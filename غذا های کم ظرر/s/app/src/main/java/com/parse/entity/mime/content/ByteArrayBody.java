package com.parse.entity.mime.content;

import com.parse.entity.mime.MIME;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes.dex */
public class ByteArrayBody extends AbstractContentBody {
    private final byte[] data;
    private final String filename;

    public ByteArrayBody(byte[] data, String mimeType, String filename) {
        super(mimeType);
        if (data == null) {
            throw new IllegalArgumentException("byte[] may not be null");
        }
        this.data = data;
        this.filename = filename;
    }

    public ByteArrayBody(byte[] data, String filename) {
        this(data, "application/octet-stream", filename);
    }

    @Override // com.parse.entity.mime.content.ContentBody
    public String getFilename() {
        return this.filename;
    }

    @Override // com.parse.entity.mime.content.ContentBody
    public void writeTo(OutputStream out) throws IOException {
        out.write(this.data);
    }

    @Override // com.parse.entity.mime.content.ContentDescriptor
    public String getCharset() {
        return null;
    }

    @Override // com.parse.entity.mime.content.ContentDescriptor
    public String getTransferEncoding() {
        return MIME.ENC_BINARY;
    }

    @Override // com.parse.entity.mime.content.ContentDescriptor
    public long getContentLength() {
        return this.data.length;
    }
}

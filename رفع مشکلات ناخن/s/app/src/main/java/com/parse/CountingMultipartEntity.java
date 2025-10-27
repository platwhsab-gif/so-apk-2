package com.parse;

import com.parse.entity.mime.HttpMultipartMode;
import com.parse.entity.mime.MultipartEntity;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
class CountingMultipartEntity extends MultipartEntity {
    private final ProgressCallback progressCallback;

    public CountingMultipartEntity(ProgressCallback progressCallback) {
        this.progressCallback = progressCallback;
    }

    public CountingMultipartEntity(HttpMultipartMode mode, ProgressCallback progressCallback) {
        super(mode);
        this.progressCallback = progressCallback;
    }

    public CountingMultipartEntity(HttpMultipartMode mode, String boundary, Charset charset, ProgressCallback progressCallback) {
        super(mode, boundary, charset);
        this.progressCallback = progressCallback;
    }

    @Override // com.parse.entity.mime.MultipartEntity, org.apache.http.HttpEntity
    public void writeTo(OutputStream outstream) throws IOException {
        super.writeTo(new CountingOutputStream(outstream, this.progressCallback, getContentLength()));
    }

    public static class CountingOutputStream extends FilterOutputStream {
        private boolean hasReportedDone;
        private final ProgressCallback progressCallback;
        private long totalSize;
        private long uploadedSize;

        public CountingOutputStream(OutputStream out, ProgressCallback progressCallback, long totalSize) {
            super(out);
            this.hasReportedDone = false;
            this.progressCallback = progressCallback;
            this.totalSize = totalSize;
            this.uploadedSize = 0L;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] b, int off, int len) throws IOException {
            this.out.write(b, off, len);
            this.uploadedSize += len;
            notifyCallback();
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int b) throws IOException {
            this.out.write(b);
            this.uploadedSize++;
            notifyCallback();
        }

        private void notifyCallback() {
            if (!this.hasReportedDone) {
                int progressToReport = Math.round((this.uploadedSize / this.totalSize) * 100.0f);
                Parse.callbackOnMainThreadAsync(Task.forResult(Integer.valueOf(progressToReport)), this.progressCallback);
                if (progressToReport == 100) {
                    this.hasReportedDone = true;
                }
            }
        }
    }
}

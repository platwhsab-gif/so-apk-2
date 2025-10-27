package com.parse;

import android.net.http.AndroidHttpClient;
import com.parse.entity.mime.HttpMultipartMode;
import com.parse.entity.mime.MIME;
import com.parse.entity.mime.content.ByteArrayBody;
import com.parse.entity.mime.content.StringBody;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
class ParseAWSRequest extends ParseRequest<byte[], byte[]> {
    private byte[] data;
    private String mimeType;
    private JSONObject postParams;
    private ProgressCallback progressCallback;

    public ParseAWSRequest(String url) {
        super(url);
    }

    public ParseAWSRequest(int method, String url) {
        super(method, url);
    }

    public void setMimeType(String mimeType) {
        this.mimeType = mimeType;
    }

    public void setPostParams(JSONObject postParams) {
        this.postParams = postParams;
    }

    public void setProgressCallback(ProgressCallback callback) {
        this.progressCallback = callback;
    }

    public void setData(byte[] data) {
        this.data = data;
    }

    @Override // com.parse.ParseRequest
    protected HttpEntity newEntity() {
        CountingMultipartEntity entity = new CountingMultipartEntity(HttpMultipartMode.BROWSER_COMPATIBLE, this.progressCallback);
        try {
            entity.addPart(MIME.CONTENT_TYPE, new StringBody(this.mimeType));
            Iterator<String> keys = this.postParams.keys();
            while (keys.hasNext()) {
                String key = keys.next();
                try {
                    entity.addPart(key, new StringBody(this.postParams.getString(key)));
                } catch (UnsupportedEncodingException e) {
                    throw new RuntimeException(e.getMessage());
                } catch (JSONException e2) {
                    throw new RuntimeException(e2.getMessage());
                }
            }
            entity.addPart("file", new ByteArrayBody(this.data, this.mimeType, "file"));
            return entity;
        } catch (UnsupportedEncodingException e3) {
            throw new RuntimeException(e3.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.parse.ParseRequest
    public byte[] onResponse(HttpResponse response, ProgressCallback progressCallback) throws ParseException, NumberFormatException, IOException {
        if (this.method == 0) {
            int totalSize = -1;
            Header[] contentLengthHeader = response.getHeaders("Content-Length");
            if (contentLengthHeader.length > 0) {
                totalSize = Integer.parseInt(contentLengthHeader[0].getValue());
            }
            int downloadedSize = 0;
            InputStream responseStream = AndroidHttpClient.getUngzippedContent(response.getEntity());
            ByteArrayOutputStream buffer = new ByteArrayOutputStream();
            byte[] data = new byte[32768];
            while (true) {
                int nRead = responseStream.read(data, 0, data.length);
                if (nRead != -1) {
                    buffer.write(data, 0, nRead);
                    downloadedSize += nRead;
                    if (progressCallback != null && totalSize != -1) {
                        int progressToReport = Math.round((downloadedSize / totalSize) * 100.0f);
                        Parse.callbackOnMainThreadAsync(Task.forResult(Integer.valueOf(progressToReport)), progressCallback);
                    }
                } else {
                    return buffer.toByteArray();
                }
            }
        } else {
            int statusCode = response.getStatusLine().getStatusCode();
            if ((statusCode < 200 || statusCode >= 300) && statusCode != 304) {
                throw new ParseException(100, String.format("Upload to S3 failed. %s", response.getStatusLine().getReasonPhrase()));
            }
            return null;
        }
    }
}

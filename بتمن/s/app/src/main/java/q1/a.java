package q1;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.icy.IcyInfo;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import n1.f;
import s2.b;
import s2.d;

/* loaded from: classes.dex */
public final class a extends f {

    /* renamed from: c, reason: collision with root package name */
    private static final Pattern f15976c = Pattern.compile("(.+?)='(.*?)';", 32);

    /* renamed from: a, reason: collision with root package name */
    private final CharsetDecoder f15977a = d.f16430c.newDecoder();

    /* renamed from: b, reason: collision with root package name */
    private final CharsetDecoder f15978b = d.f16429b.newDecoder();

    private String c(ByteBuffer byteBuffer) {
        String string;
        CharsetDecoder charsetDecoder;
        try {
            string = this.f15977a.decode(byteBuffer).toString();
            charsetDecoder = this.f15977a;
        } catch (CharacterCodingException unused) {
            this.f15977a.reset();
            byteBuffer.rewind();
            try {
                string = this.f15978b.decode(byteBuffer).toString();
            } catch (CharacterCodingException unused2) {
                string = null;
            } catch (Throwable th) {
                this.f15978b.reset();
                byteBuffer.rewind();
                throw th;
            }
            charsetDecoder = this.f15978b;
        } catch (Throwable th2) {
            this.f15977a.reset();
            byteBuffer.rewind();
            throw th2;
        }
        charsetDecoder.reset();
        byteBuffer.rewind();
        return string;
    }

    @Override // n1.f
    protected Metadata b(n1.d dVar, ByteBuffer byteBuffer) {
        String strC = c(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (strC == null) {
            return new Metadata(new IcyInfo(bArr, null, null));
        }
        Matcher matcher = f15976c.matcher(strC);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String strE = b.e(strGroup);
                strE.hashCode();
                if (strE.equals("streamurl")) {
                    str2 = strGroup2;
                } else if (strE.equals("streamtitle")) {
                    str = strGroup2;
                }
            }
        }
        return new Metadata(new IcyInfo(bArr, str, str2));
    }
}

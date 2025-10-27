package p1;

import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final ByteArrayOutputStream f15793a;

    /* renamed from: b, reason: collision with root package name */
    private final DataOutputStream f15794b;

    public b() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f15793a = byteArrayOutputStream;
        this.f15794b = new DataOutputStream(byteArrayOutputStream);
    }

    private static void b(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    public byte[] a(EventMessage eventMessage) {
        this.f15793a.reset();
        try {
            b(this.f15794b, eventMessage.f4555g);
            String str = eventMessage.f4556h;
            if (str == null) {
                str = "";
            }
            b(this.f15794b, str);
            this.f15794b.writeLong(eventMessage.f4557i);
            this.f15794b.writeLong(eventMessage.f4558j);
            this.f15794b.write(eventMessage.f4559k);
            this.f15794b.flush();
            return this.f15793a.toByteArray();
        } catch (IOException e8) {
            throw new RuntimeException(e8);
        }
    }
}

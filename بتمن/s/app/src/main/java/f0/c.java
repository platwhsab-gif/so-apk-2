package f0;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.zip.CRC32;
import java.util.zip.ZipException;

/* loaded from: classes.dex */
final class c {

    static class a {

        /* renamed from: a, reason: collision with root package name */
        long f11469a;

        /* renamed from: b, reason: collision with root package name */
        long f11470b;

        a() {
        }
    }

    static long a(RandomAccessFile randomAccessFile, a aVar) throws IOException {
        CRC32 crc32 = new CRC32();
        long j8 = aVar.f11470b;
        randomAccessFile.seek(aVar.f11469a);
        int iMin = (int) Math.min(16384L, j8);
        byte[] bArr = new byte[16384];
        while (true) {
            int i8 = randomAccessFile.read(bArr, 0, iMin);
            if (i8 == -1) {
                break;
            }
            crc32.update(bArr, 0, i8);
            j8 -= i8;
            if (j8 == 0) {
                break;
            }
            iMin = (int) Math.min(16384L, j8);
        }
        return crc32.getValue();
    }

    static a b(RandomAccessFile randomAccessFile) throws IOException {
        long length = randomAccessFile.length() - 22;
        if (length < 0) {
            throw new ZipException("File too short to be a zip file: " + randomAccessFile.length());
        }
        long j8 = length - 65536;
        long j9 = j8 >= 0 ? j8 : 0L;
        int iReverseBytes = Integer.reverseBytes(101010256);
        do {
            randomAccessFile.seek(length);
            if (randomAccessFile.readInt() == iReverseBytes) {
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                a aVar = new a();
                aVar.f11470b = Integer.reverseBytes(randomAccessFile.readInt()) & 4294967295L;
                aVar.f11469a = Integer.reverseBytes(randomAccessFile.readInt()) & 4294967295L;
                return aVar;
            }
            length--;
        } while (length >= j9);
        throw new ZipException("End Of Central Directory signature not found");
    }

    static long c(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            return a(randomAccessFile, b(randomAccessFile));
        } finally {
            randomAccessFile.close();
        }
    }
}

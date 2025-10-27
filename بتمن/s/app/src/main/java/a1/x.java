package a1;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p2.m0;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: c, reason: collision with root package name */
    private static final Pattern f204c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* renamed from: a, reason: collision with root package name */
    public int f205a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f206b = -1;

    private boolean b(String str) {
        Matcher matcher = f204c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i8 = Integer.parseInt((String) m0.j(matcher.group(1)), 16);
            int i9 = Integer.parseInt((String) m0.j(matcher.group(2)), 16);
            if (i8 <= 0 && i9 <= 0) {
                return false;
            }
            this.f205a = i8;
            this.f206b = i9;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public boolean a() {
        return (this.f205a == -1 || this.f206b == -1) ? false : true;
    }

    public boolean c(Metadata metadata) {
        for (int i8 = 0; i8 < metadata.d(); i8++) {
            Metadata.Entry entryC = metadata.c(i8);
            if (entryC instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) entryC;
                if ("iTunSMPB".equals(commentFrame.f4597i) && b(commentFrame.f4598j)) {
                    return true;
                }
            } else if (entryC instanceof InternalFrame) {
                InternalFrame internalFrame = (InternalFrame) entryC;
                if ("com.apple.iTunes".equals(internalFrame.f4604h) && "iTunSMPB".equals(internalFrame.f4605i) && b(internalFrame.f4606j)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public boolean d(int i8) {
        int i9 = i8 >> 12;
        int i10 = i8 & 4095;
        if (i9 <= 0 && i10 <= 0) {
            return false;
        }
        this.f205a = i9;
        this.f206b = i10;
        return true;
    }
}

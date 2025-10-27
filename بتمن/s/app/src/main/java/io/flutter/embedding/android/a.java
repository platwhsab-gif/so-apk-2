package io.flutter.embedding.android;

import android.graphics.Matrix;
import android.os.Build;
import android.view.InputDevice;
import android.view.MotionEvent;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public class a {

    /* renamed from: d, reason: collision with root package name */
    private static final Matrix f12345d = new Matrix();

    /* renamed from: a, reason: collision with root package name */
    private final h5.a f12346a;

    /* renamed from: b, reason: collision with root package name */
    private final n f12347b = n.a();

    /* renamed from: c, reason: collision with root package name */
    private final boolean f12348c;

    public a(h5.a aVar, boolean z8) {
        this.f12346a = aVar;
        this.f12348c = z8;
    }

    private void a(MotionEvent motionEvent, int i8, int i9, int i10, Matrix matrix, ByteBuffer byteBuffer) {
        long buttonState;
        double max;
        double min;
        double d8;
        double d9;
        InputDevice.MotionRange motionRange;
        if (i9 == -1) {
            return;
        }
        long jD = this.f12348c ? this.f12347b.c(motionEvent).d() : 0L;
        int iC = c(motionEvent.getToolType(i8));
        int i11 = motionEvent.getActionMasked() == 8 ? 1 : 0;
        long eventTime = motionEvent.getEventTime() * 1000;
        byteBuffer.putLong(jD);
        byteBuffer.putLong(eventTime);
        byteBuffer.putLong(i9);
        byteBuffer.putLong(iC);
        byteBuffer.putLong(i11);
        byteBuffer.putLong(motionEvent.getPointerId(i8));
        byteBuffer.putLong(0L);
        matrix.mapPoints(new float[]{motionEvent.getX(i8), motionEvent.getY(i8)});
        byteBuffer.putDouble(r9[0]);
        byteBuffer.putDouble(r9[1]);
        byteBuffer.putDouble(0.0d);
        byteBuffer.putDouble(0.0d);
        if (iC == 1) {
            buttonState = motionEvent.getButtonState() & 31;
            if (buttonState == 0 && motionEvent.getSource() == 8194 && (i9 == 4 || i9 == 5)) {
                buttonState = 1;
            }
        } else {
            buttonState = iC == 2 ? (motionEvent.getButtonState() >> 4) & 15 : 0L;
        }
        byteBuffer.putLong(buttonState);
        byteBuffer.putLong(0L);
        byteBuffer.putLong(0L);
        byteBuffer.putDouble(motionEvent.getPressure(i8));
        if (motionEvent.getDevice() == null || (motionRange = motionEvent.getDevice().getMotionRange(2)) == null) {
            max = 1.0d;
            min = 0.0d;
        } else {
            min = motionRange.getMin();
            max = motionRange.getMax();
        }
        byteBuffer.putDouble(min);
        byteBuffer.putDouble(max);
        if (iC == 2) {
            byteBuffer.putDouble(motionEvent.getAxisValue(24, i8));
            d8 = 0.0d;
        } else {
            d8 = 0.0d;
            byteBuffer.putDouble(0.0d);
        }
        byteBuffer.putDouble(d8);
        byteBuffer.putDouble(motionEvent.getSize(i8));
        byteBuffer.putDouble(motionEvent.getToolMajor(i8));
        byteBuffer.putDouble(motionEvent.getToolMinor(i8));
        byteBuffer.putDouble(d8);
        byteBuffer.putDouble(d8);
        byteBuffer.putDouble(motionEvent.getAxisValue(8, i8));
        if (iC == 2) {
            byteBuffer.putDouble(motionEvent.getAxisValue(25, i8));
        } else {
            byteBuffer.putDouble(d8);
        }
        byteBuffer.putLong(i10);
        if (i11 == 1) {
            byteBuffer.putDouble(-motionEvent.getAxisValue(10));
            byteBuffer.putDouble(-motionEvent.getAxisValue(9));
            d9 = 0.0d;
        } else {
            d9 = 0.0d;
            byteBuffer.putDouble(0.0d);
            byteBuffer.putDouble(0.0d);
        }
        byteBuffer.putDouble(d9);
        byteBuffer.putDouble(d9);
        byteBuffer.putDouble(d9);
        byteBuffer.putDouble(d9);
        byteBuffer.putDouble(1.0d);
        byteBuffer.putDouble(d9);
    }

    private int b(int i8) {
        if (i8 == 0) {
            return 4;
        }
        if (i8 == 1) {
            return 6;
        }
        if (i8 == 5) {
            return 4;
        }
        if (i8 == 6) {
            return 6;
        }
        if (i8 == 2) {
            return 5;
        }
        if (i8 == 7) {
            return 3;
        }
        if (i8 == 3) {
            return 0;
        }
        return i8 == 8 ? 3 : -1;
    }

    private int c(int i8) {
        if (i8 == 1) {
            return 0;
        }
        if (i8 == 2) {
            return 2;
        }
        if (i8 != 3) {
            return i8 != 4 ? 5 : 3;
        }
        return 1;
    }

    public boolean d(MotionEvent motionEvent) {
        boolean z8 = Build.VERSION.SDK_INT >= 18 && motionEvent.isFromSource(2);
        boolean z9 = motionEvent.getActionMasked() == 7 || motionEvent.getActionMasked() == 8;
        if (!z8 || !z9) {
            return false;
        }
        int iB = b(motionEvent.getActionMasked());
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(motionEvent.getPointerCount() * 35 * 8);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        a(motionEvent, motionEvent.getActionIndex(), iB, 0, f12345d, byteBufferAllocateDirect);
        if (byteBufferAllocateDirect.position() % 280 != 0) {
            throw new AssertionError("Packet position is not on field boundary.");
        }
        this.f12346a.j(byteBufferAllocateDirect, byteBufferAllocateDirect.position());
        return true;
    }

    public boolean e(MotionEvent motionEvent) {
        return f(motionEvent, f12345d);
    }

    public boolean f(MotionEvent motionEvent, Matrix matrix) {
        int pointerCount = motionEvent.getPointerCount();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(pointerCount * 35 * 8);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        int actionMasked = motionEvent.getActionMasked();
        int iB = b(motionEvent.getActionMasked());
        boolean z8 = actionMasked == 0 || actionMasked == 5;
        boolean z9 = !z8 && (actionMasked == 1 || actionMasked == 6);
        if (z8) {
            a(motionEvent, motionEvent.getActionIndex(), iB, 0, matrix, byteBufferAllocateDirect);
        } else {
            int i8 = 0;
            if (z9) {
                while (i8 < pointerCount) {
                    if (i8 != motionEvent.getActionIndex() && motionEvent.getToolType(i8) == 1) {
                        a(motionEvent, i8, 5, 1, matrix, byteBufferAllocateDirect);
                    }
                    i8++;
                }
                a(motionEvent, motionEvent.getActionIndex(), iB, 0, matrix, byteBufferAllocateDirect);
            } else {
                while (i8 < pointerCount) {
                    a(motionEvent, i8, iB, 0, matrix, byteBufferAllocateDirect);
                    i8++;
                }
            }
        }
        if (byteBufferAllocateDirect.position() % 280 != 0) {
            throw new AssertionError("Packet position is not on field boundary");
        }
        this.f12346a.j(byteBufferAllocateDirect, byteBufferAllocateDirect.position());
        return true;
    }
}

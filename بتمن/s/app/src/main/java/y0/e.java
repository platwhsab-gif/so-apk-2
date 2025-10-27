package y0;

import p2.m0;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public int f18975a;

    /* renamed from: b, reason: collision with root package name */
    public int f18976b;

    /* renamed from: c, reason: collision with root package name */
    public int f18977c;

    /* renamed from: d, reason: collision with root package name */
    public int f18978d;

    /* renamed from: e, reason: collision with root package name */
    public int f18979e;

    /* renamed from: f, reason: collision with root package name */
    public int f18980f;

    /* renamed from: g, reason: collision with root package name */
    public int f18981g;

    /* renamed from: h, reason: collision with root package name */
    public int f18982h;

    /* renamed from: i, reason: collision with root package name */
    public int f18983i;

    /* renamed from: j, reason: collision with root package name */
    public int f18984j;

    /* renamed from: k, reason: collision with root package name */
    public long f18985k;

    /* renamed from: l, reason: collision with root package name */
    public int f18986l;

    private void b(long j8, int i8) {
        this.f18985k += j8;
        this.f18986l += i8;
    }

    public void a(long j8) {
        b(j8, 1);
    }

    public synchronized void c() {
    }

    public String toString() {
        return m0.C("DecoderCounters {\n decoderInits=%s,\n decoderReleases=%s\n queuedInputBuffers=%s\n skippedInputBuffers=%s\n renderedOutputBuffers=%s\n skippedOutputBuffers=%s\n droppedBuffers=%s\n droppedInputBuffers=%s\n maxConsecutiveDroppedBuffers=%s\n droppedToKeyframeEvents=%s\n totalVideoFrameProcessingOffsetUs=%s\n videoFrameProcessingOffsetCount=%s\n}", Integer.valueOf(this.f18975a), Integer.valueOf(this.f18976b), Integer.valueOf(this.f18977c), Integer.valueOf(this.f18978d), Integer.valueOf(this.f18979e), Integer.valueOf(this.f18980f), Integer.valueOf(this.f18981g), Integer.valueOf(this.f18982h), Integer.valueOf(this.f18983i), Integer.valueOf(this.f18984j), Long.valueOf(this.f18985k), Integer.valueOf(this.f18986l));
    }
}

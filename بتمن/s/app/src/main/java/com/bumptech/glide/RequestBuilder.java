package com.bumptech.glide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.ErrorRequestCoordinator;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.RequestCoordinator;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.SingleRequest;
import com.bumptech.glide.request.ThumbnailRequestCoordinator;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.util.Executors;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class RequestBuilder<TranscodeType> extends BaseRequestOptions<RequestBuilder<TranscodeType>> {
    protected static final RequestOptions U = new RequestOptions().h(DiskCacheStrategy.f3435c).b0(Priority.LOW).i0(true);
    private final Context G;
    private final RequestManager H;
    private final Class<TranscodeType> I;
    private final Glide J;
    private final GlideContext K;
    private TransitionOptions<?, ? super TranscodeType> L;
    private Object M;
    private List<RequestListener<TranscodeType>> N;
    private RequestBuilder<TranscodeType> O;
    private RequestBuilder<TranscodeType> P;
    private Float Q;
    private boolean R = true;
    private boolean S;
    private boolean T;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3250a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f3251b;

        static {
            int[] iArr = new int[Priority.values().length];
            f3251b = iArr;
            try {
                iArr[Priority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3251b[Priority.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3251b[Priority.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3251b[Priority.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f3250a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3250a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3250a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3250a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3250a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3250a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3250a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3250a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    @SuppressLint({"CheckResult"})
    protected RequestBuilder(Glide glide, RequestManager requestManager, Class<TranscodeType> cls, Context context) {
        this.J = glide;
        this.H = requestManager;
        this.I = cls;
        this.G = context;
        this.L = requestManager.o(cls);
        this.K = glide.i();
        v0(requestManager.m());
        c(requestManager.n());
    }

    private boolean A0(BaseRequestOptions<?> baseRequestOptions, Request request) {
        return !baseRequestOptions.I() && request.j();
    }

    private RequestBuilder<TranscodeType> D0(Object obj) {
        if (H()) {
            return clone().D0(obj);
        }
        this.M = obj;
        this.S = true;
        return e0();
    }

    private Request E0(Object obj, Target<TranscodeType> target, RequestListener<TranscodeType> requestListener, BaseRequestOptions<?> baseRequestOptions, RequestCoordinator requestCoordinator, TransitionOptions<?, ? super TranscodeType> transitionOptions, Priority priority, int i8, int i9, Executor executor) {
        Context context = this.G;
        GlideContext glideContext = this.K;
        return SingleRequest.x(context, glideContext, obj, this.M, this.I, baseRequestOptions, i8, i9, priority, target, requestListener, this.N, requestCoordinator, glideContext.f(), transitionOptions.d(), executor);
    }

    private Request q0(Target<TranscodeType> target, RequestListener<TranscodeType> requestListener, BaseRequestOptions<?> baseRequestOptions, Executor executor) {
        return r0(new Object(), target, requestListener, null, this.L, baseRequestOptions.z(), baseRequestOptions.v(), baseRequestOptions.u(), baseRequestOptions, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Request r0(Object obj, Target<TranscodeType> target, RequestListener<TranscodeType> requestListener, RequestCoordinator requestCoordinator, TransitionOptions<?, ? super TranscodeType> transitionOptions, Priority priority, int i8, int i9, BaseRequestOptions<?> baseRequestOptions, Executor executor) {
        RequestCoordinator requestCoordinator2;
        RequestCoordinator errorRequestCoordinator;
        if (this.P != null) {
            errorRequestCoordinator = new ErrorRequestCoordinator(obj, requestCoordinator);
            requestCoordinator2 = errorRequestCoordinator;
        } else {
            requestCoordinator2 = null;
            errorRequestCoordinator = requestCoordinator;
        }
        Request requestS0 = s0(obj, target, requestListener, errorRequestCoordinator, transitionOptions, priority, i8, i9, baseRequestOptions, executor);
        if (requestCoordinator2 == null) {
            return requestS0;
        }
        int iV = this.P.v();
        int iU = this.P.u();
        if (Util.u(i8, i9) && !this.P.R()) {
            iV = baseRequestOptions.v();
            iU = baseRequestOptions.u();
        }
        RequestBuilder<TranscodeType> requestBuilder = this.P;
        ErrorRequestCoordinator errorRequestCoordinator2 = requestCoordinator2;
        errorRequestCoordinator2.p(requestS0, requestBuilder.r0(obj, target, requestListener, errorRequestCoordinator2, requestBuilder.L, requestBuilder.z(), iV, iU, this.P, executor));
        return errorRequestCoordinator2;
    }

    private Request s0(Object obj, Target<TranscodeType> target, RequestListener<TranscodeType> requestListener, RequestCoordinator requestCoordinator, TransitionOptions<?, ? super TranscodeType> transitionOptions, Priority priority, int i8, int i9, BaseRequestOptions<?> baseRequestOptions, Executor executor) {
        RequestBuilder<TranscodeType> requestBuilder = this.O;
        if (requestBuilder == null) {
            if (this.Q == null) {
                return E0(obj, target, requestListener, baseRequestOptions, requestCoordinator, transitionOptions, priority, i8, i9, executor);
            }
            ThumbnailRequestCoordinator thumbnailRequestCoordinator = new ThumbnailRequestCoordinator(obj, requestCoordinator);
            thumbnailRequestCoordinator.o(E0(obj, target, requestListener, baseRequestOptions, thumbnailRequestCoordinator, transitionOptions, priority, i8, i9, executor), E0(obj, target, requestListener, baseRequestOptions.f().h0(this.Q.floatValue()), thumbnailRequestCoordinator, transitionOptions, u0(priority), i8, i9, executor));
            return thumbnailRequestCoordinator;
        }
        if (this.T) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        TransitionOptions<?, ? super TranscodeType> transitionOptions2 = requestBuilder.R ? transitionOptions : requestBuilder.L;
        Priority priorityZ = requestBuilder.J() ? this.O.z() : u0(priority);
        int iV = this.O.v();
        int iU = this.O.u();
        if (Util.u(i8, i9) && !this.O.R()) {
            iV = baseRequestOptions.v();
            iU = baseRequestOptions.u();
        }
        ThumbnailRequestCoordinator thumbnailRequestCoordinator2 = new ThumbnailRequestCoordinator(obj, requestCoordinator);
        Request requestE0 = E0(obj, target, requestListener, baseRequestOptions, thumbnailRequestCoordinator2, transitionOptions, priority, i8, i9, executor);
        this.T = true;
        RequestBuilder<TranscodeType> requestBuilder2 = this.O;
        Request requestR0 = requestBuilder2.r0(obj, target, requestListener, thumbnailRequestCoordinator2, transitionOptions2, priorityZ, iV, iU, requestBuilder2, executor);
        this.T = false;
        thumbnailRequestCoordinator2.o(requestE0, requestR0);
        return thumbnailRequestCoordinator2;
    }

    private Priority u0(Priority priority) {
        int i8 = a.f3251b[priority.ordinal()];
        if (i8 == 1) {
            return Priority.NORMAL;
        }
        if (i8 == 2) {
            return Priority.HIGH;
        }
        if (i8 == 3 || i8 == 4) {
            return Priority.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + z());
    }

    @SuppressLint({"CheckResult"})
    private void v0(List<RequestListener<Object>> list) {
        Iterator<RequestListener<Object>> it = list.iterator();
        while (it.hasNext()) {
            o0((RequestListener) it.next());
        }
    }

    private <Y extends Target<TranscodeType>> Y x0(Y y8, RequestListener<TranscodeType> requestListener, BaseRequestOptions<?> baseRequestOptions, Executor executor) {
        Preconditions.d(y8);
        if (!this.S) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        Request requestQ0 = q0(y8, requestListener, baseRequestOptions, executor);
        Request requestI = y8.i();
        if (requestQ0.d(requestI) && !A0(baseRequestOptions, requestI)) {
            if (!((Request) Preconditions.d(requestI)).isRunning()) {
                requestI.h();
            }
            return y8;
        }
        this.H.l(y8);
        y8.c(requestQ0);
        this.H.v(y8, requestQ0);
        return y8;
    }

    public RequestBuilder<TranscodeType> B0(Object obj) {
        return D0(obj);
    }

    public RequestBuilder<TranscodeType> C0(String str) {
        return D0(str);
    }

    public RequestBuilder<TranscodeType> o0(RequestListener<TranscodeType> requestListener) {
        if (H()) {
            return clone().o0(requestListener);
        }
        if (requestListener != null) {
            if (this.N == null) {
                this.N = new ArrayList();
            }
            this.N.add(requestListener);
        }
        return e0();
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    /* renamed from: p0, reason: merged with bridge method [inline-methods] */
    public RequestBuilder<TranscodeType> c(BaseRequestOptions<?> baseRequestOptions) {
        Preconditions.d(baseRequestOptions);
        return (RequestBuilder) super.c(baseRequestOptions);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    /* renamed from: t0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public RequestBuilder<TranscodeType> f() {
        RequestBuilder<TranscodeType> requestBuilder = (RequestBuilder) super.f();
        requestBuilder.L = requestBuilder.L.clone();
        if (requestBuilder.N != null) {
            requestBuilder.N = new ArrayList(requestBuilder.N);
        }
        RequestBuilder<TranscodeType> requestBuilder2 = requestBuilder.O;
        if (requestBuilder2 != null) {
            requestBuilder.O = requestBuilder2.clone();
        }
        RequestBuilder<TranscodeType> requestBuilder3 = requestBuilder.P;
        if (requestBuilder3 != null) {
            requestBuilder.P = requestBuilder3.clone();
        }
        return requestBuilder;
    }

    public <Y extends Target<TranscodeType>> Y w0(Y y8) {
        return (Y) y0(y8, null, Executors.b());
    }

    <Y extends Target<TranscodeType>> Y y0(Y y8, RequestListener<TranscodeType> requestListener, Executor executor) {
        return (Y) x0(y8, requestListener, this, executor);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.bumptech.glide.request.target.ViewTarget<android.widget.ImageView, TranscodeType> z0(android.widget.ImageView r4) {
        /*
            r3 = this;
            com.bumptech.glide.util.Util.b()
            com.bumptech.glide.util.Preconditions.d(r4)
            boolean r0 = r3.Q()
            if (r0 != 0) goto L43
            boolean r0 = r3.O()
            if (r0 == 0) goto L43
            android.widget.ImageView$ScaleType r0 = r4.getScaleType()
            if (r0 == 0) goto L43
            int[] r0 = com.bumptech.glide.RequestBuilder.a.f3250a
            android.widget.ImageView$ScaleType r1 = r4.getScaleType()
            int r1 = r1.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L3a;
                case 2: goto L31;
                case 3: goto L28;
                case 4: goto L28;
                case 5: goto L28;
                case 6: goto L31;
                default: goto L27;
            }
        L27:
            goto L43
        L28:
            com.bumptech.glide.request.BaseRequestOptions r0 = r3.f()
            com.bumptech.glide.request.BaseRequestOptions r0 = r0.W()
            goto L44
        L31:
            com.bumptech.glide.request.BaseRequestOptions r0 = r3.f()
            com.bumptech.glide.request.BaseRequestOptions r0 = r0.V()
            goto L44
        L3a:
            com.bumptech.glide.request.BaseRequestOptions r0 = r3.f()
            com.bumptech.glide.request.BaseRequestOptions r0 = r0.T()
            goto L44
        L43:
            r0 = r3
        L44:
            com.bumptech.glide.GlideContext r1 = r3.K
            java.lang.Class<TranscodeType> r2 = r3.I
            com.bumptech.glide.request.target.ViewTarget r4 = r1.a(r4, r2)
            r1 = 0
            java.util.concurrent.Executor r2 = com.bumptech.glide.util.Executors.b()
            com.bumptech.glide.request.target.Target r4 = r3.x0(r4, r1, r0, r2)
            com.bumptech.glide.request.target.ViewTarget r4 = (com.bumptech.glide.request.target.ViewTarget) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.RequestBuilder.z0(android.widget.ImageView):com.bumptech.glide.request.target.ViewTarget");
    }
}

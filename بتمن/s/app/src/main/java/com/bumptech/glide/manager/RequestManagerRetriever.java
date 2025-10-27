package com.bumptech.glide.manager;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.app.FragmentManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.Glide;
import com.bumptech.glide.GlideBuilder;
import com.bumptech.glide.GlideExperiments;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.resource.bitmap.HardwareConfigState;
import com.bumptech.glide.util.Util;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class RequestManagerRetriever implements Handler.Callback {

    /* renamed from: p, reason: collision with root package name */
    private static final RequestManagerFactory f4056p = new a();

    /* renamed from: g, reason: collision with root package name */
    private volatile RequestManager f4057g;

    /* renamed from: j, reason: collision with root package name */
    private final Handler f4060j;

    /* renamed from: k, reason: collision with root package name */
    private final RequestManagerFactory f4061k;

    /* renamed from: o, reason: collision with root package name */
    private final h f4065o;

    /* renamed from: h, reason: collision with root package name */
    final Map<FragmentManager, RequestManagerFragment> f4058h = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    final Map<androidx.fragment.app.FragmentManager, SupportRequestManagerFragment> f4059i = new HashMap();

    /* renamed from: l, reason: collision with root package name */
    private final m.a<View, Fragment> f4062l = new m.a<>();

    /* renamed from: m, reason: collision with root package name */
    private final m.a<View, android.app.Fragment> f4063m = new m.a<>();

    /* renamed from: n, reason: collision with root package name */
    private final Bundle f4064n = new Bundle();

    public interface RequestManagerFactory {
        RequestManager a(Glide glide, Lifecycle lifecycle, RequestManagerTreeNode requestManagerTreeNode, Context context);
    }

    class a implements RequestManagerFactory {
        a() {
        }

        @Override // com.bumptech.glide.manager.RequestManagerRetriever.RequestManagerFactory
        public RequestManager a(Glide glide, Lifecycle lifecycle, RequestManagerTreeNode requestManagerTreeNode, Context context) {
            return new RequestManager(glide, lifecycle, requestManagerTreeNode, context);
        }
    }

    public RequestManagerRetriever(RequestManagerFactory requestManagerFactory, GlideExperiments glideExperiments) {
        this.f4061k = requestManagerFactory == null ? f4056p : requestManagerFactory;
        this.f4060j = new Handler(Looper.getMainLooper(), this);
        this.f4065o = b(glideExperiments);
    }

    @TargetApi(17)
    private static void a(Activity activity) {
        if (Build.VERSION.SDK_INT >= 17 && activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    private static h b(GlideExperiments glideExperiments) {
        return (HardwareConfigState.f3922h && HardwareConfigState.f3921g) ? glideExperiments.a(GlideBuilder.WaitForFramesAfterTrimMemory.class) ? new f() : new g() : new d();
    }

    private static Activity c(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    @Deprecated
    private RequestManager d(Context context, FragmentManager fragmentManager, android.app.Fragment fragment, boolean z8) {
        RequestManagerFragment requestManagerFragmentJ = j(fragmentManager, fragment);
        RequestManager requestManagerE = requestManagerFragmentJ.e();
        if (requestManagerE == null) {
            requestManagerE = this.f4061k.a(Glide.c(context), requestManagerFragmentJ.c(), requestManagerFragmentJ.f(), context);
            if (z8) {
                requestManagerE.onStart();
            }
            requestManagerFragmentJ.k(requestManagerE);
        }
        return requestManagerE;
    }

    private RequestManager h(Context context) {
        if (this.f4057g == null) {
            synchronized (this) {
                if (this.f4057g == null) {
                    this.f4057g = this.f4061k.a(Glide.c(context.getApplicationContext()), new b(), new e(), context.getApplicationContext());
                }
            }
        }
        return this.f4057g;
    }

    private RequestManagerFragment j(FragmentManager fragmentManager, android.app.Fragment fragment) {
        RequestManagerFragment requestManagerFragment = (RequestManagerFragment) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (requestManagerFragment != null) {
            return requestManagerFragment;
        }
        RequestManagerFragment requestManagerFragment2 = this.f4058h.get(fragmentManager);
        if (requestManagerFragment2 != null) {
            return requestManagerFragment2;
        }
        RequestManagerFragment requestManagerFragment3 = new RequestManagerFragment();
        requestManagerFragment3.j(fragment);
        this.f4058h.put(fragmentManager, requestManagerFragment3);
        fragmentManager.beginTransaction().add(requestManagerFragment3, "com.bumptech.glide.manager").commitAllowingStateLoss();
        this.f4060j.obtainMessage(1, fragmentManager).sendToTarget();
        return requestManagerFragment3;
    }

    private SupportRequestManagerFragment l(androidx.fragment.app.FragmentManager fragmentManager, Fragment fragment) {
        SupportRequestManagerFragment supportRequestManagerFragment = (SupportRequestManagerFragment) fragmentManager.i0("com.bumptech.glide.manager");
        if (supportRequestManagerFragment != null) {
            return supportRequestManagerFragment;
        }
        SupportRequestManagerFragment supportRequestManagerFragment2 = this.f4059i.get(fragmentManager);
        if (supportRequestManagerFragment2 != null) {
            return supportRequestManagerFragment2;
        }
        SupportRequestManagerFragment supportRequestManagerFragment3 = new SupportRequestManagerFragment();
        supportRequestManagerFragment3.g2(fragment);
        this.f4059i.put(fragmentManager, supportRequestManagerFragment3);
        fragmentManager.m().d(supportRequestManagerFragment3, "com.bumptech.glide.manager").g();
        this.f4060j.obtainMessage(2, fragmentManager).sendToTarget();
        return supportRequestManagerFragment3;
    }

    private static boolean m(Context context) {
        Activity activityC = c(context);
        return activityC == null || !activityC.isFinishing();
    }

    private RequestManager n(Context context, androidx.fragment.app.FragmentManager fragmentManager, Fragment fragment, boolean z8) {
        SupportRequestManagerFragment supportRequestManagerFragmentL = l(fragmentManager, fragment);
        RequestManager requestManagerA2 = supportRequestManagerFragmentL.a2();
        if (requestManagerA2 == null) {
            requestManagerA2 = this.f4061k.a(Glide.c(context), supportRequestManagerFragmentL.Y1(), supportRequestManagerFragmentL.b2(), context);
            if (z8) {
                requestManagerA2.onStart();
            }
            supportRequestManagerFragmentL.h2(requestManagerA2);
        }
        return requestManagerA2;
    }

    public RequestManager e(Activity activity) {
        if (Util.r()) {
            return f(activity.getApplicationContext());
        }
        if (activity instanceof androidx.fragment.app.d) {
            return g((androidx.fragment.app.d) activity);
        }
        a(activity);
        this.f4065o.a(activity);
        return d(activity, activity.getFragmentManager(), null, m(activity));
    }

    public RequestManager f(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (Util.s() && !(context instanceof Application)) {
            if (context instanceof androidx.fragment.app.d) {
                return g((androidx.fragment.app.d) context);
            }
            if (context instanceof Activity) {
                return e((Activity) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return f(contextWrapper.getBaseContext());
                }
            }
        }
        return h(context);
    }

    public RequestManager g(androidx.fragment.app.d dVar) {
        if (Util.r()) {
            return f(dVar.getApplicationContext());
        }
        a(dVar);
        this.f4065o.a(dVar);
        return n(dVar, dVar.o(), null, m(dVar));
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Object obj;
        Map map;
        Object obj2;
        int i8 = message.what;
        Object objRemove = null;
        boolean z8 = true;
        if (i8 == 1) {
            obj = (FragmentManager) message.obj;
            map = this.f4058h;
        } else {
            if (i8 != 2) {
                z8 = false;
                obj2 = null;
                if (z8 && objRemove == null && Log.isLoggable("RMRetriever", 5)) {
                    Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
                }
                return z8;
            }
            obj = (androidx.fragment.app.FragmentManager) message.obj;
            map = this.f4059i;
        }
        Object obj3 = obj;
        objRemove = map.remove(obj);
        obj2 = obj3;
        if (z8) {
            Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
        }
        return z8;
    }

    @Deprecated
    RequestManagerFragment i(Activity activity) {
        return j(activity.getFragmentManager(), null);
    }

    SupportRequestManagerFragment k(androidx.fragment.app.FragmentManager fragmentManager) {
        return l(fragmentManager, null);
    }
}

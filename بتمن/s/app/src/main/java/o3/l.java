package o3;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Log;
import com.pushpole.sdk.Constants;
import com.pushpole.sdk.PushPole;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import t3.h;
import t3.n;

/* loaded from: classes.dex */
public final class l implements n3.a {

    /* renamed from: a, reason: collision with root package name */
    Context f15381a;

    /* renamed from: b, reason: collision with root package name */
    MediaPlayer f15382b;

    public class a extends AsyncTask implements MediaPlayer.OnPreparedListener {

        /* renamed from: g, reason: collision with root package name */
        private String f15383g;

        /* renamed from: h, reason: collision with root package name */
        private int f15384h;

        /* renamed from: i, reason: collision with root package name */
        private Notification f15385i;

        /* renamed from: o3.l$a$a, reason: collision with other inner class name */
        final class RunnableC0185a implements Runnable {
            RunnableC0185a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    MediaPlayer mediaPlayer = l.this.f15382b;
                    if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
                        return;
                    }
                    l.this.f15382b.stop();
                } catch (Exception e8) {
                    com.pushpole.sdk.internal.log.f.t("Error in stopping media player of notification's sound", e8);
                }
            }
        }

        public a() {
        }

        @Override // android.os.AsyncTask
        protected final Object doInBackground(Object[] objArr) {
            this.f15383g = (String) objArr[0];
            this.f15384h = ((Integer) objArr[1]).intValue();
            this.f15385i = (Notification) objArr[2];
            String str = this.f15383g;
            MediaPlayer mediaPlayer = l.this.f15382b;
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
            l.this.f15382b = new MediaPlayer();
            try {
                l.this.f15382b.setAudioStreamType(5);
                l.this.f15382b.setDataSource(str);
                l.this.f15382b.prepareAsync();
                l.this.f15382b.setOnPreparedListener(this);
                return null;
            } catch (Exception e8) {
                com.pushpole.sdk.internal.log.f.q("Error in setting notification's sound url", e8);
                return null;
            }
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public final void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
            NotificationManager notificationManager = (NotificationManager) l.this.f15381a.getSystemService("notification");
            int ringerMode = ((AudioManager) l.this.f15381a.getSystemService("audio")).getRingerMode();
            if (ringerMode != 2 && ringerMode == 1) {
                this.f15385i.defaults |= 2;
            } else if (ringerMode == 2 && ringerMode != 1 && ringerMode == 0) {
                notificationManager.notify(this.f15384h, this.f15385i);
                return;
            }
            mediaPlayer.start();
            notificationManager.notify(this.f15384h, this.f15385i);
            new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0185a(), 4000L);
        }
    }

    public l(Context context) {
        this.f15381a = context;
    }

    @Override // n3.a
    public final void a(t3.h hVar) {
        if (h.a.NOTIFICATION.equals(hVar.c()) || Constants.a("\u0087FC").equals(hVar.c())) {
            t3.n nVar = (t3.n) hVar;
            if (!nVar.f16584c || t3.o.d(this.f15381a)) {
                if (!nVar.h() || nVar.f(this.f15381a)) {
                    String str = nVar.f16563m;
                    if (str != null) {
                        DisplayMetrics displayMetrics = this.f15381a.getResources().getDisplayMetrics();
                        int i8 = displayMetrics.densityDpi;
                        String strConcat = str.substring(0, str.lastIndexOf(".")).concat(i8 <= 160 ? "-m" : i8 <= 240 ? "-h" : i8 <= 320 ? "-xh" : (i8 <= 480 || i8 > 480) ? "-xxh" : "").concat(str.substring(str.lastIndexOf(".")));
                        com.pushpole.sdk.internal.log.f.g("Notification Icon url for this device ", new com.pushpole.sdk.internal.log.c("density", String.valueOf(displayMetrics.densityDpi), "Icon url", strConcat));
                        nVar.f16563m = strConcat;
                    }
                    boolean zG = y3.b.e(this.f15381a).g(Constants.a("\u0081\u0082\u0087|yr\u0082yy"), false);
                    boolean z8 = nVar.f16574x;
                    if (z8 && nVar.f16555e != null && (!zG || nVar.B)) {
                        try {
                            b(nVar);
                        } catch (z3.a unused) {
                            s3.c.d();
                            s3.c.f(this.f15381a, nVar);
                            g4.j jVar = new g4.j();
                            jVar.put(Constants.a("\u0080x\u0086\u0086tzxr|w"), nVar.f16446a);
                            jVar.put(Constants.a("|\u0080tzxr\u0085x\u0087\u0085\u008c"), "true");
                            com.pushpole.sdk.internal.log.f.q("First attempt at loading notification failed, scheduling task", new Object[0]);
                            b4.e.e(this.f15381a).h(b4.a.class, jVar, null);
                        }
                    } else if (zG && z8 && nVar.f16555e != null) {
                        b4.a.b(this.f15381a, nVar.f16446a, 3);
                    }
                    Intent intent = new Intent(Constants.a("v\u0082A\u0085\u0082\u0081t\u0086{A\u0083\u0088\u0086{xAeXVX\\iX"));
                    intent.setPackage(this.f15381a.getPackageName());
                    g4.j jVar2 = nVar.f16573w;
                    if (jVar2 != null) {
                        com.pushpole.sdk.internal.log.f.l("Invoking custom message handler", new com.pushpole.sdk.internal.log.c("Custom Message", jVar2.i().toString()));
                        intent.putExtra("json", g4.k.a(nVar.f16573w));
                    }
                    g4.j jVar3 = new g4.j();
                    jVar3.put("title", nVar.f16555e);
                    jVar3.put("content", nVar.f16556f);
                    jVar3.put("bigTitle", nVar.f16557g);
                    jVar3.put("bigContent", nVar.f16558h);
                    jVar3.put("summary", nVar.f16559i);
                    jVar3.put("imageUrl", nVar.f16562l);
                    jVar3.put("iconUrl", nVar.f16563m);
                    jVar3.put("ticker", nVar.f16571u);
                    intent.putExtra("messageContent", g4.k.a(jVar3));
                    this.f15381a.startService(intent);
                    if (PushPole.f10764c != null) {
                        ArrayList arrayList = new ArrayList();
                        List<n.a> list = nVar.f16569s;
                        if (list != null) {
                            for (n.a aVar : list) {
                                arrayList.add(new k3.c(aVar.f16578b, aVar.f16581e));
                            }
                        }
                        g4.j jVar4 = nVar.f16573w;
                        String string = jVar4 != null ? jVar4.i().toString() : null;
                        PushPole.f10764c.e(new k3.d(nVar.f16555e, nVar.f16556f, nVar.f16557g, nVar.f16558h, nVar.f16559i, nVar.f16562l, nVar.f16563m, string, arrayList));
                        if (nVar.f16573w != null) {
                            try {
                                PushPole.f10764c.a(new JSONObject(string));
                            } catch (JSONException e8) {
                                Log.e("PushPole", "Failed to convert custom content to JSONObject.\n".concat(String.valueOf(string)), e8);
                                com.pushpole.sdk.internal.log.f.s("Custom content exists, but failed to get it's Json object.", new com.pushpole.sdk.internal.log.c("Cause", e8.getMessage()));
                            }
                        }
                    }
                }
            }
        }
    }

    public final void b(t3.n nVar) throws z3.a {
        y3.c cVarE = y3.c.e(this.f15381a);
        cVarE.f();
        if (!cVarE.h(nVar.f16446a)) {
            cVarE.b(nVar.f16446a, h.a.NOTIFICATION.f16547v);
        } else if (!nVar.h() && !nVar.C) {
            com.pushpole.sdk.internal.log.f.h("Ignoring duplicate notification with MessageID = " + nVar.f16446a, new Object[0]);
            return;
        }
        int iA = g4.b.a();
        Notification notificationA = g4.g.b(this.f15381a, nVar, iA).a();
        if (g4.o.b(nVar.f16572v)) {
            new a().execute(nVar.f16572v, Integer.valueOf(iA), notificationA);
        } else {
            ((NotificationManager) this.f15381a.getSystemService("notification")).notify(iA, notificationA);
        }
        if (nVar.f16570t) {
            g4.n.a(this.f15381a);
        }
        if (androidx.core.app.m.b(this.f15381a).a()) {
            b4.a.b(this.f15381a, nVar.f16446a, 1);
        } else {
            b4.a.b(this.f15381a, nVar.f16446a, 4);
        }
    }
}

package com.pushpole.sdk.fcm;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import v3.a;

/* loaded from: classes.dex */
public class FcmService extends FirebaseMessagingService {

    /* renamed from: m, reason: collision with root package name */
    private a f10862m = new a(this);

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void f() {
        this.f10862m.a();
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void g(RemoteMessage remoteMessage) {
        this.f10862m.d(remoteMessage);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void h(String str) {
        this.f10862m.e(str);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void i(String str) {
        this.f10862m.b(str);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void j(String str, Exception exc) {
        this.f10862m.c(str, exc);
    }
}

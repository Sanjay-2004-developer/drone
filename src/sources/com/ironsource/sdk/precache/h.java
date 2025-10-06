package com.ironsource.sdk.precache;

import android.os.Handler;
import android.os.Message;
import com.ironsource.sdk.utils.IronSourceStorageUtils;

/* loaded from: classes3.dex */
class h implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final Handler f11931a;

    /* renamed from: b, reason: collision with root package name */
    private final b f11932b;

    h(b bVar, Handler handler) {
        this.f11932b = bVar;
        this.f11931a = handler;
    }

    Message a() {
        return new Message();
    }

    f a(b bVar, String str, long j2) {
        return new f(bVar, str, j2);
    }

    String a(String str) {
        return IronSourceStorageUtils.makeDir(str);
    }

    @Override // java.lang.Runnable
    public void run() {
        int b2;
        com.ironsource.sdk.fileSystem.d dVar = new com.ironsource.sdk.fileSystem.d(this.f11932b.b().getParent(), this.f11932b.b().getName());
        Message a2 = a();
        a2.obj = dVar;
        String a3 = a(dVar.getParent());
        if (a3 == null) {
            b2 = 1020;
        } else {
            c call = a(new b(dVar, this.f11932b.e(), this.f11932b.a(), this.f11932b.c(), this.f11932b.d()), a3, 3L).call();
            b2 = call.b() == 200 ? 1016 : call.b();
        }
        a2.what = b2;
        this.f11931a.sendMessage(a2);
    }
}

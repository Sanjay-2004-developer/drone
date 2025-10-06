package com.bytedance.sdk.component.g.a;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.x;

/* compiled from: HandlerPool.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final d<b> f3950a;

    /* renamed from: b, reason: collision with root package name */
    private Handler f3951b;

    private a() {
        this.f3950a = d.a(2);
    }

    public static a a() {
        return C0127a.f3966a;
    }

    /* compiled from: HandlerPool.java */
    /* renamed from: com.bytedance.sdk.component.g.a.a$a, reason: collision with other inner class name */
    private static class C0127a {

        /* renamed from: a, reason: collision with root package name */
        private static final a f3966a = new a();
    }

    public Handler b() {
        if (this.f3951b == null) {
            synchronized (a.class) {
                if (this.f3951b == null) {
                    this.f3951b = a("csj_io_handler");
                }
            }
        }
        return this.f3951b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final Handler handler, final Handler handler2) {
        if (Build.VERSION.SDK_INT >= 23) {
            if (handler.getLooper().getQueue().isIdle()) {
                handler.removeCallbacksAndMessages(null);
                handler.getLooper().quit();
            } else {
                handler2.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.g.a.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        a.this.a(handler, handler2);
                    }
                }, 1000L);
            }
        }
    }

    public x a(x.a aVar, final String str) {
        b a2 = this.f3950a.a();
        if (a2 != null) {
            a2.a(aVar);
            a2.post(new Runnable() { // from class: com.bytedance.sdk.component.g.a.a.2
                @Override // java.lang.Runnable
                public void run() {
                    Thread.currentThread().setName(str);
                }
            });
            return a2;
        }
        return b(aVar, str);
    }

    public x a(String str) {
        return a((x.a) null, str);
    }

    private b b(x.a aVar, String str) {
        HandlerThread handlerThread = new HandlerThread(str);
        handlerThread.start();
        return new b(handlerThread, aVar);
    }

    public boolean a(x xVar) {
        if (!(xVar instanceof b)) {
            return false;
        }
        b bVar = (b) xVar;
        if (this.f3950a.a((d<b>) bVar)) {
            return true;
        }
        bVar.b();
        return true;
    }
}

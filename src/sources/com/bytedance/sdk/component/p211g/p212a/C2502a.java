package com.bytedance.sdk.component.p211g.p212a;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.HandlerC2540x;

/* compiled from: HandlerPool.java */
/* renamed from: com.bytedance.sdk.component.g.a.a */
/* loaded from: classes2.dex */
public class C2502a {

    /* renamed from: a */
    private final C2505d<HandlerC2503b> f8648a;

    /* renamed from: b */
    private Handler f8649b;

    private C2502a() {
        this.f8648a = C2505d.m13379a(2);
    }

    /* renamed from: a */
    public static C2502a m13358a() {
        return a.f8664a;
    }

    /* compiled from: HandlerPool.java */
    /* renamed from: com.bytedance.sdk.component.g.a.a$a */
    private static class a {

        /* renamed from: a */
        private static final C2502a f8664a = new C2502a();
    }

    /* renamed from: b */
    public Handler m13365b() {
        if (this.f8649b == null) {
            synchronized (C2502a.class) {
                if (this.f8649b == null) {
                    this.f8649b = m13363a("csj_io_handler");
                }
            }
        }
        return this.f8649b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13359a(final Handler handler, final Handler handler2) {
        if (Build.VERSION.SDK_INT >= 23) {
            if (handler.getLooper().getQueue().isIdle()) {
                handler.removeCallbacksAndMessages(null);
                handler.getLooper().quit();
            } else {
                handler2.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.g.a.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C2502a.this.m13359a(handler, handler2);
                    }
                }, 1000L);
            }
        }
    }

    /* renamed from: a */
    public HandlerC2540x m13362a(HandlerC2540x.a aVar, final String str) {
        HandlerC2503b m13380a = this.f8648a.m13380a();
        if (m13380a != null) {
            m13380a.m13377a(aVar);
            m13380a.post(new Runnable() { // from class: com.bytedance.sdk.component.g.a.a.2
                @Override // java.lang.Runnable
                public void run() {
                    Thread.currentThread().setName(str);
                }
            });
            return m13380a;
        }
        return m13361b(aVar, str);
    }

    /* renamed from: a */
    public HandlerC2540x m13363a(String str) {
        return m13362a((HandlerC2540x.a) null, str);
    }

    /* renamed from: b */
    private HandlerC2503b m13361b(HandlerC2540x.a aVar, String str) {
        HandlerThread handlerThread = new HandlerThread(str);
        handlerThread.start();
        return new HandlerC2503b(handlerThread, aVar);
    }

    /* renamed from: a */
    public boolean m13364a(HandlerC2540x handlerC2540x) {
        if (!(handlerC2540x instanceof HandlerC2503b)) {
            return false;
        }
        HandlerC2503b handlerC2503b = (HandlerC2503b) handlerC2540x;
        if (this.f8648a.m13381a((C2505d<HandlerC2503b>) handlerC2503b)) {
            return true;
        }
        handlerC2503b.m13378b();
        return true;
    }
}

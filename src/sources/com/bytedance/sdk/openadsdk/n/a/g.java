package com.bytedance.sdk.openadsdk.n.a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.bytedance.sdk.component.utils.l;

/* compiled from: PAGTimerManager.java */
/* loaded from: classes2.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static a f7627a;

    /* renamed from: b, reason: collision with root package name */
    private static HandlerThread f7628b;

    public static void a() {
    }

    public static void a(b bVar) {
        if (bVar == null) {
            return;
        }
        b();
        a aVar = f7627a;
        if (aVar != null) {
            aVar.a(bVar);
        }
    }

    public static void b(b bVar) {
        if (bVar == null || f7627a == null) {
            return;
        }
        try {
            int intValue = bVar.k().intValue();
            if (f7627a.hasMessages(intValue)) {
                f7627a.removeMessages(intValue);
            }
        } catch (Exception unused) {
        }
    }

    public static void b() {
        if (f7627a != null) {
            return;
        }
        try {
            HandlerThread handlerThread = f7628b;
            if (handlerThread == null || !handlerThread.isAlive()) {
                synchronized (g.class) {
                    HandlerThread handlerThread2 = f7628b;
                    if (handlerThread2 == null || !handlerThread2.isAlive()) {
                        HandlerThread handlerThread3 = new HandlerThread("csj_MRC");
                        f7628b = handlerThread3;
                        handlerThread3.start();
                        f7627a = new a(f7628b.getLooper());
                    }
                }
            }
        } catch (Throwable th) {
            l.e("MRC", th.getMessage());
        }
    }

    /* compiled from: PAGTimerManager.java */
    private static class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            b bVar = (b) message.obj;
            if (bVar == null) {
                return;
            }
            int b2 = bVar.b();
            if (b2 == 1) {
                bVar.g();
            } else if (b2 == 2) {
                bVar.h();
            } else {
                e.b(bVar.k());
                return;
            }
            if (bVar.i()) {
                e.b(bVar.k());
            } else if (bVar.l()) {
                a(bVar);
            }
        }

        public void a(b bVar) {
            if (bVar == null) {
                return;
            }
            int intValue = bVar.k().intValue();
            if (hasMessages(intValue)) {
                return;
            }
            Message obtain = Message.obtain();
            obtain.what = intValue;
            obtain.obj = bVar;
            sendMessageDelayed(obtain, bVar.f());
        }
    }
}

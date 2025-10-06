package com.bytedance.sdk.openadsdk.p278n.p279a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.bytedance.sdk.component.utils.C2528l;

/* compiled from: PAGTimerManager.java */
/* renamed from: com.bytedance.sdk.openadsdk.n.a.g */
/* loaded from: classes2.dex */
public class C3153g {

    /* renamed from: a */
    private static a f12995a;

    /* renamed from: b */
    private static HandlerThread f12996b;

    /* renamed from: a */
    public static void m18183a() {
    }

    /* renamed from: a */
    public static void m18184a(AbstractC3148b abstractC3148b) {
        if (abstractC3148b == null) {
            return;
        }
        m18185b();
        a aVar = f12995a;
        if (aVar != null) {
            aVar.m18187a(abstractC3148b);
        }
    }

    /* renamed from: b */
    public static void m18186b(AbstractC3148b abstractC3148b) {
        if (abstractC3148b == null || f12995a == null) {
            return;
        }
        try {
            int intValue = abstractC3148b.m18166k().intValue();
            if (f12995a.hasMessages(intValue)) {
                f12995a.removeMessages(intValue);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    public static void m18185b() {
        if (f12995a != null) {
            return;
        }
        try {
            HandlerThread handlerThread = f12996b;
            if (handlerThread == null || !handlerThread.isAlive()) {
                synchronized (C3153g.class) {
                    HandlerThread handlerThread2 = f12996b;
                    if (handlerThread2 == null || !handlerThread2.isAlive()) {
                        HandlerThread handlerThread3 = new HandlerThread("csj_MRC");
                        f12996b = handlerThread3;
                        handlerThread3.start();
                        f12995a = new a(f12996b.getLooper());
                    }
                }
            }
        } catch (Throwable th) {
            C2528l.m13490e("MRC", th.getMessage());
        }
    }

    /* compiled from: PAGTimerManager.java */
    /* renamed from: com.bytedance.sdk.openadsdk.n.a.g$a */
    private static class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            AbstractC3148b abstractC3148b = (AbstractC3148b) message.obj;
            if (abstractC3148b == null) {
                return;
            }
            int m18156b = abstractC3148b.m18156b();
            if (m18156b == 1) {
                abstractC3148b.m18162g();
            } else if (m18156b == 2) {
                abstractC3148b.m18163h();
            } else {
                C3151e.m18179b(abstractC3148b.m18166k());
                return;
            }
            if (abstractC3148b.m18164i()) {
                C3151e.m18179b(abstractC3148b.m18166k());
            } else if (abstractC3148b.mo18167l()) {
                m18187a(abstractC3148b);
            }
        }

        /* renamed from: a */
        public void m18187a(AbstractC3148b abstractC3148b) {
            if (abstractC3148b == null) {
                return;
            }
            int intValue = abstractC3148b.m18166k().intValue();
            if (hasMessages(intValue)) {
                return;
            }
            Message obtain = Message.obtain();
            obtain.what = intValue;
            obtain.obj = abstractC3148b;
            sendMessageDelayed(obtain, abstractC3148b.mo18161f());
        }
    }
}

package com.bytedance.sdk.component;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: TTQueuedWork.java */
/* renamed from: com.bytedance.sdk.component.c */
/* loaded from: classes2.dex */
public class C2347c {

    /* renamed from: b */
    private static volatile Handler f8031b;

    /* renamed from: a */
    private static final Object f8030a = new Object();

    /* renamed from: c */
    private static final LinkedList<Runnable> f8032c = new LinkedList<>();

    /* renamed from: d */
    private static Object f8033d = new Object();

    /* renamed from: a */
    public static void m12472a(Runnable runnable, boolean z) {
        Handler m12473b = m12473b();
        synchronized (f8030a) {
            f8032c.add(runnable);
            if (z) {
                m12473b.sendEmptyMessageDelayed(1, 100L);
            } else {
                m12473b.sendEmptyMessage(1);
            }
        }
    }

    /* renamed from: b */
    private static Handler m12473b() {
        Handler handler;
        if (f8031b == null) {
            synchronized (f8030a) {
                if (f8031b == null) {
                    HandlerThread handlerThread = new HandlerThread("queued-work-looper", -2);
                    handlerThread.start();
                    f8031b = new a(handlerThread.getLooper());
                }
                handler = f8031b;
            }
            return handler;
        }
        return f8031b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m12474c() {
        LinkedList linkedList;
        synchronized (f8033d) {
            synchronized (f8030a) {
                LinkedList<Runnable> linkedList2 = f8032c;
                linkedList = (LinkedList) linkedList2.clone();
                linkedList2.clear();
                m12473b().removeMessages(1);
            }
            if (linkedList.size() > 0) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            }
        }
    }

    /* compiled from: TTQueuedWork.java */
    /* renamed from: com.bytedance.sdk.component.c$a */
    private static class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                C2347c.m12474c();
            }
        }
    }
}

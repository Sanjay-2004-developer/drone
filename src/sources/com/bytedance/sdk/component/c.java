package com.bytedance.sdk.component;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: TTQueuedWork.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: b, reason: collision with root package name */
    private static volatile Handler f3389b;

    /* renamed from: a, reason: collision with root package name */
    private static final Object f3388a = new Object();

    /* renamed from: c, reason: collision with root package name */
    private static final LinkedList<Runnable> f3390c = new LinkedList<>();

    /* renamed from: d, reason: collision with root package name */
    private static Object f3391d = new Object();

    public static void a(Runnable runnable, boolean z) {
        Handler b2 = b();
        synchronized (f3388a) {
            f3390c.add(runnable);
            if (z) {
                b2.sendEmptyMessageDelayed(1, 100L);
            } else {
                b2.sendEmptyMessage(1);
            }
        }
    }

    private static Handler b() {
        Handler handler;
        if (f3389b == null) {
            synchronized (f3388a) {
                if (f3389b == null) {
                    HandlerThread handlerThread = new HandlerThread("queued-work-looper", -2);
                    handlerThread.start();
                    f3389b = new a(handlerThread.getLooper());
                }
                handler = f3389b;
            }
            return handler;
        }
        return f3389b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c() {
        LinkedList linkedList;
        synchronized (f3391d) {
            synchronized (f3388a) {
                LinkedList<Runnable> linkedList2 = f3390c;
                linkedList = (LinkedList) linkedList2.clone();
                linkedList2.clear();
                b().removeMessages(1);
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
    private static class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                c.c();
            }
        }
    }
}

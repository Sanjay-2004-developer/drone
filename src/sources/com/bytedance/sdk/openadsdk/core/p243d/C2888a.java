package com.bytedance.sdk.openadsdk.core.p243d;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.settings.InterfaceC2994e;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

/* compiled from: FrequentCallController.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.d.a */
/* loaded from: classes2.dex */
public class C2888a {

    /* renamed from: a */
    private static volatile C2888a f10951a;

    /* renamed from: b */
    private static volatile boolean f10952b;

    /* renamed from: c */
    private static volatile long f10953c;

    /* renamed from: e */
    private Handler f10955e;

    /* renamed from: d */
    private final Queue<a> f10954d = new LinkedList();

    /* renamed from: f */
    private final InterfaceC2994e f10956f = C2985o.m16727d();

    private C2888a() {
    }

    /* renamed from: a */
    public static C2888a m15612a() {
        if (f10951a == null) {
            synchronized (C2888a.class) {
                if (f10951a == null) {
                    f10951a = new C2888a();
                }
            }
        }
        return f10951a;
    }

    /* renamed from: b */
    private synchronized boolean m15617b(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        int mo16923x = this.f10956f.mo16923x();
        long mo16921w = this.f10956f.mo16921w();
        if (this.f10954d.size() > 0 && this.f10954d.size() >= mo16923x) {
            long abs = Math.abs(currentTimeMillis - this.f10954d.peek().f10958a);
            if (abs <= mo16921w) {
                m15616b(mo16921w - abs);
                return true;
            }
            this.f10954d.poll();
            this.f10954d.offer(new a(currentTimeMillis, str));
        } else {
            this.f10954d.offer(new a(currentTimeMillis, str));
        }
        return false;
    }

    /* renamed from: a */
    public synchronized boolean m15618a(String str) {
        if (m15617b(str)) {
            m15615a(true);
            m15613a(f10953c);
        } else {
            m15615a(false);
        }
        return f10952b;
    }

    /* renamed from: a */
    private synchronized void m15613a(long j2) {
        if (this.f10955e == null) {
            this.f10955e = new Handler(Looper.getMainLooper());
        }
        this.f10955e.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.d.a.1
            @Override // java.lang.Runnable
            public void run() {
                C2888a.this.m15615a(false);
            }
        }, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m15615a(boolean z) {
        f10952b = z;
    }

    /* renamed from: b */
    public synchronized boolean m15619b() {
        return f10952b;
    }

    /* renamed from: b */
    private synchronized void m15616b(long j2) {
        f10953c = j2;
    }

    /* renamed from: c */
    public synchronized String m15620c() {
        String str;
        HashMap hashMap = new HashMap();
        for (a aVar : this.f10954d) {
            if (hashMap.containsKey(aVar.f10959b)) {
                hashMap.put(aVar.f10959b, Integer.valueOf(((Integer) hashMap.get(aVar.f10959b)).intValue() + 1));
            } else {
                hashMap.put(aVar.f10959b, 1);
            }
        }
        str = "";
        int i2 = Integer.MIN_VALUE;
        for (String str2 : hashMap.keySet()) {
            int intValue = ((Integer) hashMap.get(str2)).intValue();
            if (i2 < intValue) {
                str = str2;
                i2 = intValue;
            }
        }
        return str;
    }

    /* compiled from: FrequentCallController.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.d.a$a */
    private static class a {

        /* renamed from: a */
        private final long f10958a;

        /* renamed from: b */
        private final String f10959b;

        private a(long j2, String str) {
            this.f10958a = j2;
            this.f10959b = str;
        }
    }
}

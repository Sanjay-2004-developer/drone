package com.bytedance.sdk.openadsdk.core.d;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.settings.e;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

/* compiled from: FrequentCallController.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile a f5997a;

    /* renamed from: b, reason: collision with root package name */
    private static volatile boolean f5998b;

    /* renamed from: c, reason: collision with root package name */
    private static volatile long f5999c;

    /* renamed from: e, reason: collision with root package name */
    private Handler f6001e;

    /* renamed from: d, reason: collision with root package name */
    private final Queue<C0139a> f6000d = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    private final e f6002f = o.d();

    private a() {
    }

    public static a a() {
        if (f5997a == null) {
            synchronized (a.class) {
                if (f5997a == null) {
                    f5997a = new a();
                }
            }
        }
        return f5997a;
    }

    private synchronized boolean b(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        int x = this.f6002f.x();
        long w = this.f6002f.w();
        if (this.f6000d.size() > 0 && this.f6000d.size() >= x) {
            long abs = Math.abs(currentTimeMillis - this.f6000d.peek().f6004a);
            if (abs <= w) {
                b(w - abs);
                return true;
            }
            this.f6000d.poll();
            this.f6000d.offer(new C0139a(currentTimeMillis, str));
        } else {
            this.f6000d.offer(new C0139a(currentTimeMillis, str));
        }
        return false;
    }

    public synchronized boolean a(String str) {
        if (b(str)) {
            a(true);
            a(f5999c);
        } else {
            a(false);
        }
        return f5998b;
    }

    private synchronized void a(long j2) {
        if (this.f6001e == null) {
            this.f6001e = new Handler(Looper.getMainLooper());
        }
        this.f6001e.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.d.a.1
            @Override // java.lang.Runnable
            public void run() {
                a.this.a(false);
            }
        }, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(boolean z) {
        f5998b = z;
    }

    public synchronized boolean b() {
        return f5998b;
    }

    private synchronized void b(long j2) {
        f5999c = j2;
    }

    public synchronized String c() {
        String str;
        HashMap hashMap = new HashMap();
        for (C0139a c0139a : this.f6000d) {
            if (hashMap.containsKey(c0139a.f6005b)) {
                hashMap.put(c0139a.f6005b, Integer.valueOf(((Integer) hashMap.get(c0139a.f6005b)).intValue() + 1));
            } else {
                hashMap.put(c0139a.f6005b, 1);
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
    /* renamed from: com.bytedance.sdk.openadsdk.core.d.a$a, reason: collision with other inner class name */
    private static class C0139a {

        /* renamed from: a, reason: collision with root package name */
        private final long f6004a;

        /* renamed from: b, reason: collision with root package name */
        private final String f6005b;

        private C0139a(long j2, String str) {
            this.f6004a = j2;
            this.f6005b = str;
        }
    }
}

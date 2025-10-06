package com.bytedance.sdk.component.p189e.p190a.p191a.p194b;

import com.bytedance.sdk.component.p189e.p190a.p199c.C2455a;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2457c;
import com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a;
import com.bytedance.sdk.component.p189e.p190a.p200d.p202b.C2463a;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: EventMemoryCacheManager.java */
/* renamed from: com.bytedance.sdk.component.e.a.a.b.d */
/* loaded from: classes2.dex */
public abstract class AbstractC2435d<T extends InterfaceC2459a> {

    /* renamed from: a */
    private C2463a f8308a;

    /* renamed from: b */
    private Queue<T> f8309b = new ConcurrentLinkedQueue();

    /* renamed from: c */
    private Queue<String> f8310c;

    /* renamed from: d */
    private String f8311d;

    public AbstractC2435d(C2463a c2463a, Queue<String> queue, String str) {
        this.f8308a = c2463a;
        this.f8310c = queue;
        this.f8311d = str;
    }

    /* renamed from: a */
    public void m12850a(T t) {
        Queue<T> queue = this.f8309b;
        if (queue == null || t == null) {
            return;
        }
        queue.offer(t);
    }

    /* renamed from: a */
    public synchronized List<InterfaceC2459a> m12848a(int i2, int i3) {
        if (!m12851b(i2, i3)) {
            return null;
        }
        ArrayList arrayList = new ArrayList(this.f8308a.m13102a());
        do {
            T poll = this.f8309b.poll();
            if (poll == null) {
                break;
            }
            arrayList.add(poll);
        } while (arrayList.size() != this.f8308a.m13103b());
        return arrayList;
    }

    /* renamed from: a */
    public synchronized void m12849a(int i2, List<T> list) {
        if (i2 == -1 || i2 == 200 || i2 == 509) {
            C2457c.m13041a(this.f8311d + " memory size：" + this.f8309b.size());
        } else {
            this.f8309b.addAll(list);
        }
    }

    /* renamed from: b */
    public synchronized boolean m12851b(int i2, int i3) {
        int size = this.f8309b.size();
        int m13102a = this.f8308a.m13102a();
        C2457c.m13041a(this.f8311d + " size:" + size + " cacheCount:" + m13102a + " message:" + i2);
        if (i2 != 2 && i2 != 1) {
            return size >= m13102a;
        }
        if (C2455a.m13027c()) {
            return size >= 1;
        }
        return size >= m13102a;
    }
}

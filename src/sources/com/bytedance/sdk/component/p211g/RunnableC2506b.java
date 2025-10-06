package com.bytedance.sdk.component.p211g;

import android.os.SystemClock;
import com.bytedance.sdk.component.utils.C2528l;

/* compiled from: DelegateRunnable.java */
/* renamed from: com.bytedance.sdk.component.g.b */
/* loaded from: classes2.dex */
class RunnableC2506b implements Comparable, Runnable {

    /* renamed from: a */
    private AbstractRunnableC2513h f8668a;

    /* renamed from: b */
    private C2501a f8669b;

    /* renamed from: c */
    private long f8670c;

    /* renamed from: d */
    private Thread f8671d = null;

    public RunnableC2506b(AbstractRunnableC2513h abstractRunnableC2513h, C2501a c2501a) {
        this.f8670c = 0L;
        this.f8668a = abstractRunnableC2513h;
        this.f8669b = c2501a;
        this.f8670c = SystemClock.uptimeMillis();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00b3, code lost:
    
        if (r0.equals("ad") == false) goto L20;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.p211g.RunnableC2506b.run():void");
    }

    /* renamed from: a */
    private void m13382a(String str, String str2, long j2) {
        C2528l.m13490e("DelegateRunnable", "pool is " + str + "  name is " + str2 + "is timeout,cost " + j2);
    }

    /* renamed from: a */
    public AbstractRunnableC2513h m13383a() {
        return this.f8668a;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (obj instanceof RunnableC2506b) {
            return this.f8668a.compareTo(((RunnableC2506b) obj).m13383a());
        }
        return 0;
    }

    public int hashCode() {
        return this.f8668a.hashCode();
    }

    public boolean equals(Object obj) {
        AbstractRunnableC2513h abstractRunnableC2513h;
        return (obj instanceof RunnableC2506b) && (abstractRunnableC2513h = this.f8668a) != null && abstractRunnableC2513h.equals(((RunnableC2506b) obj).m13383a());
    }
}

package com.bytedance.sdk.component.g;

import android.os.SystemClock;
import com.bytedance.sdk.component.utils.l;

/* compiled from: DelegateRunnable.java */
/* loaded from: classes2.dex */
class b implements Comparable, Runnable {

    /* renamed from: a, reason: collision with root package name */
    private h f3970a;

    /* renamed from: b, reason: collision with root package name */
    private a f3971b;

    /* renamed from: c, reason: collision with root package name */
    private long f3972c;

    /* renamed from: d, reason: collision with root package name */
    private Thread f3973d = null;

    public b(h hVar, a aVar) {
        this.f3972c = 0L;
        this.f3970a = hVar;
        this.f3971b = aVar;
        this.f3972c = SystemClock.uptimeMillis();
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.g.b.run():void");
    }

    private void a(String str, String str2, long j2) {
        l.e("DelegateRunnable", "pool is " + str + "  name is " + str2 + "is timeout,cost " + j2);
    }

    public h a() {
        return this.f3970a;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (obj instanceof b) {
            return this.f3970a.compareTo(((b) obj).a());
        }
        return 0;
    }

    public int hashCode() {
        return this.f3970a.hashCode();
    }

    public boolean equals(Object obj) {
        h hVar;
        return (obj instanceof b) && (hVar = this.f3970a) != null && hVar.equals(((b) obj).a());
    }
}

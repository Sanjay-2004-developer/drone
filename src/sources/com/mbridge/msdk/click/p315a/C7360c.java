package com.mbridge.msdk.click.p315a;

import com.mbridge.msdk.foundation.same.p339a.InterfaceC7607c;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* compiled from: WaitRetryLruMemoryCache.java */
/* renamed from: com.mbridge.msdk.click.a.c */
/* loaded from: classes3.dex */
public final class C7360c implements InterfaceC7607c<String, C7359b> {

    /* renamed from: a */
    private final LinkedHashMap<String, C7359b> f19180a;

    /* renamed from: b */
    private final int f19181b;

    /* renamed from: c */
    private int f19182c;

    public C7360c(int i2) {
        if (i2 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f19181b = i2;
        this.f19180a = new LinkedHashMap<>(0, 0.75f, true);
    }

    @Override // com.mbridge.msdk.foundation.same.p339a.InterfaceC7607c
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final C7359b mo24527b(String str) {
        if (str == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            C7359b c7359b = this.f19180a.get(str);
            if (c7359b != null) {
                return c7359b;
            }
            return null;
        }
    }

    @Override // com.mbridge.msdk.foundation.same.p339a.InterfaceC7607c
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final boolean mo24526a(String str, C7359b c7359b) {
        if (str == null || c7359b == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.f19182c++;
            if (this.f19180a.put(str, c7359b) != null) {
                this.f19182c--;
            }
        }
        m24523a(this.f19181b);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006b, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m24523a(int r3) {
        /*
            r2 = this;
        L0:
            monitor-enter(r2)
            int r0 = r2.f19182c     // Catch: java.lang.Throwable -> L6c
            if (r0 < 0) goto L4d
            java.util.LinkedHashMap<java.lang.String, com.mbridge.msdk.click.a.b> r0 = r2.f19180a     // Catch: java.lang.Throwable -> L6c
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L6c
            if (r0 == 0) goto L11
            int r0 = r2.f19182c     // Catch: java.lang.Throwable -> L6c
            if (r0 != 0) goto L4d
        L11:
            int r0 = r2.f19182c     // Catch: java.lang.Throwable -> L6c
            if (r0 <= r3) goto L4b
            java.util.LinkedHashMap<java.lang.String, com.mbridge.msdk.click.a.b> r0 = r2.f19180a     // Catch: java.lang.Throwable -> L6c
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L6c
            if (r0 == 0) goto L1e
            goto L4b
        L1e:
            java.util.LinkedHashMap<java.lang.String, com.mbridge.msdk.click.a.b> r0 = r2.f19180a     // Catch: java.lang.Throwable -> L6c
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L6c
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L6c
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L6c
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L6c
            if (r0 != 0) goto L32
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L6c
            goto L4c
        L32:
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L6c
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L6c
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L6c
            com.mbridge.msdk.click.a.b r0 = (com.mbridge.msdk.click.p315a.C7359b) r0     // Catch: java.lang.Throwable -> L6c
            java.util.LinkedHashMap<java.lang.String, com.mbridge.msdk.click.a.b> r0 = r2.f19180a     // Catch: java.lang.Throwable -> L49
            r0.remove(r1)     // Catch: java.lang.Throwable -> L49
            int r0 = r2.f19182c     // Catch: java.lang.Throwable -> L49
            int r0 = r0 + (-1)
            r2.f19182c = r0     // Catch: java.lang.Throwable -> L49
        L49:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L6c
            goto L0
        L4b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L6c
        L4c:
            return
        L4d:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L6c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6c
            r0.<init>()     // Catch: java.lang.Throwable -> L6c
            java.lang.Class r1 = r2.getClass()     // Catch: java.lang.Throwable -> L6c
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L6c
            r0.append(r1)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r1 = ".sizeOf() is reporting inconsistent results!"
            r0.append(r1)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L6c
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L6c
            throw r3     // Catch: java.lang.Throwable -> L6c
        L6c:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L6c
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.p315a.C7360c.m24523a(int):void");
    }

    @Override // com.mbridge.msdk.foundation.same.p339a.InterfaceC7607c
    /* renamed from: b, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final void mo24525a(String str) {
        if (str == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            if (this.f19180a.remove(str) != null) {
                this.f19182c--;
            }
        }
    }

    @Override // com.mbridge.msdk.foundation.same.p339a.InterfaceC7607c
    /* renamed from: a */
    public final Collection<String> mo24524a() {
        HashSet hashSet;
        synchronized (this) {
            hashSet = new HashSet(this.f19180a.keySet());
        }
        return hashSet;
    }

    @Override // com.mbridge.msdk.foundation.same.p339a.InterfaceC7607c
    /* renamed from: b */
    public final void mo24528b() {
        m24523a(-1);
    }

    public final synchronized String toString() {
        return String.format("LruCache[maxSize=%d]", Integer.valueOf(this.f19181b));
    }
}

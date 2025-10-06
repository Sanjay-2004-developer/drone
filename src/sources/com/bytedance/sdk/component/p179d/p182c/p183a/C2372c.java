package com.bytedance.sdk.component.p179d.p182c.p183a;

import com.ironsource.sdk.constants.C7198a;
import java.lang.ref.SoftReference;
import java.util.LinkedHashMap;

/* compiled from: SoftLruCache.java */
/* renamed from: com.bytedance.sdk.component.d.c.a.c */
/* loaded from: classes2.dex */
public class C2372c<K, V> {

    /* renamed from: a */
    private final LinkedHashMap<K, SoftReference<V>> f8116a;

    /* renamed from: b */
    private int f8117b;

    /* renamed from: c */
    private int f8118c;

    /* renamed from: d */
    private int f8119d;

    /* renamed from: e */
    private int f8120e;

    /* renamed from: f */
    private int f8121f;

    /* renamed from: g */
    private int f8122g;

    /* renamed from: h */
    private int f8123h;

    /* renamed from: a */
    protected void m12586a(boolean z, K k2, V v, V v2) {
    }

    /* renamed from: b */
    protected int mo12579b(K k2, V v) {
        return 1;
    }

    /* renamed from: b */
    protected V m12587b(K k2) {
        return null;
    }

    public C2372c(int i2) {
        if (i2 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f8118c = i2;
        this.f8116a = new LinkedHashMap<>(0, 0.75f, true);
    }

    /* renamed from: a */
    public final V m12583a(K k2) {
        V v;
        if (k2 == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            SoftReference<V> softReference = this.f8116a.get(k2);
            if (softReference != null) {
                v = softReference.get();
                if (v != null) {
                    this.f8122g++;
                    return v;
                }
                this.f8116a.remove(k2);
            } else {
                v = null;
            }
            this.f8123h++;
            V m12587b = m12587b(k2);
            if (m12587b == null) {
                return null;
            }
            synchronized (this) {
                this.f8120e++;
                SoftReference<V> put = this.f8116a.put(k2, new SoftReference<>(m12587b));
                if (put != null) {
                    v = put.get();
                }
                if (v != null) {
                    this.f8116a.put(k2, put);
                } else {
                    this.f8117b += m12582c(k2, m12587b);
                }
            }
            if (v != null) {
                m12586a(false, k2, m12587b, v);
                return v;
            }
            m12585a(this.f8118c);
            return m12587b;
        }
    }

    /* renamed from: a */
    public final V m12584a(K k2, V v) {
        V v2;
        if (k2 == null || v == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.f8119d++;
            this.f8117b += m12582c(k2, v);
            SoftReference<V> put = this.f8116a.put(k2, new SoftReference<>(v));
            if (put != null) {
                v2 = put.get();
                if (v2 != null) {
                    this.f8117b -= m12582c(k2, v2);
                }
            } else {
                v2 = null;
            }
        }
        if (v2 != null) {
            m12586a(false, k2, v2, v);
        }
        m12585a(this.f8118c);
        return v2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0058, code lost:
    
        android.util.Log.e("LruCache", "oom maybe occured, clear cache. size= " + r5.f8117b + ", maxSize: " + r6);
        r5.f8117b = 0;
        r5.f8116a.clear();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0081, code lost:
    
        return;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m12585a(int r6) {
        /*
            r5 = this;
        L0:
            monitor-enter(r5)
            int r0 = r5.f8117b     // Catch: java.lang.Throwable -> L82
            if (r0 < 0) goto L58
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r0 = r5.f8116a     // Catch: java.lang.Throwable -> L82
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L12
            int r0 = r5.f8117b     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L12
            goto L58
        L12:
            int r0 = r5.f8117b     // Catch: java.lang.Throwable -> L82
            if (r0 > r6) goto L18
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L82
            goto L81
        L18:
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r0 = r5.f8116a     // Catch: java.lang.Throwable -> L82
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L82
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L82
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L82
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L82
            if (r0 != 0) goto L2c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L82
            goto L81
        L2c:
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L82
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L82
            java.lang.ref.SoftReference r0 = (java.lang.ref.SoftReference) r0     // Catch: java.lang.Throwable -> L82
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r2 = r5.f8116a     // Catch: java.lang.Throwable -> L82
            r2.remove(r1)     // Catch: java.lang.Throwable -> L82
            r2 = 0
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L82
            int r3 = r5.f8117b     // Catch: java.lang.Throwable -> L82
            int r4 = r5.m12582c(r1, r0)     // Catch: java.lang.Throwable -> L82
            int r3 = r3 - r4
            r5.f8117b = r3     // Catch: java.lang.Throwable -> L82
            goto L4d
        L4c:
            r0 = r2
        L4d:
            int r3 = r5.f8121f     // Catch: java.lang.Throwable -> L82
            r4 = 1
            int r3 = r3 + r4
            r5.f8121f = r3     // Catch: java.lang.Throwable -> L82
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L82
            r5.m12586a(r4, r1, r0, r2)
            goto L0
        L58:
            java.lang.String r0 = "LruCache"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L82
            r1.<init>()     // Catch: java.lang.Throwable -> L82
            java.lang.String r2 = "oom maybe occured, clear cache. size= "
            r1.append(r2)     // Catch: java.lang.Throwable -> L82
            int r2 = r5.f8117b     // Catch: java.lang.Throwable -> L82
            r1.append(r2)     // Catch: java.lang.Throwable -> L82
            java.lang.String r2 = ", maxSize: "
            r1.append(r2)     // Catch: java.lang.Throwable -> L82
            r1.append(r6)     // Catch: java.lang.Throwable -> L82
            java.lang.String r6 = r1.toString()     // Catch: java.lang.Throwable -> L82
            android.util.Log.e(r0, r6)     // Catch: java.lang.Throwable -> L82
            r6 = 0
            r5.f8117b = r6     // Catch: java.lang.Throwable -> L82
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r6 = r5.f8116a     // Catch: java.lang.Throwable -> L82
            r6.clear()     // Catch: java.lang.Throwable -> L82
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L82
        L81:
            return
        L82:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L82
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.p179d.p182c.p183a.C2372c.m12585a(int):void");
    }

    /* renamed from: c */
    private int m12582c(K k2, V v) {
        int mo12579b = mo12579b(k2, v);
        if (mo12579b >= 0) {
            return mo12579b;
        }
        throw new IllegalStateException("Negative size: " + k2 + C7198a.i.f17663b + v);
    }

    public final synchronized String toString() {
        int i2;
        int i3;
        i2 = this.f8122g;
        i3 = this.f8123h + i2;
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f8118c), Integer.valueOf(this.f8122g), Integer.valueOf(this.f8123h), Integer.valueOf(i3 != 0 ? (i2 * 100) / i3 : 0));
    }
}

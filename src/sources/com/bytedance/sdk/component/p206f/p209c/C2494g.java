package com.bytedance.sdk.component.p206f.p209c;

import android.content.Context;
import java.util.HashMap;

/* compiled from: TncInstanceManager.java */
/* renamed from: com.bytedance.sdk.component.f.c.g */
/* loaded from: classes2.dex */
public class C2494g {

    /* renamed from: a */
    private static volatile C2494g f8632a;

    /* renamed from: b */
    private static HashMap<Integer, C2492e> f8633b;

    /* renamed from: c */
    private static HashMap<Integer, C2488a> f8634c;

    private C2494g() {
        f8633b = new HashMap<>();
        f8634c = new HashMap<>();
    }

    /* renamed from: a */
    public static synchronized C2494g m13334a() {
        C2494g c2494g;
        synchronized (C2494g.class) {
            if (f8632a == null) {
                synchronized (C2494g.class) {
                    if (f8632a == null) {
                        f8632a = new C2494g();
                    }
                }
            }
            c2494g = f8632a;
        }
        return c2494g;
    }

    /* renamed from: a */
    public C2492e m13336a(int i2) {
        C2492e c2492e = f8633b.get(Integer.valueOf(i2));
        if (c2492e != null) {
            return c2492e;
        }
        C2492e c2492e2 = new C2492e(i2);
        f8633b.put(Integer.valueOf(i2), c2492e2);
        return c2492e2;
    }

    /* renamed from: a */
    public C2488a m13335a(int i2, Context context) {
        C2488a c2488a = f8634c.get(Integer.valueOf(i2));
        if (c2488a != null) {
            return c2488a;
        }
        C2488a c2488a2 = new C2488a(context, i2);
        f8634c.put(Integer.valueOf(i2), c2488a2);
        return c2488a2;
    }
}

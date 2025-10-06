package com.bytedance.sdk.component.f.c;

import android.content.Context;
import java.util.HashMap;

/* compiled from: TncInstanceManager.java */
/* loaded from: classes2.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static volatile g f3934a;

    /* renamed from: b, reason: collision with root package name */
    private static HashMap<Integer, e> f3935b;

    /* renamed from: c, reason: collision with root package name */
    private static HashMap<Integer, a> f3936c;

    private g() {
        f3935b = new HashMap<>();
        f3936c = new HashMap<>();
    }

    public static synchronized g a() {
        g gVar;
        synchronized (g.class) {
            if (f3934a == null) {
                synchronized (g.class) {
                    if (f3934a == null) {
                        f3934a = new g();
                    }
                }
            }
            gVar = f3934a;
        }
        return gVar;
    }

    public e a(int i2) {
        e eVar = f3935b.get(Integer.valueOf(i2));
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e(i2);
        f3935b.put(Integer.valueOf(i2), eVar2);
        return eVar2;
    }

    public a a(int i2, Context context) {
        a aVar = f3936c.get(Integer.valueOf(i2));
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a(context, i2);
        f3936c.put(Integer.valueOf(i2), aVar2);
        return aVar2;
    }
}

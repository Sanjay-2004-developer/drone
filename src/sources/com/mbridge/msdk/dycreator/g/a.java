package com.mbridge.msdk.dycreator.g;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: BaseAbstractSubject.java */
/* loaded from: classes3.dex */
public abstract class a extends com.mbridge.msdk.dycreator.c.a {

    /* renamed from: b, reason: collision with root package name */
    private List<Object> f12978b = new ArrayList();

    /* renamed from: a, reason: collision with root package name */
    protected ConcurrentHashMap<Integer, Object> f12977a = new ConcurrentHashMap<>();

    public final synchronized void a(Object obj, int i2) {
        if (obj != null) {
            ConcurrentHashMap<Integer, Object> concurrentHashMap = this.f12977a;
            if (concurrentHashMap != null && !concurrentHashMap.containsValue(obj)) {
                this.f12977a.put(Integer.valueOf(i2), obj);
            }
        }
    }

    public final synchronized void a() {
        this.f12977a.clear();
    }
}

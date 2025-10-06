package com.mbridge.msdk.dycreator.p326g;

import com.mbridge.msdk.dycreator.p321c.C7440a;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: BaseAbstractSubject.java */
/* renamed from: com.mbridge.msdk.dycreator.g.a */
/* loaded from: classes3.dex */
public abstract class AbstractC7451a extends C7440a {

    /* renamed from: b */
    private List<Object> f19786b = new ArrayList();

    /* renamed from: a */
    protected ConcurrentHashMap<Integer, Object> f19785a = new ConcurrentHashMap<>();

    /* renamed from: a */
    public final synchronized void m24770a(Object obj, int i2) {
        if (obj != null) {
            ConcurrentHashMap<Integer, Object> concurrentHashMap = this.f19785a;
            if (concurrentHashMap != null && !concurrentHashMap.containsValue(obj)) {
                this.f19785a.put(Integer.valueOf(i2), obj);
            }
        }
    }

    /* renamed from: a */
    public final synchronized void m24769a() {
        this.f19785a.clear();
    }
}

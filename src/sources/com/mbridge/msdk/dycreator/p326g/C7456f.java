package com.mbridge.msdk.dycreator.p326g;

import java.util.Map;

/* compiled from: EffectSubject.java */
/* renamed from: com.mbridge.msdk.dycreator.g.f */
/* loaded from: classes3.dex */
public final class C7456f extends AbstractC7451a {
    /* renamed from: a */
    public final void m24773a(Object obj) {
        InterfaceC7455e interfaceC7455e;
        if (this.f19785a == null || this.f19785a.size() <= 0) {
            return;
        }
        for (Map.Entry<Integer, Object> entry : this.f19785a.entrySet()) {
            if (entry != null) {
                try {
                    if (entry.getValue() != null && (interfaceC7455e = (InterfaceC7455e) entry.getValue()) != null) {
                        interfaceC7455e.mo24727a(obj);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }
}

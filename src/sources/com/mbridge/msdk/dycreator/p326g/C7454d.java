package com.mbridge.msdk.dycreator.p326g;

import java.util.Map;

/* compiled from: ConcreteSubject.java */
/* renamed from: com.mbridge.msdk.dycreator.g.d */
/* loaded from: classes3.dex */
public final class C7454d extends AbstractC7451a {
    /* renamed from: a */
    public final void m24772a(Object obj) {
        InterfaceC7459i interfaceC7459i;
        try {
            synchronized (this) {
                if (this.f19785a != null && this.f19785a.size() > 0) {
                    for (Map.Entry<Integer, Object> entry : this.f19785a.entrySet()) {
                        if (entry != null && (entry.getValue() instanceof InterfaceC7459i) && (interfaceC7459i = (InterfaceC7459i) entry.getValue()) != null) {
                            interfaceC7459i.mo24728a(obj);
                        }
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}

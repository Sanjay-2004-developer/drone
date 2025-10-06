package com.mbridge.msdk.dycreator.p326g;

import java.util.Map;

/* compiled from: ClickSubject.java */
/* renamed from: com.mbridge.msdk.dycreator.g.c */
/* loaded from: classes3.dex */
public final class C7453c extends AbstractC7451a {
    /* renamed from: a */
    public final void m24771a(Object obj) {
        InterfaceC7452b interfaceC7452b;
        if (this.f19785a == null || this.f19785a.size() <= 0) {
            return;
        }
        for (Map.Entry<Integer, Object> entry : this.f19785a.entrySet()) {
            if (entry != null) {
                try {
                    if (entry.getValue() != null && (interfaceC7452b = (InterfaceC7452b) entry.getValue()) != null) {
                        interfaceC7452b.mo24729a(obj);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }
}

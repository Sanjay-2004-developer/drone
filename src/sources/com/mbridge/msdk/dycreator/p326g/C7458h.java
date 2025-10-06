package com.mbridge.msdk.dycreator.p326g;

import java.util.Map;

/* compiled from: ReportSubject.java */
/* renamed from: com.mbridge.msdk.dycreator.g.h */
/* loaded from: classes3.dex */
public final class C7458h extends AbstractC7451a {
    /* renamed from: a */
    public final void m24774a(Object obj) {
        InterfaceC7457g interfaceC7457g;
        if (this.f19785a == null || this.f19785a.size() <= 0) {
            return;
        }
        for (Map.Entry<Integer, Object> entry : this.f19785a.entrySet()) {
            if (entry != null) {
                try {
                    if (entry.getValue() != null && (interfaceC7457g = (InterfaceC7457g) entry.getValue()) != null) {
                        interfaceC7457g.mo24726a(obj);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }
}

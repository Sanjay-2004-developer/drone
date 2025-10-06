package com.mbridge.msdk.dycreator.g;

import java.util.Map;

/* compiled from: ClickSubject.java */
/* loaded from: classes3.dex */
public final class c extends a {
    public final void a(Object obj) {
        b bVar;
        if (this.f12977a == null || this.f12977a.size() <= 0) {
            return;
        }
        for (Map.Entry<Integer, Object> entry : this.f12977a.entrySet()) {
            if (entry != null) {
                try {
                    if (entry.getValue() != null && (bVar = (b) entry.getValue()) != null) {
                        bVar.a(obj);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }
}

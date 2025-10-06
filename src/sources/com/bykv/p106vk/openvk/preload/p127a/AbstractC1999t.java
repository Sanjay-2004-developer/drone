package com.bykv.p106vk.openvk.preload.p127a;

import com.bykv.p106vk.openvk.preload.p127a.p129b.p130a.C1954f;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c;
import com.bykv.p106vk.openvk.preload.p127a.p134d.EnumC1981b;
import java.io.IOException;

/* compiled from: TypeAdapter.java */
/* renamed from: com.bykv.vk.openvk.preload.a.t */
/* loaded from: classes.dex */
public abstract class AbstractC1999t<T> {
    /* renamed from: a */
    public abstract T mo10716a(C1980a c1980a) throws IOException;

    /* renamed from: a */
    public abstract void mo10717a(C1982c c1982c, T t) throws IOException;

    /* renamed from: a */
    public final AbstractC1999t<T> m10912a() {
        return new AbstractC1999t<T>() { // from class: com.bykv.vk.openvk.preload.a.t.1
            @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
            /* renamed from: a */
            public final void mo10717a(C1982c c1982c, T t) throws IOException {
                if (t == null) {
                    c1982c.mo10769e();
                } else {
                    AbstractC1999t.this.mo10717a(c1982c, t);
                }
            }

            @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
            /* renamed from: a */
            public final T mo10716a(C1980a c1980a) throws IOException {
                if (c1980a.mo10746f() == EnumC1981b.NULL) {
                    c1980a.mo10751k();
                    return null;
                }
                return (T) AbstractC1999t.this.mo10716a(c1980a);
            }
        };
    }

    /* renamed from: a */
    public final AbstractC1990k m10911a(T t) {
        try {
            C1954f c1954f = new C1954f();
            mo10717a(c1954f, t);
            if (!c1954f.f6226a.isEmpty()) {
                throw new IllegalStateException("Expected one JSON element but was " + c1954f.f6226a);
            }
            return c1954f.f6227b;
        } catch (IOException e2) {
            throw new C1991l(e2);
        }
    }
}

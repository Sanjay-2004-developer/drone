package com.bykv.p106vk.openvk.preload.p127a.p129b.p130a;

import com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t;
import com.bykv.p106vk.openvk.preload.p127a.C1985f;
import com.bykv.p106vk.openvk.preload.p127a.C1992m;
import com.bykv.p106vk.openvk.preload.p127a.InterfaceC1989j;
import com.bykv.p106vk.openvk.preload.p127a.InterfaceC1996q;
import com.bykv.p106vk.openvk.preload.p127a.InterfaceC2000u;
import com.bykv.p106vk.openvk.preload.p127a.p129b.C1975k;
import com.bykv.p106vk.openvk.preload.p127a.p133c.C1978a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c;
import java.io.IOException;

/* compiled from: TreeTypeAdapter.java */
/* renamed from: com.bykv.vk.openvk.preload.a.b.a.l */
/* loaded from: classes.dex */
public final class C1960l<T> extends AbstractC1999t<T> {

    /* renamed from: a */
    final C1985f f6259a;

    /* renamed from: b */
    private final InterfaceC1996q<T> f6260b;

    /* renamed from: c */
    private final InterfaceC1989j<T> f6261c;

    /* renamed from: d */
    private final C1978a<T> f6262d;

    /* renamed from: g */
    private AbstractC1999t<T> f6265g;

    /* renamed from: f */
    private final C1960l<T>.a f6264f = new a(this, 0);

    /* renamed from: e */
    private final InterfaceC2000u f6263e = null;

    public C1960l(InterfaceC1996q<T> interfaceC1996q, InterfaceC1989j<T> interfaceC1989j, C1985f c1985f, C1978a<T> c1978a) {
        this.f6260b = interfaceC1996q;
        this.f6261c = interfaceC1989j;
        this.f6259a = c1985f;
        this.f6262d = c1978a;
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
    /* renamed from: a */
    public final T mo10716a(C1980a c1980a) throws IOException {
        if (this.f6261c == null) {
            return m10778b().mo10716a(c1980a);
        }
        if (C1975k.m10844a(c1980a) instanceof C1992m) {
            return null;
        }
        return this.f6261c.m10906a();
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
    /* renamed from: a */
    public final void mo10717a(C1982c c1982c, T t) throws IOException {
        InterfaceC1996q<T> interfaceC1996q = this.f6260b;
        if (interfaceC1996q == null) {
            m10778b().mo10717a(c1982c, t);
        } else if (t == null) {
            c1982c.mo10769e();
        } else {
            C1975k.m10846a(interfaceC1996q.m10910a(), c1982c);
        }
    }

    /* renamed from: b */
    private AbstractC1999t<T> m10778b() {
        AbstractC1999t<T> abstractC1999t = this.f6265g;
        if (abstractC1999t != null) {
            return abstractC1999t;
        }
        AbstractC1999t<T> m10893a = this.f6259a.m10893a(this.f6263e, this.f6262d);
        this.f6265g = m10893a;
        return m10893a;
    }

    /* compiled from: TreeTypeAdapter.java */
    /* renamed from: com.bykv.vk.openvk.preload.a.b.a.l$a */
    final class a {
        private a() {
        }

        /* synthetic */ a(C1960l c1960l, byte b2) {
            this();
        }
    }
}

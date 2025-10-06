package com.bykv.p106vk.openvk.preload.p135b;

import com.bykv.p106vk.openvk.preload.p135b.AbstractC2015l;
import com.bykv.p106vk.openvk.preload.p135b.C2012i;
import java.util.List;

/* compiled from: RetryBranchInterceptor.java */
/* renamed from: com.bykv.vk.openvk.preload.b.j */
/* loaded from: classes.dex */
public abstract class AbstractC2013j<IN, OUT> extends AbstractC2015l<IN, OUT> {

    /* renamed from: h */
    private String f6551h;

    /* renamed from: a */
    protected abstract String mo10934a(IN in);

    /* renamed from: a */
    protected abstract String mo10935a(IN in, Throwable th, String str);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d
    /* renamed from: a */
    public final Object mo10913a(InterfaceC2003b<OUT> interfaceC2003b, IN in) throws Throwable {
        new C2016m(interfaceC2003b);
        this.f6551h = mo10934a((AbstractC2013j<IN, OUT>) in);
        AbstractC2015l.a aVar = this.f6553g.get(this.f6551h);
        while (aVar != null) {
            List<C2011h> list = aVar.f6554a;
            try {
                Object mo10917a = C2006c.m10926a(list, interfaceC2003b.f6547a, this).mo10917a((InterfaceC2003b) in);
                return !m10939a(list) ? mo10917a : interfaceC2003b.mo10917a((InterfaceC2003b<OUT>) mo10917a);
            } catch (C2012i.a e2) {
                Throwable cause = e2.getCause();
                new C2016m(interfaceC2003b);
                this.f6551h = mo10935a(in, cause, this.f6551h);
                aVar = this.f6553g.get(this.f6551h);
            } catch (Throwable th) {
                new C2016m(interfaceC2003b);
                this.f6551h = mo10935a(in, th, this.f6551h);
                aVar = this.f6553g.get(this.f6551h);
            }
        }
        throw new IllegalArgumentException("can not found branch，branch name is：" + this.f6551h);
    }
}

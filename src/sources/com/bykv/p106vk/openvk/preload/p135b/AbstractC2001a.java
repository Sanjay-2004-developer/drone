package com.bykv.p106vk.openvk.preload.p135b;

import com.bykv.p106vk.openvk.preload.p135b.AbstractC2015l;
import java.util.List;

/* compiled from: BranchInterceptor.java */
/* renamed from: com.bykv.vk.openvk.preload.b.a */
/* loaded from: classes.dex */
public abstract class AbstractC2001a<IN, OUT> extends AbstractC2015l<IN, OUT> {
    /* renamed from: a */
    protected abstract String mo10914a(IN in);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d
    /* renamed from: a */
    public final Object mo10913a(InterfaceC2003b<OUT> interfaceC2003b, IN in) throws Throwable {
        new C2016m(interfaceC2003b);
        String mo10914a = mo10914a((AbstractC2001a<IN, OUT>) in);
        AbstractC2015l.a aVar = this.f6553g.get(mo10914a);
        if (aVar == null) {
            throw new IllegalArgumentException("can not found branch, branch name is：".concat(String.valueOf(mo10914a)));
        }
        List<C2011h> list = aVar.f6554a;
        Object mo10917a = C2006c.m10926a(list, ((C2012i) interfaceC2003b).f6547a, this).mo10917a((InterfaceC2003b) in);
        return !m10939a(list) ? mo10917a : interfaceC2003b.mo10917a((InterfaceC2003b<OUT>) mo10917a);
    }
}

package com.bykv.vk.openvk.preload.b;

import com.bykv.vk.openvk.preload.b.i;
import com.bykv.vk.openvk.preload.b.l;
import java.util.List;

/* compiled from: RetryBranchInterceptor.java */
/* loaded from: classes.dex */
public abstract class j<IN, OUT> extends l<IN, OUT> {

    /* renamed from: h, reason: collision with root package name */
    private String f2048h;

    protected abstract String a(IN in);

    protected abstract String a(IN in, Throwable th, String str);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bykv.vk.openvk.preload.b.d
    public final Object a(b<OUT> bVar, IN in) throws Throwable {
        new m(bVar);
        this.f2048h = a((j<IN, OUT>) in);
        l.a aVar = this.f2050g.get(this.f2048h);
        while (aVar != null) {
            List<h> list = aVar.f2051a;
            try {
                Object a2 = c.a(list, bVar.f2044a, this).a((b) in);
                return !a(list) ? a2 : bVar.a((b<OUT>) a2);
            } catch (i.a e2) {
                Throwable cause = e2.getCause();
                new m(bVar);
                this.f2048h = a(in, cause, this.f2048h);
                aVar = this.f2050g.get(this.f2048h);
            } catch (Throwable th) {
                new m(bVar);
                this.f2048h = a(in, th, this.f2048h);
                aVar = this.f2050g.get(this.f2048h);
            }
        }
        throw new IllegalArgumentException("can not found branch，branch name is：" + this.f2048h);
    }
}

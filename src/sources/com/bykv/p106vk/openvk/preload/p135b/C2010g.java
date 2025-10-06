package com.bykv.p106vk.openvk.preload.p135b;

import com.bykv.p106vk.openvk.preload.geckox.C2031b;
import com.bykv.p106vk.openvk.preload.p135b.C2012i;
import com.bykv.p106vk.openvk.preload.p135b.p136a.C2002a;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* compiled from: ParallelInterceptor.java */
/* renamed from: com.bykv.vk.openvk.preload.b.g */
/* loaded from: classes.dex */
public class C2010g<T> extends AbstractC2007d<List<T>, T> {

    /* renamed from: g */
    private Executor f6534g;

    @Override // com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d
    /* renamed from: a */
    public final /* synthetic */ Object mo10913a(final InterfaceC2003b interfaceC2003b, Object obj) throws Throwable {
        List list = (List) obj;
        final CountDownLatch countDownLatch = new CountDownLatch(list.size());
        final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        final CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        for (final Object obj2 : list) {
            this.f6534g.execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.b.g.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        try {
                            copyOnWriteArrayList.add(interfaceC2003b.mo10917a((InterfaceC2003b) obj2));
                        } finally {
                            countDownLatch.countDown();
                        }
                    } catch (C2012i.a e2) {
                        Throwable cause = e2.getCause();
                        copyOnWriteArrayList2.add(cause);
                        C2010g.this.m10929b(cause);
                    } catch (Throwable th) {
                        copyOnWriteArrayList2.add(th);
                        C2010g.this.m10929b(th);
                    }
                }
            });
        }
        countDownLatch.await();
        if (copyOnWriteArrayList2.isEmpty()) {
            return copyOnWriteArrayList;
        }
        throw new C2002a(copyOnWriteArrayList2);
    }

    @Override // com.bykv.p106vk.openvk.preload.p135b.AbstractC2007d
    /* renamed from: a */
    protected final void mo10928a(Object... objArr) {
        super.mo10928a(objArr);
        if (objArr != null) {
            if (objArr.length != 1) {
                throw new IllegalArgumentException("ParallelInterceptor only need one param");
            }
            Object obj = objArr[0];
            if (!(obj instanceof Executor)) {
                throw new IllegalArgumentException("ParallelInterceptor args must be instance of Executor");
            }
            this.f6534g = (Executor) obj;
            return;
        }
        this.f6534g = C2031b.m10961a();
    }
}

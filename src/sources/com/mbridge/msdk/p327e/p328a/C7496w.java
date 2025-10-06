package com.mbridge.msdk.p327e.p328a;

import com.mbridge.msdk.p327e.p328a.AbstractC7486m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;

/* compiled from: WaitingRequestManager.java */
/* renamed from: com.mbridge.msdk.e.a.w */
/* loaded from: classes3.dex */
final class C7496w implements AbstractC7486m.a {

    /* renamed from: b */
    private final InterfaceC7490q f19951b;

    /* renamed from: d */
    private final C7475b f19953d;

    /* renamed from: e */
    private final BlockingQueue<AbstractC7486m<?>> f19954e;

    /* renamed from: a */
    private final Map<String, List<AbstractC7486m<?>>> f19950a = new HashMap();

    /* renamed from: c */
    private final C7487n f19952c = null;

    C7496w(C7475b c7475b, BlockingQueue<AbstractC7486m<?>> blockingQueue, InterfaceC7490q interfaceC7490q) {
        this.f19951b = interfaceC7490q;
        this.f19953d = c7475b;
        this.f19954e = blockingQueue;
    }

    @Override // com.mbridge.msdk.p327e.p328a.AbstractC7486m.a
    /* renamed from: a */
    public final void mo24873a(AbstractC7486m<?> abstractC7486m, C7488o<?> c7488o) {
        List<AbstractC7486m<?>> remove;
        if (c7488o.f19938b == null || c7488o.f19938b.m24797a(System.currentTimeMillis())) {
            mo24872a(abstractC7486m);
            return;
        }
        String m24859i = abstractC7486m.m24859i();
        synchronized (this) {
            remove = this.f19950a.remove(m24859i);
        }
        if (remove != null) {
            Iterator<AbstractC7486m<?>> it = remove.iterator();
            while (it.hasNext()) {
                this.f19951b.mo24829a(it.next(), c7488o);
            }
        }
    }

    @Override // com.mbridge.msdk.p327e.p328a.AbstractC7486m.a
    /* renamed from: a */
    public final synchronized void mo24872a(AbstractC7486m<?> abstractC7486m) {
        BlockingQueue<AbstractC7486m<?>> blockingQueue;
        String m24859i = abstractC7486m.m24859i();
        List<AbstractC7486m<?>> remove = this.f19950a.remove(m24859i);
        if (remove != null && !remove.isEmpty()) {
            AbstractC7486m<?> remove2 = remove.remove(0);
            this.f19950a.put(m24859i, remove);
            remove2.m24843a((AbstractC7486m.a) this);
            C7487n c7487n = this.f19952c;
            if (c7487n != null) {
                c7487n.m24878c(remove2);
            } else if (this.f19953d != null && (blockingQueue = this.f19954e) != null) {
                try {
                    blockingQueue.put(remove2);
                } catch (InterruptedException e2) {
                    C7495v.m24890c("Couldn't add request to queue. %s", e2.toString());
                    Thread.currentThread().interrupt();
                    this.f19953d.m24825a();
                }
            }
        }
    }

    /* renamed from: b */
    final synchronized boolean m24892b(AbstractC7486m<?> abstractC7486m) {
        String m24859i = abstractC7486m.m24859i();
        if (this.f19950a.containsKey(m24859i)) {
            List<AbstractC7486m<?>> list = this.f19950a.get(m24859i);
            if (list == null) {
                list = new ArrayList<>();
            }
            list.add(abstractC7486m);
            this.f19950a.put(m24859i, list);
            return true;
        }
        this.f19950a.put(m24859i, null);
        abstractC7486m.m24843a((AbstractC7486m.a) this);
        return false;
    }
}

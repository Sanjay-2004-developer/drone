package com.mbridge.msdk.e.a;

import com.mbridge.msdk.e.a.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;

/* compiled from: WaitingRequestManager.java */
/* loaded from: classes3.dex */
final class w implements m.a {

    /* renamed from: b, reason: collision with root package name */
    private final q f13142b;

    /* renamed from: d, reason: collision with root package name */
    private final b f13144d;

    /* renamed from: e, reason: collision with root package name */
    private final BlockingQueue<m<?>> f13145e;

    /* renamed from: a, reason: collision with root package name */
    private final Map<String, List<m<?>>> f13141a = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final n f13143c = null;

    w(b bVar, BlockingQueue<m<?>> blockingQueue, q qVar) {
        this.f13142b = qVar;
        this.f13144d = bVar;
        this.f13145e = blockingQueue;
    }

    @Override // com.mbridge.msdk.e.a.m.a
    public final void a(m<?> mVar, o<?> oVar) {
        List<m<?>> remove;
        if (oVar.f13129b == null || oVar.f13129b.a(System.currentTimeMillis())) {
            a(mVar);
            return;
        }
        String i2 = mVar.i();
        synchronized (this) {
            remove = this.f13141a.remove(i2);
        }
        if (remove != null) {
            Iterator<m<?>> it = remove.iterator();
            while (it.hasNext()) {
                this.f13142b.a(it.next(), oVar);
            }
        }
    }

    @Override // com.mbridge.msdk.e.a.m.a
    public final synchronized void a(m<?> mVar) {
        BlockingQueue<m<?>> blockingQueue;
        String i2 = mVar.i();
        List<m<?>> remove = this.f13141a.remove(i2);
        if (remove != null && !remove.isEmpty()) {
            m<?> remove2 = remove.remove(0);
            this.f13141a.put(i2, remove);
            remove2.a((m.a) this);
            n nVar = this.f13143c;
            if (nVar != null) {
                nVar.c(remove2);
            } else if (this.f13144d != null && (blockingQueue = this.f13145e) != null) {
                try {
                    blockingQueue.put(remove2);
                } catch (InterruptedException e2) {
                    v.c("Couldn't add request to queue. %s", e2.toString());
                    Thread.currentThread().interrupt();
                    this.f13144d.a();
                }
            }
        }
    }

    final synchronized boolean b(m<?> mVar) {
        String i2 = mVar.i();
        if (this.f13141a.containsKey(i2)) {
            List<m<?>> list = this.f13141a.get(i2);
            if (list == null) {
                list = new ArrayList<>();
            }
            list.add(mVar);
            this.f13141a.put(i2, list);
            return true;
        }
        this.f13141a.put(i2, null);
        mVar.a((m.a) this);
        return false;
    }
}

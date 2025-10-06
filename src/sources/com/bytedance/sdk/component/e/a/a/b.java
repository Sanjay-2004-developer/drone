package com.bytedance.sdk.component.e.a.a;

import android.text.TextUtils;
import com.bytedance.sdk.component.e.a.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: CacheManager.java */
/* loaded from: classes2.dex */
public class b extends a {

    /* renamed from: a, reason: collision with root package name */
    private final d f3649a;

    /* renamed from: b, reason: collision with root package name */
    private final c f3650b;

    /* renamed from: c, reason: collision with root package name */
    private final Queue<String> f3651c;

    public b() {
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        this.f3651c = concurrentLinkedQueue;
        this.f3649a = new f(concurrentLinkedQueue);
        this.f3650b = new c();
    }

    @Override // com.bytedance.sdk.component.e.a.a.d
    public synchronized void a(com.bytedance.sdk.component.e.a.d.a aVar, int i2) {
        d dVar;
        if (i2 != 5) {
            if (i.g().p().a(i.g().f()) && (dVar = this.f3649a) != null && aVar != null) {
                dVar.a(aVar, i2);
            }
        }
        c cVar = this.f3650b;
        if (cVar != null && aVar != null) {
            cVar.a(aVar, i2);
        }
    }

    @Override // com.bytedance.sdk.component.e.a.a.d
    public synchronized void a(int i2, List<com.bytedance.sdk.component.e.a.d.a> list) {
        Iterator<com.bytedance.sdk.component.e.a.d.a> it = list.iterator();
        while (it.hasNext()) {
            this.f3651c.remove(it.next().c());
        }
        d dVar = this.f3649a;
        if (dVar != null) {
            dVar.a(i2, list);
        }
        c cVar = this.f3650b;
        if (cVar != null) {
            cVar.a(i2, list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.component.e.a.a.d
    public synchronized List<com.bytedance.sdk.component.e.a.d.a> a(int i2, int i3, List<String> list) {
        List<com.bytedance.sdk.component.e.a.d.a> b2;
        boolean z;
        List<com.bytedance.sdk.component.e.a.d.a> a2 = this.f3649a.a(i2, i3, list);
        if (a2 != 0 && a2.size() != 0) {
            com.bytedance.sdk.component.e.a.c.c.a("memory get " + a2.size());
            if ((i2 == 1 || i2 == 2) && (b2 = this.f3650b.b((com.bytedance.sdk.component.e.a.d.a) a2.get(0), a2.size())) != null && b2.size() != 0) {
                com.bytedance.sdk.component.e.a.c.c.a("db get " + b2.size());
                HashMap hashMap = new HashMap();
                for (com.bytedance.sdk.component.e.a.d.a aVar : b2) {
                    hashMap.put(aVar.c(), aVar);
                }
                ArrayList arrayList = new ArrayList(this.f3651c);
                for (com.bytedance.sdk.component.e.a.d.a aVar2 : b2) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        if (TextUtils.equals(aVar2.c(), (String) it.next())) {
                            com.bytedance.sdk.component.e.a.c.c.a(" duplicate delete ");
                            z = true;
                            break;
                        }
                    }
                    if (z) {
                        hashMap.remove(aVar2.c());
                    }
                }
                for (com.bytedance.sdk.component.e.a.d.a aVar3 : a2) {
                    hashMap.put(aVar3.c(), aVar3);
                }
                a2.clear();
                Iterator it2 = hashMap.keySet().iterator();
                while (it2.hasNext()) {
                    a2.add(hashMap.get((String) it2.next()));
                }
                b2.clear();
            }
        } else {
            ArrayList<String> arrayList2 = new ArrayList(this.f3651c);
            if (list != null && !list.isEmpty()) {
                arrayList2.addAll(list);
            }
            a2 = this.f3650b.a(i2, i3, arrayList2);
            if (a2 != 0 && a2.size() != 0) {
                HashMap hashMap2 = new HashMap();
                for (com.bytedance.sdk.component.e.a.d.a aVar4 : a2) {
                    hashMap2.put(aVar4.c(), aVar4);
                }
                com.bytedance.sdk.component.e.a.c.c.a("allSendingQueue:" + arrayList2.size());
                if (arrayList2.size() != 0) {
                    for (String str : arrayList2) {
                        if (hashMap2.get(str) != null) {
                            com.bytedance.sdk.component.e.a.c.c.a("db duplicate delete");
                            hashMap2.remove(str);
                        }
                    }
                }
                a2.clear();
                Iterator it3 = hashMap2.keySet().iterator();
                while (it3.hasNext()) {
                    a2.add(hashMap2.get((String) it3.next()));
                }
            }
        }
        if (a2 != 0 && !a2.isEmpty()) {
            Iterator it4 = a2.iterator();
            while (it4.hasNext()) {
                this.f3651c.offer(((com.bytedance.sdk.component.e.a.d.a) it4.next()).c());
            }
            return a2;
        }
        return new ArrayList();
    }

    @Override // com.bytedance.sdk.component.e.a.a.d
    public synchronized boolean a(int i2, boolean z) {
        if (this.f3649a.a(i2, z)) {
            com.bytedance.sdk.component.e.a.c.c.c("memory meet");
            com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.E(), 1);
            return true;
        }
        if ((i2 != 1 && i2 != 2) || !this.f3650b.a(i2, z)) {
            return false;
        }
        com.bytedance.sdk.component.e.a.c.c.c("db meet");
        com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.f3740d.F(), 1);
        return true;
    }
}

package com.bytedance.sdk.component.p189e.p190a.p191a;

import android.text.TextUtils;
import com.bytedance.sdk.component.p189e.p190a.C2480i;
import com.bytedance.sdk.component.p189e.p190a.p195b.C2453d;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2456b;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2457c;
import com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: CacheManager.java */
/* renamed from: com.bytedance.sdk.component.e.a.a.b */
/* loaded from: classes2.dex */
public class C2431b extends AbstractC2416a {

    /* renamed from: a */
    private final InterfaceC2440d f8305a;

    /* renamed from: b */
    private final C2439c f8306b;

    /* renamed from: c */
    private final Queue<String> f8307c;

    public C2431b() {
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        this.f8307c = concurrentLinkedQueue;
        this.f8305a = new C2442f(concurrentLinkedQueue);
        this.f8306b = new C2439c();
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.InterfaceC2440d
    /* renamed from: a */
    public synchronized void mo12846a(InterfaceC2459a interfaceC2459a, int i2) {
        InterfaceC2440d interfaceC2440d;
        if (i2 != 5) {
            if (C2480i.m13173g().m13201p().mo13121a(C2480i.m13173g().m13192f()) && (interfaceC2440d = this.f8305a) != null && interfaceC2459a != null) {
                interfaceC2440d.mo12846a(interfaceC2459a, i2);
            }
        }
        C2439c c2439c = this.f8306b;
        if (c2439c != null && interfaceC2459a != null) {
            c2439c.mo12846a(interfaceC2459a, i2);
        }
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.InterfaceC2440d
    /* renamed from: a */
    public synchronized void mo12845a(int i2, List<InterfaceC2459a> list) {
        Iterator<InterfaceC2459a> it = list.iterator();
        while (it.hasNext()) {
            this.f8307c.remove(it.next().mo13081c());
        }
        InterfaceC2440d interfaceC2440d = this.f8305a;
        if (interfaceC2440d != null) {
            interfaceC2440d.mo12845a(i2, list);
        }
        C2439c c2439c = this.f8306b;
        if (c2439c != null) {
            c2439c.mo12845a(i2, list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.InterfaceC2440d
    /* renamed from: a */
    public synchronized List<InterfaceC2459a> mo12844a(int i2, int i3, List<String> list) {
        List<InterfaceC2459a> m12853b;
        boolean z;
        List<InterfaceC2459a> mo12844a = this.f8305a.mo12844a(i2, i3, list);
        if (mo12844a != 0 && mo12844a.size() != 0) {
            C2457c.m13041a("memory get " + mo12844a.size());
            if ((i2 == 1 || i2 == 2) && (m12853b = this.f8306b.m12853b((InterfaceC2459a) mo12844a.get(0), mo12844a.size())) != null && m12853b.size() != 0) {
                C2457c.m13041a("db get " + m12853b.size());
                HashMap hashMap = new HashMap();
                for (InterfaceC2459a interfaceC2459a : m12853b) {
                    hashMap.put(interfaceC2459a.mo13081c(), interfaceC2459a);
                }
                ArrayList arrayList = new ArrayList(this.f8307c);
                for (InterfaceC2459a interfaceC2459a2 : m12853b) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        if (TextUtils.equals(interfaceC2459a2.mo13081c(), (String) it.next())) {
                            C2457c.m13041a(" duplicate delete ");
                            z = true;
                            break;
                        }
                    }
                    if (z) {
                        hashMap.remove(interfaceC2459a2.mo13081c());
                    }
                }
                for (InterfaceC2459a interfaceC2459a3 : mo12844a) {
                    hashMap.put(interfaceC2459a3.mo13081c(), interfaceC2459a3);
                }
                mo12844a.clear();
                Iterator it2 = hashMap.keySet().iterator();
                while (it2.hasNext()) {
                    mo12844a.add(hashMap.get((String) it2.next()));
                }
                m12853b.clear();
            }
        } else {
            ArrayList<String> arrayList2 = new ArrayList(this.f8307c);
            if (list != null && !list.isEmpty()) {
                arrayList2.addAll(list);
            }
            mo12844a = this.f8306b.mo12844a(i2, i3, arrayList2);
            if (mo12844a != 0 && mo12844a.size() != 0) {
                HashMap hashMap2 = new HashMap();
                for (InterfaceC2459a interfaceC2459a4 : mo12844a) {
                    hashMap2.put(interfaceC2459a4.mo13081c(), interfaceC2459a4);
                }
                C2457c.m13041a("allSendingQueue:" + arrayList2.size());
                if (arrayList2.size() != 0) {
                    for (String str : arrayList2) {
                        if (hashMap2.get(str) != null) {
                            C2457c.m13041a("db duplicate delete");
                            hashMap2.remove(str);
                        }
                    }
                }
                mo12844a.clear();
                Iterator it3 = hashMap2.keySet().iterator();
                while (it3.hasNext()) {
                    mo12844a.add(hashMap2.get((String) it3.next()));
                }
            }
        }
        if (mo12844a != 0 && !mo12844a.isEmpty()) {
            Iterator it4 = mo12844a.iterator();
            while (it4.hasNext()) {
                this.f8307c.offer(((InterfaceC2459a) it4.next()).mo13081c());
            }
            return mo12844a;
        }
        return new ArrayList();
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.InterfaceC2440d
    /* renamed from: a */
    public synchronized boolean mo12847a(int i2, boolean z) {
        if (this.f8305a.mo12847a(i2, z)) {
            C2457c.m13045c("memory meet");
            C2456b.m13040a(C2453d.f8438d.m12877E(), 1);
            return true;
        }
        if ((i2 != 1 && i2 != 2) || !this.f8306b.mo12847a(i2, z)) {
            return false;
        }
        C2457c.m13045c("db meet");
        C2456b.m13040a(C2453d.f8438d.m12878F(), 1);
        return true;
    }
}

package com.applovin.impl.mediation;

import com.applovin.impl.mediation.p077b.AbstractC1561a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.applovin.impl.mediation.h */
/* loaded from: classes.dex */
public class C1640h {
    private final List<a> amM = Collections.synchronizedList(new ArrayList());

    /* renamed from: com.applovin.impl.mediation.h$a */
    public interface a {
        /* renamed from: f */
        void mo8221f(AbstractC1561a abstractC1561a);
    }

    /* renamed from: a */
    public void m8218a(a aVar) {
        this.amM.add(aVar);
    }

    /* renamed from: b */
    public void m8219b(a aVar) {
        this.amM.remove(aVar);
    }

    /* renamed from: e */
    public void m8220e(AbstractC1561a abstractC1561a) {
        Iterator it = new ArrayList(this.amM).iterator();
        while (it.hasNext()) {
            ((a) it.next()).mo8221f(abstractC1561a);
        }
    }
}

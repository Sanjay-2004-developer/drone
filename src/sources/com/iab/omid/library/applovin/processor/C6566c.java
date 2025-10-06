package com.iab.omid.library.applovin.processor;

import android.view.View;
import com.iab.omid.library.applovin.adsession.C6548a;
import com.iab.omid.library.applovin.internal.C6558c;
import com.iab.omid.library.applovin.processor.InterfaceC6564a;
import com.iab.omid.library.applovin.utils.C6573c;
import com.iab.omid.library.applovin.utils.C6575e;
import com.iab.omid.library.applovin.utils.C6578h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.applovin.processor.c */
/* loaded from: classes3.dex */
public class C6566c implements InterfaceC6564a {

    /* renamed from: a */
    private final InterfaceC6564a f13791a;

    public C6566c(InterfaceC6564a interfaceC6564a) {
        this.f13791a = interfaceC6564a;
    }

    /* renamed from: a */
    ArrayList<View> m19311a() {
        View rootView;
        ArrayList<View> arrayList = new ArrayList<>();
        C6558c m19261c = C6558c.m19261c();
        if (m19261c != null) {
            Collection<C6548a> m19262a = m19261c.m19262a();
            IdentityHashMap identityHashMap = new IdentityHashMap((m19262a.size() * 2) + 3);
            Iterator<C6548a> it = m19262a.iterator();
            while (it.hasNext()) {
                View m19220c = it.next().m19220c();
                if (m19220c != null && C6578h.m19391e(m19220c) && (rootView = m19220c.getRootView()) != null && !identityHashMap.containsKey(rootView)) {
                    identityHashMap.put(rootView, rootView);
                    float m19389c = C6578h.m19389c(rootView);
                    int size = arrayList.size();
                    while (size > 0 && C6578h.m19389c(arrayList.get(size - 1)) > m19389c) {
                        size--;
                    }
                    arrayList.add(size, rootView);
                }
            }
        }
        return arrayList;
    }

    @Override // com.iab.omid.library.applovin.processor.InterfaceC6564a
    /* renamed from: a */
    public JSONObject mo19306a(View view) {
        JSONObject m19348a = C6573c.m19348a(0, 0, 0, 0);
        C6573c.m19350a(m19348a, C6575e.m19369a());
        return m19348a;
    }

    @Override // com.iab.omid.library.applovin.processor.InterfaceC6564a
    /* renamed from: a */
    public void mo19307a(View view, JSONObject jSONObject, InterfaceC6564a.a aVar, boolean z, boolean z2) {
        Iterator<View> it = m19311a().iterator();
        while (it.hasNext()) {
            aVar.mo19308a(it.next(), this.f13791a, jSONObject, z2);
        }
    }
}

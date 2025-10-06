package com.iab.omid.library.adcolony.p289c;

import android.view.View;
import com.iab.omid.library.adcolony.adsession.C6465a;
import com.iab.omid.library.adcolony.p288b.C6467a;
import com.iab.omid.library.adcolony.p289c.InterfaceC6474a;
import com.iab.omid.library.adcolony.p290d.C6479b;
import com.iab.omid.library.adcolony.p290d.C6483f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.adcolony.c.c */
/* loaded from: classes3.dex */
public class C6476c implements InterfaceC6474a {

    /* renamed from: a */
    private final InterfaceC6474a f13542a;

    public C6476c(InterfaceC6474a interfaceC6474a) {
        this.f13542a = interfaceC6474a;
    }

    /* renamed from: a */
    ArrayList<View> m18852a() {
        View rootView;
        ArrayList<View> arrayList = new ArrayList<>();
        C6467a m18795a = C6467a.m18795a();
        if (m18795a != null) {
            Collection<C6465a> m18799c = m18795a.m18799c();
            IdentityHashMap identityHashMap = new IdentityHashMap((m18799c.size() * 2) + 3);
            Iterator<C6465a> it = m18799c.iterator();
            while (it.hasNext()) {
                View m18783e = it.next().m18783e();
                if (m18783e != null && C6483f.m18895c(m18783e) && (rootView = m18783e.getRootView()) != null && !identityHashMap.containsKey(rootView)) {
                    identityHashMap.put(rootView, rootView);
                    float m18893a = C6483f.m18893a(rootView);
                    int size = arrayList.size();
                    while (size > 0 && C6483f.m18893a(arrayList.get(size - 1)) > m18893a) {
                        size--;
                    }
                    arrayList.add(size, rootView);
                }
            }
        }
        return arrayList;
    }

    @Override // com.iab.omid.library.adcolony.p289c.InterfaceC6474a
    /* renamed from: a */
    public JSONObject mo18847a(View view) {
        return C6479b.m18860a(0, 0, 0, 0);
    }

    @Override // com.iab.omid.library.adcolony.p289c.InterfaceC6474a
    /* renamed from: a */
    public void mo18848a(View view, JSONObject jSONObject, InterfaceC6474a.a aVar, boolean z, boolean z2) {
        Iterator<View> it = m18852a().iterator();
        while (it.hasNext()) {
            aVar.mo18849a(it.next(), this.f13542a, jSONObject, z2);
        }
    }
}

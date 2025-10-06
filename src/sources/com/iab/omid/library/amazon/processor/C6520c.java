package com.iab.omid.library.amazon.processor;

import android.view.View;
import com.iab.omid.library.amazon.adsession.C6502a;
import com.iab.omid.library.amazon.internal.C6512c;
import com.iab.omid.library.amazon.processor.InterfaceC6518a;
import com.iab.omid.library.amazon.utils.C6527c;
import com.iab.omid.library.amazon.utils.C6529e;
import com.iab.omid.library.amazon.utils.C6532h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.amazon.processor.c */
/* loaded from: classes3.dex */
public class C6520c implements InterfaceC6518a {

    /* renamed from: a */
    private final InterfaceC6518a f13665a;

    public C6520c(InterfaceC6518a interfaceC6518a) {
        this.f13665a = interfaceC6518a;
    }

    /* renamed from: a */
    ArrayList<View> m19077a() {
        View rootView;
        ArrayList<View> arrayList = new ArrayList<>();
        C6512c m19026c = C6512c.m19026c();
        if (m19026c != null) {
            Collection<C6502a> m19027a = m19026c.m19027a();
            IdentityHashMap identityHashMap = new IdentityHashMap((m19027a.size() * 2) + 3);
            Iterator<C6502a> it = m19027a.iterator();
            while (it.hasNext()) {
                View m18985c = it.next().m18985c();
                if (m18985c != null && C6532h.m19157e(m18985c) && (rootView = m18985c.getRootView()) != null && !identityHashMap.containsKey(rootView)) {
                    identityHashMap.put(rootView, rootView);
                    float m19155c = C6532h.m19155c(rootView);
                    int size = arrayList.size();
                    while (size > 0 && C6532h.m19155c(arrayList.get(size - 1)) > m19155c) {
                        size--;
                    }
                    arrayList.add(size, rootView);
                }
            }
        }
        return arrayList;
    }

    @Override // com.iab.omid.library.amazon.processor.InterfaceC6518a
    /* renamed from: a */
    public JSONObject mo19072a(View view) {
        JSONObject m19114a = C6527c.m19114a(0, 0, 0, 0);
        C6527c.m19116a(m19114a, C6529e.m19135a());
        return m19114a;
    }

    @Override // com.iab.omid.library.amazon.processor.InterfaceC6518a
    /* renamed from: a */
    public void mo19073a(View view, JSONObject jSONObject, InterfaceC6518a.a aVar, boolean z, boolean z2) {
        Iterator<View> it = m19077a().iterator();
        while (it.hasNext()) {
            aVar.mo19074a(it.next(), this.f13665a, jSONObject, z2);
        }
    }
}

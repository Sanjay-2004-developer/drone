package com.iab.omid.library.ironsrc.processor;

import android.view.View;
import com.iab.omid.library.ironsrc.adsession.C6694a;
import com.iab.omid.library.ironsrc.internal.C6704c;
import com.iab.omid.library.ironsrc.processor.InterfaceC6710a;
import com.iab.omid.library.ironsrc.utils.C6719c;
import com.iab.omid.library.ironsrc.utils.C6721e;
import com.iab.omid.library.ironsrc.utils.C6724h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.ironsrc.processor.c */
/* loaded from: classes3.dex */
public class C6712c implements InterfaceC6710a {

    /* renamed from: a */
    private final InterfaceC6710a f14223a;

    public C6712c(InterfaceC6710a interfaceC6710a) {
        this.f14223a = interfaceC6710a;
    }

    /* renamed from: a */
    ArrayList<View> m19895a() {
        View rootView;
        ArrayList<View> arrayList = new ArrayList<>();
        C6704c m19844c = C6704c.m19844c();
        if (m19844c != null) {
            Collection<C6694a> m19845a = m19844c.m19845a();
            IdentityHashMap identityHashMap = new IdentityHashMap((m19845a.size() * 2) + 3);
            Iterator<C6694a> it = m19845a.iterator();
            while (it.hasNext()) {
                View m19803c = it.next().m19803c();
                if (m19803c != null && C6724h.m19975e(m19803c) && (rootView = m19803c.getRootView()) != null && !identityHashMap.containsKey(rootView)) {
                    identityHashMap.put(rootView, rootView);
                    float m19973c = C6724h.m19973c(rootView);
                    int size = arrayList.size();
                    while (size > 0 && C6724h.m19973c(arrayList.get(size - 1)) > m19973c) {
                        size--;
                    }
                    arrayList.add(size, rootView);
                }
            }
        }
        return arrayList;
    }

    @Override // com.iab.omid.library.ironsrc.processor.InterfaceC6710a
    /* renamed from: a */
    public JSONObject mo19890a(View view) {
        JSONObject m19932a = C6719c.m19932a(0, 0, 0, 0);
        C6719c.m19934a(m19932a, C6721e.m19953a());
        return m19932a;
    }

    @Override // com.iab.omid.library.ironsrc.processor.InterfaceC6710a
    /* renamed from: a */
    public void mo19891a(View view, JSONObject jSONObject, InterfaceC6710a.a aVar, boolean z, boolean z2) {
        Iterator<View> it = m19895a().iterator();
        while (it.hasNext()) {
            aVar.mo19892a(it.next(), this.f14223a, jSONObject, z2);
        }
    }
}

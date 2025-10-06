package com.iab.omid.library.vungle.processor;

import android.view.View;
import com.iab.omid.library.vungle.adsession.C6786a;
import com.iab.omid.library.vungle.internal.C6796c;
import com.iab.omid.library.vungle.processor.InterfaceC6802a;
import com.iab.omid.library.vungle.utils.C6811c;
import com.iab.omid.library.vungle.utils.C6813e;
import com.iab.omid.library.vungle.utils.C6816h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.vungle.processor.c */
/* loaded from: classes3.dex */
public class C6804c implements InterfaceC6802a {

    /* renamed from: a */
    private final InterfaceC6802a f14474a;

    public C6804c(InterfaceC6802a interfaceC6802a) {
        this.f14474a = interfaceC6802a;
    }

    /* renamed from: a */
    ArrayList<View> m20365a() {
        View rootView;
        ArrayList<View> arrayList = new ArrayList<>();
        C6796c m20314c = C6796c.m20314c();
        if (m20314c != null) {
            Collection<C6786a> m20315a = m20314c.m20315a();
            IdentityHashMap identityHashMap = new IdentityHashMap((m20315a.size() * 2) + 3);
            Iterator<C6786a> it = m20315a.iterator();
            while (it.hasNext()) {
                View m20273c = it.next().m20273c();
                if (m20273c != null && C6816h.m20445e(m20273c) && (rootView = m20273c.getRootView()) != null && !identityHashMap.containsKey(rootView)) {
                    identityHashMap.put(rootView, rootView);
                    float m20443c = C6816h.m20443c(rootView);
                    int size = arrayList.size();
                    while (size > 0 && C6816h.m20443c(arrayList.get(size - 1)) > m20443c) {
                        size--;
                    }
                    arrayList.add(size, rootView);
                }
            }
        }
        return arrayList;
    }

    @Override // com.iab.omid.library.vungle.processor.InterfaceC6802a
    /* renamed from: a */
    public JSONObject mo20360a(View view) {
        JSONObject m20402a = C6811c.m20402a(0, 0, 0, 0);
        C6811c.m20404a(m20402a, C6813e.m20423a());
        return m20402a;
    }

    @Override // com.iab.omid.library.vungle.processor.InterfaceC6802a
    /* renamed from: a */
    public void mo20361a(View view, JSONObject jSONObject, InterfaceC6802a.a aVar, boolean z, boolean z2) {
        Iterator<View> it = m20365a().iterator();
        while (it.hasNext()) {
            aVar.mo20362a(it.next(), this.f14474a, jSONObject, z2);
        }
    }
}

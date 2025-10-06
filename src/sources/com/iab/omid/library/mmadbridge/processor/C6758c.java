package com.iab.omid.library.mmadbridge.processor;

import android.view.View;
import com.iab.omid.library.mmadbridge.adsession.C6740a;
import com.iab.omid.library.mmadbridge.internal.C6750c;
import com.iab.omid.library.mmadbridge.processor.InterfaceC6756a;
import com.iab.omid.library.mmadbridge.utils.C6765c;
import com.iab.omid.library.mmadbridge.utils.C6767e;
import com.iab.omid.library.mmadbridge.utils.C6770h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.mmadbridge.processor.c */
/* loaded from: classes3.dex */
public class C6758c implements InterfaceC6756a {

    /* renamed from: a */
    private final InterfaceC6756a f14348a;

    public C6758c(InterfaceC6756a interfaceC6756a) {
        this.f14348a = interfaceC6756a;
    }

    /* renamed from: a */
    ArrayList<View> m20130a() {
        View rootView;
        ArrayList<View> arrayList = new ArrayList<>();
        C6750c m20079c = C6750c.m20079c();
        if (m20079c != null) {
            Collection<C6740a> m20080a = m20079c.m20080a();
            IdentityHashMap identityHashMap = new IdentityHashMap((m20080a.size() * 2) + 3);
            Iterator<C6740a> it = m20080a.iterator();
            while (it.hasNext()) {
                View m20038c = it.next().m20038c();
                if (m20038c != null && C6770h.m20210e(m20038c) && (rootView = m20038c.getRootView()) != null && !identityHashMap.containsKey(rootView)) {
                    identityHashMap.put(rootView, rootView);
                    float m20208c = C6770h.m20208c(rootView);
                    int size = arrayList.size();
                    while (size > 0 && C6770h.m20208c(arrayList.get(size - 1)) > m20208c) {
                        size--;
                    }
                    arrayList.add(size, rootView);
                }
            }
        }
        return arrayList;
    }

    @Override // com.iab.omid.library.mmadbridge.processor.InterfaceC6756a
    /* renamed from: a */
    public JSONObject mo20125a(View view) {
        JSONObject m20167a = C6765c.m20167a(0, 0, 0, 0);
        C6765c.m20169a(m20167a, C6767e.m20188a());
        return m20167a;
    }

    @Override // com.iab.omid.library.mmadbridge.processor.InterfaceC6756a
    /* renamed from: a */
    public void mo20126a(View view, JSONObject jSONObject, InterfaceC6756a.a aVar, boolean z, boolean z2) {
        Iterator<View> it = m20130a().iterator();
        while (it.hasNext()) {
            aVar.mo20127a(it.next(), this.f14348a, jSONObject, z2);
        }
    }
}

package com.iab.omid.library.bigosg.p297d;

import android.view.View;
import com.iab.omid.library.bigosg.p294b.C6615l;
import com.iab.omid.library.bigosg.p296c.C6617a;
import com.iab.omid.library.bigosg.p297d.InterfaceC6623a;
import com.iab.omid.library.bigosg.p298e.C6628b;
import com.iab.omid.library.bigosg.p298e.C6631e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.bigosg.d.c */
/* loaded from: classes3.dex */
public final class C6625c implements InterfaceC6623a {

    /* renamed from: a */
    private final InterfaceC6623a f13978a;

    public C6625c(InterfaceC6623a interfaceC6623a) {
        this.f13978a = interfaceC6623a;
    }

    @Override // com.iab.omid.library.bigosg.p297d.InterfaceC6623a
    /* renamed from: a */
    public final JSONObject mo19504a(View view) {
        return C6628b.m19508a(0, 0, 0, 0);
    }

    @Override // com.iab.omid.library.bigosg.p297d.InterfaceC6623a
    /* renamed from: a */
    public final void mo19505a(View view, JSONObject jSONObject, InterfaceC6623a.a aVar, boolean z) {
        View rootView;
        ArrayList arrayList = new ArrayList();
        C6617a m19483a = C6617a.m19483a();
        if (m19483a != null) {
            Collection unmodifiableCollection = Collections.unmodifiableCollection(m19483a.f13952b);
            IdentityHashMap identityHashMap = new IdentityHashMap((unmodifiableCollection.size() * 2) + 3);
            Iterator it = unmodifiableCollection.iterator();
            while (it.hasNext()) {
                View m19475e = ((C6615l) it.next()).m19475e();
                if (m19475e != null && C6631e.m19527b(m19475e) && (rootView = m19475e.getRootView()) != null && !identityHashMap.containsKey(rootView)) {
                    identityHashMap.put(rootView, rootView);
                    float m19526a = C6631e.m19526a(rootView);
                    int size = arrayList.size();
                    while (size > 0 && C6631e.m19526a((View) arrayList.get(size - 1)) > m19526a) {
                        size--;
                    }
                    arrayList.add(size, rootView);
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            aVar.mo19506a((View) it2.next(), this.f13978a, jSONObject);
        }
    }
}

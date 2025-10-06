package com.iab.omid.library.bigosg.d;

import android.view.View;
import com.iab.omid.library.bigosg.b.l;
import com.iab.omid.library.bigosg.d.a;
import com.iab.omid.library.bigosg.e.e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class c implements a {

    /* renamed from: a, reason: collision with root package name */
    private final a f8286a;

    public c(a aVar) {
        this.f8286a = aVar;
    }

    @Override // com.iab.omid.library.bigosg.d.a
    public final JSONObject a(View view) {
        return com.iab.omid.library.bigosg.e.b.a(0, 0, 0, 0);
    }

    @Override // com.iab.omid.library.bigosg.d.a
    public final void a(View view, JSONObject jSONObject, a.InterfaceC0196a interfaceC0196a, boolean z) {
        View rootView;
        ArrayList arrayList = new ArrayList();
        com.iab.omid.library.bigosg.c.a a2 = com.iab.omid.library.bigosg.c.a.a();
        if (a2 != null) {
            Collection unmodifiableCollection = Collections.unmodifiableCollection(a2.f8260b);
            IdentityHashMap identityHashMap = new IdentityHashMap((unmodifiableCollection.size() * 2) + 3);
            Iterator it = unmodifiableCollection.iterator();
            while (it.hasNext()) {
                View e2 = ((l) it.next()).e();
                if (e2 != null && e.b(e2) && (rootView = e2.getRootView()) != null && !identityHashMap.containsKey(rootView)) {
                    identityHashMap.put(rootView, rootView);
                    float a3 = e.a(rootView);
                    int size = arrayList.size();
                    while (size > 0 && e.a((View) arrayList.get(size - 1)) > a3) {
                        size--;
                    }
                    arrayList.add(size, rootView);
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            interfaceC0196a.a((View) it2.next(), this.f8286a, jSONObject);
        }
    }
}

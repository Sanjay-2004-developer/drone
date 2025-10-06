package com.iab.omid.library.bytedance2.processor;

import android.view.View;
import com.iab.omid.library.bytedance2.adsession.C6648a;
import com.iab.omid.library.bytedance2.internal.C6658c;
import com.iab.omid.library.bytedance2.processor.InterfaceC6664a;
import com.iab.omid.library.bytedance2.utils.C6673c;
import com.iab.omid.library.bytedance2.utils.C6675e;
import com.iab.omid.library.bytedance2.utils.C6678h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.bytedance2.processor.c */
/* loaded from: classes3.dex */
public class C6666c implements InterfaceC6664a {

    /* renamed from: a */
    private final InterfaceC6664a f14098a;

    public C6666c(InterfaceC6664a interfaceC6664a) {
        this.f14098a = interfaceC6664a;
    }

    /* renamed from: a */
    ArrayList<View> m19660a() {
        View rootView;
        ArrayList<View> arrayList = new ArrayList<>();
        C6658c m19609c = C6658c.m19609c();
        if (m19609c != null) {
            Collection<C6648a> m19610a = m19609c.m19610a();
            IdentityHashMap identityHashMap = new IdentityHashMap((m19610a.size() * 2) + 3);
            Iterator<C6648a> it = m19610a.iterator();
            while (it.hasNext()) {
                View m19568c = it.next().m19568c();
                if (m19568c != null && C6678h.m19740e(m19568c) && (rootView = m19568c.getRootView()) != null && !identityHashMap.containsKey(rootView)) {
                    identityHashMap.put(rootView, rootView);
                    float m19738c = C6678h.m19738c(rootView);
                    int size = arrayList.size();
                    while (size > 0 && C6678h.m19738c(arrayList.get(size - 1)) > m19738c) {
                        size--;
                    }
                    arrayList.add(size, rootView);
                }
            }
        }
        return arrayList;
    }

    @Override // com.iab.omid.library.bytedance2.processor.InterfaceC6664a
    /* renamed from: a */
    public JSONObject mo19655a(View view) {
        JSONObject m19697a = C6673c.m19697a(0, 0, 0, 0);
        C6673c.m19699a(m19697a, C6675e.m19718a());
        return m19697a;
    }

    @Override // com.iab.omid.library.bytedance2.processor.InterfaceC6664a
    /* renamed from: a */
    public void mo19656a(View view, JSONObject jSONObject, InterfaceC6664a.a aVar, boolean z, boolean z2) {
        Iterator<View> it = m19660a().iterator();
        while (it.hasNext()) {
            aVar.mo19657a(it.next(), this.f14098a, jSONObject, z2);
        }
    }
}

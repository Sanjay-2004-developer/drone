package com.iab.omid.library.applovin.processor;

import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.applovin.processor.InterfaceC6564a;
import com.iab.omid.library.applovin.utils.C6573c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.applovin.processor.d */
/* loaded from: classes3.dex */
public class C6567d implements InterfaceC6564a {

    /* renamed from: a */
    private final int[] f13792a = new int[2];

    /* renamed from: a */
    private void m19312a(ViewGroup viewGroup, JSONObject jSONObject, InterfaceC6564a.a aVar, boolean z) {
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            aVar.mo19308a(viewGroup.getChildAt(i2), this, jSONObject, z);
        }
    }

    /* renamed from: b */
    private void m19313b(ViewGroup viewGroup, JSONObject jSONObject, InterfaceC6564a.a aVar, boolean z) {
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            ArrayList arrayList = (ArrayList) hashMap.get(Float.valueOf(childAt.getZ()));
            if (arrayList == null) {
                arrayList = new ArrayList();
                hashMap.put(Float.valueOf(childAt.getZ()), arrayList);
            }
            arrayList.add(childAt);
        }
        ArrayList arrayList2 = new ArrayList(hashMap.keySet());
        Collections.sort(arrayList2);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((ArrayList) hashMap.get((Float) it.next())).iterator();
            while (it2.hasNext()) {
                aVar.mo19308a((View) it2.next(), this, jSONObject, z);
            }
        }
    }

    @Override // com.iab.omid.library.applovin.processor.InterfaceC6564a
    /* renamed from: a */
    public JSONObject mo19306a(View view) {
        if (view == null) {
            return C6573c.m19348a(0, 0, 0, 0);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        view.getLocationOnScreen(this.f13792a);
        int[] iArr = this.f13792a;
        return C6573c.m19348a(iArr[0], iArr[1], width, height);
    }

    @Override // com.iab.omid.library.applovin.processor.InterfaceC6564a
    /* renamed from: a */
    public void mo19307a(View view, JSONObject jSONObject, InterfaceC6564a.a aVar, boolean z, boolean z2) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (z) {
                m19313b(viewGroup, jSONObject, aVar, z2);
            } else {
                m19312a(viewGroup, jSONObject, aVar, z2);
            }
        }
    }
}

package com.iab.omid.library.ironsrc.processor;

import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.ironsrc.processor.InterfaceC6710a;
import com.iab.omid.library.ironsrc.utils.C6719c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.ironsrc.processor.d */
/* loaded from: classes3.dex */
public class C6713d implements InterfaceC6710a {

    /* renamed from: a */
    private final int[] f14224a = new int[2];

    /* renamed from: a */
    private void m19896a(ViewGroup viewGroup, JSONObject jSONObject, InterfaceC6710a.a aVar, boolean z) {
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            aVar.mo19892a(viewGroup.getChildAt(i2), this, jSONObject, z);
        }
    }

    /* renamed from: b */
    private void m19897b(ViewGroup viewGroup, JSONObject jSONObject, InterfaceC6710a.a aVar, boolean z) {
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
                aVar.mo19892a((View) it2.next(), this, jSONObject, z);
            }
        }
    }

    @Override // com.iab.omid.library.ironsrc.processor.InterfaceC6710a
    /* renamed from: a */
    public JSONObject mo19890a(View view) {
        if (view == null) {
            return C6719c.m19932a(0, 0, 0, 0);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        view.getLocationOnScreen(this.f14224a);
        int[] iArr = this.f14224a;
        return C6719c.m19932a(iArr[0], iArr[1], width, height);
    }

    @Override // com.iab.omid.library.ironsrc.processor.InterfaceC6710a
    /* renamed from: a */
    public void mo19891a(View view, JSONObject jSONObject, InterfaceC6710a.a aVar, boolean z, boolean z2) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (z) {
                m19897b(viewGroup, jSONObject, aVar, z2);
            } else {
                m19896a(viewGroup, jSONObject, aVar, z2);
            }
        }
    }
}

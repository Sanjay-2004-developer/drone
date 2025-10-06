package com.iab.omid.library.amazon.processor;

import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.amazon.processor.InterfaceC6518a;
import com.iab.omid.library.amazon.utils.C6527c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.amazon.processor.d */
/* loaded from: classes3.dex */
public class C6521d implements InterfaceC6518a {

    /* renamed from: a */
    private final int[] f13666a = new int[2];

    /* renamed from: a */
    private void m19078a(ViewGroup viewGroup, JSONObject jSONObject, InterfaceC6518a.a aVar, boolean z) {
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            aVar.mo19074a(viewGroup.getChildAt(i2), this, jSONObject, z);
        }
    }

    /* renamed from: b */
    private void m19079b(ViewGroup viewGroup, JSONObject jSONObject, InterfaceC6518a.a aVar, boolean z) {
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
                aVar.mo19074a((View) it2.next(), this, jSONObject, z);
            }
        }
    }

    @Override // com.iab.omid.library.amazon.processor.InterfaceC6518a
    /* renamed from: a */
    public JSONObject mo19072a(View view) {
        if (view == null) {
            return C6527c.m19114a(0, 0, 0, 0);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        view.getLocationOnScreen(this.f13666a);
        int[] iArr = this.f13666a;
        return C6527c.m19114a(iArr[0], iArr[1], width, height);
    }

    @Override // com.iab.omid.library.amazon.processor.InterfaceC6518a
    /* renamed from: a */
    public void mo19073a(View view, JSONObject jSONObject, InterfaceC6518a.a aVar, boolean z, boolean z2) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (z) {
                m19079b(viewGroup, jSONObject, aVar, z2);
            } else {
                m19078a(viewGroup, jSONObject, aVar, z2);
            }
        }
    }
}

package com.iab.omid.library.mmadbridge.processor;

import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.mmadbridge.processor.InterfaceC6756a;
import com.iab.omid.library.mmadbridge.utils.C6765c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.mmadbridge.processor.d */
/* loaded from: classes3.dex */
public class C6759d implements InterfaceC6756a {

    /* renamed from: a */
    private final int[] f14349a = new int[2];

    /* renamed from: a */
    private void m20131a(ViewGroup viewGroup, JSONObject jSONObject, InterfaceC6756a.a aVar, boolean z) {
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            aVar.mo20127a(viewGroup.getChildAt(i2), this, jSONObject, z);
        }
    }

    /* renamed from: b */
    private void m20132b(ViewGroup viewGroup, JSONObject jSONObject, InterfaceC6756a.a aVar, boolean z) {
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
                aVar.mo20127a((View) it2.next(), this, jSONObject, z);
            }
        }
    }

    @Override // com.iab.omid.library.mmadbridge.processor.InterfaceC6756a
    /* renamed from: a */
    public JSONObject mo20125a(View view) {
        if (view == null) {
            return C6765c.m20167a(0, 0, 0, 0);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        view.getLocationOnScreen(this.f14349a);
        int[] iArr = this.f14349a;
        return C6765c.m20167a(iArr[0], iArr[1], width, height);
    }

    @Override // com.iab.omid.library.mmadbridge.processor.InterfaceC6756a
    /* renamed from: a */
    public void mo20126a(View view, JSONObject jSONObject, InterfaceC6756a.a aVar, boolean z, boolean z2) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (z) {
                m20132b(viewGroup, jSONObject, aVar, z2);
            } else {
                m20131a(viewGroup, jSONObject, aVar, z2);
            }
        }
    }
}

package com.iab.omid.library.bigosg.p297d;

import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.bigosg.p297d.InterfaceC6623a;
import com.iab.omid.library.bigosg.p298e.C6628b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.bigosg.d.d */
/* loaded from: classes3.dex */
public final class C6626d implements InterfaceC6623a {

    /* renamed from: a */
    private final int[] f13979a = new int[2];

    @Override // com.iab.omid.library.bigosg.p297d.InterfaceC6623a
    /* renamed from: a */
    public final JSONObject mo19504a(View view) {
        if (view == null) {
            return C6628b.m19508a(0, 0, 0, 0);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        view.getLocationOnScreen(this.f13979a);
        int[] iArr = this.f13979a;
        return C6628b.m19508a(iArr[0], iArr[1], width, height);
    }

    @Override // com.iab.omid.library.bigosg.p297d.InterfaceC6623a
    /* renamed from: a */
    public final void mo19505a(View view, JSONObject jSONObject, InterfaceC6623a.a aVar, boolean z) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int i2 = 0;
            if (!z) {
                while (i2 < viewGroup.getChildCount()) {
                    aVar.mo19506a(viewGroup.getChildAt(i2), this, jSONObject);
                    i2++;
                }
                return;
            }
            HashMap hashMap = new HashMap();
            while (i2 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i2);
                ArrayList arrayList = (ArrayList) hashMap.get(Float.valueOf(childAt.getZ()));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    hashMap.put(Float.valueOf(childAt.getZ()), arrayList);
                }
                arrayList.add(childAt);
                i2++;
            }
            ArrayList arrayList2 = new ArrayList(hashMap.keySet());
            Collections.sort(arrayList2);
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Iterator it2 = ((ArrayList) hashMap.get((Float) it.next())).iterator();
                while (it2.hasNext()) {
                    aVar.mo19506a((View) it2.next(), this, jSONObject);
                }
            }
        }
    }
}

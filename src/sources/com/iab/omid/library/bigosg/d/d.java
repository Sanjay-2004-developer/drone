package com.iab.omid.library.bigosg.d;

import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.bigosg.d.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class d implements a {

    /* renamed from: a, reason: collision with root package name */
    private final int[] f8287a = new int[2];

    @Override // com.iab.omid.library.bigosg.d.a
    public final JSONObject a(View view) {
        if (view == null) {
            return com.iab.omid.library.bigosg.e.b.a(0, 0, 0, 0);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        view.getLocationOnScreen(this.f8287a);
        int[] iArr = this.f8287a;
        return com.iab.omid.library.bigosg.e.b.a(iArr[0], iArr[1], width, height);
    }

    @Override // com.iab.omid.library.bigosg.d.a
    public final void a(View view, JSONObject jSONObject, a.InterfaceC0196a interfaceC0196a, boolean z) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int i2 = 0;
            if (!z) {
                while (i2 < viewGroup.getChildCount()) {
                    interfaceC0196a.a(viewGroup.getChildAt(i2), this, jSONObject);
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
                    interfaceC0196a.a((View) it2.next(), this, jSONObject);
                }
            }
        }
    }
}

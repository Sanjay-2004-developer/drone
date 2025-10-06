package com.bytedance.sdk.component.adexpress.dynamic.p170c;

import com.bytedance.sdk.component.adexpress.dynamic.p170c.C2209a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: FlexComputeRuler.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.c.i */
/* loaded from: classes2.dex */
public class C2217i {
    /* renamed from: a */
    public static float m12034a(float f2) {
        return (float) Math.ceil((f2 * 16.0f) / 16.0f);
    }

    /* renamed from: a */
    public static List<C2209a.a> m12035a(float f2, List<C2209a.a> list) {
        ArrayList<C2209a.a> arrayList = new ArrayList();
        Iterator<C2209a.a> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((C2209a.a) it.next().clone());
        }
        boolean z = true;
        int i2 = 0;
        int i3 = 0;
        for (C2209a.a aVar : arrayList) {
            if (aVar.f7342b) {
                i2 = (int) (i2 + aVar.f7341a);
            } else {
                i3 = (int) (i3 + aVar.f7341a);
                z = false;
            }
        }
        if (z && f2 > i2) {
            return arrayList;
        }
        float f3 = i2;
        float f4 = f2 < f3 ? f2 / f3 : 1.0f;
        float f5 = f2 > f3 ? (f2 - f3) / i3 : 0.0f;
        if (f5 > 1.0f) {
            ArrayList arrayList2 = new ArrayList();
            boolean z2 = false;
            for (C2209a.a aVar2 : arrayList) {
                if (!aVar2.f7342b && aVar2.f7343c != 0.0f && aVar2.f7341a * f5 > aVar2.f7343c) {
                    aVar2.f7341a = aVar2.f7343c;
                    aVar2.f7342b = true;
                    z2 = true;
                }
                arrayList2.add(aVar2);
            }
            if (z2) {
                return m12035a(f2, arrayList2);
            }
        }
        int i4 = 0;
        for (C2209a.a aVar3 : arrayList) {
            if (aVar3.f7342b) {
                aVar3.f7341a = m12034a(aVar3.f7341a * f4);
            } else {
                aVar3.f7341a = m12034a(aVar3.f7341a * f5);
            }
            i4 = (int) (i4 + aVar3.f7341a);
        }
        float f6 = i4;
        if (f6 < f2) {
            float f7 = f2 - f6;
            for (int i5 = 0; i5 < arrayList.size() && f7 > 0.0f; i5 = (i5 + 1) % arrayList.size()) {
                C2209a.a aVar4 = (C2209a.a) arrayList.get(i5);
                if ((f2 < f3 && aVar4.f7342b) || (f2 > f3 && !aVar4.f7342b)) {
                    aVar4.f7341a += 0.0625f;
                    f7 -= 0.0625f;
                }
            }
        }
        return arrayList;
    }
}

package com.bytedance.sdk.component.adexpress.dynamic.c;

import com.bytedance.sdk.component.adexpress.dynamic.c.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: FlexComputeRuler.java */
/* loaded from: classes2.dex */
public class i {
    public static float a(float f2) {
        return (float) Math.ceil((f2 * 16.0f) / 16.0f);
    }

    public static List<a.C0109a> a(float f2, List<a.C0109a> list) {
        ArrayList<a.C0109a> arrayList = new ArrayList();
        Iterator<a.C0109a> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((a.C0109a) it.next().clone());
        }
        boolean z = true;
        int i2 = 0;
        int i3 = 0;
        for (a.C0109a c0109a : arrayList) {
            if (c0109a.f2720b) {
                i2 = (int) (i2 + c0109a.f2719a);
            } else {
                i3 = (int) (i3 + c0109a.f2719a);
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
            for (a.C0109a c0109a2 : arrayList) {
                if (!c0109a2.f2720b && c0109a2.f2721c != 0.0f && c0109a2.f2719a * f5 > c0109a2.f2721c) {
                    c0109a2.f2719a = c0109a2.f2721c;
                    c0109a2.f2720b = true;
                    z2 = true;
                }
                arrayList2.add(c0109a2);
            }
            if (z2) {
                return a(f2, arrayList2);
            }
        }
        int i4 = 0;
        for (a.C0109a c0109a3 : arrayList) {
            if (c0109a3.f2720b) {
                c0109a3.f2719a = a(c0109a3.f2719a * f4);
            } else {
                c0109a3.f2719a = a(c0109a3.f2719a * f5);
            }
            i4 = (int) (i4 + c0109a3.f2719a);
        }
        float f6 = i4;
        if (f6 < f2) {
            float f7 = f2 - f6;
            for (int i5 = 0; i5 < arrayList.size() && f7 > 0.0f; i5 = (i5 + 1) % arrayList.size()) {
                a.C0109a c0109a4 = (a.C0109a) arrayList.get(i5);
                if ((f2 < f3 && c0109a4.f2720b) || (f2 > f3 && !c0109a4.f2720b)) {
                    c0109a4.f2719a += 0.0625f;
                    f7 -= 0.0625f;
                }
            }
        }
        return arrayList;
    }
}

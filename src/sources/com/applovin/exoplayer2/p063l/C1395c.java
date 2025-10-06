package com.applovin.exoplayer2.p063l;

import android.os.Bundle;
import android.util.SparseArray;
import com.applovin.exoplayer2.InterfaceC1211g;
import com.applovin.exoplayer2.common.p025a.AbstractC0992s;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.l.c */
/* loaded from: classes.dex */
public final class C1395c {
    /* renamed from: a */
    public static <T extends InterfaceC1211g> T m5938a(InterfaceC1211g.a<T> aVar, Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return aVar.fromBundle(bundle);
    }

    /* renamed from: a */
    public static <T extends InterfaceC1211g> AbstractC0992s<T> m5937a(InterfaceC1211g.a<T> aVar, List<Bundle> list) {
        AbstractC0992s.a m3515gc = AbstractC0992s.m3515gc();
        for (int i2 = 0; i2 < list.size(); i2++) {
            m3515gc.mo3504t(aVar.fromBundle((Bundle) C1383a.checkNotNull(list.get(i2))));
        }
        return m3515gc.m3522gd();
    }

    /* renamed from: a */
    public static <T extends InterfaceC1211g> List<T> m5939a(InterfaceC1211g.a<T> aVar, List<Bundle> list, List<T> list2) {
        return list == null ? list2 : m5937a(aVar, list);
    }

    /* renamed from: a */
    public static <T extends InterfaceC1211g> SparseArray<T> m5936a(InterfaceC1211g.a<T> aVar, SparseArray<Bundle> sparseArray, SparseArray<T> sparseArray2) {
        if (sparseArray == null) {
            return sparseArray2;
        }
        SparseArray<T> sparseArray3 = new SparseArray<>(sparseArray.size());
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            sparseArray3.put(sparseArray.keyAt(i2), aVar.fromBundle(sparseArray.valueAt(i2)));
        }
        return sparseArray3;
    }

    /* renamed from: F */
    public static void m5935F(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader((ClassLoader) C1392ai.m5848R(C1395c.class.getClassLoader()));
        }
    }

    private C1395c() {
    }
}

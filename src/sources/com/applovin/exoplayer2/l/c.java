package com.applovin.exoplayer2.l;

import android.os.Bundle;
import android.util.SparseArray;
import com.applovin.exoplayer2.common.a.s;
import com.applovin.exoplayer2.g;
import java.util.List;

/* loaded from: classes.dex */
public final class c {
    public static <T extends com.applovin.exoplayer2.g> T a(g.a<T> aVar, Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return aVar.fromBundle(bundle);
    }

    public static <T extends com.applovin.exoplayer2.g> com.applovin.exoplayer2.common.a.s<T> a(g.a<T> aVar, List<Bundle> list) {
        s.a gc = com.applovin.exoplayer2.common.a.s.gc();
        for (int i2 = 0; i2 < list.size(); i2++) {
            gc.t(aVar.fromBundle((Bundle) a.checkNotNull(list.get(i2))));
        }
        return gc.gd();
    }

    public static <T extends com.applovin.exoplayer2.g> List<T> a(g.a<T> aVar, List<Bundle> list, List<T> list2) {
        return list == null ? list2 : a(aVar, list);
    }

    public static <T extends com.applovin.exoplayer2.g> SparseArray<T> a(g.a<T> aVar, SparseArray<Bundle> sparseArray, SparseArray<T> sparseArray2) {
        if (sparseArray == null) {
            return sparseArray2;
        }
        SparseArray<T> sparseArray3 = new SparseArray<>(sparseArray.size());
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            sparseArray3.put(sparseArray.keyAt(i2), aVar.fromBundle(sparseArray.valueAt(i2)));
        }
        return sparseArray3;
    }

    public static void F(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader((ClassLoader) ai.R(c.class.getClassLoader()));
        }
    }

    private c() {
    }
}

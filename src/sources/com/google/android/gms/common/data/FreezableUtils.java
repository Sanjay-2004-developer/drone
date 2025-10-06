package com.google.android.gms.common.data;

import java.util.ArrayList;
import java.util.Iterator;
import sg.bigo.ads.core.p492a.C9234o;

/* compiled from: com.google.android.gms:play-services-base@@18.0.0 */
/* loaded from: classes2.dex */
public final class FreezableUtils {
    public static <T, E extends Freezable<T>> ArrayList<T> freeze(ArrayList<E> arrayList) {
        C9234o c9234o = (ArrayList<T>) new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            c9234o.add(arrayList.get(i2).freeze());
        }
        return c9234o;
    }

    public static <T, E extends Freezable<T>> ArrayList<T> freezeIterable(Iterable<E> iterable) {
        C9234o c9234o = (ArrayList<T>) new ArrayList();
        Iterator<E> it = iterable.iterator();
        while (it.hasNext()) {
            c9234o.add(it.next().freeze());
        }
        return c9234o;
    }

    public static <T, E extends Freezable<T>> ArrayList<T> freeze(E[] eArr) {
        C9234o c9234o = (ArrayList<T>) new ArrayList(eArr.length);
        for (E e2 : eArr) {
            c9234o.add(e2.freeze());
        }
        return c9234o;
    }
}

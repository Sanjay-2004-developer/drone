package sg.bigo.ads.common.utils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* renamed from: sg.bigo.ads.common.utils.k */
/* loaded from: classes4.dex */
public final class C9126k {
    /* renamed from: a */
    public static <T> T m30748a(List<T> list) {
        if (m30750a((Collection) list)) {
            return null;
        }
        return list.get(new Random().nextInt(list.size()));
    }

    /* renamed from: a */
    public static <T> List<T> m30749a(Collection<T> collection, Comparable<T> comparable) {
        if (m30750a(collection)) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (T t : collection) {
            if (comparable.compareTo(t) > 0) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static <T> boolean m30750a(Collection<T> collection) {
        return collection == null || collection.isEmpty();
    }

    /* renamed from: a */
    public static <K, V> boolean m30751a(Map<K, V> map) {
        return map == null || map.isEmpty();
    }

    /* renamed from: a */
    public static <T> boolean m30752a(T... tArr) {
        return tArr == null || tArr.length == 0;
    }
}

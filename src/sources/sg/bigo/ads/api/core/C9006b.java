package sg.bigo.ads.api.core;

import android.util.SparseArray;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: sg.bigo.ads.api.core.b */
/* loaded from: classes4.dex */
public final class C9006b {

    /* renamed from: a */
    private static final SparseArray<List<Integer>> f26053a;

    static {
        SparseArray<List<Integer>> sparseArray = new SparseArray<>();
        f26053a = sparseArray;
        sparseArray.put(0, Arrays.asList(1, 2, 3));
        sparseArray.put(1, Arrays.asList(1, 2));
        sparseArray.put(2, Collections.singletonList(3));
        sparseArray.put(3, Arrays.asList(1, 2, 3));
        sparseArray.put(4, Collections.singletonList(2));
        sparseArray.put(12, Arrays.asList(1, 2));
    }

    /* renamed from: a */
    public static String m30065a(int i2) {
        StringBuilder sb = new StringBuilder();
        List<Integer> list = f26053a.get(i2);
        if (list != null) {
            for (Integer num : list) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(num);
            }
        }
        return sb.toString();
    }

    /* renamed from: b */
    public static boolean m30066b(int i2) {
        return i2 == 3 || i2 == 4;
    }

    /* renamed from: c */
    public static boolean m30067c(int i2) {
        return i2 == 3 || i2 == 4 || i2 == 12;
    }

    /* renamed from: d */
    public static boolean m30068d(int i2) {
        return i2 == 12;
    }

    /* renamed from: e */
    public static boolean m30069e(int i2) {
        return i2 != 4;
    }
}

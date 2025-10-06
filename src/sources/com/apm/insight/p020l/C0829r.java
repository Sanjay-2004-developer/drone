package com.apm.insight.p020l;

import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.apm.insight.l.r */
/* loaded from: classes.dex */
public class C0829r {

    /* renamed from: a */
    private static int f1349a;

    /* renamed from: a */
    public static int m1780a(Object obj, int i2) {
        if (obj == null) {
            return i2;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (obj instanceof String) {
            try {
                return Integer.parseInt(String.valueOf(obj));
            } catch (Throwable unused) {
            }
        }
        return i2;
    }

    /* renamed from: a */
    public static Float m1781a(Map<? super String, Float> map) {
        float f2 = 0.0f;
        for (Float f3 : map.values()) {
            if (f3 != null) {
                f2 += f3.floatValue();
            }
        }
        return Float.valueOf(f2);
    }

    /* renamed from: a */
    public static Long m1782a(Map<? super String, Long> map, String str, Long l2) {
        if (str == null || map == null) {
            return -1L;
        }
        Long l3 = map.get(str);
        if (l3 != null) {
            l2 = Long.valueOf(l3.longValue() + l2.longValue());
        }
        map.put(str, l2);
        return l2;
    }

    /* renamed from: a */
    public static void m1783a(JSONObject jSONObject) {
    }

    /* renamed from: a */
    public static boolean m1784a(int i2) {
        return false;
    }

    /* renamed from: b */
    public static int m1785b(int i2) {
        if (i2 == 0) {
            return 4;
        }
        if (i2 == 1) {
            return 8;
        }
        if (i2 == 2) {
            return 16;
        }
        if (i2 == 3) {
            return 32;
        }
        if (i2 != 4) {
            return i2 != 5 ? 0 : 128;
        }
        return 64;
    }
}

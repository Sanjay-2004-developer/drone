package sg.bigo.ads.common.utils;

import java.util.Map;

/* renamed from: sg.bigo.ads.common.utils.l */
/* loaded from: classes4.dex */
public final class C9127l {
    /* renamed from: a */
    public static String m30753a(Map map, Object obj) {
        Object obj2;
        if (map == null || (obj2 = map.get(obj)) == null) {
            return null;
        }
        return obj2 instanceof String ? (String) obj2 : String.valueOf(obj2);
    }
}

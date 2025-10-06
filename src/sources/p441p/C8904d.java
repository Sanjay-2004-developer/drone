package p441p;

import java.util.HashMap;
import java.util.Map;

/* renamed from: p.d */
/* loaded from: classes4.dex */
public class C8904d {
    /* renamed from: a */
    public static Map<String, Object> m29419a(Object[][] objArr) {
        HashMap hashMap = new HashMap();
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    hashMap.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception unused) {
            }
        }
        return hashMap;
    }
}

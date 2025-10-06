package com.bytedance.sdk.openadsdk.p258e;

import android.text.TextUtils;
import com.bytedance.sdk.component.p206f.p208b.AbstractC2486c;
import com.bytedance.sdk.openadsdk.utils.C3191z;
import java.util.Map;

/* compiled from: NetHook.java */
/* renamed from: com.bytedance.sdk.openadsdk.e.d */
/* loaded from: classes2.dex */
public final class C3063d extends AbstractC3060a {

    /* renamed from: a */
    public static InterfaceC3062c f12540a;

    @Override // com.bytedance.sdk.openadsdk.p258e.AbstractC3060a
    /* renamed from: a */
    public String mo17698a() {
        return "net";
    }

    /* renamed from: a */
    public static String m17700a(AbstractC2486c abstractC2486c, String str) {
        InterfaceC3062c m17699a;
        Map map;
        if (!C3191z.m18501c() || (m17699a = C3061b.m17699a("net")) == null || (map = (Map) m17699a.mo17697a(1, str)) == null) {
            return str;
        }
        String str2 = (String) map.get("url");
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        Map map2 = (Map) map.get("header");
        if (map2 != null) {
            for (String str3 : map2.keySet()) {
                abstractC2486c.m13251b(str3, (String) map2.get(str3));
            }
        }
        return str;
    }
}

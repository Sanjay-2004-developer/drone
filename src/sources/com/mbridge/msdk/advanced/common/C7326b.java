package com.mbridge.msdk.advanced.common;

import java.util.HashMap;
import java.util.Map;

/* compiled from: MBNativeAdvancedWebViewCache.java */
/* renamed from: com.mbridge.msdk.advanced.common.b */
/* loaded from: classes3.dex */
public final class C7326b {

    /* renamed from: a */
    private static Map<String, Boolean> f18835a = new HashMap();

    /* renamed from: a */
    public static void m24136a(String str, boolean z) {
        f18835a.put(str, Boolean.valueOf(z));
    }

    /* renamed from: a */
    public static boolean m24137a(String str) {
        if (f18835a.containsKey(str)) {
            return f18835a.get(str).booleanValue();
        }
        return false;
    }

    /* renamed from: b */
    public static void m24138b(String str) {
        f18835a.remove(str);
    }
}

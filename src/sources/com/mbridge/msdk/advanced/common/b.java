package com.mbridge.msdk.advanced.common;

import java.util.HashMap;
import java.util.Map;

/* compiled from: MBNativeAdvancedWebViewCache.java */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private static Map<String, Boolean> f12184a = new HashMap();

    public static void a(String str, boolean z) {
        f12184a.put(str, Boolean.valueOf(z));
    }

    public static boolean a(String str) {
        if (f12184a.containsKey(str)) {
            return f12184a.get(str).booleanValue();
        }
        return false;
    }

    public static void b(String str) {
        f12184a.remove(str);
    }
}

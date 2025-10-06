package com.ironsource.sdk.utils;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class IronSourceQaProperties {

    /* renamed from: a */
    private static IronSourceQaProperties f18564a;

    /* renamed from: b */
    private static Map<String, String> f18565b = new HashMap();

    private IronSourceQaProperties() {
    }

    public static IronSourceQaProperties getInstance() {
        if (f18564a == null) {
            f18564a = new IronSourceQaProperties();
        }
        return f18564a;
    }

    public static boolean isInitialized() {
        return f18564a != null;
    }

    public Map<String, String> getParameters() {
        return f18565b;
    }

    public void setQaParameter(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        f18565b.put(str, str2);
    }
}

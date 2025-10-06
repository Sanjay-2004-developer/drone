package com.applovin.impl.sdk.p102b;

import java.util.Map;

/* renamed from: com.applovin.impl.sdk.b.c */
/* loaded from: classes.dex */
public class C1706c {
    private final String aJc;
    private Map<String, String> aJd;

    /* renamed from: dn */
    public static C1706c m8694dn(String str) {
        return m8695e(str, null);
    }

    /* renamed from: e */
    public static C1706c m8695e(String str, Map<String, String> map) {
        return new C1706c(str, map);
    }

    private C1706c(String str, Map<String, String> map) {
        this.aJc = str;
        this.aJd = map;
    }

    /* renamed from: JB */
    public Map<String, String> m8696JB() {
        return this.aJd;
    }

    /* renamed from: JC */
    public String m8697JC() {
        return this.aJc;
    }

    public String toString() {
        return "PendingReward{result='" + this.aJc + "'params='" + this.aJd + "'}";
    }
}

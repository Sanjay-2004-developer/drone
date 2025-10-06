package com.applovin.impl.sdk.b;

import java.util.Map;

/* loaded from: classes.dex */
public class c {
    private final String aJc;
    private Map<String, String> aJd;

    public static c dn(String str) {
        return e(str, null);
    }

    public static c e(String str, Map<String, String> map) {
        return new c(str, map);
    }

    private c(String str, Map<String, String> map) {
        this.aJc = str;
        this.aJd = map;
    }

    public Map<String, String> JB() {
        return this.aJd;
    }

    public String JC() {
        return this.aJc;
    }

    public String toString() {
        return "PendingReward{result='" + this.aJc + "'params='" + this.aJd + "'}";
    }
}

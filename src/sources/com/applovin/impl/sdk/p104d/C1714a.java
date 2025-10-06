package com.applovin.impl.sdk.p104d;

import java.util.Map;

/* renamed from: com.applovin.impl.sdk.d.a */
/* loaded from: classes.dex */
public class C1714a {
    private final String aRW;
    private final String aRX;
    private final Map<String, String> aRY;
    private final boolean aRZ;

    public C1714a(String str, String str2) {
        this(str, str2, null, false);
    }

    public C1714a(String str, String str2, Map<String, String> map, boolean z) {
        this.aRW = str;
        this.aRX = str2;
        this.aRY = map;
        this.aRZ = z;
    }

    /* renamed from: JK */
    public String m8747JK() {
        return this.aRW;
    }

    /* renamed from: Iv */
    public String m8745Iv() {
        return this.aRX;
    }

    /* renamed from: HS */
    public Map<String, String> m8744HS() {
        return this.aRY;
    }

    /* renamed from: Ix */
    public boolean m8746Ix() {
        return this.aRZ;
    }

    public String toString() {
        return "AdEventPostback{url='" + this.aRW + "', backupUrl='" + this.aRX + "', headers='" + this.aRY + "', shouldFireInWebView='" + this.aRZ + "'}";
    }
}

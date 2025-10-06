package com.applovin.impl.privacy.p098a;

/* renamed from: com.applovin.impl.privacy.a.a */
/* loaded from: classes.dex */
public class C1646a {
    public static int ERROR_CODE_UNSPECIFIED = -1;
    public static int axI = -100;
    public static int axJ = -200;
    private final String axt;
    private final int code;

    public C1646a(int i2, String str) {
        this.code = i2;
        this.axt = str;
    }

    public String toString() {
        return "AppLovinConsentFlowErrorImpl{code=" + this.code + ", message='" + this.axt + "'}";
    }
}

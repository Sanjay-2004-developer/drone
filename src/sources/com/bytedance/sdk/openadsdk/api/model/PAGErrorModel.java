package com.bytedance.sdk.openadsdk.api.model;

/* loaded from: classes2.dex */
public class PAGErrorModel {

    /* renamed from: a */
    private final int f9289a;

    /* renamed from: b */
    private final String f9290b;

    public PAGErrorModel(int i2, String str) {
        this.f9289a = i2;
        this.f9290b = str;
    }

    public int getErrorCode() {
        return this.f9289a;
    }

    public String getErrorMessage() {
        return this.f9290b;
    }
}

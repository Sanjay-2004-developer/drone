package com.mbridge.msdk.mbbid.out;

/* loaded from: classes3.dex */
public class AdvancedNativeBidRequestParams extends CommonBidRequestParams {

    /* renamed from: a */
    private int f21622a;

    /* renamed from: b */
    private int f21623b;

    public AdvancedNativeBidRequestParams(String str, String str2, int i2, int i3) {
        super(str, str2);
        this.f21622a = i3;
        this.f21623b = i2;
    }

    public AdvancedNativeBidRequestParams(String str, String str2, String str3, int i2, int i3) {
        super(str, str2, str3);
        this.f21622a = i3;
        this.f21623b = i2;
    }

    public int getHeight() {
        return this.f21622a;
    }

    public void setHeight(int i2) {
        this.f21622a = i2;
    }

    public int getWidth() {
        return this.f21623b;
    }

    public void setWidth(int i2) {
        this.f21623b = i2;
    }
}

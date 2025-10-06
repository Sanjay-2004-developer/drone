package com.mbridge.msdk.mbbid.out;

/* loaded from: classes3.dex */
public class BannerBidRequestParams extends CommonBidRequestParams {

    /* renamed from: a */
    private int f21624a;

    /* renamed from: b */
    private int f21625b;

    public BannerBidRequestParams(String str, String str2, int i2, int i3) {
        super(str, str2);
        this.f21624a = i3;
        this.f21625b = i2;
    }

    public BannerBidRequestParams(String str, String str2, String str3, int i2, int i3) {
        super(str, str2, str3);
        this.f21624a = i3;
        this.f21625b = i2;
    }

    public int getHeight() {
        return this.f21624a;
    }

    public void setHeight(int i2) {
        this.f21624a = i2;
    }

    public int getWidth() {
        return this.f21625b;
    }

    public void setWidth(int i2) {
        this.f21625b = i2;
    }
}

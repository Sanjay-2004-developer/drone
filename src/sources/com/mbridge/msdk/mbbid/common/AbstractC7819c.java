package com.mbridge.msdk.mbbid.common;

/* compiled from: BidRequestParams.java */
/* renamed from: com.mbridge.msdk.mbbid.common.c */
/* loaded from: classes3.dex */
public abstract class AbstractC7819c {

    /* renamed from: a */
    private String f21618a;

    /* renamed from: b */
    private String f21619b;

    /* renamed from: c */
    private String f21620c;

    public AbstractC7819c(String str, String str2) {
        this.f21618a = str;
        this.f21619b = str2;
    }

    public AbstractC7819c(String str, String str2, String str3) {
        this.f21618a = str;
        this.f21619b = str2;
        this.f21620c = str3;
    }

    public String getmUnitId() {
        return this.f21619b;
    }

    public void setmUnitId(String str) {
        this.f21619b = str;
    }

    public String getmFloorPrice() {
        return this.f21620c;
    }

    public void setmFloorPrice(String str) {
        this.f21620c = str;
    }

    public String getmPlacementId() {
        return this.f21618a;
    }

    public void setmPlacementId(String str) {
        this.f21618a = str;
    }
}

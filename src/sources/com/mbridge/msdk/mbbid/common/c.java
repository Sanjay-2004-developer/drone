package com.mbridge.msdk.mbbid.common;

/* compiled from: BidRequestParams.java */
/* loaded from: classes3.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private String f14676a;

    /* renamed from: b, reason: collision with root package name */
    private String f14677b;

    /* renamed from: c, reason: collision with root package name */
    private String f14678c;

    public c(String str, String str2) {
        this.f14676a = str;
        this.f14677b = str2;
    }

    public c(String str, String str2, String str3) {
        this.f14676a = str;
        this.f14677b = str2;
        this.f14678c = str3;
    }

    public String getmUnitId() {
        return this.f14677b;
    }

    public void setmUnitId(String str) {
        this.f14677b = str;
    }

    public String getmFloorPrice() {
        return this.f14678c;
    }

    public void setmFloorPrice(String str) {
        this.f14678c = str;
    }

    public String getmPlacementId() {
        return this.f14676a;
    }

    public void setmPlacementId(String str) {
        this.f14676a = str;
    }
}

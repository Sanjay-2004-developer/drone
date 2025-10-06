package com.mbridge.msdk.video.dynview.p402c;

/* compiled from: EnumError.java */
/* renamed from: com.mbridge.msdk.video.dynview.c.a */
/* loaded from: classes4.dex */
public enum EnumC8272a {
    NOT_FOUND_VIEWOPTION(-1, "ViewOption is null"),
    NOT_FOUND_CONTEXT(-2, "Context is null"),
    NOT_FOUND_LAYOUTNAME(-3, "layout xml name is null"),
    CAMPAIGNEX_IS_NULL(-4, "Campaign size only one"),
    VIEW_CREATE_ERROR(-5, "view create error"),
    NOT_FOUND_ROOTVIEW(-6, "rootview is null");


    /* renamed from: g */
    private int f23403g;

    /* renamed from: h */
    private String f23404h;

    EnumC8272a(int i2, String str) {
        this.f23403g = i2;
        this.f23404h = str;
    }

    /* renamed from: a */
    public final int m28176a() {
        return this.f23403g;
    }

    /* renamed from: b */
    public final String m28177b() {
        return this.f23404h;
    }
}

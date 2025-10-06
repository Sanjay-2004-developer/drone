package com.mbridge.msdk.dycreator.p319b;

/* compiled from: FixedError.java */
/* renamed from: com.mbridge.msdk.dycreator.b.b */
/* loaded from: classes3.dex */
public enum EnumC7383b {
    NOT_FOUND_VIEWOPTION(-101, "ViewOption is null"),
    NOT_FOUND_CONTEXT(-102, "context is null"),
    FILE_CREATE_VIEW_FILE(-103, "file create view is null"),
    CAMPAIGNEX_IS_NULL(-104, "Campaign size only one"),
    NOT_FOUND_CAMPAIGN(-105, "campaign is null"),
    NOT_FOUND_DYNAMIC_FILE(-106, "dynamic file is not exits"),
    BIND_DATA_FILE_OR_DIR(-107, "data file or file dir is not exits "),
    NOT_FOUND_DYNAMIC_OPTION(-108, "dynamic_option is not exits");


    /* renamed from: i */
    private int f19411i;

    /* renamed from: j */
    private String f19412j;

    EnumC7383b(int i2, String str) {
        this.f19411i = i2;
        this.f19412j = str;
    }

    /* renamed from: a */
    public final int m24663a() {
        return this.f19411i;
    }

    /* renamed from: b */
    public final String m24664b() {
        return this.f19412j;
    }
}

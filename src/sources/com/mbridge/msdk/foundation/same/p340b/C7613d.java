package com.mbridge.msdk.foundation.same.p340b;

import java.util.ArrayList;
import java.util.List;

/* compiled from: MBridgeDirContext.java */
/* renamed from: com.mbridge.msdk.foundation.same.b.d */
/* loaded from: classes3.dex */
public final class C7613d extends AbstractC7611b {
    public C7613d(String str) {
        super(str);
    }

    @Override // com.mbridge.msdk.foundation.same.p340b.AbstractC7611b
    /* renamed from: b */
    protected final List<C7610a> mo25682b() {
        ArrayList<C7610a> arrayList = new ArrayList<>();
        m25681a(arrayList, EnumC7612c.MBRIDGE_RES_MANAGER_DIR, "mb/res");
        m25681a(arrayList, EnumC7612c.AD_MOVIES, "mb/res/Movies").m25674a(EnumC7612c.MBRIDGE_VC, "mb/res/.MBridge_VC");
        C7610a a2 = m25681a(arrayList, EnumC7612c.AD_MBRIDGE_700, "mb/res/.mbridge700");
        a2.m25674a(EnumC7612c.MBRIDGE_700_IMG, "mb/res/img");
        a2.m25674a(EnumC7612c.MBRIDGE_700_IMG_PICASSO, "mb/res/picasso");
        a2.m25674a(EnumC7612c.MBRIDGE_700_RES, "mb/res/res");
        a2.m25674a(EnumC7612c.MBRIDGE_700_HTML, "mb/res/html");
        a2.m25674a(EnumC7612c.MBRIDGE_700_XML, "mb/res/xml");
        a2.m25674a(EnumC7612c.MBRIDGE_700_CONFIG, "mb/config");
        m25681a(arrayList, EnumC7612c.MBRIDGE_OTHER, "mb/other");
        m25681a(arrayList, EnumC7612c.MBRIDGE_CRASH_INFO, "mb/crashinfo");
        m25681a(arrayList, EnumC7612c.MBRIDGE_OTHER, "mb/other");
        return arrayList;
    }
}

package com.mbridge.msdk.foundation.same.report;

import com.mbridge.msdk.p327e.AbstractC7517v;
import com.mbridge.msdk.p327e.p328a.C7484k;
import com.mbridge.msdk.p327e.p328a.C7488o;
import com.mbridge.msdk.p327e.p328a.p329a.C7468e;
import java.io.UnsupportedEncodingException;

/* compiled from: StringReportResponseHandler.java */
/* renamed from: com.mbridge.msdk.foundation.same.report.u */
/* loaded from: classes3.dex */
public final class C7705u extends AbstractC7517v {
    @Override // com.mbridge.msdk.p327e.AbstractC7517v
    /* renamed from: a */
    protected final C7488o<String> mo25024a(C7484k c7484k) {
        String str;
        try {
            str = new String(c7484k.f19897b, C7468e.m24807a(c7484k.f19898c, "ISO-8859-1"));
        } catch (UnsupportedEncodingException unused) {
            str = new String(c7484k.f19897b);
        }
        return C7488o.m24881a(str, C7468e.m24805a(c7484k));
    }
}

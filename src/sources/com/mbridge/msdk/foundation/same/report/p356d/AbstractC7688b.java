package com.mbridge.msdk.foundation.same.report.p356d;

import com.mbridge.msdk.foundation.same.net.C7650f;
import com.mbridge.msdk.foundation.same.net.C7669l;
import com.mbridge.msdk.foundation.same.net.p346b.C7637a;
import com.mbridge.msdk.foundation.same.net.p351g.C7655a;

/* compiled from: ReportResponseHandler.java */
/* renamed from: com.mbridge.msdk.foundation.same.report.d.b */
/* loaded from: classes3.dex */
public abstract class AbstractC7688b extends C7650f<String> {
    private static final String TAG = "b";

    public abstract void onFailed(String str);

    public abstract void onSuccess(String str);

    @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onSuccess(C7669l<String> c7669l) {
        if (c7669l != null) {
            onSuccess(c7669l.f20825a);
        }
    }

    @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onError(C7637a c7637a) {
        onFailed(C7655a.m25816a(c7637a));
    }
}

package com.mbridge.msdk.foundation.same.report.d;

import com.mbridge.msdk.foundation.same.net.f;
import com.mbridge.msdk.foundation.same.net.l;

/* compiled from: ReportResponseHandler.java */
/* loaded from: classes3.dex */
public abstract class b extends f<String> {
    private static final String TAG = "b";

    public abstract void onFailed(String str);

    public abstract void onSuccess(String str);

    @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
    public void onSuccess(l<String> lVar) {
        if (lVar != null) {
            onSuccess(lVar.f13923a);
        }
    }

    @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
    public void onError(com.mbridge.msdk.foundation.same.net.b.a aVar) {
        onFailed(com.mbridge.msdk.foundation.same.net.g.a.a(aVar));
    }
}

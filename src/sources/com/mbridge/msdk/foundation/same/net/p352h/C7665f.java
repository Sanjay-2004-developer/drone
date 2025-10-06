package com.mbridge.msdk.foundation.same.net.p352h;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;

/* compiled from: HeaderBiddingRequest.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.h.f */
/* loaded from: classes3.dex */
public class C7665f extends C7661b {
    public C7665f(Context context) {
        super(context);
    }

    @Override // com.mbridge.msdk.foundation.same.net.p352h.C7661b
    public void addExtraParams(String str, C7663d c7663d) {
        try {
            try {
                int m26290f = C7717af.m26290f();
                String m26294g = C7717af.m26294g();
                if (c7663d != null) {
                    c7663d.m25843a("misk_spt", String.valueOf(m26290f));
                    if (!TextUtils.isEmpty(m26294g)) {
                        c7663d.m25843a("misk_spt_det", m26294g);
                    }
                }
            } catch (Exception e2) {
                C7712aa.m26192a("CampaignRequest", e2.getMessage());
            }
        } finally {
            super.addExtraParams(str, c7663d);
        }
    }
}

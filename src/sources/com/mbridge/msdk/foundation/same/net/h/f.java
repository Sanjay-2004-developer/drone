package com.mbridge.msdk.foundation.same.net.h;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;

/* compiled from: HeaderBiddingRequest.java */
/* loaded from: classes3.dex */
public class f extends b {
    public f(Context context) {
        super(context);
    }

    @Override // com.mbridge.msdk.foundation.same.net.h.b
    public void addExtraParams(String str, d dVar) {
        try {
            try {
                int f2 = af.f();
                String g2 = af.g();
                if (dVar != null) {
                    dVar.a("misk_spt", String.valueOf(f2));
                    if (!TextUtils.isEmpty(g2)) {
                        dVar.a("misk_spt_det", g2);
                    }
                }
            } catch (Exception e2) {
                aa.a("CampaignRequest", e2.getMessage());
            }
        } finally {
            super.addExtraParams(str, dVar);
        }
    }
}

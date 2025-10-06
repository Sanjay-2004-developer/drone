package com.mbridge.msdk.foundation.same;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C7712aa;
import java.util.ArrayList;
import java.util.List;

/* compiled from: SameCommon.java */
/* renamed from: com.mbridge.msdk.foundation.same.b */
/* loaded from: classes3.dex */
public final class C7609b {
    /* renamed from: a */
    public static String m25670a(List<CampaignEx> list) {
        if (list == null || list.size() == 0) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        for (CampaignEx campaignEx : list) {
            if (campaignEx != null && campaignEx.getCreativeId() != 0) {
                arrayList.add(campaignEx);
            }
        }
        if (arrayList.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            try {
                CampaignEx campaignEx2 = (CampaignEx) arrayList.get(i2);
                if (campaignEx2 != null) {
                    long creativeId = campaignEx2.getCreativeId();
                    if (i2 == arrayList.size() - 1) {
                        sb.append(creativeId);
                    } else {
                        sb.append(creativeId);
                        sb.append(",");
                    }
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    C7712aa.m26196b("SameCommon", "getCreativeID", e2);
                }
            }
        }
        return sb.toString();
    }
}

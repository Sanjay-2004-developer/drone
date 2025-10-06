package com.mbridge.msdk.video.module.p417b;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.tools.C7723al;
import java.util.Map;

/* compiled from: RewardDynamicViewReporter.java */
/* renamed from: com.mbridge.msdk.video.module.b.a */
/* loaded from: classes4.dex */
public final class C8391a {
    /* renamed from: a */
    public static void m28483a(String str, CampaignEx campaignEx, Map<String, String> map) {
        String str2;
        String str3;
        if (TextUtils.isEmpty(str) || campaignEx == null || map == null) {
            return;
        }
        String str4 = "";
        if (campaignEx != null) {
            try {
                String currentLRid = campaignEx.getCurrentLRid();
                String mof_template_url = campaignEx.getMof_template_url();
                if (TextUtils.isEmpty(mof_template_url)) {
                    str2 = "";
                    str3 = str2;
                } else {
                    str3 = C7723al.m26320a(mof_template_url, "cltp");
                    str2 = C7723al.m26320a(mof_template_url, "xt");
                }
                if (!TextUtils.isEmpty(str3)) {
                    map.put("cltp", str3);
                }
                if (!TextUtils.isEmpty(str2)) {
                    map.put("xt", str2);
                }
                CampaignEx.C7587c rewardTemplateMode = campaignEx.getRewardTemplateMode();
                if (rewardTemplateMode != null) {
                    String m25412e = rewardTemplateMode.m25412e();
                    if (!TextUtils.isEmpty(m25412e)) {
                        str4 = C7723al.m26320a(m25412e, "alecfc");
                    }
                }
                if (!TextUtils.isEmpty(str4)) {
                    map.put("alecfc", str4);
                }
                str4 = currentLRid;
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                    return;
                }
                return;
            }
        }
        if (map.get("type").equals("choseFromTwoShow")) {
            C7697m.m26065a().m26096b(str, str4, map);
        } else {
            C7697m.m26065a().m26090a(str, str4, map);
        }
    }
}

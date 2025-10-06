package com.mbridge.msdk.out.reveue;

import android.content.Context;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.report.C7696l;
import com.mbridge.msdk.foundation.same.report.C7697m;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class MBridgeRevenueManager {
    public static void track(Context context, MBridgeRevenueParamsEntity mBridgeRevenueParamsEntity) {
        if (C7535b.m25216d().m25238g() == null) {
            C7535b.m25216d().m25229b(context);
        }
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("name", mBridgeRevenueParamsEntity.getMediationName());
            C7697m.m26065a().m26095b("m_start_ad_rev", "roas", "", "", hashMap);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        C7696l.m26049a().m26063a(mBridgeRevenueParamsEntity.getReportData());
    }
}

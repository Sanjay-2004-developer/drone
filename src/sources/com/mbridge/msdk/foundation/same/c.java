package com.mbridge.msdk.foundation.same;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;

/* compiled from: SameTools.java */
/* loaded from: classes3.dex */
public final class c {
    public static int a(CampaignEx campaignEx, String str) {
        int l2;
        if (campaignEx == null) {
            return -1;
        }
        try {
            if (!TextUtils.isEmpty(campaignEx.getMof_template_url())) {
                l2 = af.l(campaignEx.getMof_template_url());
            } else {
                l2 = af.l(str);
            }
            return l2;
        } catch (Exception e2) {
            aa.d("SameTools", e2.getMessage());
            return -1;
        }
    }
}

package com.mbridge.msdk.foundation.same;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;

/* compiled from: SameTools.java */
/* renamed from: com.mbridge.msdk.foundation.same.c */
/* loaded from: classes3.dex */
public final class C7615c {
    /* renamed from: a */
    public static int m25689a(CampaignEx campaignEx, String str) {
        int m26307l;
        if (campaignEx == null) {
            return -1;
        }
        try {
            if (!TextUtils.isEmpty(campaignEx.getMof_template_url())) {
                m26307l = C7717af.m26307l(campaignEx.getMof_template_url());
            } else {
                m26307l = C7717af.m26307l(str);
            }
            return m26307l;
        } catch (Exception e2) {
            C7712aa.m26198d("SameTools", e2.getMessage());
            return -1;
        }
    }
}

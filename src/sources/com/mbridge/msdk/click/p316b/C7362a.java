package com.mbridge.msdk.click.p316b;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C7695k;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.foundation.tools.C7750y;
import com.vungle.ads.internal.model.AdPayload;
import java.io.File;

/* compiled from: DspFilterUtils.java */
/* renamed from: com.mbridge.msdk.click.b.a */
/* loaded from: classes3.dex */
public final class C7362a {

    /* renamed from: a */
    public static int f19186a = 1;

    /* renamed from: b */
    public static int f19187b = 2;

    /* renamed from: c */
    public static int f19188c = 1500;

    /* renamed from: d */
    private static String f19189d = "2000109";

    /* renamed from: e */
    private static String f19190e = "DspFilterUtils";

    /* renamed from: a */
    public static boolean m24538a(CampaignEx campaignEx, String str, int i2) {
        if (campaignEx != null && campaignEx.getTpOffer() == 1) {
            r9 = campaignEx.getFac() != 0;
            try {
                Context m25238g = C7535b.m25216d().m25238g();
                if (m25238g != null && campaignEx != null) {
                    if (URLUtil.isFileUrl(str)) {
                        File file = new File(str.replace("file:////", "").replace("file:///", "").replace(AdPayload.FILE_SCHEME, ""));
                        if (file.exists()) {
                            str = C7750y.m26475a(file);
                        }
                    }
                    StringBuffer append = new StringBuffer().append("key=" + f19189d + C7198a.i.f17665c).append("type=" + i2 + C7198a.i.f17665c).append("html=" + str + C7198a.i.f17665c);
                    append.append("network_type=" + C7748w.m26456r(m25238g) + C7198a.i.f17665c);
                    append.append("unit_id=" + campaignEx.getCampaignUnitId() + C7198a.i.f17665c);
                    String requestId = campaignEx.getRequestId();
                    if (!TextUtils.isEmpty(requestId)) {
                        append.append("rid=").append(requestId).append(C7198a.i.f17665c);
                    }
                    if (campaignEx.isBidCampaign()) {
                        append.append("hb=1&");
                    }
                    String requestIdNotice = campaignEx.getRequestIdNotice();
                    if (!TextUtils.isEmpty(requestIdNotice)) {
                        append = append.append("rid_n=").append(requestIdNotice).append(C7198a.i.f17665c);
                    }
                    StringBuffer append2 = append.append("cid=" + campaignEx.getId());
                    if (C7695k.m26035a().m26047c()) {
                        C7695k.m26035a().m26045a(append2.toString());
                    } else {
                        C7701q.m26151b(m25238g, append2.toString());
                    }
                }
            } catch (Throwable th) {
                C7712aa.m26198d(f19190e, th.getMessage());
            }
        }
        return r9;
    }
}

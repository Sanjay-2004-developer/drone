package com.mbridge.msdk.video.dynview.p409i;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C7748w;

/* compiled from: UIControlUtil.java */
/* renamed from: com.mbridge.msdk.video.dynview.i.a */
/* loaded from: classes4.dex */
public final class C8287a {
    /* renamed from: a */
    public static String m28228a(Context context, int i2) {
        String str = i2 == 1 ? "_por" : "_land";
        String m26435g = C7748w.m26435g(context);
        if (m26435g.startsWith("zh")) {
            return (m26435g.contains("TW") || m26435g.contains("HK")) ? "mbridge_reward_two_title_zh_trad" : "mbridge_reward_two_title_zh";
        }
        if (m26435g.startsWith("ja")) {
            return "mbridge_reward_two_title_japan".concat(str);
        }
        if (m26435g.startsWith(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR)) {
            return "mbridge_reward_two_title_germany".concat(str);
        }
        if (m26435g.startsWith("ko")) {
            return "mbridge_reward_two_title_korea".concat(str);
        }
        if (m26435g.startsWith("fr")) {
            return "mbridge_reward_two_title_france".concat(str);
        }
        if (m26435g.startsWith("ar")) {
            return "mbridge_reward_two_title_arabia".concat(str);
        }
        if (m26435g.startsWith("ru")) {
            return "mbridge_reward_two_title_russian".concat(str);
        }
        return "mbridge_reward_two_title_en".concat(str);
    }

    /* renamed from: a */
    public static boolean m28229a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri parse = Uri.parse(str);
            if (parse == null) {
                return false;
            }
            String queryParameter = parse.getQueryParameter("alecfc");
            if (TextUtils.isEmpty(queryParameter)) {
                return false;
            }
            return queryParameter.equals("1");
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static int m28227a(CampaignEx campaignEx) {
        if (campaignEx != null && campaignEx.getRewardTemplateMode() != null) {
            int m25409b = campaignEx.getRewardTemplateMode().m25409b();
            if (m25409b == 302 || m25409b == 802) {
                return -3;
            }
            if (m25409b == 904) {
                return !m28229a(campaignEx.getRewardTemplateMode().m25412e()) ? -1 : -3;
            }
        }
        return 100;
    }
}

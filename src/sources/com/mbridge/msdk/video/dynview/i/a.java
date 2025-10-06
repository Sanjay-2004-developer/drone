package com.mbridge.msdk.video.dynview.i;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.w;

/* compiled from: UIControlUtil.java */
/* loaded from: classes4.dex */
public final class a {
    public static String a(Context context, int i2) {
        String str = i2 == 1 ? "_por" : "_land";
        String g2 = w.g(context);
        if (g2.startsWith("zh")) {
            return (g2.contains("TW") || g2.contains("HK")) ? "mbridge_reward_two_title_zh_trad" : "mbridge_reward_two_title_zh";
        }
        if (g2.startsWith("ja")) {
            return "mbridge_reward_two_title_japan".concat(str);
        }
        if (g2.startsWith(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR)) {
            return "mbridge_reward_two_title_germany".concat(str);
        }
        if (g2.startsWith("ko")) {
            return "mbridge_reward_two_title_korea".concat(str);
        }
        if (g2.startsWith("fr")) {
            return "mbridge_reward_two_title_france".concat(str);
        }
        if (g2.startsWith("ar")) {
            return "mbridge_reward_two_title_arabia".concat(str);
        }
        if (g2.startsWith("ru")) {
            return "mbridge_reward_two_title_russian".concat(str);
        }
        return "mbridge_reward_two_title_en".concat(str);
    }

    public static boolean a(String str) {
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

    public static int a(CampaignEx campaignEx) {
        if (campaignEx != null && campaignEx.getRewardTemplateMode() != null) {
            int b2 = campaignEx.getRewardTemplateMode().b();
            if (b2 == 302 || b2 == 802) {
                return -3;
            }
            if (b2 == 904) {
                return !a(campaignEx.getRewardTemplateMode().e()) ? -1 : -3;
            }
        }
        return 100;
    }
}

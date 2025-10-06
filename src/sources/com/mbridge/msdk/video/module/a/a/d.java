package com.mbridge.msdk.video.module.a.a;

import android.net.Uri;
import android.text.TextUtils;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* compiled from: ContainerViewStatisticsListener.java */
/* loaded from: classes4.dex */
public class d extends k {
    public d(CampaignEx campaignEx, com.mbridge.msdk.videocommon.download.a aVar, com.mbridge.msdk.videocommon.b.c cVar, String str, String str2, com.mbridge.msdk.video.module.a.a aVar2, int i2, boolean z) {
        super(campaignEx, aVar, cVar, str, str2, aVar2, i2, z);
    }

    @Override // com.mbridge.msdk.video.module.a.a.k, com.mbridge.msdk.video.module.a.a.f, com.mbridge.msdk.video.module.a.a
    public void a(int i2, Object obj) {
        super.a(i2, obj);
        if (this.f16435a) {
            try {
                if (this.f16436b != null && this.f16436b.getDynamicTempCode() == 5) {
                    b(obj.toString());
                }
            } catch (Exception unused) {
            }
            if (i2 != 105 && i2 != 106 && i2 != 113) {
                if (i2 != 122) {
                    switch (i2) {
                        case 109:
                            b(2);
                            a(2);
                            break;
                        case 110:
                            b(1);
                            a(1);
                            break;
                        case 111:
                            a(1);
                            break;
                    }
                }
                a();
                return;
            }
            com.mbridge.msdk.video.module.b.b.d(com.mbridge.msdk.foundation.controller.b.d().g(), this.f16436b);
            if (i2 != 105) {
                String noticeUrl = this.f16436b.getNoticeUrl();
                if (!TextUtils.isEmpty(noticeUrl)) {
                    if (!noticeUrl.contains(com.mbridge.msdk.foundation.same.a.f13629i)) {
                        noticeUrl = noticeUrl + a.i.f11174c + com.mbridge.msdk.foundation.same.a.f13629i + "=2";
                    } else {
                        noticeUrl = noticeUrl.replace(com.mbridge.msdk.foundation.same.a.f13629i + a.i.f11173b + Uri.parse(noticeUrl).getQueryParameter(com.mbridge.msdk.foundation.same.a.f13629i), com.mbridge.msdk.foundation.same.a.f13629i + "=2");
                    }
                }
                com.mbridge.msdk.click.a.a(com.mbridge.msdk.foundation.controller.b.d().g(), this.f16436b, this.f16441g, noticeUrl, true, false, com.mbridge.msdk.click.a.a.f12397i);
            }
        }
    }
}

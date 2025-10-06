package com.mbridge.msdk.video.module.a.a;

import com.mbridge.msdk.foundation.entity.CampaignEx;

/* compiled from: PlayableStatisticsOnNotifyListener.java */
/* loaded from: classes4.dex */
public final class h extends k {
    public h(CampaignEx campaignEx, com.mbridge.msdk.videocommon.download.a aVar, com.mbridge.msdk.videocommon.b.c cVar, String str, String str2, com.mbridge.msdk.video.module.a.a aVar2, int i2, boolean z) {
        super(campaignEx, aVar, cVar, str, str2, aVar2, i2, z);
    }

    @Override // com.mbridge.msdk.video.module.a.a.k, com.mbridge.msdk.video.module.a.a.f, com.mbridge.msdk.video.module.a.a
    public final void a(int i2, Object obj) {
        if (i2 == 100) {
            g();
            f();
            e();
            a(2);
        } else if (i2 == 109) {
            b(2);
        } else if (i2 == 122) {
            a();
        } else if (i2 != 129) {
            String str = "";
            if (i2 == 118) {
                if (obj != null && (obj instanceof String)) {
                    str = (String) obj;
                }
                a(3, str);
            } else if (i2 == 119) {
                if (obj != null && (obj instanceof String)) {
                    str = (String) obj;
                }
                a(4, str);
            }
        } else if (this.f16436b != null && this.f16436b.getPlayable_ads_without_video() == 2) {
            g();
            f();
            e();
            a(1);
        }
        super.a(i2, obj);
    }
}

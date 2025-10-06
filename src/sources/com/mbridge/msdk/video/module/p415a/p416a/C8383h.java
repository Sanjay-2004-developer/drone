package com.mbridge.msdk.video.module.p415a.p416a;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.module.p415a.InterfaceC8375a;
import com.mbridge.msdk.videocommon.download.C8522a;
import com.mbridge.msdk.videocommon.p421b.C8515c;

/* compiled from: PlayableStatisticsOnNotifyListener.java */
/* renamed from: com.mbridge.msdk.video.module.a.a.h */
/* loaded from: classes4.dex */
public final class C8383h extends C8386k {
    public C8383h(CampaignEx campaignEx, C8522a c8522a, C8515c c8515c, String str, String str2, InterfaceC8375a interfaceC8375a, int i2, boolean z) {
        super(campaignEx, c8522a, c8515c, str, str2, interfaceC8375a, i2, z);
    }

    @Override // com.mbridge.msdk.video.module.p415a.p416a.C8386k, com.mbridge.msdk.video.module.p415a.p416a.C8381f, com.mbridge.msdk.video.module.p415a.InterfaceC8375a
    /* renamed from: a */
    public final void mo28042a(int i2, Object obj) {
        if (i2 == 100) {
            m28476g();
            m28475f();
            m28474e();
            m28464a(2);
        } else if (i2 == 109) {
            m28470b(2);
        } else if (i2 == 122) {
            m28463a();
        } else if (i2 != 129) {
            String str = "";
            if (i2 == 118) {
                if (obj != null && (obj instanceof String)) {
                    str = (String) obj;
                }
                m28465a(3, str);
            } else if (i2 == 119) {
                if (obj != null && (obj instanceof String)) {
                    str = (String) obj;
                }
                m28465a(4, str);
            }
        } else if (this.f23932b != null && this.f23932b.getPlayable_ads_without_video() == 2) {
            m28476g();
            m28475f();
            m28474e();
            m28464a(1);
        }
        super.mo28042a(i2, obj);
    }
}

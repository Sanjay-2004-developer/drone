package com.mbridge.msdk.video.module.p415a.p416a;

import android.net.Uri;
import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.click.C7357a;
import com.mbridge.msdk.click.p315a.C7358a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.video.module.p415a.InterfaceC8375a;
import com.mbridge.msdk.video.module.p417b.C8392b;
import com.mbridge.msdk.videocommon.download.C8522a;
import com.mbridge.msdk.videocommon.p421b.C8515c;

/* compiled from: ContainerViewStatisticsListener.java */
/* renamed from: com.mbridge.msdk.video.module.a.a.d */
/* loaded from: classes4.dex */
public class C8379d extends C8386k {
    public C8379d(CampaignEx campaignEx, C8522a c8522a, C8515c c8515c, String str, String str2, InterfaceC8375a interfaceC8375a, int i2, boolean z) {
        super(campaignEx, c8522a, c8515c, str, str2, interfaceC8375a, i2, z);
    }

    @Override // com.mbridge.msdk.video.module.p415a.p416a.C8386k, com.mbridge.msdk.video.module.p415a.p416a.C8381f, com.mbridge.msdk.video.module.p415a.InterfaceC8375a
    /* renamed from: a */
    public void mo28042a(int i2, Object obj) {
        super.mo28042a(i2, obj);
        if (this.f23931a) {
            try {
                if (this.f23932b != null && this.f23932b.getDynamicTempCode() == 5) {
                    m28471b(obj.toString());
                }
            } catch (Exception unused) {
            }
            if (i2 != 105 && i2 != 106 && i2 != 113) {
                if (i2 != 122) {
                    switch (i2) {
                        case 109:
                            m28470b(2);
                            m28464a(2);
                            break;
                        case 110:
                            m28470b(1);
                            m28464a(1);
                            break;
                        case 111:
                            m28464a(1);
                            break;
                    }
                }
                m28463a();
                return;
            }
            C8392b.m28494d(C7535b.m25216d().m25238g(), this.f23932b);
            if (i2 != 105) {
                String noticeUrl = this.f23932b.getNoticeUrl();
                if (!TextUtils.isEmpty(noticeUrl)) {
                    if (!noticeUrl.contains(C7604a.f20485i)) {
                        noticeUrl = noticeUrl + C7198a.i.f17665c + C7604a.f20485i + "=2";
                    } else {
                        noticeUrl = noticeUrl.replace(C7604a.f20485i + C7198a.i.f17663b + Uri.parse(noticeUrl).getQueryParameter(C7604a.f20485i), C7604a.f20485i + "=2");
                    }
                }
                C7357a.m24458a(C7535b.m25216d().m25238g(), this.f23932b, this.f23937g, noticeUrl, true, false, C7358a.f19154i);
            }
        }
    }
}

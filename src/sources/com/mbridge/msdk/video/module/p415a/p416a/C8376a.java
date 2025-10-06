package com.mbridge.msdk.video.module.p415a.p416a;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.click.C7361b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C7712aa;

/* compiled from: CommonContainerNotifyListener.java */
/* renamed from: com.mbridge.msdk.video.module.a.a.a */
/* loaded from: classes4.dex */
public class C8376a extends C8381f {

    /* renamed from: a */
    private Activity f23918a;

    /* renamed from: b */
    private CampaignEx f23919b;

    public C8376a(Activity activity, CampaignEx campaignEx) {
        this.f23918a = activity;
        this.f23919b = campaignEx;
    }

    @Override // com.mbridge.msdk.video.module.p415a.p416a.C8381f, com.mbridge.msdk.video.module.p415a.InterfaceC8375a
    /* renamed from: a */
    public void mo28042a(int i2, Object obj) {
        super.mo28042a(i2, obj);
        if (i2 != 106 || this.f23918a == null || this.f23919b == null) {
            return;
        }
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            String m24529a = C7361b.m24529a(this.f23919b.getClickURL(), "-999", "-999");
            if (!TextUtils.isEmpty(m24529a)) {
                intent.setData(Uri.parse(m24529a));
                this.f23918a.startActivity(intent);
            }
        } catch (Throwable th) {
            C7712aa.m26196b("NotifyListener", th.getMessage(), th);
        }
        this.f23918a.finish();
    }
}

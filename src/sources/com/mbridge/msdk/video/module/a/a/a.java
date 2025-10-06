package com.mbridge.msdk.video.module.a.a;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;

/* compiled from: CommonContainerNotifyListener.java */
/* loaded from: classes4.dex */
public class a extends f {

    /* renamed from: a, reason: collision with root package name */
    private Activity f16422a;

    /* renamed from: b, reason: collision with root package name */
    private CampaignEx f16423b;

    public a(Activity activity, CampaignEx campaignEx) {
        this.f16422a = activity;
        this.f16423b = campaignEx;
    }

    @Override // com.mbridge.msdk.video.module.a.a.f, com.mbridge.msdk.video.module.a.a
    public void a(int i2, Object obj) {
        super.a(i2, obj);
        if (i2 != 106 || this.f16422a == null || this.f16423b == null) {
            return;
        }
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            String a2 = com.mbridge.msdk.click.b.a(this.f16423b.getClickURL(), "-999", "-999");
            if (!TextUtils.isEmpty(a2)) {
                intent.setData(Uri.parse(a2));
                this.f16422a.startActivity(intent);
            }
        } catch (Throwable th) {
            aa.b("NotifyListener", th.getMessage(), th);
        }
        this.f16422a.finish();
    }
}

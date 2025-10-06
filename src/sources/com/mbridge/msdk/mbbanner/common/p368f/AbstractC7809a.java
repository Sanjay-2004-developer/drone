package com.mbridge.msdk.mbbanner.common.p368f;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.C7650f;
import com.mbridge.msdk.foundation.same.net.C7669l;
import com.mbridge.msdk.foundation.same.net.p346b.C7637a;
import com.mbridge.msdk.foundation.same.net.p348d.C7642b;
import com.mbridge.msdk.foundation.same.net.p351g.C7655a;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import java.util.List;
import org.json.JSONObject;

/* compiled from: BannerResponseHandler.java */
/* renamed from: com.mbridge.msdk.mbbanner.common.f.a */
/* loaded from: classes3.dex */
public abstract class AbstractC7809a extends C7650f<JSONObject> {

    /* renamed from: a */
    private static final String f21569a = "a";

    /* renamed from: b */
    private String f21570b = "";

    /* renamed from: a */
    public abstract void mo26741a(int i2, String str);

    /* renamed from: a */
    public abstract void mo26742a(CampaignUnit campaignUnit);

    /* renamed from: a */
    public final void m26794a(String str) {
        this.f21570b = str;
    }

    @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onSuccess(C7669l<JSONObject> c7669l) {
        super.onSuccess(c7669l);
        List<C7642b> list = c7669l.f20827c.f20718d;
        final JSONObject jSONObject = c7669l.f20825a;
        final int optInt = jSONObject.optInt("status");
        if (1 == optInt) {
            calcRequestTime(System.currentTimeMillis());
            final String optString = jSONObject.optString("version");
            C7630b.m25751a().execute(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.f.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    final CampaignUnit parseV5CampaignUnit = "v5".equals(optString) ? CampaignUnit.parseV5CampaignUnit(jSONObject.optJSONObject("data"), AbstractC7809a.this.f21570b) : CampaignUnit.parseCampaignUnit(jSONObject.optJSONObject("data"), AbstractC7809a.this.f21570b);
                    C7630b.m25758h().post(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.f.a.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            CampaignUnit campaignUnit = parseV5CampaignUnit;
                            if (campaignUnit != null && campaignUnit.getAds() != null && parseV5CampaignUnit.getAds().size() > 0) {
                                AbstractC7809a.this.mo26742a(parseV5CampaignUnit);
                                if (!TextUtils.isEmpty(AbstractC7809a.this.f21570b)) {
                                    AbstractC7809a.this.saveHbState(1);
                                }
                                AbstractC7809a.this.saveRequestTime(parseV5CampaignUnit.getAds().size());
                                return;
                            }
                            CampaignUnit campaignUnit2 = parseV5CampaignUnit;
                            String msg = campaignUnit2 != null ? campaignUnit2.getMsg() : null;
                            if (TextUtils.isEmpty(msg)) {
                                msg = jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
                            }
                            AbstractC7809a.this.mo26741a(optInt, msg);
                        }
                    });
                }
            });
            return;
        }
        mo26741a(optInt, jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE));
    }

    @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onError(C7637a c7637a) {
        mo26741a(c7637a.f20662a, C7655a.m25816a(c7637a));
    }
}

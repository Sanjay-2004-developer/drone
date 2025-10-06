package com.mbridge.msdk.video.dynview.p405f.p406a;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.C7650f;
import com.mbridge.msdk.foundation.same.net.C7669l;
import com.mbridge.msdk.foundation.same.net.p346b.C7637a;
import com.mbridge.msdk.foundation.same.net.p348d.C7642b;
import com.mbridge.msdk.foundation.same.net.p351g.C7655a;
import java.util.List;
import org.json.JSONObject;

/* compiled from: AbsMoreOfferResponseHandler.java */
/* renamed from: com.mbridge.msdk.video.dynview.f.a.a */
/* loaded from: classes4.dex */
public abstract class AbstractC8282a extends C7650f<JSONObject> {

    /* renamed from: a */
    private int f23407a;

    /* renamed from: b */
    private String f23408b;

    /* renamed from: a */
    public abstract void mo28193a(int i2, String str);

    /* renamed from: a */
    public abstract void mo28194a(List<C7642b> list, CampaignUnit campaignUnit);

    @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onPreExecute() {
        super.onPreExecute();
    }

    @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onSuccess(C7669l<JSONObject> c7669l) {
        CampaignUnit parseCampaignUnit;
        super.onSuccess(c7669l);
        if (c7669l == null || c7669l.f20827c == null || this.f23407a != 0) {
            return;
        }
        List<C7642b> list = c7669l.f20827c.f20718d;
        JSONObject jSONObject = c7669l.f20825a;
        int optInt = jSONObject.optInt("status");
        if (1 == optInt) {
            calcRequestTime(System.currentTimeMillis());
            if ("v5".equals(jSONObject.optString("version"))) {
                parseCampaignUnit = CampaignUnit.parseV5CampaignUnit(jSONObject.optJSONObject("data"), this.f23408b);
            } else {
                parseCampaignUnit = CampaignUnit.parseCampaignUnit(jSONObject.optJSONObject("data"), this.f23408b);
            }
            if (parseCampaignUnit != null && parseCampaignUnit.getAds() != null && parseCampaignUnit.getAds().size() > 0) {
                mo28194a(list, parseCampaignUnit);
                saveRequestTime(parseCampaignUnit.getAds().size());
                return;
            } else {
                String msg = parseCampaignUnit != null ? parseCampaignUnit.getMsg() : null;
                if (TextUtils.isEmpty(msg)) {
                    msg = jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
                }
                mo28193a(optInt, msg);
                return;
            }
        }
        mo28193a(optInt, jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE));
    }

    @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onError(C7637a c7637a) {
        mo28193a(c7637a.f20662a, C7655a.m25816a(c7637a));
    }
}

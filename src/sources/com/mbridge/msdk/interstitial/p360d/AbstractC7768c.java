package com.mbridge.msdk.interstitial.p360d;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.C7650f;
import com.mbridge.msdk.foundation.same.net.C7669l;
import com.mbridge.msdk.foundation.same.net.p346b.C7637a;
import com.mbridge.msdk.foundation.same.net.p348d.C7642b;
import com.mbridge.msdk.foundation.same.net.p351g.C7655a;
import com.mbridge.msdk.out.Frame;
import java.util.List;
import org.json.JSONObject;

/* compiled from: InterstitialResponseHandler.java */
/* renamed from: com.mbridge.msdk.interstitial.d.c */
/* loaded from: classes3.dex */
public abstract class AbstractC7768c extends C7650f<JSONObject> {

    /* renamed from: a */
    private static final String f21362a = "c";

    /* renamed from: b */
    private int f21363b;

    /* renamed from: a */
    public abstract void mo26586a(List<Frame> list);

    /* renamed from: a */
    public abstract void mo26587a(List<C7642b> list, CampaignUnit campaignUnit);

    /* renamed from: b */
    public abstract void mo26588b(int i2, String str);

    @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onPreExecute() {
        super.onPreExecute();
    }

    @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onSuccess(C7669l<JSONObject> c7669l) {
        CampaignUnit parseCampaignUnit;
        String msg;
        CampaignUnit parseCampaignUnit2;
        super.onSuccess(c7669l);
        if (c7669l == null || c7669l.f20827c == null) {
            return;
        }
        int i2 = this.f21363b;
        if (i2 == 0) {
            List<C7642b> list = c7669l.f20827c.f20718d;
            JSONObject jSONObject = c7669l.f20825a;
            int optInt = jSONObject.optInt("status");
            if (1 == optInt) {
                calcRequestTime(System.currentTimeMillis());
                if ("v5".equals(jSONObject.optString("version"))) {
                    parseCampaignUnit2 = CampaignUnit.parseV5CampaignUnit(jSONObject.optJSONObject("data"));
                } else {
                    parseCampaignUnit2 = CampaignUnit.parseCampaignUnit(jSONObject.optJSONObject("data"));
                }
                if (parseCampaignUnit2 != null && parseCampaignUnit2.getAds() != null && parseCampaignUnit2.getAds().size() > 0) {
                    mo26587a(list, parseCampaignUnit2);
                    saveRequestTime(parseCampaignUnit2.getAds().size());
                    return;
                } else {
                    msg = parseCampaignUnit2 != null ? parseCampaignUnit2.getMsg() : null;
                    if (TextUtils.isEmpty(msg)) {
                        msg = jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
                    }
                    mo26588b(optInt, msg);
                    return;
                }
            }
            mo26588b(optInt, jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE));
            return;
        }
        if (i2 == 1) {
            List<C7642b> list2 = c7669l.f20827c.f20718d;
            JSONObject jSONObject2 = c7669l.f20825a;
            int optInt2 = jSONObject2.optInt("status");
            if (1 == optInt2) {
                calcRequestTime(System.currentTimeMillis());
                if ("v5".equals(jSONObject2.optString("version"))) {
                    parseCampaignUnit = CampaignUnit.parseV5CampaignUnit(jSONObject2.optJSONObject("data"));
                } else {
                    parseCampaignUnit = CampaignUnit.parseCampaignUnit(jSONObject2.optJSONObject("data"));
                }
                if (parseCampaignUnit != null && parseCampaignUnit.getListFrames() != null && parseCampaignUnit.getListFrames().size() > 0) {
                    List<Frame> listFrames = parseCampaignUnit.getListFrames();
                    mo26586a(listFrames);
                    saveRequestTime(listFrames.size());
                    return;
                } else {
                    msg = parseCampaignUnit != null ? parseCampaignUnit.getMsg() : null;
                    if (TextUtils.isEmpty(msg)) {
                        msg = jSONObject2.optString(NotificationCompat.CATEGORY_MESSAGE);
                    }
                    mo26588b(optInt2, msg);
                    return;
                }
            }
            mo26588b(optInt2, jSONObject2.optString(NotificationCompat.CATEGORY_MESSAGE));
        }
    }

    @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onError(C7637a c7637a) {
        mo26588b(c7637a.f20662a, C7655a.m25816a(c7637a));
    }
}

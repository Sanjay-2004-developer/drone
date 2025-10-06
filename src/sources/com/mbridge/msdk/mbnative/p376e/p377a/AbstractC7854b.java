package com.mbridge.msdk.mbnative.p376e.p377a;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.C7650f;
import com.mbridge.msdk.foundation.same.net.C7669l;
import com.mbridge.msdk.foundation.same.net.p346b.C7637a;
import com.mbridge.msdk.foundation.same.net.p348d.C7642b;
import com.mbridge.msdk.foundation.same.net.p351g.C7655a;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.out.Frame;
import java.util.List;
import org.json.JSONObject;

/* compiled from: NativeResponseHandler.java */
/* renamed from: com.mbridge.msdk.mbnative.e.a.b */
/* loaded from: classes3.dex */
public abstract class AbstractC7854b extends C7650f<JSONObject> {

    /* renamed from: a */
    private static final String f21837a = "b";

    /* renamed from: b */
    private int f21838b;

    /* renamed from: c */
    private String f21839c;

    /* renamed from: a */
    public abstract void mo26915a(int i2, String str);

    /* renamed from: a */
    public abstract void mo26918a(List<C7642b> list, CampaignUnit campaignUnit);

    /* renamed from: b */
    public abstract void mo26919b(List<Frame> list);

    /* renamed from: a */
    public final void m27002a(String str) {
        this.f21839c = str;
    }

    /* renamed from: a */
    public final String m27001a() {
        return this.f21839c;
    }

    /* renamed from: e */
    public final void m27004e(int i2) {
        this.f21838b = i2;
    }

    /* renamed from: b */
    public final int m27003b() {
        return this.f21838b;
    }

    @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onPreExecute() {
        super.onPreExecute();
    }

    @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onSuccess(C7669l<JSONObject> c7669l) {
        CampaignUnit parseCampaignUnit;
        super.onSuccess(c7669l);
        if (c7669l == null || c7669l.f20827c == null) {
            return;
        }
        int i2 = this.f21838b;
        if (i2 == 0) {
            final List<C7642b> list = c7669l.f20827c.f20718d;
            final JSONObject jSONObject = c7669l.f20825a;
            final int optInt = jSONObject.optInt("status");
            if (1 == optInt) {
                calcRequestTime(System.currentTimeMillis());
                final String optString = jSONObject.optString("version");
                C7630b.m25751a().execute(new Runnable() { // from class: com.mbridge.msdk.mbnative.e.a.b.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        final CampaignUnit parseCampaignUnit2;
                        if ("v5".equals(optString)) {
                            parseCampaignUnit2 = CampaignUnit.parseV5CampaignUnit(jSONObject.optJSONObject("data"));
                        } else {
                            parseCampaignUnit2 = CampaignUnit.parseCampaignUnit(jSONObject.optJSONObject("data"));
                        }
                        C7630b.m25758h().post(new Runnable() { // from class: com.mbridge.msdk.mbnative.e.a.b.1.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                CampaignUnit campaignUnit = parseCampaignUnit2;
                                if (campaignUnit != null && campaignUnit.getAds() != null && parseCampaignUnit2.getAds().size() > 0) {
                                    AbstractC7854b.this.mo26918a(list, parseCampaignUnit2);
                                    AbstractC7854b.this.saveRequestTime(parseCampaignUnit2.getAds().size());
                                } else {
                                    AbstractC7854b.this.mo26915a(optInt, jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE));
                                }
                            }
                        });
                    }
                });
                return;
            }
            mo26915a(optInt, jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE));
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
                    mo26919b(parseCampaignUnit.getListFrames());
                    saveRequestTime(parseCampaignUnit.getListFrames().size());
                    return;
                } else {
                    mo26915a(optInt2, jSONObject2.optString(NotificationCompat.CATEGORY_MESSAGE));
                    return;
                }
            }
            mo26915a(optInt2, jSONObject2.optString(NotificationCompat.CATEGORY_MESSAGE));
        }
    }

    @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onError(C7637a c7637a) {
        mo26915a(c7637a.f20662a, C7655a.m25816a(c7637a));
    }
}

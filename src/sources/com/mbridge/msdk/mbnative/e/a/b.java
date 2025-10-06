package com.mbridge.msdk.mbnative.e.a;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.f;
import com.mbridge.msdk.foundation.same.net.l;
import com.mbridge.msdk.out.Frame;
import java.util.List;
import org.json.JSONObject;

/* compiled from: NativeResponseHandler.java */
/* loaded from: classes3.dex */
public abstract class b extends f<JSONObject> {

    /* renamed from: a, reason: collision with root package name */
    private static final String f14851a = "b";

    /* renamed from: b, reason: collision with root package name */
    private int f14852b;

    /* renamed from: c, reason: collision with root package name */
    private String f14853c;

    public abstract void a(int i2, String str);

    public abstract void a(List<com.mbridge.msdk.foundation.same.net.d.b> list, CampaignUnit campaignUnit);

    public abstract void b(List<Frame> list);

    public final void a(String str) {
        this.f14853c = str;
    }

    public final String a() {
        return this.f14853c;
    }

    public final void e(int i2) {
        this.f14852b = i2;
    }

    public final int b() {
        return this.f14852b;
    }

    @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
    public void onPreExecute() {
        super.onPreExecute();
    }

    @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
    public void onSuccess(l<JSONObject> lVar) {
        CampaignUnit parseCampaignUnit;
        super.onSuccess(lVar);
        if (lVar == null || lVar.f13925c == null) {
            return;
        }
        int i2 = this.f14852b;
        if (i2 == 0) {
            final List<com.mbridge.msdk.foundation.same.net.d.b> list = lVar.f13925c.f13855d;
            final JSONObject jSONObject = lVar.f13923a;
            final int optInt = jSONObject.optInt("status");
            if (1 == optInt) {
                calcRequestTime(System.currentTimeMillis());
                final String optString = jSONObject.optString("version");
                com.mbridge.msdk.foundation.same.f.b.a().execute(new Runnable() { // from class: com.mbridge.msdk.mbnative.e.a.b.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        final CampaignUnit parseCampaignUnit2;
                        if ("v5".equals(optString)) {
                            parseCampaignUnit2 = CampaignUnit.parseV5CampaignUnit(jSONObject.optJSONObject("data"));
                        } else {
                            parseCampaignUnit2 = CampaignUnit.parseCampaignUnit(jSONObject.optJSONObject("data"));
                        }
                        com.mbridge.msdk.foundation.same.f.b.h().post(new Runnable() { // from class: com.mbridge.msdk.mbnative.e.a.b.1.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                CampaignUnit campaignUnit = parseCampaignUnit2;
                                if (campaignUnit != null && campaignUnit.getAds() != null && parseCampaignUnit2.getAds().size() > 0) {
                                    b.this.a(list, parseCampaignUnit2);
                                    b.this.saveRequestTime(parseCampaignUnit2.getAds().size());
                                } else {
                                    b.this.a(optInt, jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE));
                                }
                            }
                        });
                    }
                });
                return;
            }
            a(optInt, jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE));
            return;
        }
        if (i2 == 1) {
            List<com.mbridge.msdk.foundation.same.net.d.b> list2 = lVar.f13925c.f13855d;
            JSONObject jSONObject2 = lVar.f13923a;
            int optInt2 = jSONObject2.optInt("status");
            if (1 == optInt2) {
                calcRequestTime(System.currentTimeMillis());
                if ("v5".equals(jSONObject2.optString("version"))) {
                    parseCampaignUnit = CampaignUnit.parseV5CampaignUnit(jSONObject2.optJSONObject("data"));
                } else {
                    parseCampaignUnit = CampaignUnit.parseCampaignUnit(jSONObject2.optJSONObject("data"));
                }
                if (parseCampaignUnit != null && parseCampaignUnit.getListFrames() != null && parseCampaignUnit.getListFrames().size() > 0) {
                    b(parseCampaignUnit.getListFrames());
                    saveRequestTime(parseCampaignUnit.getListFrames().size());
                    return;
                } else {
                    a(optInt2, jSONObject2.optString(NotificationCompat.CATEGORY_MESSAGE));
                    return;
                }
            }
            a(optInt2, jSONObject2.optString(NotificationCompat.CATEGORY_MESSAGE));
        }
    }

    @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
    public void onError(com.mbridge.msdk.foundation.same.net.b.a aVar) {
        a(aVar.f13799a, com.mbridge.msdk.foundation.same.net.g.a.a(aVar));
    }
}

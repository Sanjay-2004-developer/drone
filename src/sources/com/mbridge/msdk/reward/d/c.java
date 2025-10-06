package com.mbridge.msdk.reward.d;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.f;
import com.mbridge.msdk.foundation.same.net.l;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.out.Frame;
import java.util.List;
import org.json.JSONObject;

/* compiled from: RewardResponseHandler.java */
/* loaded from: classes3.dex */
public abstract class c extends f<JSONObject> {

    /* renamed from: a, reason: collision with root package name */
    private static final String f15470a = "c";

    /* renamed from: b, reason: collision with root package name */
    private int f15471b;

    /* renamed from: c, reason: collision with root package name */
    private String f15472c;

    public abstract void a(List<Frame> list);

    public abstract void a(List<com.mbridge.msdk.foundation.same.net.d.b> list, CampaignUnit campaignUnit);

    public abstract void b(int i2, String str, int i3);

    public final void a(String str) {
        this.f15472c = str;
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
        int i2 = this.f15471b;
        if (i2 == 0) {
            final List<com.mbridge.msdk.foundation.same.net.d.b> list = lVar.f13925c.f13855d;
            final JSONObject jSONObject = lVar.f13923a;
            final int optInt = jSONObject.optInt("status");
            if (1 == optInt) {
                calcRequestTime(System.currentTimeMillis());
                final String optString = jSONObject.optString("version");
                com.mbridge.msdk.foundation.same.f.b.a().execute(new Runnable() { // from class: com.mbridge.msdk.reward.d.c.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        final CampaignUnit parseV5CampaignUnit = "v5".equals(optString) ? CampaignUnit.parseV5CampaignUnit(jSONObject.optJSONObject("data"), c.this.f15472c) : CampaignUnit.parseCampaignUnit(jSONObject.optJSONObject("data"), c.this.f15472c);
                        com.mbridge.msdk.foundation.same.f.b.h().post(new Runnable() { // from class: com.mbridge.msdk.reward.d.c.1.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                CampaignUnit campaignUnit = parseV5CampaignUnit;
                                if (campaignUnit != null && campaignUnit.getAds() != null && parseV5CampaignUnit.getAds().size() > 0) {
                                    c.this.a(list, parseV5CampaignUnit);
                                    c.this.saveRequestTime(parseV5CampaignUnit.getAds().size());
                                    return;
                                }
                                CampaignUnit campaignUnit2 = parseV5CampaignUnit;
                                String msg = campaignUnit2 != null ? campaignUnit2.getMsg() : null;
                                if (TextUtils.isEmpty(msg)) {
                                    msg = jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
                                }
                                c.this.b(optInt, msg, 2);
                            }
                        });
                    }
                });
                return;
            }
            a(list, jSONObject, optInt);
            return;
        }
        if (i2 == 1) {
            List<com.mbridge.msdk.foundation.same.net.d.b> list2 = lVar.f13925c.f13855d;
            JSONObject jSONObject2 = lVar.f13923a;
            int optInt2 = jSONObject2.optInt("status");
            if (1 == optInt2) {
                calcRequestTime(System.currentTimeMillis());
                if ("v5".equals(jSONObject2.optString("version"))) {
                    parseCampaignUnit = CampaignUnit.parseV5CampaignUnit(jSONObject2.optJSONObject("data"), this.f15472c);
                } else {
                    parseCampaignUnit = CampaignUnit.parseCampaignUnit(jSONObject2.optJSONObject("data"), this.f15472c);
                }
                if (parseCampaignUnit != null && parseCampaignUnit.getListFrames() != null && parseCampaignUnit.getListFrames().size() > 0) {
                    List<Frame> listFrames = parseCampaignUnit.getListFrames();
                    a(listFrames);
                    saveRequestTime(listFrames.size());
                    return;
                } else {
                    String msg = parseCampaignUnit != null ? parseCampaignUnit.getMsg() : null;
                    if (TextUtils.isEmpty(msg)) {
                        msg = jSONObject2.optString(NotificationCompat.CATEGORY_MESSAGE);
                    }
                    b(optInt2, msg, 2);
                    return;
                }
            }
            a(list2, jSONObject2, optInt2);
        }
    }

    private void a(List<com.mbridge.msdk.foundation.same.net.d.b> list, JSONObject jSONObject, int i2) {
        String str = "";
        if (list != null && list.size() > 0) {
            for (com.mbridge.msdk.foundation.same.net.d.b bVar : list) {
                if (bVar != null) {
                    String a2 = bVar.a();
                    if (!TextUtils.isEmpty(a2) && a2.equals("data_res_type")) {
                        str = bVar.b();
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(str) && str.equals("1")) {
            b(i2, jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE), 3);
        } else {
            b(i2, jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE), 2);
        }
    }

    @Override // com.mbridge.msdk.foundation.same.net.f, com.mbridge.msdk.foundation.same.net.e
    public void onError(com.mbridge.msdk.foundation.same.net.b.a aVar) {
        aa.d(f15470a, "errorCode = " + aVar.f13799a);
        b(aVar.f13799a, com.mbridge.msdk.foundation.same.net.g.a.a(aVar), 1);
    }
}

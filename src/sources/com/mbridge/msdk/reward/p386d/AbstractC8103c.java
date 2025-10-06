package com.mbridge.msdk.reward.p386d;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.C7650f;
import com.mbridge.msdk.foundation.same.net.C7669l;
import com.mbridge.msdk.foundation.same.net.p346b.C7637a;
import com.mbridge.msdk.foundation.same.net.p348d.C7642b;
import com.mbridge.msdk.foundation.same.net.p351g.C7655a;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.out.Frame;
import java.util.List;
import org.json.JSONObject;

/* compiled from: RewardResponseHandler.java */
/* renamed from: com.mbridge.msdk.reward.d.c */
/* loaded from: classes3.dex */
public abstract class AbstractC8103c extends C7650f<JSONObject> {

    /* renamed from: a */
    private static final String f22614a = "c";

    /* renamed from: b */
    private int f22615b;

    /* renamed from: c */
    private String f22616c;

    /* renamed from: a */
    public abstract void mo27505a(List<Frame> list);

    /* renamed from: a */
    public abstract void mo27506a(List<C7642b> list, CampaignUnit campaignUnit);

    /* renamed from: b */
    public abstract void mo27507b(int i2, String str, int i3);

    /* renamed from: a */
    public final void m27510a(String str) {
        this.f22616c = str;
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
        int i2 = this.f22615b;
        if (i2 == 0) {
            final List<C7642b> list = c7669l.f20827c.f20718d;
            final JSONObject jSONObject = c7669l.f20825a;
            final int optInt = jSONObject.optInt("status");
            if (1 == optInt) {
                calcRequestTime(System.currentTimeMillis());
                final String optString = jSONObject.optString("version");
                C7630b.m25751a().execute(new Runnable() { // from class: com.mbridge.msdk.reward.d.c.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        final CampaignUnit parseV5CampaignUnit = "v5".equals(optString) ? CampaignUnit.parseV5CampaignUnit(jSONObject.optJSONObject("data"), AbstractC8103c.this.f22616c) : CampaignUnit.parseCampaignUnit(jSONObject.optJSONObject("data"), AbstractC8103c.this.f22616c);
                        C7630b.m25758h().post(new Runnable() { // from class: com.mbridge.msdk.reward.d.c.1.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                CampaignUnit campaignUnit = parseV5CampaignUnit;
                                if (campaignUnit != null && campaignUnit.getAds() != null && parseV5CampaignUnit.getAds().size() > 0) {
                                    AbstractC8103c.this.mo27506a(list, parseV5CampaignUnit);
                                    AbstractC8103c.this.saveRequestTime(parseV5CampaignUnit.getAds().size());
                                    return;
                                }
                                CampaignUnit campaignUnit2 = parseV5CampaignUnit;
                                String msg = campaignUnit2 != null ? campaignUnit2.getMsg() : null;
                                if (TextUtils.isEmpty(msg)) {
                                    msg = jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
                                }
                                AbstractC8103c.this.mo27507b(optInt, msg, 2);
                            }
                        });
                    }
                });
                return;
            }
            m27509a(list, jSONObject, optInt);
            return;
        }
        if (i2 == 1) {
            List<C7642b> list2 = c7669l.f20827c.f20718d;
            JSONObject jSONObject2 = c7669l.f20825a;
            int optInt2 = jSONObject2.optInt("status");
            if (1 == optInt2) {
                calcRequestTime(System.currentTimeMillis());
                if ("v5".equals(jSONObject2.optString("version"))) {
                    parseCampaignUnit = CampaignUnit.parseV5CampaignUnit(jSONObject2.optJSONObject("data"), this.f22616c);
                } else {
                    parseCampaignUnit = CampaignUnit.parseCampaignUnit(jSONObject2.optJSONObject("data"), this.f22616c);
                }
                if (parseCampaignUnit != null && parseCampaignUnit.getListFrames() != null && parseCampaignUnit.getListFrames().size() > 0) {
                    List<Frame> listFrames = parseCampaignUnit.getListFrames();
                    mo27505a(listFrames);
                    saveRequestTime(listFrames.size());
                    return;
                } else {
                    String msg = parseCampaignUnit != null ? parseCampaignUnit.getMsg() : null;
                    if (TextUtils.isEmpty(msg)) {
                        msg = jSONObject2.optString(NotificationCompat.CATEGORY_MESSAGE);
                    }
                    mo27507b(optInt2, msg, 2);
                    return;
                }
            }
            m27509a(list2, jSONObject2, optInt2);
        }
    }

    /* renamed from: a */
    private void m27509a(List<C7642b> list, JSONObject jSONObject, int i2) {
        String str = "";
        if (list != null && list.size() > 0) {
            for (C7642b c7642b : list) {
                if (c7642b != null) {
                    String m25795a = c7642b.m25795a();
                    if (!TextUtils.isEmpty(m25795a) && m25795a.equals("data_res_type")) {
                        str = c7642b.m25796b();
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(str) && str.equals("1")) {
            mo27507b(i2, jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE), 3);
        } else {
            mo27507b(i2, jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE), 2);
        }
    }

    @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onError(C7637a c7637a) {
        C7712aa.m26198d(f22614a, "errorCode = " + c7637a.f20662a);
        mo27507b(c7637a.f20662a, C7655a.m25816a(c7637a), 1);
    }
}

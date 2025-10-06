package com.mbridge.msdk.splash.p393f;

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

/* compiled from: SplashResponseHandler.java */
/* renamed from: com.mbridge.msdk.splash.f.c */
/* loaded from: classes3.dex */
public abstract class AbstractC8132c extends C7650f<JSONObject> {

    /* renamed from: a */
    private static final String f22895a = "c";

    /* renamed from: b */
    private int f22896b;

    /* renamed from: c */
    private String f22897c;

    /* renamed from: a */
    public abstract void mo27800a(List<Frame> list);

    /* renamed from: a */
    public abstract void mo27801a(List<C7642b> list, CampaignUnit campaignUnit);

    /* renamed from: b */
    public abstract void mo27802b(int i2, String str);

    /* renamed from: a */
    public final void m27804a(String str) {
        this.f22897c = str;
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
        int i2 = this.f22896b;
        if (i2 == 0) {
            final List<C7642b> list = c7669l.f20827c.f20718d;
            final JSONObject jSONObject = c7669l.f20825a;
            final int optInt = jSONObject.optInt("status");
            if (1 == optInt) {
                calcRequestTime(System.currentTimeMillis());
                final String optString = jSONObject.optString("version");
                C7630b.m25751a().execute(new Runnable() { // from class: com.mbridge.msdk.splash.f.c.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        final CampaignUnit parseV5CampaignUnit = "v5".equals(optString) ? CampaignUnit.parseV5CampaignUnit(jSONObject.optJSONObject("data"), AbstractC8132c.this.f22897c) : CampaignUnit.parseCampaignUnit(jSONObject.optJSONObject("data"), AbstractC8132c.this.f22897c);
                        C7630b.m25758h().post(new Runnable() { // from class: com.mbridge.msdk.splash.f.c.1.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                CampaignUnit campaignUnit = parseV5CampaignUnit;
                                if (campaignUnit != null && campaignUnit.getAds() != null && parseV5CampaignUnit.getAds().size() > 0) {
                                    AbstractC8132c.this.mo27801a(list, parseV5CampaignUnit);
                                    AbstractC8132c.this.saveRequestTime(parseV5CampaignUnit.getAds().size());
                                    return;
                                }
                                CampaignUnit campaignUnit2 = parseV5CampaignUnit;
                                String msg = campaignUnit2 != null ? campaignUnit2.getMsg() : null;
                                if (TextUtils.isEmpty(msg)) {
                                    msg = jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
                                }
                                AbstractC8132c.this.mo27802b(optInt, msg);
                            }
                        });
                    }
                });
                return;
            }
            mo27802b(optInt, jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE));
            return;
        }
        if (i2 == 1) {
            List<C7642b> list2 = c7669l.f20827c.f20718d;
            JSONObject jSONObject2 = c7669l.f20825a;
            int optInt2 = jSONObject2.optInt("status");
            if (1 == optInt2) {
                calcRequestTime(System.currentTimeMillis());
                if ("v5".equals(jSONObject2.optString("version"))) {
                    parseCampaignUnit = CampaignUnit.parseV5CampaignUnit(jSONObject2.optJSONObject("data"), this.f22897c);
                } else {
                    parseCampaignUnit = CampaignUnit.parseCampaignUnit(jSONObject2.optJSONObject("data"), this.f22897c);
                }
                if (parseCampaignUnit != null && parseCampaignUnit.getListFrames() != null && parseCampaignUnit.getListFrames().size() > 0) {
                    List<Frame> listFrames = parseCampaignUnit.getListFrames();
                    mo27800a(listFrames);
                    saveRequestTime(listFrames.size());
                    return;
                } else {
                    String msg = parseCampaignUnit != null ? parseCampaignUnit.getMsg() : null;
                    if (TextUtils.isEmpty(msg)) {
                        msg = jSONObject2.optString(NotificationCompat.CATEGORY_MESSAGE);
                    }
                    mo27802b(optInt2, msg);
                    return;
                }
            }
            mo27802b(optInt2, jSONObject2.optString(NotificationCompat.CATEGORY_MESSAGE));
        }
    }

    @Override // com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
    public void onError(C7637a c7637a) {
        C7712aa.m26198d(f22895a, "errorCode = " + c7637a.f20662a);
        mo27802b(c7637a.f20662a, C7655a.m25816a(c7637a));
    }
}

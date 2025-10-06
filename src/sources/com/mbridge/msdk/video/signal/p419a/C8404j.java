package com.mbridge.msdk.video.signal.p419a;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C7357a;
import com.mbridge.msdk.click.C7361b;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.C7536c;
import com.mbridge.msdk.foundation.entity.C7601n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7555q;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7720ai;
import com.mbridge.msdk.foundation.tools.C7730e;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.videocommon.p423d.C8519a;
import com.mbridge.msdk.videocommon.p423d.C8520b;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: JSCommon.java */
/* renamed from: com.mbridge.msdk.video.signal.a.j */
/* loaded from: classes4.dex */
public final class C8404j extends C8397c {

    /* renamed from: n */
    private Activity f23995n;

    /* renamed from: o */
    private String f23996o;

    /* renamed from: p */
    private String f23997p;

    /* renamed from: q */
    private CampaignEx f23998q;

    /* renamed from: r */
    private List<CampaignEx> f23999r;

    /* renamed from: s */
    private int f24000s;

    /* renamed from: t */
    private String f24001t = "";

    /* renamed from: u */
    private String f24002u = "";

    /* renamed from: v */
    private boolean f24003v = false;

    /* renamed from: w */
    private boolean f24004w = false;

    /* renamed from: a */
    public final void m28562a(CampaignEx campaignEx) {
        this.f23998q = campaignEx;
    }

    /* renamed from: a */
    public final void m28563a(List<CampaignEx> list) {
        this.f23999r = list;
    }

    /* renamed from: c */
    public final void m28565c(boolean z) {
        this.f24003v = z;
    }

    public C8404j(Activity activity, CampaignEx campaignEx) {
        this.f23995n = activity;
        this.f23998q = campaignEx;
    }

    public C8404j(Activity activity, CampaignEx campaignEx, List<CampaignEx> list) {
        this.f23995n = activity;
        this.f23998q = campaignEx;
        this.f23999r = list;
    }

    /* renamed from: n */
    public final void m28569n() {
        this.f23996o = "";
    }

    /* renamed from: c */
    public final void m28564c(String str) {
        this.f24001t = str;
    }

    /* renamed from: d */
    public final void m28566d(String str) {
        this.f24002u = str;
    }

    /* renamed from: o */
    public final int m28570o() {
        return this.f24000s;
    }

    /* renamed from: i */
    public final void m28568i(int i2) {
        this.f24000s = i2;
    }

    /* renamed from: d */
    public final void m28567d(boolean z) {
        this.f24004w = z;
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8397c, com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: c */
    public final String mo28519c() {
        this.f23987l.mo28043a();
        this.f23976a = true;
        if (TextUtils.isEmpty(this.f23996o)) {
            this.f23996o = m28551p();
        } else {
            this.f23996o = C7717af.m26270b(this.f23996o, "tun", C7748w.m26470y() + "");
        }
        return this.f23996o;
    }

    /* renamed from: p */
    private String m28551p() {
        JSONObject jSONObject = new JSONObject();
        C7730e c7730e = new C7730e(C7535b.m25216d().m25238g());
        try {
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, this.f23984i);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("instanceId", this.f24001t);
            jSONObject2.put("rootViewInstanceId", this.f24002u);
            jSONObject2.put("isRootTemplateWebView", this.f24003v);
            jSONObject.put("sdk_info", "MAL_16.5.81,3.0.1");
            jSONObject2.put("playVideoMute", this.f23988m);
            jSONObject.put("sdkSetting", jSONObject2);
            jSONObject.put(C7198a.h.f17559G, c7730e.mo26347a());
            JSONArray jSONArray = new JSONArray();
            List<CampaignEx> list = this.f23999r;
            if (list != null && list.size() > 0) {
                for (CampaignEx campaignEx : this.f23999r) {
                    jSONArray.put(CampaignEx.campaignToJsonObject(campaignEx, campaignEx.isReady(), m28550b(campaignEx)));
                }
            } else {
                jSONArray.put(CampaignEx.campaignToJsonObject(this.f23998q));
            }
            jSONObject.put("campaignList", jSONArray);
            jSONObject.put("unitSetting", m28560y());
            String m24396c = C7354f.m24384a().m24396c(C7535b.m25216d().m25239h());
            if (!TextUtils.isEmpty(m24396c)) {
                JSONObject jSONObject3 = new JSONObject(m24396c);
                m28547a(jSONObject3);
                String m24398d = C7354f.m24384a().m24398d(this.f23984i);
                if (!TextUtils.isEmpty(m24398d)) {
                    jSONObject3.put("ivreward", new JSONObject(m24398d));
                }
                jSONObject.put("appSetting", jSONObject3);
            }
            jSONObject.put("rewardSetting", m28561z());
            if (!TextUtils.isEmpty(this.f23984i)) {
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, this.f23984i);
            }
            jSONObject.put("rw_plus", this.f24004w ? "1" : "0");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: a */
    private void m28547a(JSONObject jSONObject) {
        try {
            Context m25238g = C7535b.m25216d().m25238g();
            String obj = C7720ai.m26316b(m25238g, "MBridge_ConfirmTitle" + this.f23984i, "").toString();
            String obj2 = C7720ai.m26316b(m25238g, "MBridge_ConfirmContent" + this.f23984i, "").toString();
            String obj3 = C7720ai.m26316b(m25238g, "MBridge_CancelText" + this.f23984i, "").toString();
            String obj4 = C7720ai.m26316b(m25238g, "MBridge_ConfirmText" + this.f23984i, "").toString();
            if (!TextUtils.isEmpty(obj)) {
                jSONObject.put("confirm_title", obj);
            }
            if (!TextUtils.isEmpty(obj2)) {
                jSONObject.put("confirm_description", obj2);
            }
            if (!TextUtils.isEmpty(obj3)) {
                jSONObject.put("confirm_t", obj3);
            }
            if (!TextUtils.isEmpty(obj4)) {
                jSONObject.put("confirm_c_play", obj4);
            }
            if (TextUtils.isEmpty(obj4)) {
                return;
            }
            jSONObject.put("confirm_c_rv", obj4);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    private CampaignEx m28546a(String str, CampaignEx campaignEx) {
        String str2;
        String str3;
        if (TextUtils.isEmpty(str)) {
            return campaignEx;
        }
        if (TextUtils.isEmpty(str) && campaignEx == null) {
            return null;
        }
        if (!str.contains("notice")) {
            try {
                JSONObject campaignToJsonObject = CampaignEx.campaignToJsonObject(campaignEx);
                CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(campaignToJsonObject);
                if (parseCampaignWithBackData == null) {
                    parseCampaignWithBackData = campaignEx;
                }
                if (!TextUtils.isEmpty(str)) {
                    m28548a(campaignToJsonObject, parseCampaignWithBackData);
                    JSONObject optJSONObject = new JSONObject(str).optJSONObject(C7604a.f20484h);
                    if (optJSONObject != null) {
                        str2 = String.valueOf(C7717af.m26267b(this.f23995n, Integer.valueOf(optJSONObject.getString(C7604a.f20482f)).intValue()));
                        str3 = String.valueOf(C7717af.m26267b(this.f23995n, Integer.valueOf(optJSONObject.getString(C7604a.f20483g)).intValue()));
                    } else {
                        str2 = "-999";
                        str3 = "-999";
                    }
                    parseCampaignWithBackData.setClickURL(C7361b.m24529a(parseCampaignWithBackData.getClickURL(), str2, str3));
                    String noticeUrl = parseCampaignWithBackData.getNoticeUrl();
                    if (optJSONObject != null) {
                        Iterator<String> keys = optJSONObject.keys();
                        StringBuilder sb = new StringBuilder();
                        while (keys.hasNext()) {
                            sb.append(C7198a.i.f17665c);
                            String next = keys.next();
                            String optString = optJSONObject.optString(next);
                            if (C7604a.f20482f.equals(next) || C7604a.f20483g.equals(next)) {
                                optString = String.valueOf(C7717af.m26267b(this.f23995n, Integer.valueOf(optString).intValue()));
                            }
                            sb.append(next);
                            sb.append(C7198a.i.f17663b);
                            sb.append(optString);
                        }
                        parseCampaignWithBackData.setNoticeUrl(noticeUrl + ((Object) sb));
                    }
                }
                return parseCampaignWithBackData;
            } catch (JSONException e2) {
                e2.printStackTrace();
                return campaignEx;
            } catch (Throwable th) {
                th.printStackTrace();
                return campaignEx;
            }
        }
        try {
            JSONObject campaignToJsonObject2 = CampaignEx.campaignToJsonObject(campaignEx);
            JSONObject jSONObject = new JSONObject(str);
            try {
                if (!jSONObject.has(CampaignEx.JSON_KEY_DEEP_LINK_URL)) {
                    campaignToJsonObject2.put(CampaignEx.JSON_KEY_DEEP_LINK_URL, "");
                }
            } catch (Exception unused) {
            }
            Iterator<String> keys2 = jSONObject.keys();
            while (keys2.hasNext()) {
                String next2 = keys2.next();
                campaignToJsonObject2.put(next2, jSONObject.getString(next2));
            }
            CampaignEx parseCampaignWithBackData2 = CampaignEx.parseCampaignWithBackData(campaignToJsonObject2);
            m28548a(campaignToJsonObject2, parseCampaignWithBackData2);
            return parseCampaignWithBackData2;
        } catch (JSONException e3) {
            e3.printStackTrace();
            return campaignEx;
        }
    }

    /* renamed from: a */
    private void m28548a(JSONObject jSONObject, CampaignEx campaignEx) {
        try {
            String optString = jSONObject.optString("unitId");
            if (TextUtils.isEmpty(optString)) {
                return;
            }
            campaignEx.setCampaignUnitId(optString);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d7  */
    @Override // com.mbridge.msdk.video.signal.p419a.C8397c, com.mbridge.msdk.video.signal.InterfaceC8502d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void click(int r6, java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.signal.p419a.C8404j.click(int, java.lang.String):void");
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8397c, com.mbridge.msdk.video.signal.InterfaceC8502d
    public final void handlerH5Exception(int i2, String str) {
        super.handlerH5Exception(i2, str);
        try {
            this.f23987l.mo28044a(i2, str);
        } catch (Throwable th) {
            C7712aa.m26196b("DefaultJSCommon", th.getMessage(), th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8397c, com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: a */
    public final void mo28509a(int i2, String str) {
        super.mo28509a(i2, str);
        if (i2 != 2) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            final String optString = jSONObject.optString(NotificationCompat.CATEGORY_EVENT, NotificationCompat.CATEGORY_EVENT);
            final String optString2 = jSONObject.optString("template", "-1");
            final String optString3 = jSONObject.optString(TtmlNode.TAG_LAYOUT, "-1");
            final String optString4 = jSONObject.optString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f23984i);
            final int m26456r = C7748w.m26456r(this.f23995n.getApplication());
            Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.video.signal.a.j.1
                @Override // java.lang.Runnable
                public final void run() {
                    C7555q.m25390a(C7546h.m25341a(C8404j.this.f23995n.getApplication())).m25392a(new C7601n("2000039", optString, optString2, optString3, optString4, C8404j.this.f23998q.getId(), m26456r, C7748w.m26421a(C8404j.this.f23995n.getApplication(), m26456r)));
                }
            };
            C7536c.m25244a();
            C7630b.m25751a().execute(runnable);
        } catch (Throwable th) {
            C7712aa.m26196b("DefaultJSCommon", th.getMessage(), th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8397c, com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: f */
    public final void mo28525f() {
        super.mo28525f();
        if (this.f23987l != null) {
            this.f23987l.mo28046b();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8397c, com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: d */
    public final void mo28521d() {
        super.mo28521d();
        try {
            Activity activity = this.f23995n;
            if (activity != null) {
                activity.finish();
            }
        } catch (Throwable th) {
            C7712aa.m26196b("DefaultJSCommon", th.getMessage(), th);
        }
    }

    /* renamed from: q */
    private C7357a m28552q() {
        if (this.f23986k == null) {
            this.f23986k = new C7357a(C7535b.m25216d().m25238g(), this.f23984i);
        }
        return this.f23986k;
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8397c, com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: g */
    public final String mo28528g(int i2) {
        switch (i2) {
            case 1:
                return m28554s().toString();
            case 2:
                return m28555t().toString();
            case 3:
                return m28556u().toString();
            case 4:
                return m28557v().toString();
            case 5:
                return m28558w().toString();
            case 6:
                return m28559x().toString();
            default:
                return m28553r().toString();
        }
    }

    /* renamed from: r */
    private JSONObject m28553r() {
        JSONObject jSONObject = new JSONObject();
        C7730e c7730e = new C7730e(C7535b.m25216d().m25238g());
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("playVideoMute", this.f23988m);
            jSONObject.put("sdkSetting", jSONObject2);
            jSONObject.put(C7198a.h.f17559G, c7730e.mo26347a());
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(CampaignEx.campaignToJsonObject(this.f23998q));
            jSONObject.put("campaignList", jSONArray);
            jSONObject.put("unitSetting", m28560y());
            String m24396c = C7354f.m24384a().m24396c(C7535b.m25216d().m25239h());
            if (!TextUtils.isEmpty(m24396c)) {
                JSONObject jSONObject3 = new JSONObject(m24396c);
                m28547a(jSONObject3);
                String m24398d = C7354f.m24384a().m24398d(this.f23984i);
                if (!TextUtils.isEmpty(m24398d)) {
                    jSONObject3.put("ivreward", m24398d);
                }
                jSONObject.put("appSetting", jSONObject3.toString());
            }
            jSONObject.put("rewardSetting", m28561z());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    /* renamed from: s */
    private JSONObject m28554s() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_info", "MAL_16.5.81,3.0.1");
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    /* renamed from: t */
    private JSONObject m28555t() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(this.f23984i)) {
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, this.f23984i);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    /* renamed from: u */
    private JSONObject m28556u() {
        JSONObject jSONObject = new JSONObject();
        try {
            String m24396c = C7354f.m24384a().m24396c(C7535b.m25216d().m25239h());
            if (!TextUtils.isEmpty(m24396c)) {
                jSONObject.put("appSetting", new JSONObject(m24396c));
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* renamed from: v */
    private JSONObject m28557v() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f23985j != null) {
                jSONObject.put("unitSetting", this.f23985j.m28783F());
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    /* renamed from: w */
    private JSONObject m28558w() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C7198a.h.f17559G, new C7730e(C7535b.m25216d().m25238g()).mo26347a());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    /* renamed from: x */
    private JSONObject m28559x() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("playVideoMute", this.f23988m);
            jSONObject2.put("instanceId", this.f24001t);
            jSONObject.put("sdkSetting", jSONObject2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    /* renamed from: y */
    private JSONObject m28560y() {
        return this.f23985j != null ? this.f23985j.m28783F() : new JSONObject();
    }

    /* renamed from: z */
    private JSONObject m28561z() {
        JSONObject jSONObject = new JSONObject();
        C8519a m28768b = C8520b.m28756a().m28768b();
        return m28768b != null ? m28768b.m28755l() : jSONObject;
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8397c, com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: a */
    public final void mo28510a(Activity activity) {
        this.f23995n = activity;
    }

    /* renamed from: b */
    private boolean m28550b(CampaignEx campaignEx) {
        C7353e m24393b;
        try {
            String m25239h = C7535b.m25216d().m25239h();
            long m24257Q = (TextUtils.isEmpty(m25239h) || (m24393b = C7354f.m24384a().m24393b(m25239h)) == null) ? 0L : m24393b.m24257Q() * 1000;
            C8519a m28768b = C8520b.m28756a().m28768b();
            long m28749f = m28768b != null ? m28768b.m28749f() : 0L;
            if (campaignEx != null) {
                return campaignEx.isSpareOffer(m28749f, m24257Q);
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8397c, com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: b */
    public final void mo28516b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f23997p = str;
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8397c, com.mbridge.msdk.video.signal.InterfaceC8410c
    /* renamed from: i */
    public final String mo28531i() {
        C7712aa.m26192a("DefaultJSCommon", "getNotchArea");
        return this.f23997p;
    }
}

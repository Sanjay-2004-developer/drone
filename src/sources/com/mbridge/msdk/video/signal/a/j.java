package com.mbridge.msdk.video.signal.a;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.q;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.foundation.tools.w;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: JSCommon.java */
/* loaded from: classes4.dex */
public final class j extends c {

    /* renamed from: n, reason: collision with root package name */
    private Activity f16498n;

    /* renamed from: o, reason: collision with root package name */
    private String f16499o;

    /* renamed from: p, reason: collision with root package name */
    private String f16500p;

    /* renamed from: q, reason: collision with root package name */
    private CampaignEx f16501q;

    /* renamed from: r, reason: collision with root package name */
    private List<CampaignEx> f16502r;

    /* renamed from: s, reason: collision with root package name */
    private int f16503s;
    private String t = "";
    private String u = "";
    private boolean v = false;
    private boolean w = false;

    public final void a(CampaignEx campaignEx) {
        this.f16501q = campaignEx;
    }

    public final void a(List<CampaignEx> list) {
        this.f16502r = list;
    }

    public final void c(boolean z) {
        this.v = z;
    }

    public j(Activity activity, CampaignEx campaignEx) {
        this.f16498n = activity;
        this.f16501q = campaignEx;
    }

    public j(Activity activity, CampaignEx campaignEx, List<CampaignEx> list) {
        this.f16498n = activity;
        this.f16501q = campaignEx;
        this.f16502r = list;
    }

    public final void n() {
        this.f16499o = "";
    }

    public final void c(String str) {
        this.t = str;
    }

    public final void d(String str) {
        this.u = str;
    }

    public final int o() {
        return this.f16503s;
    }

    public final void i(int i2) {
        this.f16503s = i2;
    }

    public final void d(boolean z) {
        this.w = z;
    }

    @Override // com.mbridge.msdk.video.signal.a.c, com.mbridge.msdk.video.signal.c
    public final String c() {
        this.f16490l.a();
        this.f16479a = true;
        if (TextUtils.isEmpty(this.f16499o)) {
            this.f16499o = p();
        } else {
            this.f16499o = af.b(this.f16499o, "tun", w.y() + "");
        }
        return this.f16499o;
    }

    private String p() {
        JSONObject jSONObject = new JSONObject();
        com.mbridge.msdk.foundation.tools.e eVar = new com.mbridge.msdk.foundation.tools.e(com.mbridge.msdk.foundation.controller.b.d().g());
        try {
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, this.f16487i);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("instanceId", this.t);
            jSONObject2.put("rootViewInstanceId", this.u);
            jSONObject2.put("isRootTemplateWebView", this.v);
            jSONObject.put("sdk_info", "MAL_16.5.81,3.0.1");
            jSONObject2.put("playVideoMute", this.f16491m);
            jSONObject.put("sdkSetting", jSONObject2);
            jSONObject.put(a.h.G, eVar.a());
            JSONArray jSONArray = new JSONArray();
            List<CampaignEx> list = this.f16502r;
            if (list != null && list.size() > 0) {
                for (CampaignEx campaignEx : this.f16502r) {
                    jSONArray.put(CampaignEx.campaignToJsonObject(campaignEx, campaignEx.isReady(), b(campaignEx)));
                }
            } else {
                jSONArray.put(CampaignEx.campaignToJsonObject(this.f16501q));
            }
            jSONObject.put("campaignList", jSONArray);
            jSONObject.put("unitSetting", y());
            String c2 = com.mbridge.msdk.c.f.a().c(com.mbridge.msdk.foundation.controller.b.d().h());
            if (!TextUtils.isEmpty(c2)) {
                JSONObject jSONObject3 = new JSONObject(c2);
                a(jSONObject3);
                String d2 = com.mbridge.msdk.c.f.a().d(this.f16487i);
                if (!TextUtils.isEmpty(d2)) {
                    jSONObject3.put("ivreward", new JSONObject(d2));
                }
                jSONObject.put("appSetting", jSONObject3);
            }
            jSONObject.put("rewardSetting", z());
            if (!TextUtils.isEmpty(this.f16487i)) {
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, this.f16487i);
            }
            jSONObject.put("rw_plus", this.w ? "1" : "0");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject.toString();
    }

    private void a(JSONObject jSONObject) {
        try {
            Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
            String obj = ai.b(g2, "MBridge_ConfirmTitle" + this.f16487i, "").toString();
            String obj2 = ai.b(g2, "MBridge_ConfirmContent" + this.f16487i, "").toString();
            String obj3 = ai.b(g2, "MBridge_CancelText" + this.f16487i, "").toString();
            String obj4 = ai.b(g2, "MBridge_ConfirmText" + this.f16487i, "").toString();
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

    private CampaignEx a(String str, CampaignEx campaignEx) {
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
                    a(campaignToJsonObject, parseCampaignWithBackData);
                    JSONObject optJSONObject = new JSONObject(str).optJSONObject(com.mbridge.msdk.foundation.same.a.f13628h);
                    if (optJSONObject != null) {
                        str2 = String.valueOf(af.b(this.f16498n, Integer.valueOf(optJSONObject.getString(com.mbridge.msdk.foundation.same.a.f13626f)).intValue()));
                        str3 = String.valueOf(af.b(this.f16498n, Integer.valueOf(optJSONObject.getString(com.mbridge.msdk.foundation.same.a.f13627g)).intValue()));
                    } else {
                        str2 = "-999";
                        str3 = "-999";
                    }
                    parseCampaignWithBackData.setClickURL(com.mbridge.msdk.click.b.a(parseCampaignWithBackData.getClickURL(), str2, str3));
                    String noticeUrl = parseCampaignWithBackData.getNoticeUrl();
                    if (optJSONObject != null) {
                        Iterator<String> keys = optJSONObject.keys();
                        StringBuilder sb = new StringBuilder();
                        while (keys.hasNext()) {
                            sb.append(a.i.f11174c);
                            String next = keys.next();
                            String optString = optJSONObject.optString(next);
                            if (com.mbridge.msdk.foundation.same.a.f13626f.equals(next) || com.mbridge.msdk.foundation.same.a.f13627g.equals(next)) {
                                optString = String.valueOf(af.b(this.f16498n, Integer.valueOf(optString).intValue()));
                            }
                            sb.append(next);
                            sb.append(a.i.f11173b);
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
            a(campaignToJsonObject2, parseCampaignWithBackData2);
            return parseCampaignWithBackData2;
        } catch (JSONException e3) {
            e3.printStackTrace();
            return campaignEx;
        }
    }

    private void a(JSONObject jSONObject, CampaignEx campaignEx) {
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
    @Override // com.mbridge.msdk.video.signal.a.c, com.mbridge.msdk.video.signal.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void click(int r6, java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.signal.a.j.click(int, java.lang.String):void");
    }

    @Override // com.mbridge.msdk.video.signal.a.c, com.mbridge.msdk.video.signal.d
    public final void handlerH5Exception(int i2, String str) {
        super.handlerH5Exception(i2, str);
        try {
            this.f16490l.a(i2, str);
        } catch (Throwable th) {
            aa.b("DefaultJSCommon", th.getMessage(), th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.a.c, com.mbridge.msdk.video.signal.c
    public final void a(int i2, String str) {
        super.a(i2, str);
        if (i2 != 2) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            final String optString = jSONObject.optString(NotificationCompat.CATEGORY_EVENT, NotificationCompat.CATEGORY_EVENT);
            final String optString2 = jSONObject.optString("template", "-1");
            final String optString3 = jSONObject.optString(TtmlNode.TAG_LAYOUT, "-1");
            final String optString4 = jSONObject.optString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f16487i);
            final int r2 = w.r(this.f16498n.getApplication());
            Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.video.signal.a.j.1
                @Override // java.lang.Runnable
                public final void run() {
                    q.a(com.mbridge.msdk.foundation.db.h.a(j.this.f16498n.getApplication())).a(new com.mbridge.msdk.foundation.entity.n("2000039", optString, optString2, optString3, optString4, j.this.f16501q.getId(), r2, w.a(j.this.f16498n.getApplication(), r2)));
                }
            };
            com.mbridge.msdk.foundation.controller.c.a();
            com.mbridge.msdk.foundation.same.f.b.a().execute(runnable);
        } catch (Throwable th) {
            aa.b("DefaultJSCommon", th.getMessage(), th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.a.c, com.mbridge.msdk.video.signal.c
    public final void f() {
        super.f();
        if (this.f16490l != null) {
            this.f16490l.b();
        }
    }

    @Override // com.mbridge.msdk.video.signal.a.c, com.mbridge.msdk.video.signal.c
    public final void d() {
        super.d();
        try {
            Activity activity = this.f16498n;
            if (activity != null) {
                activity.finish();
            }
        } catch (Throwable th) {
            aa.b("DefaultJSCommon", th.getMessage(), th);
        }
    }

    private com.mbridge.msdk.click.a q() {
        if (this.f16489k == null) {
            this.f16489k = new com.mbridge.msdk.click.a(com.mbridge.msdk.foundation.controller.b.d().g(), this.f16487i);
        }
        return this.f16489k;
    }

    @Override // com.mbridge.msdk.video.signal.a.c, com.mbridge.msdk.video.signal.c
    public final String g(int i2) {
        switch (i2) {
            case 1:
                return s().toString();
            case 2:
                return t().toString();
            case 3:
                return u().toString();
            case 4:
                return v().toString();
            case 5:
                return w().toString();
            case 6:
                return x().toString();
            default:
                return r().toString();
        }
    }

    private JSONObject r() {
        JSONObject jSONObject = new JSONObject();
        com.mbridge.msdk.foundation.tools.e eVar = new com.mbridge.msdk.foundation.tools.e(com.mbridge.msdk.foundation.controller.b.d().g());
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("playVideoMute", this.f16491m);
            jSONObject.put("sdkSetting", jSONObject2);
            jSONObject.put(a.h.G, eVar.a());
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(CampaignEx.campaignToJsonObject(this.f16501q));
            jSONObject.put("campaignList", jSONArray);
            jSONObject.put("unitSetting", y());
            String c2 = com.mbridge.msdk.c.f.a().c(com.mbridge.msdk.foundation.controller.b.d().h());
            if (!TextUtils.isEmpty(c2)) {
                JSONObject jSONObject3 = new JSONObject(c2);
                a(jSONObject3);
                String d2 = com.mbridge.msdk.c.f.a().d(this.f16487i);
                if (!TextUtils.isEmpty(d2)) {
                    jSONObject3.put("ivreward", d2);
                }
                jSONObject.put("appSetting", jSONObject3.toString());
            }
            jSONObject.put("rewardSetting", z());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    private JSONObject s() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_info", "MAL_16.5.81,3.0.1");
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    private JSONObject t() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(this.f16487i)) {
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, this.f16487i);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    private JSONObject u() {
        JSONObject jSONObject = new JSONObject();
        try {
            String c2 = com.mbridge.msdk.c.f.a().c(com.mbridge.msdk.foundation.controller.b.d().h());
            if (!TextUtils.isEmpty(c2)) {
                jSONObject.put("appSetting", new JSONObject(c2));
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    private JSONObject v() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f16488j != null) {
                jSONObject.put("unitSetting", this.f16488j.F());
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    private JSONObject w() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(a.h.G, new com.mbridge.msdk.foundation.tools.e(com.mbridge.msdk.foundation.controller.b.d().g()).a());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    private JSONObject x() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("playVideoMute", this.f16491m);
            jSONObject2.put("instanceId", this.t);
            jSONObject.put("sdkSetting", jSONObject2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    private JSONObject y() {
        return this.f16488j != null ? this.f16488j.F() : new JSONObject();
    }

    private JSONObject z() {
        JSONObject jSONObject = new JSONObject();
        com.mbridge.msdk.videocommon.d.a b2 = com.mbridge.msdk.videocommon.d.b.a().b();
        return b2 != null ? b2.l() : jSONObject;
    }

    @Override // com.mbridge.msdk.video.signal.a.c, com.mbridge.msdk.video.signal.c
    public final void a(Activity activity) {
        this.f16498n = activity;
    }

    private boolean b(CampaignEx campaignEx) {
        com.mbridge.msdk.c.e b2;
        try {
            String h2 = com.mbridge.msdk.foundation.controller.b.d().h();
            long Q = (TextUtils.isEmpty(h2) || (b2 = com.mbridge.msdk.c.f.a().b(h2)) == null) ? 0L : b2.Q() * 1000;
            com.mbridge.msdk.videocommon.d.a b3 = com.mbridge.msdk.videocommon.d.b.a().b();
            long f2 = b3 != null ? b3.f() : 0L;
            if (campaignEx != null) {
                return campaignEx.isSpareOffer(f2, Q);
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.mbridge.msdk.video.signal.a.c, com.mbridge.msdk.video.signal.c
    public final void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f16500p = str;
    }

    @Override // com.mbridge.msdk.video.signal.a.c, com.mbridge.msdk.video.signal.c
    public final String i() {
        aa.a("DefaultJSCommon", "getNotchArea");
        return this.f16500p;
    }
}

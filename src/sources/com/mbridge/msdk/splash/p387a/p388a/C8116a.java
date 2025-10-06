package com.mbridge.msdk.splash.p387a.p388a;

import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.click.C7361b;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.tools.C7717af;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SplashUtils.java */
/* renamed from: com.mbridge.msdk.splash.a.a.a */
/* loaded from: classes3.dex */
public class C8116a {

    /* renamed from: a */
    private static final String f22697a = "a";

    /* renamed from: a */
    public static CampaignEx m27557a(String str, CampaignEx campaignEx) {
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
                    String optString = campaignToJsonObject.optString("unitId");
                    if (!TextUtils.isEmpty(optString)) {
                        parseCampaignWithBackData.setCampaignUnitId(optString);
                    }
                    JSONObject optJSONObject = new JSONObject(str).optJSONObject(C7604a.f20484h);
                    if (optJSONObject != null) {
                        String string = optJSONObject.getString(C7604a.f20482f);
                        String string2 = optJSONObject.getString(C7604a.f20483g);
                        if (TextUtils.isEmpty(string)) {
                            string = "-999";
                        }
                        int parseInt = Integer.parseInt(string);
                        if (TextUtils.isEmpty(string2)) {
                            string2 = "-999";
                        }
                        int parseInt2 = Integer.parseInt(string2);
                        str2 = parseInt != -999 ? String.valueOf(C7717af.m26267b(C7535b.m25216d().m25238g(), parseInt)) : "-999";
                        str3 = parseInt2 != -999 ? String.valueOf(C7717af.m26267b(C7535b.m25216d().m25238g(), parseInt2)) : "-999";
                    } else {
                        str2 = "-999";
                        str3 = str2;
                    }
                    parseCampaignWithBackData.setClickURL(C7361b.m24529a(parseCampaignWithBackData.getClickURL(), str2, str3));
                    String noticeUrl = parseCampaignWithBackData.getNoticeUrl();
                    if (optJSONObject != null) {
                        Iterator<String> keys = optJSONObject.keys();
                        StringBuilder sb = new StringBuilder();
                        while (keys.hasNext()) {
                            sb.append(C7198a.i.f17665c);
                            String next = keys.next();
                            String optString2 = optJSONObject.optString(next);
                            if (C7604a.f20482f.equals(next) || C7604a.f20483g.equals(next)) {
                                if (TextUtils.isEmpty(optString2)) {
                                    optString2 = "-999";
                                }
                                int parseInt3 = Integer.parseInt(optString2);
                                optString2 = parseInt3 != -999 ? String.valueOf(C7717af.m26267b(C7535b.m25216d().m25238g(), parseInt3)) : "-999";
                            }
                            sb.append(next);
                            sb.append(C7198a.i.f17663b);
                            sb.append(optString2);
                        }
                        parseCampaignWithBackData.setNoticeUrl(noticeUrl + ((Object) sb));
                    }
                }
                return parseCampaignWithBackData;
            } catch (Throwable unused) {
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
            } catch (Exception unused2) {
            }
            Iterator<String> keys2 = jSONObject.keys();
            while (keys2.hasNext()) {
                String next2 = keys2.next();
                campaignToJsonObject2.put(next2, jSONObject.getString(next2));
            }
            CampaignEx parseCampaignWithBackData2 = CampaignEx.parseCampaignWithBackData(campaignToJsonObject2);
            String optString3 = campaignToJsonObject2.optString("unitId");
            if (!TextUtils.isEmpty(optString3)) {
                parseCampaignWithBackData2.setCampaignUnitId(optString3);
            }
            return parseCampaignWithBackData2;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return campaignEx;
        }
    }

    /* renamed from: a */
    public static String m27558a(int i2, float f2, float f3) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (i2 == 4) {
                jSONObject2.put(C7604a.f20482f, -999);
                jSONObject2.put(C7604a.f20483g, -999);
            } else {
                jSONObject2.put(C7604a.f20482f, C7717af.m26244a(C7535b.m25216d().m25238g(), f2));
                jSONObject2.put(C7604a.f20483g, C7717af.m26244a(C7535b.m25216d().m25238g(), f3));
            }
            jSONObject2.put(C7604a.f20485i, i2);
            jSONObject2.put(C7604a.f20486j, C7535b.m25216d().m25238g().getResources().getConfiguration().orientation);
            jSONObject2.put(C7604a.f20487k, C7717af.m26287e(C7535b.m25216d().m25238g()));
            jSONObject.put(C7604a.f20484h, jSONObject2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject.toString();
    }
}

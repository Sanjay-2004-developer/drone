package com.applovin.impl.mediation.p078c.p080b;

import android.net.Uri;
import android.text.TextUtils;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.impl.mediation.p078c.AbstractC1578d;
import com.applovin.impl.mediation.p078c.C1570a;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.impl.sdk.nativeAd.C1773d;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.c.b.c */
/* loaded from: classes.dex */
public class C1576c extends AbstractC1578d {
    private final AppLovinNativeAdLoadListener awg;
    private final C1570a.a awh;
    private String awi;
    private String awj;
    private String awk;

    /* renamed from: do */
    private String f5591do;

    public C1576c(JSONObject jSONObject, MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, C1760n c1760n) {
        super("TaskProcessTaboolaAd", jSONObject, maxAdapterResponseParameters, maxAdFormat, c1760n);
        this.awh = C1570a.m7511za();
        this.f5591do = "";
        this.awi = "";
        this.awj = "";
        this.awk = null;
        this.awg = appLovinNativeAdLoadListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONObject optJSONObject;
        JSONArray jSONArray = JsonUtils.getJSONArray(this.avK, "placements", new JSONArray());
        if (jSONArray.length() == 0) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10035h("TaskProcessTaboolaAd", "No ads were returned from the server");
            }
            this.awg.onNativeAdLoadFailed(AppLovinError.NO_FILL);
            return;
        }
        JSONObject jSONObject = JsonUtils.getJSONObject(jSONArray, 0, new JSONObject());
        JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "list", new JSONArray());
        String string = JsonUtils.getString(jSONObject, "name", "");
        if (jSONArray2.length() == 0) {
            C1820x c1820x2 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10035h("TaskProcessTaboolaAd", "No ads were returned from the server");
            }
            this.awg.onNativeAdLoadFailed(AppLovinError.NO_FILL);
            return;
        }
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArray2, 0, new JSONObject());
        this.f5591do = JsonUtils.getString(jSONObject2, "id", "");
        C1820x c1820x3 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("TaskProcessTaboolaAd", "Processing Taboola ad (" + this.f5591do + ") for placement: " + string + APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        this.awi = JsonUtils.getString(jSONObject2, "type", "");
        this.awj = JsonUtils.getString(jSONObject2, "origin", "");
        this.awk = JsonUtils.getString(jSONObject2, "discloser", null);
        this.awh.m7529cb("Taboola_2.0");
        this.awh.m7530cc(JsonUtils.getString(jSONObject2, "name", ""));
        this.awh.m7531cd(JsonUtils.getString(jSONObject2, "branding", ""));
        this.awh.m7532ce(JsonUtils.getString(jSONObject2, "description", ""));
        this.awh.m7534cg(JsonUtils.getString(jSONObject2, "url", null));
        JSONArray jSONArray3 = JsonUtils.getJSONArray(jSONObject2, "thumbnail", new JSONArray());
        if (jSONArray3.length() > 0 && (optJSONObject = jSONArray3.optJSONObject(0)) != null) {
            this.awh.m7533cf(JsonUtils.getString(optJSONObject, "url", null));
            this.awh.m7535gs(JsonUtils.getInt(optJSONObject, "width", 0));
            this.awh.m7536gt(JsonUtils.getInt(optJSONObject, "height", 0));
        }
        JSONArray jSONArray4 = JsonUtils.getJSONArray(jSONObject2, "beacons", null);
        JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONObject, "events", (JSONObject) null);
        JSONArray jSONArray5 = JsonUtils.getJSONArray(JsonUtils.getJSONObject(this.avK, "user", (JSONObject) null), "beacons", null);
        this.awh.m7528b(m7595a(jSONObject3, jSONArray4));
        this.awh.m7526D(m7596b(jSONArray4, jSONArray5));
        this.awh.m7527E(m7594a(jSONObject3, jSONArray4, jSONArray5));
        JSONObject o2 = m7608o(mo7548zv());
        C1820x c1820x4 = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("TaskProcessTaboolaAd", "Starting render task for Taboola ad: " + string + APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        this.sdk.m9106BO().m8929a(new C1773d(o2, this.awg, this.sdk), C1742q.b.MAIN);
    }

    @Override // com.applovin.impl.mediation.p078c.AbstractC1578d
    /* renamed from: zv */
    protected JSONObject mo7548zv() {
        JSONObject a2 = m7606a(this.awh.m7537zp());
        JsonUtils.putString(a2, "cache_prefix", "taboola_");
        JsonUtils.putString(a2, "type", "taboola");
        JsonUtils.putString(a2, CampaignEx.JSON_KEY_PRIVACY_URL, this.awk);
        return a2;
    }

    /* renamed from: a */
    private List<String> m7594a(JSONObject jSONObject, JSONArray jSONArray, JSONArray jSONArray2) {
        ArrayList arrayList = new ArrayList();
        String string = JsonUtils.getString(jSONObject, "available", null);
        if (StringUtils.isValidString(string)) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("TaskProcessTaboolaAd", "Processed impression URL: " + string);
            }
            arrayList.add(string);
        }
        String string2 = JsonUtils.getString(jSONObject, "visible", null);
        if (StringUtils.isValidString(string2)) {
            C1820x c1820x2 = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("TaskProcessTaboolaAd", "Processed impression URL: " + string2);
            }
            arrayList.add(string2);
        }
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                Object objectAtIndex = JsonUtils.getObjectAtIndex(jSONArray, i2, null);
                String m7593a = m7593a(objectAtIndex, "available", "pixel");
                if (!StringUtils.isValidString(m7593a)) {
                    m7593a = m7593a(objectAtIndex, "visible", "pixel");
                }
                if (!TextUtils.isEmpty(m7593a)) {
                    C1820x c1820x3 = this.logger;
                    if (C1820x.m10022Fn()) {
                        this.logger.m10033f("TaskProcessTaboolaAd", "Processed impression URL: " + m7593a);
                    }
                    arrayList.add(m7593a);
                }
            }
        }
        if (jSONArray2 != null) {
            for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                String m7593a2 = m7593a(JsonUtils.getObjectAtIndex(jSONArray2, i3, null), (String) null, "pixel");
                if (!TextUtils.isEmpty(m7593a2)) {
                    C1820x c1820x4 = this.logger;
                    if (C1820x.m10022Fn()) {
                        this.logger.m10033f("TaskProcessTaboolaAd", "Processed impression URL: " + m7593a2);
                    }
                    arrayList.add(m7593a2);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private JSONArray m7595a(JSONObject jSONObject, JSONArray jSONArray) {
        JSONArray jSONArray2 = new JSONArray();
        String string = JsonUtils.getString(jSONObject, CampaignEx.JSON_NATIVE_VIDEO_CLICK, null);
        if (StringUtils.isValidString(string)) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("TaskProcessTaboolaAd", "Processed click tracking URL: " + string);
            }
            jSONArray2.put(string);
        }
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String m7593a = m7593a(JsonUtils.getObjectAtIndex(jSONArray, i2, null), CampaignEx.JSON_NATIVE_VIDEO_CLICK, "pixel");
                if (!TextUtils.isEmpty(m7593a)) {
                    C1820x c1820x2 = this.logger;
                    if (C1820x.m10022Fn()) {
                        this.logger.m10033f("TaskProcessTaboolaAd", "Processed click tracking URL: " + m7593a);
                    }
                    jSONArray2.put(m7593a);
                }
            }
        }
        return jSONArray2;
    }

    /* renamed from: b */
    private List<String> m7596b(JSONArray jSONArray, JSONArray jSONArray2) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String m7593a = m7593a(JsonUtils.getObjectAtIndex(jSONArray, i2, null), (String) null, "script");
                if (!TextUtils.isEmpty(m7593a)) {
                    arrayList.add(Uri.decode(m7593a));
                }
            }
        }
        if (jSONArray2 != null) {
            for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                String m7593a2 = m7593a(JsonUtils.getObjectAtIndex(jSONArray2, i3, null), (String) null, "script");
                if (!TextUtils.isEmpty(m7593a2)) {
                    arrayList.add(Uri.decode(m7593a2));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private String m7593a(Object obj, String str, String str2) {
        if (!(obj instanceof JSONObject)) {
            return null;
        }
        JSONObject jSONObject = (JSONObject) obj;
        String string = JsonUtils.getString(jSONObject, "onEvent", "");
        String string2 = JsonUtils.getString(jSONObject, "type", "");
        if (StringUtils.isValidString(str) && !str.equalsIgnoreCase(string)) {
            return null;
        }
        if (!StringUtils.isValidString(str2) || str2.equalsIgnoreCase(string2)) {
            return JsonUtils.getString(jSONObject, "value", null);
        }
        return null;
    }
}

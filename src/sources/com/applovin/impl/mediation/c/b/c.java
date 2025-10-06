package com.applovin.impl.mediation.c.b;

import android.net.Uri;
import android.text.TextUtils;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.impl.mediation.c.a;
import com.applovin.impl.mediation.c.d;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.e.q;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.x;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class c extends d {
    private final AppLovinNativeAdLoadListener awg;
    private final a.C0063a awh;
    private String awi;
    private String awj;
    private String awk;

    /* renamed from: do, reason: not valid java name */
    private String f6do;

    public c(JSONObject jSONObject, MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, n nVar) {
        super("TaskProcessTaboolaAd", jSONObject, maxAdapterResponseParameters, maxAdFormat, nVar);
        this.awh = com.applovin.impl.mediation.c.a.za();
        this.f6do = "";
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
            x xVar = this.logger;
            if (x.Fn()) {
                this.logger.h("TaskProcessTaboolaAd", "No ads were returned from the server");
            }
            this.awg.onNativeAdLoadFailed(AppLovinError.NO_FILL);
            return;
        }
        JSONObject jSONObject = JsonUtils.getJSONObject(jSONArray, 0, new JSONObject());
        JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "list", new JSONArray());
        String string = JsonUtils.getString(jSONObject, "name", "");
        if (jSONArray2.length() == 0) {
            x xVar2 = this.logger;
            if (x.Fn()) {
                this.logger.h("TaskProcessTaboolaAd", "No ads were returned from the server");
            }
            this.awg.onNativeAdLoadFailed(AppLovinError.NO_FILL);
            return;
        }
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArray2, 0, new JSONObject());
        this.f6do = JsonUtils.getString(jSONObject2, "id", "");
        x xVar3 = this.logger;
        if (x.Fn()) {
            this.logger.f("TaskProcessTaboolaAd", "Processing Taboola ad (" + this.f6do + ") for placement: " + string + APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        this.awi = JsonUtils.getString(jSONObject2, "type", "");
        this.awj = JsonUtils.getString(jSONObject2, "origin", "");
        this.awk = JsonUtils.getString(jSONObject2, "discloser", null);
        this.awh.cb("Taboola_2.0");
        this.awh.cc(JsonUtils.getString(jSONObject2, "name", ""));
        this.awh.cd(JsonUtils.getString(jSONObject2, "branding", ""));
        this.awh.ce(JsonUtils.getString(jSONObject2, "description", ""));
        this.awh.cg(JsonUtils.getString(jSONObject2, "url", null));
        JSONArray jSONArray3 = JsonUtils.getJSONArray(jSONObject2, "thumbnail", new JSONArray());
        if (jSONArray3.length() > 0 && (optJSONObject = jSONArray3.optJSONObject(0)) != null) {
            this.awh.cf(JsonUtils.getString(optJSONObject, "url", null));
            this.awh.gs(JsonUtils.getInt(optJSONObject, "width", 0));
            this.awh.gt(JsonUtils.getInt(optJSONObject, "height", 0));
        }
        JSONArray jSONArray4 = JsonUtils.getJSONArray(jSONObject2, "beacons", null);
        JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONObject, "events", (JSONObject) null);
        JSONArray jSONArray5 = JsonUtils.getJSONArray(JsonUtils.getJSONObject(this.avK, "user", (JSONObject) null), "beacons", null);
        this.awh.b(a(jSONObject3, jSONArray4));
        this.awh.D(b(jSONArray4, jSONArray5));
        this.awh.E(a(jSONObject3, jSONArray4, jSONArray5));
        JSONObject o2 = o(zv());
        x xVar4 = this.logger;
        if (x.Fn()) {
            this.logger.f("TaskProcessTaboolaAd", "Starting render task for Taboola ad: " + string + APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        this.sdk.BO().a(new com.applovin.impl.sdk.nativeAd.d(o2, this.awg, this.sdk), q.b.MAIN);
    }

    @Override // com.applovin.impl.mediation.c.d
    protected JSONObject zv() {
        JSONObject a2 = a(this.awh.zp());
        JsonUtils.putString(a2, "cache_prefix", "taboola_");
        JsonUtils.putString(a2, "type", "taboola");
        JsonUtils.putString(a2, CampaignEx.JSON_KEY_PRIVACY_URL, this.awk);
        return a2;
    }

    private List<String> a(JSONObject jSONObject, JSONArray jSONArray, JSONArray jSONArray2) {
        ArrayList arrayList = new ArrayList();
        String string = JsonUtils.getString(jSONObject, "available", null);
        if (StringUtils.isValidString(string)) {
            x xVar = this.logger;
            if (x.Fn()) {
                this.logger.f("TaskProcessTaboolaAd", "Processed impression URL: " + string);
            }
            arrayList.add(string);
        }
        String string2 = JsonUtils.getString(jSONObject, "visible", null);
        if (StringUtils.isValidString(string2)) {
            x xVar2 = this.logger;
            if (x.Fn()) {
                this.logger.f("TaskProcessTaboolaAd", "Processed impression URL: " + string2);
            }
            arrayList.add(string2);
        }
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                Object objectAtIndex = JsonUtils.getObjectAtIndex(jSONArray, i2, null);
                String a2 = a(objectAtIndex, "available", "pixel");
                if (!StringUtils.isValidString(a2)) {
                    a2 = a(objectAtIndex, "visible", "pixel");
                }
                if (!TextUtils.isEmpty(a2)) {
                    x xVar3 = this.logger;
                    if (x.Fn()) {
                        this.logger.f("TaskProcessTaboolaAd", "Processed impression URL: " + a2);
                    }
                    arrayList.add(a2);
                }
            }
        }
        if (jSONArray2 != null) {
            for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                String a3 = a(JsonUtils.getObjectAtIndex(jSONArray2, i3, null), (String) null, "pixel");
                if (!TextUtils.isEmpty(a3)) {
                    x xVar4 = this.logger;
                    if (x.Fn()) {
                        this.logger.f("TaskProcessTaboolaAd", "Processed impression URL: " + a3);
                    }
                    arrayList.add(a3);
                }
            }
        }
        return arrayList;
    }

    private JSONArray a(JSONObject jSONObject, JSONArray jSONArray) {
        JSONArray jSONArray2 = new JSONArray();
        String string = JsonUtils.getString(jSONObject, CampaignEx.JSON_NATIVE_VIDEO_CLICK, null);
        if (StringUtils.isValidString(string)) {
            x xVar = this.logger;
            if (x.Fn()) {
                this.logger.f("TaskProcessTaboolaAd", "Processed click tracking URL: " + string);
            }
            jSONArray2.put(string);
        }
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String a2 = a(JsonUtils.getObjectAtIndex(jSONArray, i2, null), CampaignEx.JSON_NATIVE_VIDEO_CLICK, "pixel");
                if (!TextUtils.isEmpty(a2)) {
                    x xVar2 = this.logger;
                    if (x.Fn()) {
                        this.logger.f("TaskProcessTaboolaAd", "Processed click tracking URL: " + a2);
                    }
                    jSONArray2.put(a2);
                }
            }
        }
        return jSONArray2;
    }

    private List<String> b(JSONArray jSONArray, JSONArray jSONArray2) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String a2 = a(JsonUtils.getObjectAtIndex(jSONArray, i2, null), (String) null, "script");
                if (!TextUtils.isEmpty(a2)) {
                    arrayList.add(Uri.decode(a2));
                }
            }
        }
        if (jSONArray2 != null) {
            for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                String a3 = a(JsonUtils.getObjectAtIndex(jSONArray2, i3, null), (String) null, "script");
                if (!TextUtils.isEmpty(a3)) {
                    arrayList.add(Uri.decode(a3));
                }
            }
        }
        return arrayList;
    }

    private String a(Object obj, String str, String str2) {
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

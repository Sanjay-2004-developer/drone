package com.applovin.impl.sdk.p101ad;

import android.net.Uri;
import com.applovin.impl.adview.AbstractC1504j;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p100a.C1681c;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.ad.a */
/* loaded from: classes.dex */
public final class C1690a extends AbstractC1694e {
    private final String aGb;
    private final String aGc;
    private final String aGd;
    private final C1681c aGe;

    public C1690a(JSONObject jSONObject, JSONObject jSONObject2, EnumC1691b enumC1691b, C1760n c1760n) {
        super(jSONObject, jSONObject2, enumC1691b, c1760n);
        this.aGb = m8508FB();
        this.aGc = m8512FJ();
        this.aGd = m8507FG();
        this.aGe = new C1681c(this);
    }

    @Override // com.applovin.impl.sdk.p101ad.AbstractC1694e
    /* renamed from: FA */
    public void mo7118FA() {
        synchronized (this.adObjectLock) {
            JsonUtils.putString(this.adObject, "html", this.aGb);
            JsonUtils.putString(this.adObject, "stream_url", this.aGd);
        }
    }

    @Override // com.applovin.impl.sdk.p101ad.AppLovinAdImpl
    public JSONObject getOriginalFullResponse() {
        JSONObject deepCopy;
        synchronized (this.fullResponseLock) {
            deepCopy = JsonUtils.deepCopy(this.fullResponse);
        }
        JSONArray jSONArray = JsonUtils.getJSONArray(deepCopy, CampaignUnit.JSON_KEY_ADS, new JSONArray());
        if (jSONArray.length() > 0) {
            JSONObject jSONObject = JsonUtils.getJSONObject(jSONArray, 0, new JSONObject());
            JsonUtils.putString(jSONObject, "html", this.aGb);
            JsonUtils.putString(jSONObject, "video", this.aGc);
            JsonUtils.putString(jSONObject, "stream_url", this.aGd);
        }
        return deepCopy;
    }

    /* renamed from: FB */
    public String m8508FB() {
        String string;
        synchronized (this.adObjectLock) {
            string = JsonUtils.getString(this.adObject, "html", "");
        }
        return string;
    }

    /* renamed from: cP */
    public void m8516cP(String str) {
        synchronized (this.adObjectLock) {
            JsonUtils.putString(this.adObject, "html", str);
        }
    }

    @Override // com.applovin.impl.sdk.p101ad.AbstractC1694e, com.applovin.impl.sdk.p100a.InterfaceC1679a
    public boolean isOpenMeasurementEnabled() {
        return getBooleanFromAdObject("omsdk_enabled", false);
    }

    @Override // com.applovin.impl.sdk.p101ad.AbstractC1694e
    /* renamed from: FC, reason: merged with bridge method [inline-methods] */
    public C1681c getAdEventTracker() {
        return this.aGe;
    }

    @Override // com.applovin.impl.sdk.p101ad.AbstractC1694e
    /* renamed from: FD */
    public String mo7119FD() {
        return this.aGc;
    }

    /* renamed from: FE */
    public String m8510FE() {
        return this.aGd;
    }

    @Override // com.applovin.impl.sdk.p101ad.AbstractC1694e
    /* renamed from: FF */
    public boolean mo7120FF() {
        return this.adObject.has("stream_url");
    }

    /* renamed from: FG */
    private String m8507FG() {
        return getStringFromAdObject("stream_url", "");
    }

    /* renamed from: FH */
    public void m8511FH() {
        synchronized (this.adObjectLock) {
            this.adObject.remove("stream_url");
        }
    }

    @Override // com.applovin.impl.sdk.p101ad.AbstractC1694e
    /* renamed from: FI */
    public Uri mo7122FI() {
        String m8507FG = m8507FG();
        if (StringUtils.isValidString(m8507FG)) {
            return Uri.parse(m8507FG);
        }
        String m8512FJ = m8512FJ();
        if (StringUtils.isValidString(m8512FJ)) {
            return Uri.parse(m8512FJ);
        }
        return null;
    }

    /* renamed from: j */
    public void m8517j(Uri uri) {
        synchronized (this.adObjectLock) {
            JsonUtils.putString(this.adObject, "video", uri.toString());
        }
    }

    /* renamed from: FJ */
    public String m8512FJ() {
        return getStringFromAdObject("video", "");
    }

    @Override // com.applovin.impl.sdk.p101ad.AppLovinAdImpl
    public boolean hasVideoUrl() {
        return mo7122FI() != null;
    }

    @Override // com.applovin.impl.sdk.p101ad.AbstractC1694e
    /* renamed from: FK */
    public Uri mo7123FK() {
        String stringFromAdObject = getStringFromAdObject(CampaignEx.JSON_KEY_CLICK_URL, "");
        if (StringUtils.isValidString(stringFromAdObject)) {
            return Uri.parse(stringFromAdObject);
        }
        return null;
    }

    @Override // com.applovin.impl.sdk.p101ad.AbstractC1694e
    /* renamed from: FL */
    public Uri mo7124FL() {
        String stringFromAdObject = getStringFromAdObject("video_click_url", "");
        if (StringUtils.isValidString(stringFromAdObject)) {
            return Uri.parse(stringFromAdObject);
        }
        return mo7123FK();
    }

    /* renamed from: FM */
    public float m8513FM() {
        return getFloatFromAdObject("mraid_close_delay_graphic", 0.0f);
    }

    /* renamed from: FN */
    public boolean m8514FN() {
        if (this.adObject.has("close_button_expandable_hidden")) {
            return getBooleanFromAdObject("close_button_expandable_hidden", false);
        }
        return true;
    }

    /* renamed from: FO */
    public AbstractC1504j.a m8515FO() {
        return m8626gC(getIntFromAdObject("expandable_style", AbstractC1504j.a.INVISIBLE.getValue()));
    }
}

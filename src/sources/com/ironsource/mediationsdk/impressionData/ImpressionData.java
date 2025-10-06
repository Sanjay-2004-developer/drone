package com.ironsource.mediationsdk.impressionData;

import com.ironsource.mediationsdk.logger.IronLog;
import java.text.DecimalFormat;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ImpressionData {
    public static final String IMPRESSION_DATA_KEY_ABTEST = "ab";
    public static final String IMPRESSION_DATA_KEY_AD_NETWORK = "adNetwork";
    public static final String IMPRESSION_DATA_KEY_AD_UNIT = "adUnit";
    public static final String IMPRESSION_DATA_KEY_AUCTION_ID = "auctionId";
    public static final String IMPRESSION_DATA_KEY_COUNTRY = "country";
    public static final String IMPRESSION_DATA_KEY_ENCRYPTED_CPM = "encryptedCPM";
    public static final String IMPRESSION_DATA_KEY_INSTANCE_ID = "instanceId";
    public static final String IMPRESSION_DATA_KEY_INSTANCE_NAME = "instanceName";
    public static final String IMPRESSION_DATA_KEY_LIFETIME_REVENUE = "lifetimeRevenue";
    public static final String IMPRESSION_DATA_KEY_PLACEMENT = "placement";
    public static final String IMPRESSION_DATA_KEY_PRECISION = "precision";
    public static final String IMPRESSION_DATA_KEY_REVENUE = "revenue";
    public static final String IMPRESSION_DATA_KEY_SEGMENT_NAME = "segmentName";

    /* renamed from: a */
    private JSONObject f16007a;

    /* renamed from: b */
    private String f16008b;

    /* renamed from: c */
    private String f16009c;

    /* renamed from: d */
    private String f16010d;

    /* renamed from: e */
    private String f16011e;

    /* renamed from: f */
    private String f16012f;

    /* renamed from: g */
    private String f16013g;

    /* renamed from: h */
    private String f16014h;

    /* renamed from: i */
    private String f16015i;

    /* renamed from: j */
    private String f16016j;

    /* renamed from: k */
    private Double f16017k;

    /* renamed from: l */
    private String f16018l;

    /* renamed from: m */
    private Double f16019m;

    /* renamed from: n */
    private String f16020n;

    /* renamed from: o */
    private DecimalFormat f16021o = new DecimalFormat("#.#####");

    public ImpressionData(ImpressionData impressionData) {
        this.f16008b = null;
        this.f16009c = null;
        this.f16010d = null;
        this.f16011e = null;
        this.f16012f = null;
        this.f16013g = null;
        this.f16014h = null;
        this.f16015i = null;
        this.f16016j = null;
        this.f16017k = null;
        this.f16018l = null;
        this.f16019m = null;
        this.f16020n = null;
        this.f16007a = impressionData.f16007a;
        this.f16008b = impressionData.f16008b;
        this.f16009c = impressionData.f16009c;
        this.f16010d = impressionData.f16010d;
        this.f16011e = impressionData.f16011e;
        this.f16012f = impressionData.f16012f;
        this.f16013g = impressionData.f16013g;
        this.f16014h = impressionData.f16014h;
        this.f16015i = impressionData.f16015i;
        this.f16016j = impressionData.f16016j;
        this.f16018l = impressionData.f16018l;
        this.f16020n = impressionData.f16020n;
        this.f16019m = impressionData.f16019m;
        this.f16017k = impressionData.f16017k;
    }

    public ImpressionData(JSONObject jSONObject) {
        Double d2 = null;
        this.f16008b = null;
        this.f16009c = null;
        this.f16010d = null;
        this.f16011e = null;
        this.f16012f = null;
        this.f16013g = null;
        this.f16014h = null;
        this.f16015i = null;
        this.f16016j = null;
        this.f16017k = null;
        this.f16018l = null;
        this.f16019m = null;
        this.f16020n = null;
        if (jSONObject != null) {
            try {
                this.f16007a = jSONObject;
                this.f16008b = jSONObject.optString("auctionId", null);
                this.f16009c = jSONObject.optString("adUnit", null);
                this.f16010d = jSONObject.optString(IMPRESSION_DATA_KEY_COUNTRY, null);
                this.f16011e = jSONObject.optString(IMPRESSION_DATA_KEY_ABTEST, null);
                this.f16012f = jSONObject.optString(IMPRESSION_DATA_KEY_SEGMENT_NAME, null);
                this.f16013g = jSONObject.optString("placement", null);
                this.f16014h = jSONObject.optString(IMPRESSION_DATA_KEY_AD_NETWORK, null);
                this.f16015i = jSONObject.optString("instanceName", null);
                this.f16016j = jSONObject.optString("instanceId", null);
                this.f16018l = jSONObject.optString(IMPRESSION_DATA_KEY_PRECISION, null);
                this.f16020n = jSONObject.optString(IMPRESSION_DATA_KEY_ENCRYPTED_CPM, null);
                double optDouble = jSONObject.optDouble(IMPRESSION_DATA_KEY_LIFETIME_REVENUE);
                this.f16019m = Double.isNaN(optDouble) ? null : Double.valueOf(optDouble);
                double optDouble2 = jSONObject.optDouble(IMPRESSION_DATA_KEY_REVENUE);
                if (!Double.isNaN(optDouble2)) {
                    d2 = Double.valueOf(optDouble2);
                }
                this.f16017k = d2;
            } catch (Exception e2) {
                IronLog.INTERNAL.error("error parsing impression " + e2.getMessage());
            }
        }
    }

    public String getAb() {
        return this.f16011e;
    }

    public String getAdNetwork() {
        return this.f16014h;
    }

    public String getAdUnit() {
        return this.f16009c;
    }

    public JSONObject getAllData() {
        return this.f16007a;
    }

    public String getAuctionId() {
        return this.f16008b;
    }

    public String getCountry() {
        return this.f16010d;
    }

    public String getEncryptedCPM() {
        return this.f16020n;
    }

    public String getInstanceId() {
        return this.f16016j;
    }

    public String getInstanceName() {
        return this.f16015i;
    }

    public Double getLifetimeRevenue() {
        return this.f16019m;
    }

    public String getPlacement() {
        return this.f16013g;
    }

    public String getPrecision() {
        return this.f16018l;
    }

    public Double getRevenue() {
        return this.f16017k;
    }

    public String getSegmentName() {
        return this.f16012f;
    }

    public void replaceMacroForPlacementWithValue(String str, String str2) {
        String str3 = this.f16013g;
        if (str3 != null) {
            String replace = str3.replace(str, str2);
            this.f16013g = replace;
            JSONObject jSONObject = this.f16007a;
            if (jSONObject != null) {
                try {
                    jSONObject.put("placement", replace);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("auctionId: '");
        sb.append(this.f16008b);
        sb.append("', adUnit: '");
        sb.append(this.f16009c);
        sb.append("', country: '");
        sb.append(this.f16010d);
        sb.append("', ab: '");
        sb.append(this.f16011e);
        sb.append("', segmentName: '");
        sb.append(this.f16012f);
        sb.append("', placement: '");
        sb.append(this.f16013g);
        sb.append("', adNetwork: '");
        sb.append(this.f16014h);
        sb.append("', instanceName: '");
        sb.append(this.f16015i);
        sb.append("', instanceId: '");
        sb.append(this.f16016j);
        sb.append("', revenue: ");
        Double d2 = this.f16017k;
        sb.append(d2 == null ? null : this.f16021o.format(d2));
        sb.append(", precision: '");
        sb.append(this.f16018l);
        sb.append("', lifetimeRevenue: ");
        Double d3 = this.f16019m;
        sb.append(d3 != null ? this.f16021o.format(d3) : null);
        sb.append(", encryptedCPM: '");
        sb.append(this.f16020n);
        return sb.toString();
    }
}

package com.mbridge.msdk.foundation.entity;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.C7536c;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C7534a;
import com.mbridge.msdk.foundation.p332a.p333a.C7525a;
import com.mbridge.msdk.foundation.p337db.p338a.C7539a;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.p340b.C7614e;
import com.mbridge.msdk.foundation.same.p340b.EnumC7612c;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7746u;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.foundation.tools.FastKV;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.out.MBConfiguration;
import com.mbridge.msdk.system.NoProGuard;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class CampaignUnit implements NoProGuard, Serializable {
    public static final String JSON_KEY_ADS = "ads";
    public static final String JSON_KEY_AD_HTML = "cam_html";
    public static final String JSON_KEY_AD_TYPE = "ad_type";
    public static final String JSON_KEY_AD_ZIP = "cam_tpl_url";
    public static final String JSON_KEY_BANNER_HTML = "cam_html";
    public static final String JSON_KEY_BANNER_URL = "cam_tpl_url";
    public static final String JSON_KEY_CSP = "csp";
    public static final String JSON_KEY_DO = "do";
    public static final String JSON_KEY_ENCRYPT_PRICE = "encrypt_p";
    public static final String JSON_KEY_END_SCREEN_URL = "end_screen_url";
    public static final String JSON_KEY_FRAME_ADS = "frames";
    public static final String JSON_KEY_HTML_URL = "html_url";
    public static final String JSON_KEY_IA_EXT1 = "ia_all_ext1";
    public static final String JSON_KEY_IA_EXT2 = "ia_all_ext2";
    public static final String JSON_KEY_IA_ICON = "ia_icon";
    public static final String JSON_KEY_IA_ORI = "ia_ori";
    public static final String JSON_KEY_IA_RST = "ia_rst";
    public static final String JSON_KEY_IA_URL = "ia_url";
    public static final String JSON_KEY_JM_DO = "jm_do";
    public static final String JSON_KEY_MOF_TEMPLATE_URL = "mof_template_url";
    public static final String JSON_KEY_MOF_TPLID = "mof_tplid";
    public static final String JSON_KEY_NSCPT = "nscpt";
    public static final String JSON_KEY_ONLY_IMPRESSION_URL = "only_impression_url";
    public static final String JSON_KEY_PARENT_SESSION_ID = "parent_session_id";
    public static final String JSON_KEY_PV_URLS = "pv_urls";
    public static final String JSON_KEY_REPLACE_TMP = "replace_tmp";
    public static final String JSON_KEY_REQ_EXT_DATA = "req_ext_data";
    public static final String JSON_KEY_RKS = "rks";
    public static final String JSON_KEY_SESSION_ID = "a";
    public static final String JSON_KEY_SH = "sh";
    public static final String JSON_KEY_TEMPLATE = "template";
    public static final String JSON_KEY_TK_TCP_PORT = "tk_tcp_port";
    public static final String JSON_KEY_TOKEN_RULE = "token_r";
    public static final String JSON_KEY_UNIT_SIZE = "unit_size";
    public static final String JSON_KEY_VCN = "vcn";
    public static final String KEY_IRLFA = "irlfa";
    private static final String TAG = "CampaignUnit";
    private static final long serialVersionUID = 1;
    private String adHtml;
    private int adType;
    private String adZip;
    public ArrayList<CampaignEx> ads;
    private String bannerHtml;
    private String bannerUrl;
    private String csp;
    private String domain;
    private double ecppv;
    private HashMap<String, String> epMap;
    private String htmlUrl;
    private String ia_all_ext1;
    private String ia_all_ext2;
    private String ia_icon;
    private int ia_ori;
    private int ia_rst;
    private String ia_url;
    private int jmDo;
    private List<Frame> listFrames;
    private String localRequestId;
    private String onlyImpressionUrl;
    private String parentSessionId;
    private String requestId;
    private HashMap<String, String> rks;
    private String sessionId;

    /* renamed from: sh */
    private String f20326sh;
    private int template;
    private int tokenRule;
    private String unitSize;
    private int vcn;
    private String msg = "";
    private StringBuffer cParams = new StringBuffer();
    private String encryptPrice = "";

    private Object nullToEmpty(Object obj) {
        return obj == null ? "" : obj;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public String getAdZip() {
        return this.adZip;
    }

    public void setAdZip(String str) {
        this.adZip = str;
    }

    public String getAdHtml() {
        return this.adHtml;
    }

    public void setAdHtml(String str) {
        this.adHtml = str;
    }

    public String getBannerUrl() {
        return this.bannerUrl;
    }

    public void setBannerUrl(String str) {
        this.bannerUrl = str;
    }

    public String getBannerHtml() {
        return this.bannerHtml;
    }

    public void setBannerHtml(String str) {
        this.bannerHtml = str;
    }

    public String getIa_icon() {
        return this.ia_icon;
    }

    public void setIa_icon(String str) {
        this.ia_icon = str;
    }

    public int getIa_rst() {
        return this.ia_rst;
    }

    public void setIa_rst(int i2) {
        this.ia_rst = i2;
    }

    public String getIa_url() {
        return this.ia_url;
    }

    public void setIa_url(String str) {
        this.ia_url = str;
    }

    public int getIa_ori() {
        return this.ia_ori;
    }

    public void setIa_ori(int i2) {
        this.ia_ori = i2;
    }

    public String getIa_all_ext1() {
        return this.ia_all_ext1;
    }

    public void setIa_all_ext1(String str) {
        this.ia_all_ext1 = str;
    }

    public String getIa_all_ext2() {
        return this.ia_all_ext2;
    }

    public void setIa_all_ext2(String str) {
        this.ia_all_ext2 = str;
    }

    public HashMap<String, String> getRks() {
        return this.rks;
    }

    public void setRks(HashMap<String, String> hashMap) {
        this.rks = hashMap;
    }

    public HashMap<String, String> getEpMap() {
        return this.epMap;
    }

    public void setEpMap(HashMap<String, String> hashMap) {
        this.epMap = hashMap;
    }

    public String getCsp() {
        return this.csp;
    }

    public void setCsp(String str) {
        this.csp = str;
    }

    public String getDomain() {
        return this.domain;
    }

    public void setDomain(String str) {
        this.domain = str;
    }

    public String getEncryptPrice() {
        return this.encryptPrice;
    }

    public void setEncryptPrice(String str) {
        this.encryptPrice = str;
    }

    public int getTokenRule() {
        int i2 = this.tokenRule;
        if (i2 == 1) {
            return i2;
        }
        return 0;
    }

    public void setTokenRule(int i2) {
        this.tokenRule = i2;
    }

    public int getVcn() {
        int i2 = this.vcn;
        if (i2 > 1) {
            return i2;
        }
        return 1;
    }

    public void setVcn(int i2) {
        this.vcn = i2;
    }

    public String getSh() {
        return this.f20326sh;
    }

    public void setSh(String str) {
        this.f20326sh = str;
    }

    public int getJmDo() {
        return this.jmDo;
    }

    public void setJmDo(int i2) {
        this.jmDo = i2;
    }

    public List<Frame> getListFrames() {
        return this.listFrames;
    }

    public void setListFrames(List<Frame> list) {
        this.listFrames = list;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public void setSessionId(String str) {
        this.sessionId = str;
    }

    public String getParentSessionId() {
        return this.parentSessionId;
    }

    public void setParentSessionId(String str) {
        this.parentSessionId = str;
    }

    public int getAdType() {
        return this.adType;
    }

    public void setAdType(int i2) {
        this.adType = i2;
    }

    public String getUnitSize() {
        return this.unitSize;
    }

    public void setUnitSize(String str) {
        this.unitSize = str;
    }

    public String getHtmlUrl() {
        return this.htmlUrl;
    }

    public void setHtmlUrl(String str) {
        this.htmlUrl = str;
    }

    public String getOnlyImpressionUrl() {
        return this.onlyImpressionUrl;
    }

    public void setOnlyImpressionUrl(String str) {
        this.onlyImpressionUrl = str;
    }

    public double getEcppv() {
        return this.ecppv;
    }

    public void setEcppv(double d2) {
        this.ecppv = d2;
    }

    public ArrayList<CampaignEx> getAds() {
        return this.ads;
    }

    public void setAds(ArrayList<CampaignEx> arrayList) {
        this.ads = arrayList;
    }

    public int getTemplate() {
        return this.template;
    }

    public void setTemplate(int i2) {
        this.template = i2;
    }

    public String assembCParams() {
        String str;
        String str2;
        StringBuffer stringBuffer = this.cParams;
        if (stringBuffer != null && stringBuffer.length() > 0) {
            return this.cParams.toString();
        }
        try {
            String a2 = C7748w.m26348a();
            Context m25238g = C7535b.m25216d().m25238g();
            String m26431e = C7748w.m26431e(m25238g);
            String m26427d = C7748w.m26427d(m25238g);
            if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                str2 = String.valueOf(C7748w.m26456r(m25238g));
                str = C7748w.m26444l(m25238g) + "x" + C7748w.m26446m(m25238g);
            } else {
                str = "";
                str2 = str;
            }
            this.cParams = this.cParams.append(getAdType()).append("|").append(nullToEmpty("1")).append("|").append(nullToEmpty(Build.VERSION.RELEASE)).append("|").append(nullToEmpty(MBConfiguration.SDK_VERSION)).append("|").append(nullToEmpty(C7748w.m26439i())).append("|").append(nullToEmpty(str)).append("|").append(nullToEmpty(Integer.valueOf(C7748w.m26437h(C7535b.m25216d().m25238g())))).append("|").append(nullToEmpty(C7748w.m26435g(C7535b.m25216d().m25238g()))).append("|").append(nullToEmpty(str2)).append("|").append(nullToEmpty(m26427d)).append(nullToEmpty(m26431e)).append("|").append("|").append("|").append("|").append(nullToEmpty(a2)).append("|").append(nullToEmpty("")).append("|").append(nullToEmpty(C7748w.m26443k())).append("|").append(nullToEmpty("")).append("|").append("").append("|").append(nullToEmpty("")).append("|").append(nullToEmpty(C7604a.f20488l + "," + C7604a.f20489m)).append("|").append(C7748w.m26462u()).append("|");
        } catch (Throwable th) {
            C7712aa.m26196b(TAG, th.getMessage(), th);
        }
        return this.cParams.toString();
    }

    public static CampaignUnit parseV5CampaignUnit(JSONObject jSONObject) {
        return parseV5CampaignUnit(jSONObject, "");
    }

    public static CampaignUnit parseV5CampaignUnit(JSONObject jSONObject, String str) {
        return parseCampaignUnit(jSONObject, str);
    }

    public static CampaignUnit parseCampaignUnit(JSONObject jSONObject) {
        return parseCampaignUnit(jSONObject, "");
    }

    public String getRequestId() {
        try {
            if (!TextUtils.isEmpty(this.requestId)) {
                return this.requestId;
            }
            if (TextUtils.isEmpty(this.onlyImpressionUrl)) {
                return "";
            }
            Uri parse = Uri.parse(this.onlyImpressionUrl);
            if (parse != null) {
                this.requestId = parse.getQueryParameter(CampaignEx.JSON_KEY_AD_K);
            }
            return this.requestId;
        } catch (Exception unused) {
            return "";
        }
    }

    public String getLocalRequestId() {
        return this.localRequestId;
    }

    public void setLocalRequestId(String str) {
        this.localRequestId = str;
        Iterator<CampaignEx> it = getAds().iterator();
        while (it.hasNext()) {
            it.next().setLocalRequestId(str);
        }
    }

    private static void getSysIDAndBKUPID(JSONObject jSONObject) {
        FastKV fastKV;
        C7536c.m25244a();
        try {
            fastKV = new FastKV.Builder(C7614e.m25687b(EnumC7612c.MBRIDGE_700_CONFIG), C7746u.m26415b("H+tU+FeXHM==")).build();
        } catch (Exception unused) {
            fastKV = null;
        }
        if (fastKV != null) {
            try {
                Context m25238g = C7535b.m25216d().m25238g();
                if (jSONObject == null || m25238g == null) {
                    return;
                }
                String optString = jSONObject.optString("b");
                if (!TextUtils.isEmpty(optString) && !TextUtils.equals(C7604a.f20488l, optString)) {
                    C7604a.f20488l = optString;
                    C7525a.m25066a().m25070a("b", C7604a.f20488l);
                    try {
                        fastKV.putString(C7746u.m26415b("H+tU+bfPhM=="), C7604a.f20488l);
                    } catch (Exception unused2) {
                    }
                }
                String optString2 = jSONObject.optString(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM);
                if (TextUtils.isEmpty(optString2) || TextUtils.equals(C7604a.f20489m, optString2)) {
                    return;
                }
                C7604a.f20489m = optString2;
                C7525a.m25066a().m25070a(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, C7604a.f20489m);
                try {
                    fastKV.putString(C7746u.m26415b("H+tU+Fz8"), C7604a.f20489m);
                    return;
                } catch (Exception unused3) {
                    return;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        try {
            Context m25238g2 = C7535b.m25216d().m25238g();
            if (jSONObject == null || m25238g2 == null) {
                return;
            }
            String optString3 = jSONObject.optString("b");
            if (!TextUtils.isEmpty(optString3) && !TextUtils.equals(C7604a.f20488l, optString3)) {
                C7604a.f20488l = optString3;
                C7525a.m25066a().m25070a("b", C7604a.f20488l);
                SharedPreferences sharedPreferences = m25238g2.getSharedPreferences(C7746u.m26415b("H+tU+FeXHM=="), 0);
                if (sharedPreferences != null) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.putString(C7746u.m26415b("H+tU+bfPhM=="), C7604a.f20488l);
                    edit.apply();
                }
            }
            String optString4 = jSONObject.optString(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM);
            if (TextUtils.isEmpty(optString4) || TextUtils.equals(C7604a.f20489m, optString4)) {
                return;
            }
            C7604a.f20489m = optString4;
            C7525a.m25066a().m25070a(ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, C7604a.f20489m);
            SharedPreferences sharedPreferences2 = m25238g2.getSharedPreferences(C7746u.m26415b("H+tU+FeXHM=="), 0);
            if (sharedPreferences2 != null) {
                SharedPreferences.Editor edit2 = sharedPreferences2.edit();
                edit2.putString(C7746u.m26415b("H+tU+Fz8"), C7604a.f20489m);
                edit2.apply();
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r29v0 ??
    java.lang.NullPointerException
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:156)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:133)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:238)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:221)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:558)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
     */
    /* JADX WARN: Failed to calculate best type for var: r29v0 ??
    java.lang.NullPointerException
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:156)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:133)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:238)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:221)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
     */
    /* JADX WARN: Failed to calculate best type for var: r29v0 ??
    java.lang.NullPointerException
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:145)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:123)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:101)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:555)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
     */
    /* JADX WARN: Failed to calculate best type for var: r29v0 ??
    java.lang.NullPointerException
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:145)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:123)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:101)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 29, insn: 0x0396: MOVE (r9 I:??[OBJECT, ARRAY]) = (r29 I:??[OBJECT, ARRAY]), block:B:80:0x0396 */
    /* JADX WARN: Not initialized variable reg: 29, insn: 0x03af: MOVE (r10 I:??[OBJECT, ARRAY]) = (r29 I:??[OBJECT, ARRAY]), block:B:78:0x03af */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v41, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v42 */
    /* JADX WARN: Type inference failed for: r10v43 */
    /* JADX WARN: Type inference failed for: r10v44, types: [com.mbridge.msdk.foundation.entity.CampaignUnit] */
    /* JADX WARN: Type inference failed for: r10v51, types: [com.mbridge.msdk.foundation.entity.CampaignUnit] */
    /* JADX WARN: Type inference failed for: r10v62 */
    /* JADX WARN: Type inference failed for: r10v63 */
    /* JADX WARN: Type inference failed for: r29v0, types: [com.mbridge.msdk.foundation.entity.CampaignUnit] */
    public static CampaignUnit parseCampaignUnit(JSONObject jSONObject, String str) {
        CampaignUnit campaignUnit;
        String str2;
        int i2;
        ArrayList arrayList;
        ?? r29;
        Object obj;
        String str3;
        CampaignUnit campaignUnit2;
        String str4;
        String str5;
        String str6;
        CampaignUnit campaignUnit3;
        String str7 = JSON_KEY_ADS;
        String str8 = "a";
        String str9 = CampaignEx.JSON_KEY_ECPPV;
        String str10 = JSON_KEY_ONLY_IMPRESSION_URL;
        String str11 = JSON_KEY_HTML_URL;
        if (jSONObject != null) {
            try {
                CampaignUnit campaignUnit4 = new CampaignUnit();
                try {
                    String optString = jSONObject.optString(JSON_KEY_RKS);
                    if (!TextUtils.isEmpty(optString)) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(optString);
                            Iterator<String> keys = jSONObject2.keys();
                            HashMap<String, String> hashMap = new HashMap<>();
                            while (keys != null && keys.hasNext()) {
                                String next = keys.next();
                                hashMap.put(next, jSONObject2.optString(next));
                            }
                            campaignUnit4.setRks(hashMap);
                        } catch (Exception unused) {
                            return campaignUnit4;
                        }
                    }
                    if (!TextUtils.isEmpty(str)) {
                        HashMap<String, String> hashMap2 = new HashMap<>();
                        hashMap2.put("encrypt_p", "");
                        hashMap2.put(KEY_IRLFA, "");
                        campaignUnit4.setEpMap(hashMap2);
                    }
                    JSONObject optJSONObject = jSONObject.optJSONObject(JSON_KEY_REQ_EXT_DATA);
                    int optInt = jSONObject.optInt(JSON_KEY_NSCPT, 1);
                    String optString2 = jSONObject.optString(JSON_KEY_MOF_TEMPLATE_URL, "");
                    int optInt2 = jSONObject.optInt(JSON_KEY_MOF_TPLID, 0);
                    String jSONObject3 = optJSONObject != null ? optJSONObject.toString() : "";
                    new JSONArray();
                    JSONArray optJSONArray = jSONObject.optJSONArray("pv_urls");
                    if (optJSONArray == null || optJSONArray.length() <= 0) {
                        str2 = jSONObject3;
                        i2 = optInt;
                        arrayList = null;
                    } else {
                        str2 = jSONObject3;
                        arrayList = new ArrayList(optJSONArray.length());
                        i2 = optInt;
                        for (int i3 = 0; i3 < optJSONArray.length(); i3++) {
                            arrayList.add(optJSONArray.getString(i3));
                        }
                    }
                    C7539a.m25262a().m25266a(jSONObject.optJSONObject(JSON_KEY_REPLACE_TMP), true);
                    getSysIDAndBKUPID(jSONObject);
                    campaignUnit4.setSessionId(jSONObject.optString("a"));
                    campaignUnit4.setParentSessionId(jSONObject.optString(JSON_KEY_PARENT_SESSION_ID));
                    campaignUnit4.setAdType(jSONObject.optInt("ad_type"));
                    campaignUnit4.setUnitSize(jSONObject.optString(JSON_KEY_UNIT_SIZE));
                    campaignUnit4.setHtmlUrl(jSONObject.optString(JSON_KEY_HTML_URL));
                    campaignUnit4.setOnlyImpressionUrl(jSONObject.optString(JSON_KEY_ONLY_IMPRESSION_URL));
                    campaignUnit4.setEcppv(jSONObject.optDouble(CampaignEx.JSON_KEY_ECPPV));
                    campaignUnit4.setTemplate(jSONObject.optInt("template"));
                    campaignUnit4.setJmDo(jSONObject.optInt(JSON_KEY_JM_DO));
                    campaignUnit4.setIa_icon(jSONObject.optString("ia_icon"));
                    campaignUnit4.setIa_rst(jSONObject.optInt("ia_rst"));
                    campaignUnit4.setIa_url(jSONObject.optString("ia_url"));
                    campaignUnit4.setIa_ori(jSONObject.optInt("ia_ori"));
                    campaignUnit4.setIa_all_ext1(jSONObject.optString(JSON_KEY_IA_EXT1));
                    campaignUnit4.setIa_all_ext2(jSONObject.optString(JSON_KEY_IA_EXT2));
                    campaignUnit4.setVcn(jSONObject.optInt("vcn"));
                    campaignUnit4.setTokenRule(jSONObject.optInt("token_r"));
                    campaignUnit4.setEncryptPrice(jSONObject.optString("encrypt_p"));
                    JSONArray optJSONArray2 = jSONObject.optJSONArray(JSON_KEY_ADS);
                    JSONArray optJSONArray3 = jSONObject.optJSONArray(JSON_KEY_FRAME_ADS);
                    campaignUnit = JSON_KEY_TK_TCP_PORT;
                    int i4 = optInt2;
                    String str12 = "web env is not support";
                    String str13 = JSON_KEY_END_SCREEN_URL;
                    try {
                        try {
                            try {
                                if (optJSONArray3 != null && optJSONArray3.length() > 0) {
                                    ArrayList arrayList2 = new ArrayList();
                                    String str14 = "template";
                                    int i5 = 0;
                                    String str15 = campaignUnit;
                                    while (i5 < optJSONArray3.length()) {
                                        JSONObject optJSONObject2 = optJSONArray3.optJSONObject(i5);
                                        int i6 = i5;
                                        JSONArray jSONArray = optJSONObject2.getJSONArray(str7);
                                        String str16 = str7;
                                        ArrayList arrayList3 = new ArrayList();
                                        String str17 = str8;
                                        String str18 = str15;
                                        int i7 = 0;
                                        while (i7 < jSONArray.length()) {
                                            JSONObject optJSONObject3 = jSONArray.optJSONObject(i7);
                                            String optString3 = jSONObject.optString(str10);
                                            String optString4 = jSONObject.optString(str11);
                                            String optString5 = jSONObject.optString(str13);
                                            String optString6 = jSONObject.optString(str9);
                                            String str19 = str18;
                                            JSONObject jSONObject4 = optJSONObject2;
                                            String str20 = str2;
                                            JSONArray jSONArray2 = optJSONArray3;
                                            JSONArray jSONArray3 = jSONArray;
                                            int i8 = i2;
                                            String str21 = str9;
                                            ArrayList arrayList4 = arrayList2;
                                            String str22 = str10;
                                            String str23 = str11;
                                            String str24 = str13;
                                            String str25 = str12;
                                            int i9 = i4;
                                            CampaignUnit campaignUnit5 = campaignUnit4;
                                            CampaignEx parseCampaign = CampaignEx.parseCampaign(optJSONObject3, optString3, optString4, optString5, false, campaignUnit4, str, optString6);
                                            if (parseCampaign != null) {
                                                parseCampaign.setKeyIaUrl(campaignUnit5.getIa_url());
                                                parseCampaign.setKeyIaOri(campaignUnit5.getIa_ori());
                                                parseCampaign.setKeyIaRst(campaignUnit5.getIa_rst());
                                                parseCampaign.setKeyIaIcon(campaignUnit5.getIa_icon());
                                                parseCampaign.setAdType(jSONObject.optInt("ad_type"));
                                                parseCampaign.setIa_ext1(jSONObject.optString(CampaignEx.KEY_IA_EXT1));
                                                parseCampaign.setIa_ext2(jSONObject.optString(CampaignEx.KEY_IA_EXT2));
                                                parseCampaign.setVcn(campaignUnit5.getVcn());
                                                parseCampaign.setTokenRule(campaignUnit5.getTokenRule());
                                                parseCampaign.setEncryptPrice(campaignUnit5.getEncryptPrice());
                                                parseCampaign.setMof_tplid(i9);
                                                str4 = optString2;
                                                parseCampaign.setMof_template_url(str4);
                                                parseCampaign.setNscpt(i8);
                                                parseCampaign.setPv_urls(arrayList);
                                                str6 = str20;
                                                parseCampaign.setReq_ext_data(str6);
                                                str5 = str19;
                                                parseCampaign.setTrackingTcpPort(jSONObject.optInt(str5, 9377));
                                                arrayList3.add(parseCampaign);
                                                campaignUnit3 = campaignUnit5;
                                            } else {
                                                str4 = optString2;
                                                str5 = str19;
                                                str6 = str20;
                                                campaignUnit3 = campaignUnit5;
                                                campaignUnit3.setMsg(str25);
                                            }
                                            i7++;
                                            arrayList2 = arrayList4;
                                            str12 = str25;
                                            i4 = i9;
                                            optString2 = str4;
                                            optJSONArray3 = jSONArray2;
                                            str9 = str21;
                                            str11 = str23;
                                            str10 = str22;
                                            i2 = i8;
                                            campaignUnit4 = campaignUnit3;
                                            str18 = str5;
                                            str2 = str6;
                                            jSONArray = jSONArray3;
                                            optJSONObject2 = jSONObject4;
                                            str13 = str24;
                                        }
                                        JSONObject jSONObject5 = optJSONObject2;
                                        String str26 = str13;
                                        String str27 = str2;
                                        int i10 = i2;
                                        String str28 = str9;
                                        JSONArray jSONArray4 = optJSONArray3;
                                        ArrayList arrayList5 = arrayList2;
                                        Frame frame = new Frame();
                                        frame.setParentSessionId(jSONObject.optString(JSON_KEY_PARENT_SESSION_ID));
                                        frame.setSessionId(jSONObject.optString(str17));
                                        frame.setCampaigns(arrayList3);
                                        String str29 = str14;
                                        frame.setTemplate(jSONObject5.optInt(str29));
                                        arrayList5.add(frame);
                                        str12 = str12;
                                        i4 = i4;
                                        str14 = str29;
                                        str8 = str17;
                                        optString2 = optString2;
                                        optJSONArray3 = jSONArray4;
                                        str11 = str11;
                                        str10 = str10;
                                        arrayList2 = arrayList5;
                                        campaignUnit4 = campaignUnit4;
                                        str15 = str18;
                                        str2 = str27;
                                        str9 = str28;
                                        str13 = str26;
                                        i2 = i10;
                                        i5 = i6 + 1;
                                        str7 = str16;
                                    }
                                    campaignUnit = campaignUnit4;
                                    campaignUnit.setListFrames(arrayList2);
                                } else {
                                    String str30 = JSON_KEY_ONLY_IMPRESSION_URL;
                                    String str31 = JSON_KEY_HTML_URL;
                                    String str32 = JSON_KEY_TK_TCP_PORT;
                                    String str33 = JSON_KEY_END_SCREEN_URL;
                                    campaignUnit = campaignUnit4;
                                    String str34 = optString2;
                                    String str35 = str2;
                                    int i11 = i2;
                                    String str36 = CampaignEx.JSON_KEY_ECPPV;
                                    if (optJSONArray2 != null && optJSONArray2.length() > 0) {
                                        ArrayList arrayList6 = new ArrayList();
                                        int i12 = 0;
                                        campaignUnit = campaignUnit;
                                        while (i12 < optJSONArray2.length()) {
                                            JSONObject optJSONObject4 = optJSONArray2.optJSONObject(i12);
                                            String str37 = str30;
                                            String optString7 = jSONObject.optString(str37);
                                            String str38 = str31;
                                            String optString8 = jSONObject.optString(str38);
                                            String str39 = str35;
                                            String str40 = str33;
                                            String optString9 = jSONObject.optString(str40);
                                            String str41 = str36;
                                            CampaignUnit campaignUnit6 = campaignUnit;
                                            String str42 = str32;
                                            JSONArray jSONArray5 = optJSONArray2;
                                            str30 = str37;
                                            str36 = str41;
                                            String str43 = str34;
                                            CampaignEx parseCampaign2 = CampaignEx.parseCampaign(optJSONObject4, optString7, optString8, optString9, false, campaignUnit6, str, jSONObject.optString(str41));
                                            if (parseCampaign2 != null) {
                                                parseCampaign2.setMof_tplid(i4);
                                                str3 = str43;
                                                parseCampaign2.setMof_template_url(str3);
                                                parseCampaign2.setNscpt(i11);
                                                parseCampaign2.setPv_urls(arrayList);
                                                parseCampaign2.setReq_ext_data(str39);
                                                parseCampaign2.setVcn(campaignUnit6.getVcn());
                                                parseCampaign2.setTokenRule(campaignUnit6.getTokenRule());
                                                parseCampaign2.setEncryptPrice(campaignUnit6.getEncryptPrice());
                                                parseCampaign2.setTrackingTcpPort(jSONObject.optInt(str42, 9377));
                                                arrayList6.add(parseCampaign2);
                                                campaignUnit2 = campaignUnit6;
                                            } else {
                                                str3 = str43;
                                                campaignUnit2 = campaignUnit6;
                                                campaignUnit2.setMsg(str12);
                                            }
                                            i12++;
                                            str35 = str39;
                                            str31 = str38;
                                            str34 = str3;
                                            optJSONArray2 = jSONArray5;
                                            str33 = str40;
                                            str32 = str42;
                                            campaignUnit = campaignUnit2;
                                        }
                                        campaignUnit.setAds(arrayList6);
                                    }
                                }
                            } catch (Exception unused2) {
                                campaignUnit = obj;
                            }
                        } catch (Exception unused3) {
                        }
                    } catch (Exception unused4) {
                        return r29;
                    }
                } catch (Exception unused5) {
                    campaignUnit = campaignUnit4;
                }
                return campaignUnit;
            } catch (Exception unused6) {
            }
        }
        return null;
    }
}

package com.applovin.impl.mediation.p077b;

import android.os.Bundle;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p103c.C1708a;
import com.applovin.impl.sdk.utils.AppLovinSdkExtraParameterKey;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinEventParameters;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.b.f */
/* loaded from: classes.dex */
public class C1566f {
    private final JSONObject adObject;
    private String amN;
    private String amS;
    private final JSONObject fullResponse;
    private final Map<String, Object> localExtraParameters;
    protected final C1760n sdk;
    private final Object adObjectLock = new Object();
    private final Object fullResponseLock = new Object();

    public C1566f(Map<String, Object> map, JSONObject jSONObject, JSONObject jSONObject2, C1760n c1760n) {
        if (c1760n == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (jSONObject2 == null) {
            throw new IllegalArgumentException("No full response specified");
        }
        if (jSONObject == null) {
            throw new IllegalArgumentException("No ad object specified");
        }
        this.sdk = c1760n;
        this.fullResponse = jSONObject2;
        this.adObject = jSONObject;
        this.localExtraParameters = map;
    }

    /* renamed from: yy */
    public JSONObject m7490yy() {
        JSONObject jSONObject;
        synchronized (this.fullResponseLock) {
            jSONObject = this.fullResponse;
        }
        return jSONObject;
    }

    /* renamed from: bW */
    protected boolean m7475bW(String str) {
        boolean has;
        synchronized (this.fullResponseLock) {
            has = this.fullResponse.has(str);
        }
        return has;
    }

    /* renamed from: a */
    protected Boolean m7470a(String str, Boolean bool) {
        Boolean bool2;
        synchronized (this.fullResponseLock) {
            bool2 = JsonUtils.getBoolean(this.fullResponse, str, bool);
        }
        return bool2;
    }

    protected int getIntFromFullResponse(String str, int i2) {
        int i3;
        synchronized (this.fullResponseLock) {
            i3 = JsonUtils.getInt(this.fullResponse, str, i2);
        }
        return i3;
    }

    /* renamed from: a */
    protected JSONArray m7471a(String str, JSONArray jSONArray) {
        JSONArray jSONArray2;
        synchronized (this.fullResponseLock) {
            jSONArray2 = JsonUtils.getJSONArray(this.fullResponse, str, jSONArray);
        }
        return jSONArray2;
    }

    protected long getLongFromFullResponse(String str, long j2) {
        long j3;
        synchronized (this.fullResponseLock) {
            j3 = JsonUtils.getLong(this.fullResponse, str, j2);
        }
        return j3;
    }

    protected String getStringFromFullResponse(String str, String str2) {
        String string;
        synchronized (this.fullResponseLock) {
            string = JsonUtils.getString(this.fullResponse, str, str2);
        }
        return string;
    }

    /* renamed from: yz */
    protected JSONObject m7491yz() {
        JSONObject jSONObject;
        synchronized (this.adObjectLock) {
            jSONObject = this.adObject;
        }
        return jSONObject;
    }

    /* renamed from: bX */
    protected boolean m7476bX(String str) {
        boolean has;
        synchronized (this.adObjectLock) {
            has = this.adObject.has(str);
        }
        return has;
    }

    /* renamed from: b */
    protected Boolean m7473b(String str, Boolean bool) {
        Boolean bool2;
        synchronized (this.adObjectLock) {
            bool2 = JsonUtils.getBoolean(this.adObject, str, bool);
        }
        return bool2;
    }

    protected float getFloatFromAdObject(String str, float f2) {
        float f3;
        synchronized (this.adObjectLock) {
            f3 = JsonUtils.getFloat(this.adObject, str, f2);
        }
        return f3;
    }

    /* renamed from: a */
    protected double m7469a(String str, float f2) {
        double d2;
        synchronized (this.adObjectLock) {
            d2 = JsonUtils.getDouble(this.adObject, str, f2);
        }
        return d2;
    }

    protected int getIntFromAdObject(String str, int i2) {
        int i3;
        synchronized (this.adObjectLock) {
            i3 = JsonUtils.getInt(this.adObject, str, i2);
        }
        return i3;
    }

    /* renamed from: b */
    protected JSONArray m7474b(String str, JSONArray jSONArray) {
        JSONArray jSONArray2;
        synchronized (this.adObjectLock) {
            jSONArray2 = JsonUtils.getJSONArray(this.adObject, str, jSONArray);
        }
        return jSONArray2;
    }

    protected JSONObject getJsonObjectFromAdObject(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        synchronized (this.adObjectLock) {
            jSONObject2 = JsonUtils.getJSONObject(this.adObject, str, jSONObject);
        }
        return jSONObject2;
    }

    protected long getLongFromAdObject(String str, long j2) {
        long j3;
        synchronized (this.adObjectLock) {
            j3 = JsonUtils.getLong(this.adObject, str, j2);
        }
        return j3;
    }

    /* renamed from: bY */
    protected Object m7477bY(String str) {
        Object opt;
        synchronized (this.adObjectLock) {
            opt = this.adObject.opt(str);
        }
        return opt;
    }

    protected String getStringFromAdObject(String str, String str2) {
        String string;
        synchronized (this.adObjectLock) {
            string = JsonUtils.getString(this.adObject, str, str2);
        }
        return string;
    }

    /* renamed from: d */
    protected void m7480d(String str, int i2) {
        synchronized (this.adObjectLock) {
            JsonUtils.putInt(this.adObject, str, i2);
        }
    }

    /* renamed from: e */
    protected void m7481e(String str, long j2) {
        synchronized (this.adObjectLock) {
            JsonUtils.putLong(this.adObject, str, j2);
        }
    }

    /* renamed from: x */
    protected void m7483x(String str, String str2) {
        synchronized (this.adObjectLock) {
            JsonUtils.putString(this.adObject, str, str2);
        }
    }

    /* renamed from: a */
    protected void m7472a(String str, Object obj) {
        synchronized (this.adObjectLock) {
            JsonUtils.putObject(this.adObject, str, obj);
        }
    }

    public String getAdUnitId() {
        return getStringFromFullResponse("ad_unit_id", "");
    }

    /* renamed from: vt */
    public String m7482vt() {
        return getStringFromAdObject("class", null);
    }

    /* renamed from: yA */
    public String m7484yA() {
        return getStringFromAdObject("name", null);
    }

    /* renamed from: yB */
    public String m7485yB() {
        return m7484yA().split("_")[0];
    }

    public boolean isTesting() {
        return m7473b("is_testing", (Boolean) false).booleanValue();
    }

    public Boolean hasUserConsent() {
        String str = this.sdk.getSettings().getExtraParameters().get(AppLovinSdkExtraParameterKey.HAS_USER_CONSENT);
        if (StringUtils.isValidString(str)) {
            return Boolean.valueOf(str);
        }
        if (m7476bX(AppLovinSdkExtraParameterKey.HAS_USER_CONSENT)) {
            return m7473b(AppLovinSdkExtraParameterKey.HAS_USER_CONSENT, (Boolean) false);
        }
        return m7470a(AppLovinSdkExtraParameterKey.HAS_USER_CONSENT, (Boolean) null);
    }

    public Boolean isAgeRestrictedUser() {
        String str = this.sdk.getSettings().getExtraParameters().get(AppLovinSdkExtraParameterKey.AGE_RESTRICTED_USER);
        if (StringUtils.isValidString(str)) {
            return Boolean.valueOf(str);
        }
        if (m7476bX(AppLovinSdkExtraParameterKey.AGE_RESTRICTED_USER)) {
            return m7473b(AppLovinSdkExtraParameterKey.AGE_RESTRICTED_USER, (Boolean) false);
        }
        return m7470a(AppLovinSdkExtraParameterKey.AGE_RESTRICTED_USER, (Boolean) null);
    }

    public Boolean isDoNotSell() {
        String str = this.sdk.getSettings().getExtraParameters().get(AppLovinSdkExtraParameterKey.DO_NOT_SELL);
        if (StringUtils.isValidString(str)) {
            return Boolean.valueOf(str);
        }
        if (m7476bX(AppLovinSdkExtraParameterKey.DO_NOT_SELL)) {
            return m7473b(AppLovinSdkExtraParameterKey.DO_NOT_SELL, (Boolean) false);
        }
        return m7470a(AppLovinSdkExtraParameterKey.DO_NOT_SELL, (Boolean) null);
    }

    public String getConsentString() {
        if (m7476bX("consent_string")) {
            return getStringFromAdObject("consent_string", null);
        }
        if (m7475bW("consent_string")) {
            return getStringFromFullResponse("consent_string", null);
        }
        return this.sdk.m9150Cm().m8333As();
    }

    /* renamed from: yC */
    public boolean m7486yC() {
        return m7473b("run_on_ui_thread", (Boolean) true).booleanValue();
    }

    public Map<String, Object> getLocalExtraParameters() {
        return this.localExtraParameters;
    }

    public Bundle getServerParameters() {
        Bundle bundle;
        if (m7477bY("server_parameters") instanceof JSONObject) {
            bundle = JsonUtils.toBundle(getJsonObjectFromAdObject("server_parameters", null));
        } else {
            bundle = new Bundle();
        }
        int m7468yD = m7468yD();
        if (m7468yD != -1) {
            if (m7468yD == 2) {
                bundle.putBoolean("is_muted", this.sdk.getSettings().isMuted());
            } else {
                bundle.putBoolean("is_muted", m7468yD == 0);
            }
        }
        if (!bundle.containsKey("amount")) {
            bundle.putLong("amount", getLongFromFullResponse("amount", 0L));
        }
        if (!bundle.containsKey(AppLovinEventParameters.REVENUE_CURRENCY)) {
            bundle.putString(AppLovinEventParameters.REVENUE_CURRENCY, getStringFromFullResponse(AppLovinEventParameters.REVENUE_CURRENCY, ""));
        }
        return bundle;
    }

    public Bundle getCustomParameters() {
        return BundleUtils.getBundle("custom_parameters", new Bundle(), getServerParameters());
    }

    /* renamed from: yD */
    private int m7468yD() {
        return getIntFromAdObject("mute_state", getIntFromFullResponse("mute_state", ((Integer) this.sdk.m9165a(C1708a.aJS)).intValue()));
    }

    /* renamed from: yE */
    public long m7487yE() {
        return getLongFromAdObject("adapter_timeout_ms", ((Long) this.sdk.m9165a(C1708a.aJo)).longValue());
    }

    /* renamed from: yF */
    public long m7488yF() {
        return getLongFromAdObject("init_completion_delay_ms", -1L);
    }

    public void setPlacement(String str) {
        this.amN = str;
    }

    public String getPlacement() {
        return this.amN;
    }

    public void setCustomData(String str) {
        this.amS = str;
    }

    /* renamed from: yG */
    public String m7489yG() {
        return this.amS;
    }

    /* renamed from: bZ */
    public List<String> m7478bZ(String str) {
        if (str == null) {
            throw new IllegalArgumentException("No key specified");
        }
        List optList = JsonUtils.optList(m7471a(str, new JSONArray()), Collections.EMPTY_LIST);
        List optList2 = JsonUtils.optList(m7474b(str, new JSONArray()), Collections.EMPTY_LIST);
        ArrayList arrayList = new ArrayList(optList.size() + optList2.size());
        arrayList.addAll(optList);
        arrayList.addAll(optList2);
        return arrayList;
    }

    /* renamed from: ca */
    public String m7479ca(String str) {
        String stringFromAdObject = getStringFromAdObject(str, "");
        return StringUtils.isValidString(stringFromAdObject) ? stringFromAdObject : getStringFromFullResponse(str, "");
    }

    public String toString() {
        return "MediationAdapterSpec{adapterClass='" + m7482vt() + "', adapterName='" + m7484yA() + "', isTesting=" + isTesting() + AbstractJsonLexerKt.END_OBJ;
    }
}

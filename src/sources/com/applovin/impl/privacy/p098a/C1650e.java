package com.applovin.impl.privacy.p098a;

import androidx.core.app.NotificationCompat;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.utils.AppLovinSdkExtraParameterKey;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.ironsource.sdk.constants.C7198a;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.privacy.a.e */
/* loaded from: classes.dex */
public class C1650e {
    protected final JSONObject axU;
    protected final C1760n sdk;

    /* renamed from: com.applovin.impl.privacy.a.e$a */
    public enum a {
        NONE,
        IS_AL_GDPR
    }

    /* renamed from: com.applovin.impl.privacy.a.e$b */
    public enum b {
        ALERT,
        EVENT,
        HAS_USER_CONSENT,
        REINIT,
        CMP_LOAD,
        CMP_SHOW,
        DECISION,
        TERMS_FLOW
    }

    public C1650e(JSONObject jSONObject, C1760n c1760n) {
        this.sdk = c1760n;
        this.axU = jSONObject;
    }

    /* renamed from: g */
    public static C1650e m8281g(JSONObject jSONObject, C1760n c1760n) {
        b m8279cj = m8279cj(JsonUtils.getString(jSONObject, "type", null));
        if (m8279cj == b.ALERT) {
            return new C1651f(jSONObject, c1760n);
        }
        if (m8279cj == b.EVENT) {
            return new C1653h(jSONObject, c1760n);
        }
        return new C1650e(jSONObject, c1760n);
    }

    /* renamed from: mQ */
    public String m8287mQ() {
        return JsonUtils.getString(this.axU, "id", null);
    }

    /* renamed from: Ac */
    public b m8282Ac() {
        return m8279cj(JsonUtils.getString(this.axU, "type", null));
    }

    /* renamed from: Ad */
    public a m8283Ad() {
        return m8280ck(JsonUtils.getString(this.axU, "decision_type", null));
    }

    /* renamed from: Ae */
    public boolean m8284Ae() {
        return JsonUtils.getBoolean(this.axU, "is_initial_state", false).booleanValue();
    }

    /* renamed from: b */
    public String m8285b(Boolean bool) {
        String string = JsonUtils.getString(this.axU, "destination_state_id", null);
        if (StringUtils.isValidString(string)) {
            return string;
        }
        if (bool != null) {
            return bool.booleanValue() ? JsonUtils.getString(this.axU, "destination_state_id_true", null) : JsonUtils.getString(this.axU, "destination_state_id_false", null);
        }
        throw new IllegalStateException("Decision needed for state: " + string);
    }

    /* renamed from: cj */
    private static b m8279cj(String str) {
        if ("alert".equalsIgnoreCase(str)) {
            return b.ALERT;
        }
        if (NotificationCompat.CATEGORY_EVENT.equalsIgnoreCase(str)) {
            return b.EVENT;
        }
        if ("cmp_load".equalsIgnoreCase(str)) {
            return b.CMP_LOAD;
        }
        if ("cmp_show".equalsIgnoreCase(str)) {
            return b.CMP_SHOW;
        }
        if ("decision".equalsIgnoreCase(str)) {
            return b.DECISION;
        }
        if ("terms_flow".equalsIgnoreCase(str)) {
            return b.TERMS_FLOW;
        }
        if (AppLovinSdkExtraParameterKey.HAS_USER_CONSENT.equalsIgnoreCase(str)) {
            return b.HAS_USER_CONSENT;
        }
        if ("reinit".equalsIgnoreCase(str)) {
            return b.REINIT;
        }
        throw new IllegalArgumentException("Invalid type provided: " + str);
    }

    /* renamed from: ck */
    private static a m8280ck(String str) {
        if ("is_al_gdpr".equalsIgnoreCase(str)) {
            return a.IS_AL_GDPR;
        }
        return a.NONE;
    }

    /* renamed from: cl */
    protected String m8286cl(String str) {
        String str2;
        JSONObject jSONObject = JsonUtils.getJSONObject(this.axU, str, (JSONObject) null);
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "replacements", new JSONArray());
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            String obj = JsonUtils.getObjectAtIndex(jSONArray, i2, "").toString();
            if ("<APP_NAME>".equalsIgnoreCase(obj)) {
                if (this.sdk.m9112BV() != null) {
                    str2 = this.sdk.m9111BU().m9513Ej().getName();
                } else {
                    str2 = (String) this.sdk.m9110BS().m9437CU().get("app_name");
                }
                if (StringUtils.isValidString(str2)) {
                    arrayList.add(str2);
                } else {
                    arrayList.add(C1760n.m9084cl("THIS_APP"));
                }
            } else {
                arrayList.add(obj);
            }
        }
        return C1760n.m9077b(JsonUtils.getString(jSONObject, C7198a.h.f17580W, null), arrayList);
    }

    public String toString() {
        return "ConsentFlowState{id=" + m8287mQ() + "type=" + m8282Ac() + "isInitialState=" + m8284Ae() + "}";
    }
}

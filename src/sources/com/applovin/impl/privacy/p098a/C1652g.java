package com.applovin.impl.privacy.p098a;

import androidx.core.app.NotificationCompat;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.privacy.a.g */
/* loaded from: classes.dex */
public class C1652g {
    private final JSONObject axU;
    private final C1760n sdk;

    /* renamed from: com.applovin.impl.privacy.a.g$a */
    public enum a {
        NEUTRAL,
        POSITIVE,
        NEGATIVE
    }

    /* renamed from: h */
    public static C1652g m8289h(JSONObject jSONObject, C1760n c1760n) {
        String string = JsonUtils.getString(JsonUtils.getJSONObject(jSONObject, "title", (JSONObject) null), C7198a.h.f17580W, null);
        if ("TOS".equalsIgnoreCase(string) && c1760n.m9149Cl().getTermsOfServiceUri() == null) {
            return null;
        }
        if ("PP".equalsIgnoreCase(string) && c1760n.m9149Cl().getPrivacyPolicyUri() == null) {
            return null;
        }
        return new C1652g(jSONObject, c1760n);
    }

    private C1652g(JSONObject jSONObject, C1760n c1760n) {
        this.sdk = c1760n;
        this.axU = jSONObject;
    }

    public String getTitle() {
        JSONObject jSONObject = JsonUtils.getJSONObject(this.axU, "title", (JSONObject) null);
        return C1760n.m9077b(JsonUtils.getString(jSONObject, C7198a.h.f17580W, ""), (List<String>) JsonUtils.optList(JsonUtils.getJSONArray(jSONObject, "replacements", null), null));
    }

    /* renamed from: Ag */
    public a m8290Ag() {
        String string = JsonUtils.getString(this.axU, TtmlNode.TAG_STYLE, null);
        if ("default".equalsIgnoreCase(string)) {
            return a.POSITIVE;
        }
        if ("destructive".equalsIgnoreCase(string) || "cancel".equalsIgnoreCase(string)) {
            return a.NEGATIVE;
        }
        return a.NEUTRAL;
    }

    /* renamed from: Ah */
    public String m8291Ah() {
        return JsonUtils.getString(this.axU, "destination_state_id", null);
    }

    /* renamed from: Ai */
    public String m8292Ai() {
        return JsonUtils.getString(this.axU, NotificationCompat.CATEGORY_EVENT, null);
    }

    public String toString() {
        return "ConsentFlowStateAlertAction{title=" + getTitle() + "destinationStateId=" + m8291Ah() + "event=" + m8292Ai() + "}";
    }
}

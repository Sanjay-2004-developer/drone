package com.applovin.impl.privacy.a;

import androidx.core.app.NotificationCompat;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class g {
    private final JSONObject axU;
    private final n sdk;

    public enum a {
        NEUTRAL,
        POSITIVE,
        NEGATIVE
    }

    public static g h(JSONObject jSONObject, n nVar) {
        String string = JsonUtils.getString(JsonUtils.getJSONObject(jSONObject, "title", (JSONObject) null), a.h.W, null);
        if ("TOS".equalsIgnoreCase(string) && nVar.Cl().getTermsOfServiceUri() == null) {
            return null;
        }
        if ("PP".equalsIgnoreCase(string) && nVar.Cl().getPrivacyPolicyUri() == null) {
            return null;
        }
        return new g(jSONObject, nVar);
    }

    private g(JSONObject jSONObject, n nVar) {
        this.sdk = nVar;
        this.axU = jSONObject;
    }

    public String getTitle() {
        JSONObject jSONObject = JsonUtils.getJSONObject(this.axU, "title", (JSONObject) null);
        return n.b(JsonUtils.getString(jSONObject, a.h.W, ""), (List<String>) JsonUtils.optList(JsonUtils.getJSONArray(jSONObject, "replacements", null), null));
    }

    public a Ag() {
        String string = JsonUtils.getString(this.axU, TtmlNode.TAG_STYLE, null);
        if ("default".equalsIgnoreCase(string)) {
            return a.POSITIVE;
        }
        if ("destructive".equalsIgnoreCase(string) || "cancel".equalsIgnoreCase(string)) {
            return a.NEGATIVE;
        }
        return a.NEUTRAL;
    }

    public String Ah() {
        return JsonUtils.getString(this.axU, "destination_state_id", null);
    }

    public String Ai() {
        return JsonUtils.getString(this.axU, NotificationCompat.CATEGORY_EVENT, null);
    }

    public String toString() {
        return "ConsentFlowStateAlertAction{title=" + getTitle() + "destinationStateId=" + Ah() + "event=" + Ai() + "}";
    }
}

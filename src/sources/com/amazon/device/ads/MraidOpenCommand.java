package com.amazon.device.ads;

import com.amazon.aps.shared.APSAnalytics;
import com.amazon.aps.shared.analytics.APSEventSeverity;
import com.amazon.aps.shared.analytics.APSEventType;
import com.ironsource.sdk.constants.C7199b;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class MraidOpenCommand extends MraidCommand {
    static final String NAME = "open";

    static String getMraidName() {
        return "open";
    }

    @Override // com.amazon.device.ads.MraidCommand
    public String getName() {
        return "open";
    }

    @Override // com.amazon.device.ads.MraidCommand
    public void execute(JSONObject jSONObject, DTBAdMRAIDController dTBAdMRAIDController) throws JSONException {
        if (jSONObject.has("options") && jSONObject.getJSONObject("options").has("inAppNativeBrowser")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("options").getJSONObject("inAppNativeBrowser");
            try {
                if (jSONObject2.has(C7199b.f17741r) && jSONObject2.getBoolean(C7199b.f17741r)) {
                    dTBAdMRAIDController.openUrl(jSONObject.getString("url"), jSONObject2.getBoolean(C7199b.f17741r));
                    return;
                }
                return;
            } catch (Exception e2) {
                APSAnalytics.logEvent(APSEventSeverity.FATAL, APSEventType.EXCEPTION, "Failed to execute Open command with inAppNativeBrowser", e2);
                return;
            }
        }
        dTBAdMRAIDController.openUrl(jSONObject.getString("url"));
    }
}

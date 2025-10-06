package sg.bigo.ads.p447ad.banner;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.api.AdSize;

/* renamed from: sg.bigo.ads.ad.banner.a */
/* loaded from: classes4.dex */
public final class C8944a {
    /* renamed from: a */
    public static JSONArray m29600a(List<AdSize> list) {
        JSONArray jSONArray = new JSONArray();
        for (AdSize adSize : list) {
            if (adSize != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("w", adSize.getWidth());
                    jSONObject.put(ApsMetricsDataMap.APSMETRICS_FIELD_HOSTNAME, adSize.getHeight());
                } catch (JSONException unused) {
                }
                jSONArray.put(jSONObject);
            }
        }
        return jSONArray;
    }
}

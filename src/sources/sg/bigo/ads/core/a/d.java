package sg.bigo.ads.core.a;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class d {
    static JSONArray a(List<m> list) {
        JSONArray jSONArray = new JSONArray();
        for (m mVar : list) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("pkg_name", mVar.f19361b);
                jSONObject.putOpt("timestamp", Long.valueOf(mVar.f19364e / 1000));
                jSONObject.putOpt("install_ts", Long.valueOf(mVar.f19366g / 1000));
                jSONObject.putOpt("code", Integer.valueOf(mVar.f19365f));
                jSONObject.putOpt("source", Integer.valueOf(mVar.f19363d));
                if (mVar.f19369j > 0) {
                    jSONObject.putOpt(com.ironsource.environment.globaldata.a.D0, Long.valueOf(mVar.f19369j));
                    jSONObject.putOpt("ad_id", mVar.f19370k);
                    jSONObject.putOpt("adn", "bigoad");
                    jSONObject.putOpt("dsp", mVar.f19371l);
                }
                jSONArray.put(jSONObject);
            } catch (JSONException unused) {
            }
        }
        return jSONArray;
    }

    static void a(List<m> list, long j2) {
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (m mVar : list) {
            if (System.currentTimeMillis() - mVar.f19368i > j2) {
                arrayList.add(mVar);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        l.b(arrayList);
        list.removeAll(arrayList);
    }
}

package sg.bigo.ads.core.p492a;

import com.ironsource.environment.globaldata.C6894a;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: sg.bigo.ads.core.a.d */
/* loaded from: classes4.dex */
public final class C9223d {
    /* renamed from: a */
    static JSONArray m31006a(List<C9232m> list) {
        JSONArray jSONArray = new JSONArray();
        for (C9232m c9232m : list) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("pkg_name", c9232m.f27225b);
                jSONObject.putOpt("timestamp", Long.valueOf(c9232m.f27228e / 1000));
                jSONObject.putOpt("install_ts", Long.valueOf(c9232m.f27230g / 1000));
                jSONObject.putOpt("code", Integer.valueOf(c9232m.f27229f));
                jSONObject.putOpt("source", Integer.valueOf(c9232m.f27227d));
                if (c9232m.f27233j > 0) {
                    jSONObject.putOpt(C6894a.f14606D0, Long.valueOf(c9232m.f27233j));
                    jSONObject.putOpt("ad_id", c9232m.f27234k);
                    jSONObject.putOpt("adn", "bigoad");
                    jSONObject.putOpt("dsp", c9232m.f27235l);
                }
                jSONArray.put(jSONObject);
            } catch (JSONException unused) {
            }
        }
        return jSONArray;
    }

    /* renamed from: a */
    static void m31007a(List<C9232m> list, long j2) {
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (C9232m c9232m : list) {
            if (System.currentTimeMillis() - c9232m.f27232i > j2) {
                arrayList.add(c9232m);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        C9231l.m31045b(arrayList);
        list.removeAll(arrayList);
    }
}

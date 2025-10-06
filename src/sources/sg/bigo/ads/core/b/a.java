package sg.bigo.ads.core.b;

import android.text.TextUtils;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.api.a.f;
import sg.bigo.ads.api.a.i;
import sg.bigo.ads.api.b;
import sg.bigo.ads.api.core.c;
import sg.bigo.ads.api.core.g;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes4.dex */
public final class a {
    public static Map<String, Object> a(String str, i iVar, sg.bigo.ads.api.b bVar, c cVar, Integer num) {
        HashMap hashMap = new HashMap();
        hashMap.put(a.h.f11160h, str);
        hashMap.put("slot", iVar.k());
        hashMap.put("config_id", Long.valueOf(f.f18255a.c()));
        hashMap.put(FacebookMediationAdapter.RTB_PLACEMENT_PARAMETER, iVar.m());
        hashMap.put("strategy_id", iVar.a());
        hashMap.put("ad_type", Integer.valueOf(iVar.b()));
        hashMap.put("abflags", q.a(f.f18255a.d(), iVar.n()));
        hashMap.put("ts", Long.valueOf(System.currentTimeMillis()));
        hashMap.put("begin_ts", Long.valueOf(bVar.f18262g.f18268f));
        hashMap.put("banner_type", Integer.valueOf(bVar.f18258c));
        hashMap.put("adn_name", "bigoad");
        JSONObject jSONObject = new JSONObject();
        try {
            b.a aVar = bVar.f18262g;
            jSONObject.putOpt("session_id", aVar.a());
            jSONObject.putOpt("gps_country", aVar.b());
            jSONObject.putOpt("sim_country", aVar.c());
            jSONObject.putOpt("system_country", aVar.d());
            jSONObject.putOpt("req_status", Integer.valueOf(aVar.f()));
            if (cVar != null) {
                jSONObject.putOpt("adx_country", cVar.j());
            }
            if (iVar.v()) {
                jSONObject.putOpt("config_country", f.f18255a.e());
            }
            String e2 = aVar.e();
            if (!q.a((CharSequence) e2)) {
                jSONObject.putOpt("load_ext", e2);
            }
            if (num != null) {
                jSONObject.put("auc_mode", num);
            }
        } catch (JSONException unused) {
        }
        hashMap.put("extra_json", jSONObject.toString());
        return hashMap;
    }

    public static Map<String, Object> a(String str, g gVar, Integer num, String str2, String str3) {
        JSONObject jSONObject;
        Map<String, Object> a2 = a(str, gVar.f18299b, gVar.f18300c, gVar.f18298a, num);
        c cVar = gVar.f18298a;
        a2.put("ad_id", cVar.o());
        a2.put(CampaignEx.JSON_KEY_CREATIVE_ID, cVar.w());
        a2.put(com.ironsource.environment.globaldata.a.D0, Long.valueOf(cVar.v()));
        a2.put("series_id", cVar.x());
        a2.put("adx_type", Integer.valueOf(cVar.t()));
        a2.put("mapping_slot", cVar.J());
        a2.put("enc_price", cVar.E());
        String F = cVar.F();
        if (!TextUtils.isEmpty(F)) {
            a2.put("abflags", q.a((String) a2.get("abflags"), F));
        }
        Object obj = a2.get("extra_json");
        if (obj != null && (obj instanceof String)) {
            try {
                jSONObject = new JSONObject((String) obj);
            } catch (JSONException unused) {
            } finally {
                new JSONObject();
            }
        }
        try {
            jSONObject.put("dsp", cVar.s());
            jSONObject.put("logid", cVar.N());
            jSONObject.put("session_id", gVar.f18300c.f18262g.f18264b);
            if (sg.bigo.ads.api.core.b.c(gVar.f18299b.b())) {
                jSONObject.put("style_id", cVar.Q());
            }
            if (str2 != null) {
                jSONObject.putOpt("sec_price", str2);
            }
            if (str3 != null) {
                jSONObject.putOpt("sec_bidder", str3);
            }
        } catch (JSONException unused2) {
        }
        a2.put("extra_json", jSONObject.toString());
        return a2;
    }
}

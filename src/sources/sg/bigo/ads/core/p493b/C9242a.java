package sg.bigo.ads.core.p493b;

import android.text.TextUtils;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.ironsource.environment.globaldata.C6894a;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.api.AbstractC9003b;
import sg.bigo.ads.api.core.C9006b;
import sg.bigo.ads.api.core.C9011g;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.api.p454a.C8996f;
import sg.bigo.ads.api.p454a.InterfaceC8999i;
import sg.bigo.ads.common.utils.C9132q;

/* renamed from: sg.bigo.ads.core.b.a */
/* loaded from: classes4.dex */
public final class C9242a {
    /* renamed from: a */
    public static Map<String, Object> m31069a(String str, InterfaceC8999i interfaceC8999i, AbstractC9003b abstractC9003b, InterfaceC9007c interfaceC9007c, Integer num) {
        HashMap hashMap = new HashMap();
        hashMap.put(C7198a.h.f17597h, str);
        hashMap.put("slot", interfaceC8999i.mo30015k());
        hashMap.put("config_id", Long.valueOf(C8996f.f26026a.mo29989c()));
        hashMap.put(FacebookMediationAdapter.RTB_PLACEMENT_PARAMETER, interfaceC8999i.mo30017m());
        hashMap.put("strategy_id", interfaceC8999i.mo30005a());
        hashMap.put("ad_type", Integer.valueOf(interfaceC8999i.mo30006b()));
        hashMap.put("abflags", C9132q.m30785a(C8996f.f26026a.mo29990d(), interfaceC8999i.mo30018n()));
        hashMap.put("ts", Long.valueOf(System.currentTimeMillis()));
        hashMap.put("begin_ts", Long.valueOf(abstractC9003b.f26033g.f26039f));
        hashMap.put("banner_type", Integer.valueOf(abstractC9003b.f26029c));
        hashMap.put("adn_name", "bigoad");
        JSONObject jSONObject = new JSONObject();
        try {
            AbstractC9003b.a aVar = abstractC9003b.f26033g;
            jSONObject.putOpt("session_id", aVar.mo30043a());
            jSONObject.putOpt("gps_country", aVar.mo30044b());
            jSONObject.putOpt("sim_country", aVar.mo30045c());
            jSONObject.putOpt("system_country", aVar.mo30046d());
            jSONObject.putOpt("req_status", Integer.valueOf(aVar.mo30048f()));
            if (interfaceC9007c != null) {
                jSONObject.putOpt("adx_country", interfaceC9007c.mo30112j());
            }
            if (interfaceC8999i.mo30026v()) {
                jSONObject.putOpt("config_country", C8996f.f26026a.mo29991e());
            }
            String mo30047e = aVar.mo30047e();
            if (!C9132q.m30789a((CharSequence) mo30047e)) {
                jSONObject.putOpt("load_ext", mo30047e);
            }
            if (num != null) {
                jSONObject.put("auc_mode", num);
            }
        } catch (JSONException unused) {
        }
        hashMap.put("extra_json", jSONObject.toString());
        return hashMap;
    }

    /* renamed from: a */
    public static Map<String, Object> m31070a(String str, C9011g c9011g, Integer num, String str2, String str3) {
        JSONObject jSONObject;
        Map<String, Object> m31069a = m31069a(str, c9011g.f26071b, c9011g.f26072c, c9011g.f26070a, num);
        InterfaceC9007c interfaceC9007c = c9011g.f26070a;
        m31069a.put("ad_id", interfaceC9007c.mo30117o());
        m31069a.put(CampaignEx.JSON_KEY_CREATIVE_ID, interfaceC9007c.mo30125w());
        m31069a.put(C6894a.f14606D0, Long.valueOf(interfaceC9007c.mo30124v()));
        m31069a.put("series_id", interfaceC9007c.mo30126x());
        m31069a.put("adx_type", Integer.valueOf(interfaceC9007c.mo30122t()));
        m31069a.put("mapping_slot", interfaceC9007c.mo30079J());
        m31069a.put("enc_price", interfaceC9007c.mo30074E());
        String mo30075F = interfaceC9007c.mo30075F();
        if (!TextUtils.isEmpty(mo30075F)) {
            m31069a.put("abflags", C9132q.m30785a((String) m31069a.get("abflags"), mo30075F));
        }
        Object obj = m31069a.get("extra_json");
        if (obj != null && (obj instanceof String)) {
            try {
                jSONObject = new JSONObject((String) obj);
            } catch (JSONException unused) {
            } finally {
                new JSONObject();
            }
        }
        try {
            jSONObject.put("dsp", interfaceC9007c.mo30121s());
            jSONObject.put("logid", interfaceC9007c.mo30083N());
            jSONObject.put("session_id", c9011g.f26072c.f26033g.f26035b);
            if (C9006b.m30067c(c9011g.f26071b.mo30006b())) {
                jSONObject.put("style_id", interfaceC9007c.mo30086Q());
            }
            if (str2 != null) {
                jSONObject.putOpt("sec_price", str2);
            }
            if (str3 != null) {
                jSONObject.putOpt("sec_bidder", str3);
            }
        } catch (JSONException unused2) {
        }
        m31069a.put("extra_json", jSONObject.toString());
        return m31069a;
    }
}

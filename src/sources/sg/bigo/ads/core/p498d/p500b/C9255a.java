package sg.bigo.ads.core.p498d.p500b;

import com.ironsource.environment.globaldata.C6894a;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.common.InterfaceC9053e;
import sg.bigo.ads.common.utils.C9132q;

/* renamed from: sg.bigo.ads.core.d.b.a */
/* loaded from: classes4.dex */
public final class C9255a {

    /* renamed from: a */
    final String f27343a;

    /* renamed from: b */
    private final long f27344b = System.currentTimeMillis();

    /* renamed from: c */
    private Map<String, String> f27345c;

    public C9255a(String str, Map<String, String> map) {
        this.f27343a = str;
        this.f27345c = map;
    }

    /* renamed from: a */
    final JSONObject m31177a(InterfaceC9053e interfaceC9053e) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(MBridgeConstans.APP_KEY, interfaceC9053e.mo30402a());
            jSONObject.putOpt("pkg_name", interfaceC9053e.mo30406b());
            jSONObject.putOpt("pkg_ver", interfaceC9053e.mo30407c());
            jSONObject.putOpt("pkg_vc", Integer.valueOf(interfaceC9053e.mo30408d()));
            jSONObject.putOpt("pkg_ch", interfaceC9053e.mo30409e());
            jSONObject.putOpt("os", interfaceC9053e.mo30413i());
            jSONObject.putOpt("os_ver", interfaceC9053e.mo30414j());
            jSONObject.putOpt("os_lang", interfaceC9053e.mo30415k());
            jSONObject.putOpt("vendor", interfaceC9053e.mo30416l());
            jSONObject.putOpt("model", interfaceC9053e.mo30417m());
            jSONObject.putOpt("isp", interfaceC9053e.mo30418n());
            jSONObject.putOpt("resolution", interfaceC9053e.mo30419o());
            jSONObject.putOpt("dpi", Integer.valueOf(interfaceC9053e.mo30420p()));
            jSONObject.putOpt("net", interfaceC9053e.mo30421q());
            jSONObject.putOpt("tz", interfaceC9053e.mo30422r());
            if (interfaceC9053e.mo30423s()) {
                jSONObject.putOpt("ewd", String.valueOf(interfaceC9053e.mo30424t() ^ 3023727));
                jSONObject.putOpt("ejd", String.valueOf(interfaceC9053e.mo30425u() ^ 3023727));
            }
            jSONObject.putOpt(ImpressionData.IMPRESSION_DATA_KEY_COUNTRY, interfaceC9053e.mo30427w());
            jSONObject.putOpt("state", interfaceC9053e.mo30429y());
            jSONObject.putOpt("city", interfaceC9053e.mo30430z());
            jSONObject.putOpt("sdk_ver", interfaceC9053e.mo30376A());
            jSONObject.putOpt("sdk_vc", 40102);
            jSONObject.putOpt(C6894a.f14692v0, interfaceC9053e.mo30378C());
            jSONObject.putOpt("hw_id", interfaceC9053e.mo30384I());
            jSONObject.putOpt("af_id", interfaceC9053e.mo30379D());
            jSONObject.putOpt("uid", interfaceC9053e.mo30380E());
            jSONObject.putOpt("ts", Integer.valueOf(interfaceC9053e.mo30381F()));
            jSONObject.putOpt("abflags", interfaceC9053e.mo30382G());
            jSONObject.putOpt("gg_service_ver", interfaceC9053e.mo30385J());
            jSONObject.putOpt("webkit_ver", interfaceC9053e.mo30386K());
            jSONObject.putOpt("time", Long.valueOf(this.f27344b));
            jSONObject.putOpt("event_id", this.f27343a);
            jSONObject.putOpt("sdk_channel", interfaceC9053e.mo30405ac());
            Map<String, String> map = this.f27345c;
            boolean z = false;
            if (map != null) {
                if (C9132q.m30789a((CharSequence) map.get("session_id"))) {
                    this.f27345c.put("session_id", UUID.randomUUID().toString());
                } else {
                    z = true;
                }
                for (Map.Entry<String, String> entry : this.f27345c.entrySet()) {
                    jSONObject.putOpt(entry.getKey(), entry.getValue());
                }
            }
            if (!z) {
                jSONObject.putOpt("gps_country", interfaceC9053e.mo30394S());
                jSONObject.putOpt("sim_country", interfaceC9053e.mo30395T());
                jSONObject.putOpt("system_country", interfaceC9053e.mo30396U());
            }
            jSONObject.putOpt("ts_cold", Long.valueOf(interfaceC9053e.mo30399X()));
            jSONObject.putOpt("ts_hot", Long.valueOf(interfaceC9053e.mo30400Y()));
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}

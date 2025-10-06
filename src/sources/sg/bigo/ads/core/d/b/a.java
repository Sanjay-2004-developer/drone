package sg.bigo.ads.core.d.b;

import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.common.e;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    final String f19479a;

    /* renamed from: b, reason: collision with root package name */
    private final long f19480b = System.currentTimeMillis();

    /* renamed from: c, reason: collision with root package name */
    private Map<String, String> f19481c;

    public a(String str, Map<String, String> map) {
        this.f19479a = str;
        this.f19481c = map;
    }

    final JSONObject a(e eVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(MBridgeConstans.APP_KEY, eVar.a());
            jSONObject.putOpt("pkg_name", eVar.b());
            jSONObject.putOpt("pkg_ver", eVar.c());
            jSONObject.putOpt("pkg_vc", Integer.valueOf(eVar.d()));
            jSONObject.putOpt("pkg_ch", eVar.e());
            jSONObject.putOpt("os", eVar.i());
            jSONObject.putOpt("os_ver", eVar.j());
            jSONObject.putOpt("os_lang", eVar.k());
            jSONObject.putOpt("vendor", eVar.l());
            jSONObject.putOpt("model", eVar.m());
            jSONObject.putOpt("isp", eVar.n());
            jSONObject.putOpt("resolution", eVar.o());
            jSONObject.putOpt("dpi", Integer.valueOf(eVar.p()));
            jSONObject.putOpt("net", eVar.q());
            jSONObject.putOpt("tz", eVar.r());
            if (eVar.s()) {
                jSONObject.putOpt("ewd", String.valueOf(eVar.t() ^ 3023727));
                jSONObject.putOpt("ejd", String.valueOf(eVar.u() ^ 3023727));
            }
            jSONObject.putOpt(ImpressionData.IMPRESSION_DATA_KEY_COUNTRY, eVar.w());
            jSONObject.putOpt("state", eVar.y());
            jSONObject.putOpt("city", eVar.z());
            jSONObject.putOpt("sdk_ver", eVar.A());
            jSONObject.putOpt("sdk_vc", 40102);
            jSONObject.putOpt(com.ironsource.environment.globaldata.a.v0, eVar.C());
            jSONObject.putOpt("hw_id", eVar.I());
            jSONObject.putOpt("af_id", eVar.D());
            jSONObject.putOpt("uid", eVar.E());
            jSONObject.putOpt("ts", Integer.valueOf(eVar.F()));
            jSONObject.putOpt("abflags", eVar.G());
            jSONObject.putOpt("gg_service_ver", eVar.J());
            jSONObject.putOpt("webkit_ver", eVar.K());
            jSONObject.putOpt("time", Long.valueOf(this.f19480b));
            jSONObject.putOpt("event_id", this.f19479a);
            jSONObject.putOpt("sdk_channel", eVar.ac());
            Map<String, String> map = this.f19481c;
            boolean z = false;
            if (map != null) {
                if (q.a((CharSequence) map.get("session_id"))) {
                    this.f19481c.put("session_id", UUID.randomUUID().toString());
                } else {
                    z = true;
                }
                for (Map.Entry<String, String> entry : this.f19481c.entrySet()) {
                    jSONObject.putOpt(entry.getKey(), entry.getValue());
                }
            }
            if (!z) {
                jSONObject.putOpt("gps_country", eVar.S());
                jSONObject.putOpt("sim_country", eVar.T());
                jSONObject.putOpt("system_country", eVar.U());
            }
            jSONObject.putOpt("ts_cold", Long.valueOf(eVar.X()));
            jSONObject.putOpt("ts_hot", Long.valueOf(eVar.Y()));
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}

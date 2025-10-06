package sg.bigo.ads.controller.i;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class d {
    public static String a(sg.bigo.ads.api.b bVar, sg.bigo.ads.common.e eVar) {
        int i2;
        long j2;
        int i3;
        if (bVar != null) {
            i2 = bVar.f18259d;
            i3 = bVar.f18260e;
            j2 = bVar.f18261f;
        } else {
            i2 = 0;
            j2 = 0;
            i3 = 0;
        }
        if (i2 <= 0) {
            i2 = eVar.f();
        }
        if (i3 <= 0) {
            i3 = eVar.g();
        }
        if (j2 <= 0) {
            j2 = eVar.h();
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("ad_a", Integer.valueOf(i2));
            jSONObject.putOpt("ad_g", Integer.valueOf(i3));
            jSONObject.putOpt("ad_channel", eVar.e());
            jSONObject.putOpt("ad_active", Long.valueOf(j2));
            jSONObject.putOpt("ad_ins", Long.valueOf(eVar.aa()));
            jSONObject.putOpt("ad_upd", Long.valueOf(eVar.ab()));
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        }
    }
}

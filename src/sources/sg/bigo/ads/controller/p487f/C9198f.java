package sg.bigo.ads.controller.p487f;

import android.os.Build;
import com.amazon.device.ads.DtbConstants;
import com.ironsource.environment.globaldata.C6894a;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.mbridge.msdk.MBridgeConstans;
import org.json.JSONObject;
import sg.bigo.ads.common.p455a.C9023a;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p477o.C9108a;
import sg.bigo.ads.common.utils.C9118c;
import sg.bigo.ads.common.utils.C9131p;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.controller.p486e.C9192a;
import sg.bigo.ads.controller.p490i.C9209d;

/* renamed from: sg.bigo.ads.controller.f.f */
/* loaded from: classes4.dex */
public class C9198f {

    /* renamed from: a */
    private String f27016a;

    /* renamed from: b */
    private static String m30923b(C9196d c9196d) {
        String str;
        if (c9196d == null) {
            C9080a.m30532a(0, "BigoAdSdk", "Failed to generate a token due to uninitialized provider.");
            return null;
        }
        String appKey = c9196d.f26975a.getAppKey();
        String str2 = c9196d.f26978d;
        String str3 = c9196d.f26979e;
        int i2 = c9196d.f26980f;
        String channel = c9196d.f26975a.getChannel();
        String str4 = Build.VERSION.RELEASE;
        String str5 = c9196d.f26981g;
        String str6 = c9196d.f26982h;
        String str7 = c9196d.f26983i;
        String str8 = c9196d.f26984j;
        String str9 = c9196d.f26985k;
        int i3 = c9196d.f26986l;
        String mo30421q = c9196d.mo30421q();
        int mo30424t = c9196d.mo30424t();
        int mo30425u = c9196d.mo30425u();
        String mo30398W = c9196d.mo30398W();
        String mo30429y = c9196d.mo30429y();
        String mo30430z = c9196d.mo30430z();
        String mo30378C = c9196d.mo30378C();
        String m30244a = C9023a.m30244a(c9196d.f26976b);
        String v = c9196d.f26977c.m30884v();
        String m30795e = C9132q.m30795e(C9118c.m30706a());
        int mo30381F = c9196d.mo30381F();
        String d2 = c9196d.f26977c.mo29990d();
        String mo30384I = c9196d.mo30384I();
        String str10 = c9196d.f26987m;
        String str11 = c9196d.f26988n;
        int i4 = c9196d.f26989o;
        long j2 = c9196d.f26990p;
        long j3 = c9196d.f26991q;
        long m30771a = C9131p.m30771a(c9196d.f26976b);
        long m30776c = C9131p.m30776c();
        long m30770a = C9131p.m30770a();
        String mo30394S = c9196d.mo30394S();
        String mo30395T = c9196d.mo30395T();
        String mo30396U = c9196d.mo30396U();
        String m30989a = C9209d.m30989a(null, c9196d);
        String m30653q = C9108a.m30653q();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt(MBridgeConstans.APP_KEY, appKey);
            jSONObject.putOpt("pkg_name", str2);
            jSONObject.putOpt("pkg_ver", str3);
            jSONObject.putOpt("pkg_vc", Integer.valueOf(i2));
            jSONObject.putOpt("pkg_ch", channel);
            jSONObject.putOpt("os", DtbConstants.NATIVE_OS_NAME);
            jSONObject.putOpt("os_ver", str4);
            jSONObject.putOpt("os_lang", str5);
            jSONObject.putOpt("vendor", str6);
            jSONObject.putOpt("model", str7);
            jSONObject.putOpt("isp", str8);
            jSONObject.putOpt("resolution", str9);
            jSONObject.putOpt("dpi", Integer.valueOf(i3));
            jSONObject.putOpt("net", mo30421q);
            jSONObject.putOpt(C6894a.f14679p, Integer.valueOf(mo30424t));
            jSONObject.putOpt("lng", Integer.valueOf(mo30425u));
            jSONObject.putOpt(ImpressionData.IMPRESSION_DATA_KEY_COUNTRY, mo30398W);
            jSONObject.putOpt("state", mo30429y);
            jSONObject.putOpt("city", mo30430z);
            jSONObject.putOpt("sdk_ver", "4.1.2");
            jSONObject.putOpt("sdk_vc", 40102);
            jSONObject.putOpt(C6894a.f14692v0, mo30378C);
            jSONObject.putOpt("af_id", m30244a);
            jSONObject.putOpt("uid", v);
            jSONObject.putOpt("timezone", m30795e);
            jSONObject.putOpt("timestamp", Integer.valueOf(mo30381F));
            jSONObject.putOpt("abflags", d2);
            jSONObject.putOpt("hw_id", mo30384I);
            jSONObject.putOpt("gg_service_ver", str10);
            jSONObject.putOpt("webkit_ver", str11);
            jSONObject.putOpt("cpu_core_num", Integer.valueOf(i4));
            jSONObject.putOpt("cpu_clock_speed", Long.valueOf(j2));
            jSONObject.putOpt("total_memory", Long.valueOf(j3));
            jSONObject.putOpt("free_memory", Long.valueOf(m30771a));
            jSONObject.putOpt("rom_free_in", Long.valueOf(m30776c));
            jSONObject.putOpt("rom_free_ext", Long.valueOf(m30770a));
            jSONObject.putOpt("gps_country", mo30394S);
            jSONObject.putOpt("sim_country", mo30395T);
            jSONObject.putOpt("system_country", mo30396U);
            jSONObject.putOpt("ad_info", m30989a);
            jSONObject.putOpt("uuid", m30653q);
            str = jSONObject.toString();
        } catch (Exception unused) {
            C9080a.m30532a(0, "BigoAdSdk", "Failed to generate a token due to unknown error.");
            str = null;
        }
        if (str == null) {
            return null;
        }
        return C9192a.m30902a(str, "FEFFFFFFFFFAFFFDCBFFFFFFFFFFFF4F") + "a2";
    }

    /* renamed from: a */
    public final String m30924a(C9196d c9196d) {
        String str = this.f27016a;
        if (str != null) {
            return str;
        }
        synchronized (C9198f.class) {
            String str2 = this.f27016a;
            if (str2 != null) {
                return str2;
            }
            String m30923b = m30923b(c9196d);
            this.f27016a = m30923b;
            return m30923b;
        }
    }
}

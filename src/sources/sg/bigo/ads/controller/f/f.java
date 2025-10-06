package sg.bigo.ads.controller.f;

import android.os.Build;
import com.amazon.device.ads.DtbConstants;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.mbridge.msdk.MBridgeConstans;
import org.json.JSONObject;
import sg.bigo.ads.common.utils.p;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes4.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private String f19152a;

    private static String b(d dVar) {
        String str;
        if (dVar == null) {
            sg.bigo.ads.common.k.a.a(0, "BigoAdSdk", "Failed to generate a token due to uninitialized provider.");
            return null;
        }
        String appKey = dVar.f19112a.getAppKey();
        String str2 = dVar.f19115d;
        String str3 = dVar.f19116e;
        int i2 = dVar.f19117f;
        String channel = dVar.f19112a.getChannel();
        String str4 = Build.VERSION.RELEASE;
        String str5 = dVar.f19118g;
        String str6 = dVar.f19119h;
        String str7 = dVar.f19120i;
        String str8 = dVar.f19121j;
        String str9 = dVar.f19122k;
        int i3 = dVar.f19123l;
        String q2 = dVar.q();
        int t = dVar.t();
        int u = dVar.u();
        String W = dVar.W();
        String y = dVar.y();
        String z = dVar.z();
        String C = dVar.C();
        String a2 = sg.bigo.ads.common.a.a.a(dVar.f19113b);
        String v = dVar.f19114c.v();
        String e2 = q.e(sg.bigo.ads.common.utils.c.a());
        int F = dVar.F();
        String d2 = dVar.f19114c.d();
        String I = dVar.I();
        String str10 = dVar.f19124m;
        String str11 = dVar.f19125n;
        int i4 = dVar.f19126o;
        long j2 = dVar.f19127p;
        long j3 = dVar.f19128q;
        long a3 = p.a(dVar.f19113b);
        long c2 = p.c();
        long a4 = p.a();
        String S = dVar.S();
        String T = dVar.T();
        String U = dVar.U();
        String a5 = sg.bigo.ads.controller.i.d.a(null, dVar);
        String q3 = sg.bigo.ads.common.o.a.q();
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
            jSONObject.putOpt("net", q2);
            jSONObject.putOpt(com.ironsource.environment.globaldata.a.f8921p, Integer.valueOf(t));
            jSONObject.putOpt("lng", Integer.valueOf(u));
            jSONObject.putOpt(ImpressionData.IMPRESSION_DATA_KEY_COUNTRY, W);
            jSONObject.putOpt("state", y);
            jSONObject.putOpt("city", z);
            jSONObject.putOpt("sdk_ver", "4.1.2");
            jSONObject.putOpt("sdk_vc", 40102);
            jSONObject.putOpt(com.ironsource.environment.globaldata.a.v0, C);
            jSONObject.putOpt("af_id", a2);
            jSONObject.putOpt("uid", v);
            jSONObject.putOpt("timezone", e2);
            jSONObject.putOpt("timestamp", Integer.valueOf(F));
            jSONObject.putOpt("abflags", d2);
            jSONObject.putOpt("hw_id", I);
            jSONObject.putOpt("gg_service_ver", str10);
            jSONObject.putOpt("webkit_ver", str11);
            jSONObject.putOpt("cpu_core_num", Integer.valueOf(i4));
            jSONObject.putOpt("cpu_clock_speed", Long.valueOf(j2));
            jSONObject.putOpt("total_memory", Long.valueOf(j3));
            jSONObject.putOpt("free_memory", Long.valueOf(a3));
            jSONObject.putOpt("rom_free_in", Long.valueOf(c2));
            jSONObject.putOpt("rom_free_ext", Long.valueOf(a4));
            jSONObject.putOpt("gps_country", S);
            jSONObject.putOpt("sim_country", T);
            jSONObject.putOpt("system_country", U);
            jSONObject.putOpt("ad_info", a5);
            jSONObject.putOpt("uuid", q3);
            str = jSONObject.toString();
        } catch (Exception unused) {
            sg.bigo.ads.common.k.a.a(0, "BigoAdSdk", "Failed to generate a token due to unknown error.");
            str = null;
        }
        if (str == null) {
            return null;
        }
        return sg.bigo.ads.controller.e.a.a(str, "FEFFFFFFFFFAFFFDCBFFFFFFFFFFFF4F") + "a2";
    }

    public final String a(d dVar) {
        String str = this.f19152a;
        if (str != null) {
            return str;
        }
        synchronized (f.class) {
            String str2 = this.f19152a;
            if (str2 != null) {
                return str2;
            }
            String b2 = b(dVar);
            this.f19152a = b2;
            return b2;
        }
    }
}

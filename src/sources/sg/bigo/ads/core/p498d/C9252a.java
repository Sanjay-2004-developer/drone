package sg.bigo.ads.core.p498d;

import android.os.SystemClock;
import android.text.TextUtils;
import com.adcolony.sdk.AdColonyAppOptions;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;
import sg.bigo.ads.api.AbstractC9003b;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.core.C9009e;
import sg.bigo.ads.api.core.C9017m;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.api.core.InterfaceC9012h;
import sg.bigo.ads.api.core.InterfaceC9013i;
import sg.bigo.ads.api.core.InterfaceC9018n;
import sg.bigo.ads.api.p454a.C8996f;
import sg.bigo.ads.api.p454a.InterfaceC8999i;
import sg.bigo.ads.common.p477o.C9108a;
import sg.bigo.ads.common.utils.C9126k;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.core.p498d.p500b.C9258d;

/* renamed from: sg.bigo.ads.core.d.a */
/* loaded from: classes4.dex */
public final class C9252a {

    /* renamed from: a */
    private static final String[][] f27331a = {new String[]{"0", "1"}, new String[]{"2", "3"}};

    /* renamed from: a */
    private static int m31112a(InterfaceC9013i interfaceC9013i) {
        InterfaceC9013i.a mo30160ae = interfaceC9013i.mo30160ae();
        if (mo30160ae != null && mo30160ae.mo30165a() && interfaceC9013i.mo30164ai()) {
            return C9126k.m30752a(mo30160ae.mo30166b()) ? 1 : 2;
        }
        return 0;
    }

    /* renamed from: a */
    private static Map<String, String> m31113a(Map<String, String> map, InterfaceC9012h interfaceC9012h) {
        if (map == null) {
            map = new HashMap<>();
        }
        if (interfaceC9012h == null) {
            return map;
        }
        map.put("session_id", interfaceC9012h.mo30043a());
        map.put("gps_country", interfaceC9012h.mo30044b());
        map.put("sim_country", interfaceC9012h.mo30045c());
        map.put("system_country", interfaceC9012h.mo30046d());
        map.put("req_status", String.valueOf(interfaceC9012h.mo30048f()));
        map.put("uuid", String.valueOf(interfaceC9012h.mo30049g()));
        map.put("cfg_sta", String.valueOf(interfaceC9012h.mo30050h()));
        if (interfaceC9012h.mo30052j() > 0) {
            long mo30052j = interfaceC9012h.mo30052j() - interfaceC9012h.mo30051i();
            if (mo30052j >= 0) {
                map.put("cfg_cost", String.valueOf(mo30052j));
            }
        }
        if (interfaceC9012h.mo30053k() > 0) {
            long mo30053k = interfaceC9012h.mo30053k() - interfaceC9012h.mo30051i();
            if (mo30053k >= 0) {
                map.put("delay_cost", String.valueOf(mo30053k));
            }
        }
        if (interfaceC9012h.mo30053k() > 0 && interfaceC9012h.mo30052j() > 0) {
            long mo30053k2 = interfaceC9012h.mo30053k() - interfaceC9012h.mo30052j();
            if (mo30053k2 >= 0) {
                map.put("req_queue_time", String.valueOf(mo30053k2));
            }
        }
        if (interfaceC9012h.mo30054l() > 0) {
            long mo30054l = interfaceC9012h.mo30054l() - interfaceC9012h.mo30051i();
            if (mo30054l >= 0) {
                map.put("net_cost", String.valueOf(mo30054l));
            }
        }
        String mo30047e = interfaceC9012h.mo30047e();
        if (!C9132q.m30789a((CharSequence) mo30047e)) {
            map.put("load_ext", mo30047e);
        }
        return map;
    }

    /* renamed from: a */
    private static Map<String, String> m31114a(InterfaceC8999i interfaceC8999i) {
        HashMap hashMap = new HashMap();
        if (interfaceC8999i == null) {
            return hashMap;
        }
        hashMap.put("slot", interfaceC8999i.mo30015k());
        hashMap.put("config_id", String.valueOf(C8996f.f26026a.mo29989c()));
        hashMap.put(FacebookMediationAdapter.RTB_PLACEMENT_PARAMETER, interfaceC8999i.mo30017m());
        hashMap.put("strategy_id", interfaceC8999i.mo30005a());
        hashMap.put("ad_type", String.valueOf(interfaceC8999i.mo30006b()));
        hashMap.put("abflags", C9132q.m30785a(C8996f.f26026a.mo29990d(), interfaceC8999i.mo30018n()));
        hashMap.put("auc_mode", String.valueOf(interfaceC8999i.mo30025u()));
        return hashMap;
    }

    /* renamed from: a */
    private static Map<String, String> m31115a(InterfaceC9007c interfaceC9007c, boolean z, int i2, int i3, Map<String, String> map) {
        Map<String, String> m31166c = m31166c(interfaceC9007c);
        InterfaceC9007c.b mo30080K = interfaceC9007c.mo30080K();
        m31166c.put("preload_t", String.valueOf(mo30080K.mo30136e()));
        m31166c.put("preload_scene", String.valueOf(mo30080K.mo30141j()));
        m31166c.put("preload_ready", z ? "1" : "0");
        m31166c.put("land_way", String.valueOf(i3));
        m31166c.put("click_index", String.valueOf(i2));
        m31166c.put("close_limit", String.valueOf(interfaceC9007c.mo30102b().mo30009e()));
        if (map != null) {
            m31166c.putAll(map);
        }
        return m31166c;
    }

    /* renamed from: a */
    public static void m31116a(int i2, int i3, String str) {
        m31164b((InterfaceC9007c) null, i2, i3, str);
    }

    /* renamed from: a */
    public static void m31117a(int i2, long j2, long j3) {
        HashMap hashMap = new HashMap();
        hashMap.put("start_type", String.valueOf(i2));
        hashMap.put("start_time", String.valueOf(j2));
        hashMap.put(IronSourceConstants.EVENTS_DURATION, String.valueOf(j3));
        m31124a("06002044", hashMap);
    }

    /* renamed from: a */
    public static void m31118a(long j2, int i2, int i3, int i4, int i5) {
        HashMap hashMap = new HashMap();
        hashMap.put("ts", String.valueOf(j2));
        hashMap.put("load_num", String.valueOf(i2));
        hashMap.put("fill_num", String.valueOf(i3));
        hashMap.put("imp_num", String.valueOf(i4));
        hashMap.put("click_num", String.valueOf(i5));
        m31124a("06002039", hashMap);
    }

    /* renamed from: a */
    public static void m31119a(long j2, int i2, int i3, String str, int i4, boolean z, int i5, String str2) {
        C9258d c9258d = new C9258d("06002002");
        c9258d.m31193a("rslt", "0");
        c9258d.m31192a("cost", j2);
        c9258d.m31191a("e_code", i2);
        c9258d.m31191a("s_code", i3);
        c9258d.m31193a("error", str);
        c9258d.m31191a("src", i4);
        c9258d.m31193a("in_fg", String.valueOf(z ? 1 : 2));
        c9258d.m31193a("times", String.valueOf(i5));
        if (!TextUtils.isEmpty(str2)) {
            c9258d.m31193a("uuid", str2);
        }
        m31160a(c9258d);
    }

    /* renamed from: a */
    public static void m31120a(long j2, int i2, String str) {
        C9258d c9258d = new C9258d("06002001");
        c9258d.m31193a("states", "success");
        c9258d.m31192a("cost", j2);
        c9258d.m31191a("status", i2);
        if (!TextUtils.isEmpty(str)) {
            c9258d.m31193a("uuid", str);
        }
        m31160a(c9258d);
    }

    /* renamed from: a */
    public static void m31121a(long j2, long j3, boolean z, int i2, boolean z2, int i3, String str) {
        C9258d c9258d = new C9258d("06002002");
        c9258d.m31193a("rslt", "1");
        c9258d.m31192a("config_id", j2);
        c9258d.m31192a("cost", j3);
        c9258d.m31193a("n_rt", z ? "0" : "1");
        c9258d.m31191a("src", i2);
        c9258d.m31193a("in_fg", String.valueOf(z2 ? 1 : 2));
        c9258d.m31193a("times", String.valueOf(i3));
        if (!TextUtils.isEmpty(str)) {
            c9258d.m31193a("uuid", str);
        }
        m31160a(c9258d);
    }

    /* renamed from: a */
    public static void m31122a(long j2, boolean z, String str, int i2, String str2) {
        C9258d c9258d = new C9258d("06002051");
        c9258d.m31193a("rslt", "0");
        c9258d.m31192a("cost", j2);
        c9258d.m31193a("clear", z ? "1" : "0");
        c9258d.m31193a("url", str);
        c9258d.m31191a("e_code", i2);
        c9258d.m31193a("error", str2);
        m31160a(c9258d);
    }

    /* renamed from: a */
    public static void m31123a(long j2, boolean z, String str, boolean z2) {
        C9258d c9258d = new C9258d("06002051");
        c9258d.m31193a("rslt", "1");
        c9258d.m31192a("cost", j2);
        c9258d.m31193a("clear", z ? "1" : "0");
        c9258d.m31193a("update", z2 ? "1" : "0");
        c9258d.m31193a("url", str);
        m31160a(c9258d);
    }

    /* renamed from: a */
    private static void m31124a(String str, Map<String, String> map) {
        C9258d c9258d = new C9258d(str);
        c9258d.m31194a(map);
        m31160a(c9258d);
    }

    /* renamed from: a */
    public static void m31125a(String str, boolean z, long j2, int i2, String str2, boolean z2, int i3, String str3, String str4, String str5, String str6) {
        HashMap hashMap = new HashMap();
        hashMap.put("url", str);
        hashMap.put("rslt", z ? "1" : "0");
        hashMap.put("cost", String.valueOf(j2));
        hashMap.put("res_code", String.valueOf(i2));
        hashMap.put("res_msg", String.valueOf(str2));
        hashMap.put("in_fg", String.valueOf(z2 ? 1 : 0));
        hashMap.put("size", String.valueOf(i3));
        int m30650n = C9108a.m30650n();
        int m30651o = C9108a.m30651o();
        if (m30650n != 0 || m30651o != 0) {
            String str7 = m30650n == 1 ? AdColonyAppOptions.GDPR : "";
            if (m30651o == 1) {
                StringBuilder sb = new StringBuilder();
                sb.append(str7);
                sb.append(str7.length() != 0 ? C7198a.i.f17665c : "");
                sb.append(AdColonyAppOptions.CCPA);
                str7 = sb.toString();
            }
            hashMap.put("privacy", str7);
            hashMap.put("consent", "1");
        }
        hashMap.put("gps_country", str3);
        hashMap.put("sim_country", str4);
        hashMap.put("system_country", str5);
        if (!TextUtils.isEmpty(str6)) {
            hashMap.put("uuid", str6);
        }
        m31124a("06002015", hashMap);
    }

    /* renamed from: a */
    public static void m31126a(Map<String, String> map) {
        m31124a("06002013", map);
    }

    /* renamed from: a */
    private static void m31127a(Map<String, String> map, InterfaceC9007c interfaceC9007c) {
        if (interfaceC9007c instanceof InterfaceC9018n) {
            if ((interfaceC9007c.mo30123u() == 3 || interfaceC9007c.mo30123u() == 4) && interfaceC9007c.mo30122t() == 2) {
                InterfaceC9018n interfaceC9018n = (InterfaceC9018n) interfaceC9007c;
                int mo30204ao = interfaceC9018n.mo30204ao();
                map.put("ser_multi_vid", String.valueOf(mo30204ao));
                if (mo30204ao == 3) {
                    String mo30205ap = interfaceC9018n.mo30205ap();
                    if (TextUtils.isEmpty(mo30205ap)) {
                        return;
                    }
                    map.put("media_reason", String.valueOf(mo30205ap));
                }
            }
        }
    }

    /* renamed from: a */
    public static void m31128a(InterfaceC8999i interfaceC8999i, AbstractC9003b abstractC9003b, int i2, int i3, String str) {
        Map<String, String> m31114a = m31114a(interfaceC8999i);
        m31114a.put("rslt", "0");
        m31114a.put("e_code", String.valueOf(i2));
        m31114a.put("s_code", String.valueOf(i3));
        m31114a.put("error", str);
        if (abstractC9003b != null) {
            if (!m31114a.containsKey("slot")) {
                m31114a.put("slot", abstractC9003b.f26027a);
                m31114a.put("ad_type", String.valueOf(abstractC9003b.mo29969c()));
            }
            m31114a.put("banner_type", String.valueOf(abstractC9003b.f26029c));
            String str2 = abstractC9003b.f26033g.f26034a;
            if (!C9132q.m30789a((CharSequence) str2)) {
                m31114a.put("load_ext", str2);
            }
            AbstractC9003b.a aVar = abstractC9003b.f26033g;
            m31113a(m31114a, aVar);
            m31114a.put("cost", String.valueOf(Math.max(0L, aVar.mo30054l() - aVar.mo30051i())));
        }
        m31124a("06002007", m31114a);
    }

    /* renamed from: a */
    public static void m31129a(InterfaceC9007c interfaceC9007c) {
        m31124a("06002022", m31166c(interfaceC9007c));
    }

    /* renamed from: a */
    public static void m31130a(InterfaceC9007c interfaceC9007c, int i2, int i3) {
        Map<String, String> m31166c = m31166c(interfaceC9007c);
        m31166c.put("page_style", String.valueOf(i2));
        m31166c.put("page_source", String.valueOf(i3));
        m31124a("06002041", m31166c);
    }

    /* renamed from: a */
    public static void m31131a(InterfaceC9007c interfaceC9007c, int i2, int i3, long j2) {
        Map hashMap = interfaceC9007c == null ? new HashMap() : m31166c(interfaceC9007c);
        hashMap.put("page_type", String.valueOf(i2));
        hashMap.put(C7198a.h.f17597h, String.valueOf(i3));
        hashMap.put("cost", String.valueOf(j2));
        m31124a("06002056", (Map<String, String>) hashMap);
    }

    /* renamed from: a */
    public static void m31132a(InterfaceC9007c interfaceC9007c, int i2, int i3, long j2, long j3, int i4, int i5, int i6, int i7) {
        Map hashMap = interfaceC9007c == null ? new HashMap() : m31166c(interfaceC9007c);
        hashMap.put("page_type", String.valueOf(i2));
        hashMap.put(C7198a.h.f17597h, String.valueOf(i3));
        hashMap.put("cost1", String.valueOf(j2));
        hashMap.put("cost2", String.valueOf(j3));
        if (i5 != -1) {
            hashMap.put("cov1_sta", String.valueOf(i5));
        }
        if (i4 != -1) {
            hashMap.put("cov1_type", String.valueOf(i4));
        }
        if (i7 != -1) {
            hashMap.put("cov2_sta", String.valueOf(i7));
        }
        if (i6 != -1) {
            hashMap.put("cov2_type", String.valueOf(i6));
        }
        m31124a("06002055", (Map<String, String>) hashMap);
    }

    /* renamed from: a */
    public static void m31133a(InterfaceC9007c interfaceC9007c, int i2, int i3, String str) {
        Map<String, String> m31166c = m31166c(interfaceC9007c);
        InterfaceC9012h mo30084O = interfaceC9007c.mo30084O();
        long mo30055m = mo30084O.mo30055m() - mo30084O.mo30054l();
        long mo30055m2 = mo30084O.mo30055m() - mo30084O.mo30051i();
        m31166c.put("rslt", "0");
        m31166c.put("cost", String.valueOf(mo30055m));
        m31166c.put("cost_total", String.valueOf(mo30055m2));
        m31166c.put("e_code", String.valueOf(i2));
        m31166c.put("s_code", String.valueOf(i3));
        m31166c.put("error", str);
        if (interfaceC9007c instanceof InterfaceC9018n) {
            InterfaceC9018n interfaceC9018n = (InterfaceC9018n) interfaceC9007c;
            m31166c.put("material_type", interfaceC9018n.mo30175aA() ? "2" : "1");
            m31166c.put("media_type", interfaceC9018n.mo30182aH());
            m31166c.put("companion_type", f27331a[interfaceC9018n.mo30203an() ? 1 : 0][interfaceC9018n.mo30202am() ? 1 : 0]);
            if (interfaceC9018n.mo30122t() == 2) {
                m31166c.put("fill_strategy", String.valueOf(interfaceC9018n.mo30188aN()));
                m31166c.put("dl_status", String.valueOf(interfaceC9018n.mo30189aO()));
                if (interfaceC9018n.mo30188aN() == 2) {
                    m31166c.put("backup_source", String.valueOf(!C9132q.m30789a((CharSequence) interfaceC9018n.mo30176aB()) ? 1 : 0));
                }
                m31166c.put("media_type", interfaceC9018n.mo30182aH());
            }
        }
        m31127a(m31166c, interfaceC9007c);
        m31162b(m31166c, interfaceC9007c);
        m31124a("06002008", m31166c);
    }

    /* renamed from: a */
    public static void m31134a(InterfaceC9007c interfaceC9007c, int i2, int i3, String str, long j2, boolean z, int i4, String str2) {
        Map hashMap = interfaceC9007c == null ? new HashMap() : m31166c(interfaceC9007c);
        hashMap.put("render_method", String.valueOf(i2));
        hashMap.put("rslt", String.valueOf(i3));
        hashMap.put("cost", String.valueOf(j2));
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("material_id", str);
        }
        if (z) {
            hashMap.put("e_code", String.valueOf(i4));
            hashMap.put("error", String.valueOf(str2));
        }
        m31124a("06002050", (Map<String, String>) hashMap);
    }

    /* renamed from: a */
    public static void m31135a(InterfaceC9007c interfaceC9007c, int i2, long j2) {
        Map<String, String> m31166c = m31166c(interfaceC9007c);
        m31166c.put("rslt", "1");
        m31166c.put("wrap", String.valueOf(i2));
        m31166c.put("cost", String.valueOf(j2));
        if (interfaceC9007c instanceof InterfaceC9018n) {
            InterfaceC9018n interfaceC9018n = (InterfaceC9018n) interfaceC9007c;
            m31166c.put("video_duration", String.valueOf(interfaceC9018n.mo30178aD()));
            m31166c.put("video_type", interfaceC9018n.mo30182aH());
            m31166c.put("has_video", String.valueOf(interfaceC9018n.mo30193ad() == null ? 0 : 1));
            m31166c.put("companion_type", f27331a[interfaceC9018n.mo30203an() ? 1 : 0][interfaceC9018n.mo30202am() ? 1 : 0]);
        }
        m31124a("06002016", m31166c);
    }

    /* renamed from: a */
    public static void m31136a(InterfaceC9007c interfaceC9007c, int i2, long j2, int i3) {
        Map<String, String> m31166c = m31166c(interfaceC9007c);
        m31166c.put("close_source", String.valueOf(i2));
        m31166c.put(IronSourceConstants.EVENTS_DURATION, String.valueOf(j2));
        m31166c.put("close_type", String.valueOf(i3));
        m31124a("06002023", m31166c);
    }

    /* renamed from: a */
    public static void m31137a(InterfaceC9007c interfaceC9007c, int i2, long j2, int i3, int i4, boolean z, int i5, int i6, Map<String, String> map) {
        Map<String, String> m31115a = m31115a(interfaceC9007c, z, i5, i6, map);
        m31115a.put("rslt", String.valueOf(i2));
        m31115a.put(IronSourceConstants.EVENTS_DURATION, String.valueOf(j2));
        m31115a.put("num", String.valueOf(i3));
        m31115a.put("close_pos", String.valueOf(i4));
        m31124a("06002028", m31115a);
    }

    /* renamed from: a */
    public static void m31138a(InterfaceC9007c interfaceC9007c, int i2, long j2, String str, int i3, String str2, String str3) {
        Map<String, String> m31166c = m31166c(interfaceC9007c);
        m31166c.put("slot", String.valueOf(interfaceC9007c.mo30096a()));
        m31166c.put("rslt", String.valueOf(i2));
        m31166c.put("cost", String.valueOf(j2));
        if (!TextUtils.isEmpty(str)) {
            m31166c.put("url", str);
        }
        if (i3 > 0) {
            m31166c.put("cnt", String.valueOf(i3));
        }
        if (!TextUtils.isEmpty(str2)) {
            m31166c.put("material_type", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            m31166c.put("error", str3);
        }
        if (interfaceC9007c instanceof InterfaceC9018n) {
            InterfaceC9018n interfaceC9018n = (InterfaceC9018n) interfaceC9007c;
            m31166c.put("companion_type", f27331a[interfaceC9018n.mo30203an() ? 1 : 0][interfaceC9018n.mo30202am() ? 1 : 0]);
            if (interfaceC9018n.mo30188aN() == 2) {
                m31166c.put("backup_source", String.valueOf(!C9132q.m30789a((CharSequence) interfaceC9018n.mo30176aB()) ? 1 : 0));
            }
        }
        m31124a("06002042", m31166c);
    }

    /* renamed from: a */
    public static void m31139a(InterfaceC9007c interfaceC9007c, int i2, long j2, boolean z, int i3, int i4, Map<String, String> map) {
        Map<String, String> m31115a = m31115a(interfaceC9007c, z, i3, i4, map);
        m31115a.put("status", String.valueOf(i2));
        m31115a.put("cost", String.valueOf(j2));
        m31124a("06002024", m31115a);
    }

    /* renamed from: a */
    public static void m31140a(InterfaceC9007c interfaceC9007c, int i2, Double d2, String str) {
        Map<String, String> m31166c = m31166c(interfaceC9007c);
        m31166c.put("auc_mode", String.valueOf(i2));
        m31166c.put("bid_rslt", "1");
        if (d2 != null) {
            m31166c.put("sec_price", String.valueOf(d2));
        }
        if (str != null) {
            m31166c.put("sec_bidder", str);
        }
        m31124a("06002045", m31166c);
    }

    /* renamed from: a */
    public static void m31141a(InterfaceC9007c interfaceC9007c, int i2, Double d2, String str, int i3) {
        Map<String, String> m31166c = m31166c(interfaceC9007c);
        m31166c.put("auc_mode", String.valueOf(i2));
        m31166c.put("bid_rslt", "0");
        if (d2 != null) {
            m31166c.put("first_price", String.valueOf(d2));
        }
        if (str != null) {
            m31166c.put("first_bidder", str);
        }
        m31166c.put("loss_reason", String.valueOf(i3));
        m31124a("06002045", m31166c);
    }

    /* renamed from: a */
    public static void m31142a(InterfaceC9007c interfaceC9007c, int i2, String str, int i3) {
        Map<String, String> m31166c = m31166c(interfaceC9007c);
        m31166c.put("video_stat", String.valueOf(i2));
        m31166c.put(CampaignEx.JSON_KEY_VIDEO_URL, str);
        m31166c.put("path_t", String.valueOf(i3));
        if (interfaceC9007c instanceof InterfaceC9018n) {
            InterfaceC9018n interfaceC9018n = (InterfaceC9018n) interfaceC9007c;
            m31166c.put("video_duration", String.valueOf(interfaceC9018n.mo30178aD()));
            C9017m mo30179aE = interfaceC9018n.mo30179aE();
            if (mo30179aE != null) {
                m31166c.put("video_actual_duration", String.valueOf(mo30179aE.f26084c));
            }
        }
        m31124a("06002017", m31166c);
    }

    /* renamed from: a */
    public static void m31143a(InterfaceC9007c interfaceC9007c, int i2, String str, long j2, int i3, String str2) {
        Map<String, String> m31166c = m31166c(interfaceC9007c);
        m31166c.put("rslt", "0");
        m31166c.put("wrap", String.valueOf(i2));
        m31166c.put("wrap_url", str);
        m31166c.put("cost", String.valueOf(j2));
        m31166c.put("e_code", String.valueOf(i3));
        m31166c.put("error", String.valueOf(str2));
        m31124a("06002016", m31166c);
    }

    /* renamed from: a */
    public static void m31144a(InterfaceC9007c interfaceC9007c, int i2, C9009e c9009e) {
        Map<String, String> m31166c = m31166c(interfaceC9007c);
        m31166c.put("open_way_gp", String.valueOf(i2));
        m31166c.put("open_rslt_gp", String.valueOf(c9009e.f26058b));
        m31166c.put("deep_rslt", String.valueOf(c9009e.f26059c));
        m31166c.put(CampaignEx.JSON_KEY_DEEP_LINK_URL, c9009e.f26060d);
        if (c9009e.f26061e != null) {
            m31166c.put("pkg_name", c9009e.f26061e.f26062a);
            m31166c.put("pkg_version", c9009e.f26061e.f26063b);
            m31166c.put("pkg_install_time", String.valueOf(c9009e.f26061e.f26064c));
        }
        m31124a("06002034", m31166c);
    }

    /* renamed from: a */
    public static void m31145a(InterfaceC9007c interfaceC9007c, String str, int i2, int i3) {
        Map hashMap = interfaceC9007c == null ? new HashMap() : m31166c(interfaceC9007c);
        hashMap.put("rslt", String.valueOf(str));
        hashMap.put("render_method", String.valueOf(i2));
        hashMap.put("reason", String.valueOf(i3));
        m31124a("06002049", (Map<String, String>) hashMap);
    }

    /* renamed from: a */
    public static void m31146a(InterfaceC9007c interfaceC9007c, String str, int i2, int i3, long j2, boolean z, int i4, int i5, Map<String, String> map) {
        Map<String, String> m31115a = m31115a(interfaceC9007c, z, i4, i5, map);
        m31115a.put("load_progress", String.valueOf(i3));
        m31115a.put("load_cost", String.valueOf(j2));
        m31115a.put("url", str);
        m31115a.put("rslt", String.valueOf(i2));
        m31124a("06002027", m31115a);
    }

    /* renamed from: a */
    public static void m31147a(InterfaceC9007c interfaceC9007c, String str, int i2, long j2) {
        Map hashMap = interfaceC9007c == null ? new HashMap() : m31166c(interfaceC9007c);
        hashMap.put("rslt", "1");
        hashMap.put(CampaignEx.JSON_KEY_VIDEO_URL, str);
        hashMap.put("media_player_status", String.valueOf(i2));
        hashMap.put("cost", String.valueOf(j2));
        m31124a("06002054", (Map<String, String>) hashMap);
    }

    /* renamed from: a */
    public static void m31148a(InterfaceC9007c interfaceC9007c, String str, int i2, long j2, long j3, int i3, int i4, String str2, boolean z) {
        Map<String, String> m31166c = m31166c(interfaceC9007c);
        m31166c.put("rslt", "1");
        m31166c.put("url", str);
        m31166c.put("source", String.valueOf(i2));
        m31166c.put("cost", String.valueOf(j2));
        m31166c.put("size", String.valueOf(j3));
        m31166c.put("dl_opt", String.valueOf(i3));
        m31166c.put("material_type", String.valueOf(i4));
        m31166c.put("media_type", str2);
        m31166c.put("from_breakpoint", z ? "1" : "0");
        m31124a("06002018", m31166c);
    }

    /* renamed from: a */
    public static void m31149a(InterfaceC9007c interfaceC9007c, String str, int i2, String str2) {
        Map hashMap = interfaceC9007c == null ? new HashMap() : m31166c(interfaceC9007c);
        hashMap.put("rslt", "0");
        hashMap.put(CampaignEx.JSON_KEY_VIDEO_URL, str);
        hashMap.put("media_player_status", String.valueOf(i2));
        hashMap.put("error", str2);
        m31124a("06002054", (Map<String, String>) hashMap);
    }

    /* renamed from: a */
    public static void m31150a(InterfaceC9007c interfaceC9007c, String str, long j2, int i2, Map<String, String> map) {
        Map<String, String> m31166c = m31166c(interfaceC9007c);
        m31166c.put(C7198a.h.f17597h, str);
        m31166c.put("cost", String.valueOf(j2));
        m31166c.put("rslt", String.valueOf(i2));
        if (map != null) {
            m31166c.putAll(map);
        }
        m31124a("06002025", m31166c);
    }

    /* renamed from: a */
    public static void m31151a(InterfaceC9007c interfaceC9007c, String str, String str2, int i2) {
        int mo30197ah;
        Map<String, String> m31167c = m31167c(interfaceC9007c, str, str2, i2);
        if ((interfaceC9007c instanceof InterfaceC9018n) && (mo30197ah = ((InterfaceC9018n) interfaceC9007c).mo30197ah()) != 0) {
            m31167c.put("show_method", String.valueOf(mo30197ah));
        }
        m31124a("06002029", m31167c);
    }

    /* renamed from: a */
    public static void m31152a(InterfaceC9007c interfaceC9007c, String str, String str2, int i2, int i3, int i4, long j2) {
        Map<String, String> m31166c = m31166c(interfaceC9007c);
        m31166c.put("ad_size", str);
        m31166c.put("click_area", str2);
        m31166c.put("click_module", String.valueOf(i2));
        m31166c.put("click_source", String.valueOf(i3));
        m31166c.put("open_way", String.valueOf(interfaceC9007c.mo30080K().mo30134c()));
        m31166c.put("url_t", String.valueOf(i4));
        m31166c.put("cost", String.valueOf(j2));
        if (interfaceC9007c instanceof InterfaceC9018n) {
            InterfaceC9018n interfaceC9018n = (InterfaceC9018n) interfaceC9007c;
            C9017m mo30179aE = interfaceC9018n.mo30179aE();
            if (mo30179aE != null) {
                m31166c.put("creative_size", C9132q.m30787a("%1$d*%2$d", Integer.valueOf(mo30179aE.f26082a), Integer.valueOf(mo30179aE.f26083b)));
            }
            int mo30197ah = interfaceC9018n.mo30197ah();
            if (mo30197ah != 0) {
                m31166c.put("show_method", String.valueOf(mo30197ah));
            }
            long mo30199aj = interfaceC9018n.mo30199aj();
            if (mo30199aj > 0) {
                m31166c.put("page_cost", String.valueOf(SystemClock.elapsedRealtime() - mo30199aj));
            }
            int mo30198ai = interfaceC9018n.mo30198ai();
            if (i3 == 11 && mo30198ai > 0) {
                m31166c.put("render_method", String.valueOf(mo30198ai));
            }
            if (interfaceC9018n.mo30122t() == 2) {
                m31166c.put("backup_creative", String.valueOf(interfaceC9018n.mo30191aQ()));
            }
        }
        m31127a(m31166c, interfaceC9007c);
        m31124a("06002011", m31166c);
    }

    /* renamed from: a */
    public static void m31153a(InterfaceC9007c interfaceC9007c, String str, String str2, int i2, long j2, long j3, long j4) {
        Map<String, String> m31166c = m31166c(interfaceC9007c);
        m31166c.put("show_proportion", str);
        m31166c.put("ad_size", str2);
        m31166c.put("render_style", String.valueOf(i2));
        m31166c.put("render_cost", String.valueOf(j2));
        m31166c.put("attach_render_cost", String.valueOf(j3));
        m31166c.put("cost", String.valueOf(j4));
        if (interfaceC9007c instanceof InterfaceC9018n) {
            InterfaceC9018n interfaceC9018n = (InterfaceC9018n) interfaceC9007c;
            C9017m mo30179aE = interfaceC9018n.mo30179aE();
            if (mo30179aE != null) {
                m31166c.put("creative_size", C9132q.m30787a("%1$d*%2$d", Integer.valueOf(mo30179aE.f26082a), Integer.valueOf(mo30179aE.f26083b)));
            }
            int mo30197ah = interfaceC9018n.mo30197ah();
            if (mo30197ah != 0) {
                m31166c.put("show_method", String.valueOf(mo30197ah));
            }
            m31166c.put("companion_type", f27331a[interfaceC9018n.mo30203an() ? 1 : 0][interfaceC9018n.mo30202am() ? 1 : 0]);
            if (interfaceC9018n.mo30122t() == 2) {
                m31166c.put("fill_strategy", String.valueOf(interfaceC9018n.mo30188aN()));
                m31166c.put("dl_status", String.valueOf(interfaceC9018n.mo30189aO()));
                if (interfaceC9018n.mo30188aN() == 2) {
                    m31166c.put("backup_source", String.valueOf(!C9132q.m30789a((CharSequence) interfaceC9018n.mo30176aB()) ? 1 : 0));
                }
                m31166c.put("backup_creative", String.valueOf(interfaceC9018n.mo30190aP()));
            }
            m31166c.put("media_type", interfaceC9018n.mo30182aH());
        }
        m31127a(m31166c, interfaceC9007c);
        m31124a("06002010", m31166c);
    }

    /* renamed from: a */
    public static void m31154a(InterfaceC9007c interfaceC9007c, String str, String str2, long j2, long j3, int i2, String str3, boolean z) {
        Map<String, String> m31166c = m31166c(interfaceC9007c);
        m31166c.put("rslt", "0");
        m31166c.put("url", str);
        m31166c.put("error", str2);
        m31166c.put("cost", String.valueOf(j2));
        m31166c.put("size", String.valueOf(j3));
        m31166c.put("material_type", String.valueOf(i2));
        m31166c.put("media_type", str3);
        m31166c.put("from_breakpoint", z ? "1" : "0");
        m31124a("06002018", m31166c);
    }

    /* renamed from: a */
    public static void m31155a(InterfaceC9007c interfaceC9007c, AdError adError, boolean z) {
        if (interfaceC9007c == null) {
            return;
        }
        Map<String, String> m31166c = m31166c(interfaceC9007c);
        StringBuilder sb = new StringBuilder();
        sb.append(adError.getCode());
        m31166c.put("e_code", sb.toString());
        if (adError.getCode() == 2000) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(interfaceC9007c.mo30077H());
            m31166c.put("duration_expired", sb2.toString());
        }
        m31166c.put("error", adError.getMessage());
        m31166c.put("ad_impl", z ? "1" : "0");
        if ((interfaceC9007c instanceof InterfaceC9018n) && interfaceC9007c.mo30122t() == 2) {
            m31166c.put("dl_status", String.valueOf(((InterfaceC9018n) interfaceC9007c).mo30189aO()));
        }
        m31124a("06002048", m31166c);
    }

    /* renamed from: a */
    public static void m31156a(InterfaceC9007c interfaceC9007c, AbstractC9003b abstractC9003b, boolean z) {
        InterfaceC9007c interfaceC9007c2;
        Map<String, String> m31166c = m31166c(interfaceC9007c);
        m31166c.put("rslt", "1");
        m31166c.put("banner_type", String.valueOf(abstractC9003b.f26029c));
        String str = abstractC9003b.f26033g.f26034a;
        if (!C9132q.m30789a((CharSequence) str)) {
            m31166c.put("load_ext", str);
        }
        AbstractC9003b.a aVar = abstractC9003b.f26033g;
        m31166c.put("cost", String.valueOf(Math.max(0L, aVar.mo30054l() - aVar.mo30051i())));
        if ((interfaceC9007c instanceof InterfaceC9018n) && interfaceC9007c.mo30122t() == 2) {
            InterfaceC9018n interfaceC9018n = (InterfaceC9018n) interfaceC9007c;
            m31166c.put("video_type", String.valueOf((interfaceC9018n.mo30196ag() == null || !interfaceC9018n.mo30196ag().mo30235b()) ? 0 : 1));
        }
        m31166c.put("is_playable", z ? "1" : "0");
        m31127a(m31166c, interfaceC9007c);
        List<InterfaceC9007c> mo30101ab = interfaceC9007c.mo30101ab();
        if (mo30101ab != null && mo30101ab.size() > 0 && (interfaceC9007c2 = mo30101ab.get(0)) != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("ad_id", String.valueOf(interfaceC9007c2.mo30117o()));
                jSONObject.putOpt(CampaignEx.JSON_KEY_CREATIVE_ID, String.valueOf(interfaceC9007c2.mo30117o()));
                m31166c.put("ad2", String.valueOf(jSONObject));
            } catch (Throwable unused) {
            }
        }
        m31124a("06002007", m31166c);
    }

    /* renamed from: a */
    public static void m31157a(InterfaceC9007c interfaceC9007c, boolean z) {
        Map<String, String> m31166c = m31166c(interfaceC9007c);
        InterfaceC9012h mo30084O = interfaceC9007c.mo30084O();
        long mo30055m = mo30084O.mo30055m() - mo30084O.mo30054l();
        long mo30055m2 = mo30084O.mo30055m() - mo30084O.mo30051i();
        m31166c.put("rslt", "1");
        m31166c.put("cost", String.valueOf(mo30055m));
        m31166c.put("cost_total", String.valueOf(mo30055m2));
        m31166c.put("is_cache", z ? "1" : "0");
        if (interfaceC9007c instanceof InterfaceC9018n) {
            InterfaceC9018n interfaceC9018n = (InterfaceC9018n) interfaceC9007c;
            m31166c.put("material_type", interfaceC9018n.mo30175aA() ? "2" : "1");
            m31166c.put("media_type", interfaceC9018n.mo30182aH());
            m31166c.put("companion_type", f27331a[interfaceC9018n.mo30203an() ? 1 : 0][interfaceC9018n.mo30202am() ? 1 : 0]);
            if (interfaceC9018n.mo30122t() == 2) {
                m31166c.put("fill_strategy", String.valueOf(interfaceC9018n.mo30188aN()));
                m31166c.put("dl_status", String.valueOf(interfaceC9018n.mo30189aO()));
                if (interfaceC9018n.mo30188aN() == 2) {
                    m31166c.put("backup_source", String.valueOf(!C9132q.m30789a((CharSequence) interfaceC9018n.mo30176aB()) ? 1 : 0));
                }
                m31166c.put("media_type", interfaceC9018n.mo30182aH());
            }
        }
        m31127a(m31166c, interfaceC9007c);
        m31162b(m31166c, interfaceC9007c);
        m31124a("06002008", m31166c);
    }

    /* renamed from: a */
    public static void m31158a(InterfaceC9007c interfaceC9007c, boolean z, int i2, int i3, boolean z2, long j2, int i4, int i5, long j3, int i6, int i7, long j4) {
        List<InterfaceC9007c> mo30101ab;
        InterfaceC9007c interfaceC9007c2;
        Map hashMap = interfaceC9007c == null ? new HashMap() : m31166c(interfaceC9007c);
        hashMap.put("d_video", "1");
        hashMap.put(C7198a.h.f17597h, String.valueOf(i2));
        hashMap.put("video_pos", String.valueOf(i3));
        hashMap.put("by_user", String.valueOf(z2 ? 1 : 0));
        if (j2 != -1) {
            hashMap.put("click_cost", String.valueOf(j2));
        }
        if (i5 != -1) {
            hashMap.put("cov1_sta", String.valueOf(i5));
        }
        if (i4 != -1) {
            hashMap.put("cov1_type", String.valueOf(i4));
        }
        if (j3 != -1) {
            hashMap.put("cov1_cost", String.valueOf(j3));
        }
        if (i7 != -1) {
            hashMap.put("cov2_sta", String.valueOf(i7));
        }
        if (i6 != -1) {
            hashMap.put("cov2_type", String.valueOf(i6));
        }
        if (j4 != -1) {
            hashMap.put("cov2_cost", String.valueOf(j4));
        }
        if (interfaceC9007c instanceof InterfaceC9018n) {
            hashMap.put("dl_status", String.valueOf(((InterfaceC9018n) interfaceC9007c).mo30189aO()));
        }
        if (interfaceC9007c != null && z && (mo30101ab = interfaceC9007c.mo30101ab()) != null && mo30101ab.size() > 0 && (interfaceC9007c2 = mo30101ab.get(0)) != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("ad_id", String.valueOf(interfaceC9007c2.mo30117o()));
                jSONObject.putOpt(CampaignEx.JSON_KEY_CREATIVE_ID, String.valueOf(interfaceC9007c2.mo30117o()));
                if (interfaceC9007c2 instanceof InterfaceC9018n) {
                    jSONObject.putOpt("dl_status", String.valueOf(((InterfaceC9018n) interfaceC9007c2).mo30189aO()));
                }
                hashMap.put("ad2", String.valueOf(jSONObject));
            } catch (Throwable unused) {
            }
        }
        m31124a("06002053", (Map<String, String>) hashMap);
    }

    /* renamed from: a */
    public static void m31159a(InterfaceC9013i interfaceC9013i, long j2, long j3, long j4, long j5, long j6) {
        Map<String, String> m31166c = m31166c(interfaceC9013i);
        m31166c.put("by_js", String.valueOf(j2));
        m31166c.put("by_js_cost", String.valueOf(j3));
        m31166c.put("by_bit", String.valueOf(j4));
        m31166c.put("by_bit_cost", String.valueOf(j5));
        m31166c.put("by_bit_run_cost", String.valueOf(j6));
        if (j2 > 0 && j3 >= 0 && j4 > 0 && j5 >= 0) {
            j3 = Math.min(j3, j5);
        } else if (j2 <= 0 || j3 < 0) {
            j3 = (j4 <= 0 || j5 < 0) ? -1L : j5;
        }
        m31166c.put("cost", String.valueOf(j3));
        m31124a("06002040", m31166c);
    }

    /* renamed from: a */
    private static void m31160a(C9258d c9258d) {
        Map<String, String> map = c9258d.f27363a;
        if (C9132q.m30789a((CharSequence) map.get("session_id"))) {
            map.put("session_id", UUID.randomUUID().toString());
        }
        C9254b.m31175a().m31176a(c9258d.f27364b, map);
    }

    /* renamed from: b */
    public static void m31161b(Map<String, String> map) {
        m31124a("06002014", map);
    }

    /* renamed from: b */
    private static void m31162b(Map<String, String> map, InterfaceC9007c interfaceC9007c) {
        List<InterfaceC9007c> mo30101ab = interfaceC9007c.mo30101ab();
        if (mo30101ab == null || mo30101ab.size() <= 0) {
            return;
        }
        int i2 = 0;
        InterfaceC9007c interfaceC9007c2 = mo30101ab.get(0);
        if (interfaceC9007c2 != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("ad_id", String.valueOf(interfaceC9007c2.mo30117o()));
                jSONObject.putOpt(CampaignEx.JSON_KEY_CREATIVE_ID, String.valueOf(interfaceC9007c2.mo30117o()));
                jSONObject.putOpt("is_playable", String.valueOf(interfaceC9007c2.mo30088S()));
                if (interfaceC9007c2 instanceof InterfaceC9018n) {
                    InterfaceC9018n interfaceC9018n = (InterfaceC9018n) interfaceC9007c2;
                    jSONObject.putOpt("material_type", interfaceC9018n.mo30175aA() ? "2" : "1");
                    jSONObject.putOpt("media_type", interfaceC9018n.mo30182aH());
                    jSONObject.putOpt("companion_type", f27331a[interfaceC9018n.mo30203an() ? (char) 1 : (char) 0][interfaceC9018n.mo30202am() ? (char) 1 : (char) 0]);
                    if (interfaceC9018n.mo30122t() == 2) {
                        jSONObject.putOpt("fill_strategy", String.valueOf(interfaceC9018n.mo30188aN()));
                        jSONObject.putOpt("dl_status", String.valueOf(interfaceC9018n.mo30189aO()));
                        if (interfaceC9018n.mo30188aN() == 2) {
                            if (!C9132q.m30789a((CharSequence) interfaceC9018n.mo30176aB())) {
                                i2 = 1;
                            }
                            jSONObject.putOpt("backup_source", String.valueOf(i2));
                        }
                    }
                }
                map.put("ad2", String.valueOf(jSONObject));
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: b */
    public static void m31163b(InterfaceC9007c interfaceC9007c) {
        Map<String, String> m31166c = m31166c(interfaceC9007c);
        m31166c.put("rew_rslt", "1");
        m31124a("06002019", m31166c);
    }

    /* renamed from: b */
    public static void m31164b(InterfaceC9007c interfaceC9007c, int i2, int i3, String str) {
        Map hashMap = interfaceC9007c == null ? new HashMap() : m31166c(interfaceC9007c);
        hashMap.put("e_code", String.valueOf(i2));
        hashMap.put("s_code", String.valueOf(i3));
        hashMap.put("error", str);
        m31124a("06002035", (Map<String, String>) hashMap);
    }

    /* renamed from: b */
    public static void m31165b(InterfaceC9007c interfaceC9007c, String str, String str2, int i2) {
        m31124a("06002043", m31167c(interfaceC9007c, str, str2, i2));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00df  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map<java.lang.String, java.lang.String> m31166c(sg.bigo.ads.api.core.InterfaceC9007c r7) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.core.p498d.C9252a.m31166c(sg.bigo.ads.api.core.c):java.util.Map");
    }

    /* renamed from: c */
    private static Map<String, String> m31167c(InterfaceC9007c interfaceC9007c, String str, String str2, int i2) {
        C9017m mo30179aE;
        Map<String, String> m31166c = m31166c(interfaceC9007c);
        m31166c.put("show_proportion", str);
        m31166c.put("ad_size", str2);
        m31166c.put("render_style", String.valueOf(i2));
        if ((interfaceC9007c instanceof InterfaceC9018n) && (mo30179aE = ((InterfaceC9018n) interfaceC9007c).mo30179aE()) != null) {
            m31166c.put("creative_size", C9132q.m30787a("%1$d*%2$d", Integer.valueOf(mo30179aE.f26082a), Integer.valueOf(mo30179aE.f26083b)));
        }
        return m31166c;
    }

    /* renamed from: d */
    public static void m31168d(InterfaceC9007c interfaceC9007c) {
        m31124a("06002047", m31166c(interfaceC9007c));
    }
}

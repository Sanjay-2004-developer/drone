package com.mbridge.msdk.foundation.same.net.p351g;

import android.text.TextUtils;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.net.C7669l;
import com.mbridge.msdk.foundation.same.net.p348d.C7642b;
import com.mbridge.msdk.foundation.same.net.p350f.C7653c;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* compiled from: RequestControlUtil.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.g.c */
/* loaded from: classes3.dex */
public final class C7657c {

    /* renamed from: a */
    private final String f20720a;

    /* renamed from: b */
    private int f20721b;

    /* renamed from: c */
    private ArrayList<Integer> f20722c;

    /* renamed from: d */
    private ConcurrentHashMap<String, a> f20723d;

    /* compiled from: RequestControlUtil.java */
    /* renamed from: com.mbridge.msdk.foundation.same.net.g.c$b */
    private static class b {

        /* renamed from: a */
        private static final C7657c f20727a = new C7657c();
    }

    private C7657c() {
        this.f20720a = "IDErrorUtil";
        this.f20722c = new ArrayList<>();
        this.f20723d = new ConcurrentHashMap<>();
        C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
        m24393b = m24393b == null ? C7354f.m24384a().m24392b() : m24393b;
        this.f20721b = m24393b.m24274aC() * 1000;
        if (m24393b.m24275aD() != null && m24393b.m24275aD().size() > 0) {
            C7712aa.m26198d("IDErrorUtil", "Setting ercd not EMPTY will use setting.");
            this.f20722c.addAll(m24393b.m24275aD());
        } else {
            C7712aa.m26198d("IDErrorUtil", "Setting ercd is EMPTY and use default code list.");
            this.f20722c.addAll(Arrays.asList(-1, -10, -1201, -1202, -1203, -1205, -1206, -1208, -1301, -1302, -1305, -1306, -1307, -1915, 10602, 10603, 10604, 10609, 10610, 10616));
        }
    }

    /* renamed from: a */
    public static C7657c m25824a() {
        return b.f20727a;
    }

    /* renamed from: a */
    public final synchronized void m25826a(String str, int i2, String str2, long j2) {
        if (this.f20723d.containsKey(str)) {
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        if (this.f20722c.contains(Integer.valueOf(i2))) {
            C7712aa.m26198d("IDErrorUtil", "addErrorInfo : " + str + " " + str2);
            this.f20723d.put(str, new a(j2, i2, str2));
        }
    }

    /* renamed from: a */
    private synchronized a m25823a(String str) {
        a aVar;
        C7712aa.m26198d("IDErrorUtil", "getErrorInfo : " + str);
        if (!this.f20723d.containsKey(str) || (aVar = this.f20723d.get(str)) == null) {
            return null;
        }
        if (aVar.f20725b == -1) {
            return aVar;
        }
        if (System.currentTimeMillis() > aVar.f20724a + this.f20721b) {
            this.f20723d.remove(str);
            if (this.f20723d.size() > 0) {
                for (Map.Entry<String, a> entry : this.f20723d.entrySet()) {
                    C7712aa.m26198d("IDErrorUtil", "getErrorInfo : delete timeout entry");
                    if (System.currentTimeMillis() - entry.getValue().f20724a > this.f20721b) {
                        this.f20723d.remove(entry.getKey());
                    }
                }
            }
            return null;
        }
        C7712aa.m26198d("IDErrorUtil", "getErrorInfo : " + aVar.f20726c);
        return aVar;
    }

    /* renamed from: a */
    public final C7669l m25825a(C7663d c7663d) {
        int parseInt;
        String str = c7663d.m25845c().get("app_id");
        String str2 = c7663d.m25845c().get(FacebookMediationAdapter.RTB_PLACEMENT_PARAMETER);
        String str3 = c7663d.m25845c().get(MBridgeConstans.PROPERTIES_UNIT_ID);
        String str4 = c7663d.m25845c().get("ad_type");
        String str5 = c7663d.m25845c().get("token");
        String str6 = str + "_" + str2 + "_" + str3 + "_" + str4;
        a m25823a = m25823a(str6);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C7642b("data_res_type", "1"));
        if (m25823a != null && !TextUtils.isEmpty(m25823a.f20726c)) {
            try {
                if (m25823a.f20725b != -1) {
                    return C7669l.m25893a(new JSONObject(m25823a.f20726c), new C7653c(200, m25823a.f20726c.getBytes(), arrayList));
                }
                if (!TextUtils.isEmpty(str5)) {
                    return null;
                }
                if (str4 != null && !TextUtils.isEmpty(str4) && (parseInt = Integer.parseInt(str4)) != 287 && parseInt != 94) {
                    if (System.currentTimeMillis() < (C7354f.m24384a().m24397d(str, str3).m24450w() * 1000) + m25823a.f20724a) {
                        return C7669l.m25893a(new JSONObject(m25823a.f20726c), new C7653c(200, m25823a.f20726c.getBytes(), arrayList));
                    }
                    this.f20723d.remove(str6);
                    return null;
                }
            } catch (Exception e2) {
                C7712aa.m26198d("IDErrorUtil", e2.getMessage());
            }
        }
        C7712aa.m26198d("IDErrorUtil", "getErrorInfo RETURN NULL");
        return null;
    }

    /* compiled from: RequestControlUtil.java */
    /* renamed from: com.mbridge.msdk.foundation.same.net.g.c$a */
    private static class a {

        /* renamed from: a */
        public long f20724a;

        /* renamed from: b */
        public int f20725b;

        /* renamed from: c */
        public String f20726c;

        public a(long j2, int i2, String str) {
            this.f20724a = j2;
            this.f20725b = i2;
            this.f20726c = str;
        }
    }
}

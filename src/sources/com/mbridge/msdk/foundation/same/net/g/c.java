package com.mbridge.msdk.foundation.same.net.g;

import android.text.TextUtils;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.e;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.foundation.same.net.l;
import com.mbridge.msdk.foundation.tools.aa;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* compiled from: RequestControlUtil.java */
/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final String f13857a;

    /* renamed from: b, reason: collision with root package name */
    private int f13858b;

    /* renamed from: c, reason: collision with root package name */
    private ArrayList<Integer> f13859c;

    /* renamed from: d, reason: collision with root package name */
    private ConcurrentHashMap<String, a> f13860d;

    /* compiled from: RequestControlUtil.java */
    private static class b {

        /* renamed from: a, reason: collision with root package name */
        private static final c f13864a = new c();
    }

    private c() {
        this.f13857a = "IDErrorUtil";
        this.f13859c = new ArrayList<>();
        this.f13860d = new ConcurrentHashMap<>();
        e b2 = f.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
        b2 = b2 == null ? f.a().b() : b2;
        this.f13858b = b2.aC() * 1000;
        if (b2.aD() != null && b2.aD().size() > 0) {
            aa.d("IDErrorUtil", "Setting ercd not EMPTY will use setting.");
            this.f13859c.addAll(b2.aD());
        } else {
            aa.d("IDErrorUtil", "Setting ercd is EMPTY and use default code list.");
            this.f13859c.addAll(Arrays.asList(-1, -10, -1201, -1202, -1203, -1205, -1206, -1208, -1301, -1302, -1305, -1306, -1307, -1915, 10602, 10603, 10604, 10609, 10610, 10616));
        }
    }

    public static c a() {
        return b.f13864a;
    }

    public final synchronized void a(String str, int i2, String str2, long j2) {
        if (this.f13860d.containsKey(str)) {
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        if (this.f13859c.contains(Integer.valueOf(i2))) {
            aa.d("IDErrorUtil", "addErrorInfo : " + str + " " + str2);
            this.f13860d.put(str, new a(j2, i2, str2));
        }
    }

    private synchronized a a(String str) {
        a aVar;
        aa.d("IDErrorUtil", "getErrorInfo : " + str);
        if (!this.f13860d.containsKey(str) || (aVar = this.f13860d.get(str)) == null) {
            return null;
        }
        if (aVar.f13862b == -1) {
            return aVar;
        }
        if (System.currentTimeMillis() > aVar.f13861a + this.f13858b) {
            this.f13860d.remove(str);
            if (this.f13860d.size() > 0) {
                for (Map.Entry<String, a> entry : this.f13860d.entrySet()) {
                    aa.d("IDErrorUtil", "getErrorInfo : delete timeout entry");
                    if (System.currentTimeMillis() - entry.getValue().f13861a > this.f13858b) {
                        this.f13860d.remove(entry.getKey());
                    }
                }
            }
            return null;
        }
        aa.d("IDErrorUtil", "getErrorInfo : " + aVar.f13863c);
        return aVar;
    }

    public final l a(com.mbridge.msdk.foundation.same.net.h.d dVar) {
        int parseInt;
        String str = dVar.c().get("app_id");
        String str2 = dVar.c().get(FacebookMediationAdapter.RTB_PLACEMENT_PARAMETER);
        String str3 = dVar.c().get(MBridgeConstans.PROPERTIES_UNIT_ID);
        String str4 = dVar.c().get("ad_type");
        String str5 = dVar.c().get("token");
        String str6 = str + "_" + str2 + "_" + str3 + "_" + str4;
        a a2 = a(str6);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.mbridge.msdk.foundation.same.net.d.b("data_res_type", "1"));
        if (a2 != null && !TextUtils.isEmpty(a2.f13863c)) {
            try {
                if (a2.f13862b != -1) {
                    return l.a(new JSONObject(a2.f13863c), new com.mbridge.msdk.foundation.same.net.f.c(200, a2.f13863c.getBytes(), arrayList));
                }
                if (!TextUtils.isEmpty(str5)) {
                    return null;
                }
                if (str4 != null && !TextUtils.isEmpty(str4) && (parseInt = Integer.parseInt(str4)) != 287 && parseInt != 94) {
                    if (System.currentTimeMillis() < (f.a().d(str, str3).w() * 1000) + a2.f13861a) {
                        return l.a(new JSONObject(a2.f13863c), new com.mbridge.msdk.foundation.same.net.f.c(200, a2.f13863c.getBytes(), arrayList));
                    }
                    this.f13860d.remove(str6);
                    return null;
                }
            } catch (Exception e2) {
                aa.d("IDErrorUtil", e2.getMessage());
            }
        }
        aa.d("IDErrorUtil", "getErrorInfo RETURN NULL");
        return null;
    }

    /* compiled from: RequestControlUtil.java */
    private static class a {

        /* renamed from: a, reason: collision with root package name */
        public long f13861a;

        /* renamed from: b, reason: collision with root package name */
        public int f13862b;

        /* renamed from: c, reason: collision with root package name */
        public String f13863c;

        public a(long j2, int i2, String str) {
            this.f13861a = j2;
            this.f13862b = i2;
            this.f13863c = str;
        }
    }
}

package com.mbridge.msdk.videocommon.p423d;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.p332a.p333a.C7525a;
import com.mbridge.msdk.foundation.same.report.C7701q;
import com.mbridge.msdk.videocommon.download.C8528g;
import com.mbridge.msdk.videocommon.p421b.C8514b;
import com.mbridge.msdk.videocommon.p421b.C8515c;
import com.mbridge.msdk.videocommon.p422c.C8516a;
import com.mbridge.msdk.videocommon.p422c.InterfaceC8518c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: RewardSettingManager.java */
/* renamed from: com.mbridge.msdk.videocommon.d.b */
/* loaded from: classes4.dex */
public class C8520b {

    /* renamed from: d */
    private static volatile C8520b f24372d;

    /* renamed from: c */
    private volatile boolean f24373c = false;

    /* renamed from: e */
    private CopyOnWriteArrayList<String> f24374e = new CopyOnWriteArrayList<>();

    /* renamed from: b */
    private static ConcurrentHashMap<String, C8521c> f24371b = new ConcurrentHashMap<>();

    /* renamed from: a */
    public static C8519a f24370a = null;

    private C8520b() {
    }

    /* renamed from: a */
    public static C8520b m28756a() {
        if (f24372d == null) {
            synchronized (C8520b.class) {
                if (f24372d == null) {
                    f24372d = new C8520b();
                }
            }
        }
        return f24372d;
    }

    /* renamed from: a */
    public final void m28764a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f24374e.remove(str);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.mbridge.msdk.videocommon.p423d.C8519a m28768b() {
        /*
            r7 = this;
            com.mbridge.msdk.videocommon.d.a r0 = com.mbridge.msdk.videocommon.p423d.C8520b.f24370a
            if (r0 != 0) goto L74
            com.mbridge.msdk.foundation.a.a.a r0 = com.mbridge.msdk.foundation.p332a.p333a.C7525a.m25066a()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "reward_"
            r1.<init>(r2)
            com.mbridge.msdk.foundation.controller.b r2 = com.mbridge.msdk.foundation.controller.C7535b.m25216d()
            java.lang.String r2 = r2.m25239h()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = r0.m25072b(r1)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L5d
            com.mbridge.msdk.videocommon.d.a r0 = com.mbridge.msdk.videocommon.p423d.C8519a.m28735a(r0)
            if (r0 == 0) goto L41
            long r1 = r0.m28745d()
            long r3 = java.lang.System.currentTimeMillis()
            long r5 = r0.m28752i()
            long r5 = r5 + r1
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 <= 0) goto L41
            r1 = 0
            goto L42
        L41:
            r1 = 1
        L42:
            if (r1 != 0) goto L45
            return r0
        L45:
            com.mbridge.msdk.foundation.controller.b r0 = com.mbridge.msdk.foundation.controller.C7535b.m25216d()
            java.lang.String r0 = r0.m25239h()
            com.mbridge.msdk.foundation.controller.b r1 = com.mbridge.msdk.foundation.controller.C7535b.m25216d()
            java.lang.String r1 = r1.m25241j()
            r7.m28760d(r0, r1)
            com.mbridge.msdk.videocommon.d.a r0 = r7.m28771c()
            return r0
        L5d:
            com.mbridge.msdk.foundation.controller.b r0 = com.mbridge.msdk.foundation.controller.C7535b.m25216d()
            java.lang.String r0 = r0.m25239h()
            com.mbridge.msdk.foundation.controller.b r1 = com.mbridge.msdk.foundation.controller.C7535b.m25216d()
            java.lang.String r1 = r1.m25241j()
            r7.m28760d(r0, r1)
            com.mbridge.msdk.videocommon.d.a r0 = r7.m28771c()
        L74:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.p423d.C8520b.m28768b():com.mbridge.msdk.videocommon.d.a");
    }

    /* renamed from: d */
    private void m28760d(String str, String str2) {
        if (this.f24373c) {
            return;
        }
        this.f24373c = true;
        new C8516a().m28733a(C7535b.m25216d().m25238g(), str, str2);
    }

    /* renamed from: a */
    public final void m28766a(String str, String str2, String str3, InterfaceC8518c interfaceC8518c) {
        if (!TextUtils.isEmpty(str3) && !this.f24374e.contains(str3)) {
            if (!TextUtils.isEmpty(str3)) {
                this.f24374e.add(str3);
            }
            new C8516a().m28734a(C7535b.m25216d().m25238g(), str, str2, str3, interfaceC8518c);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.mbridge.msdk.videocommon.p423d.C8521c m28762a(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "reward_"
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r1 = "_"
            r0.append(r1)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.videocommon.d.c> r1 = com.mbridge.msdk.videocommon.p423d.C8520b.f24371b
            boolean r1 = r1.containsKey(r0)
            r2 = 0
            if (r1 == 0) goto L3c
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.videocommon.d.c> r1 = com.mbridge.msdk.videocommon.p423d.C8520b.f24371b     // Catch: java.lang.Exception -> L2c
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Exception -> L2c
            com.mbridge.msdk.videocommon.d.c r0 = (com.mbridge.msdk.videocommon.p423d.C8521c) r0     // Catch: java.lang.Exception -> L2c
            boolean r1 = r4.m28757a(r0)     // Catch: java.lang.Exception -> L2d
            goto L2e
        L2c:
            r0 = r2
        L2d:
            r1 = 0
        L2e:
            if (r1 == 0) goto L3b
            com.mbridge.msdk.foundation.controller.b r1 = com.mbridge.msdk.foundation.controller.C7535b.m25216d()
            java.lang.String r1 = r1.m25241j()
            r4.m28766a(r5, r1, r6, r2)
        L3b:
            return r0
        L3c:
            com.mbridge.msdk.foundation.a.a.a r1 = com.mbridge.msdk.foundation.p332a.p333a.C7525a.m25066a()
            java.lang.String r1 = r1.m25072b(r0)
            com.mbridge.msdk.videocommon.d.c r1 = com.mbridge.msdk.videocommon.p423d.C8521c.m28774c(r1)
            boolean r3 = r4.m28757a(r1)
            if (r3 == 0) goto L5a
            com.mbridge.msdk.foundation.controller.b r0 = com.mbridge.msdk.foundation.controller.C7535b.m25216d()
            java.lang.String r0 = r0.m25241j()
            r4.m28766a(r5, r0, r6, r2)
            return r2
        L5a:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.videocommon.d.c> r5 = com.mbridge.msdk.videocommon.p423d.C8520b.f24371b
            r5.put(r0, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.p423d.C8520b.m28762a(java.lang.String, java.lang.String):com.mbridge.msdk.videocommon.d.c");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.mbridge.msdk.videocommon.p423d.C8521c m28763a(java.lang.String r5, java.lang.String r6, boolean r7) {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "reward_"
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r1 = "_"
            r0.append(r1)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.videocommon.d.c> r1 = com.mbridge.msdk.videocommon.p423d.C8520b.f24371b
            boolean r1 = r1.containsKey(r0)
            r2 = 0
            if (r1 == 0) goto L3c
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.videocommon.d.c> r7 = com.mbridge.msdk.videocommon.p423d.C8520b.f24371b     // Catch: java.lang.Exception -> L2c
            java.lang.Object r7 = r7.get(r0)     // Catch: java.lang.Exception -> L2c
            com.mbridge.msdk.videocommon.d.c r7 = (com.mbridge.msdk.videocommon.p423d.C8521c) r7     // Catch: java.lang.Exception -> L2c
            boolean r0 = r4.m28757a(r7)     // Catch: java.lang.Exception -> L2d
            goto L2e
        L2c:
            r7 = r2
        L2d:
            r0 = 0
        L2e:
            if (r0 == 0) goto L3b
            com.mbridge.msdk.foundation.controller.b r0 = com.mbridge.msdk.foundation.controller.C7535b.m25216d()
            java.lang.String r0 = r0.m25241j()
            r4.m28766a(r5, r0, r6, r2)
        L3b:
            return r7
        L3c:
            com.mbridge.msdk.foundation.a.a.a r1 = com.mbridge.msdk.foundation.p332a.p333a.C7525a.m25066a()
            java.lang.String r1 = r1.m25072b(r0)
            com.mbridge.msdk.videocommon.d.c r1 = com.mbridge.msdk.videocommon.p423d.C8521c.m28774c(r1)
            boolean r3 = r4.m28757a(r1)
            if (r3 == 0) goto L61
            if (r1 != 0) goto L60
            com.mbridge.msdk.foundation.controller.b r0 = com.mbridge.msdk.foundation.controller.C7535b.m25216d()
            java.lang.String r0 = r0.m25241j()
            r4.m28766a(r5, r0, r6, r2)
            com.mbridge.msdk.videocommon.d.c r5 = m28758b(r7)
            return r5
        L60:
            return r1
        L61:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.mbridge.msdk.videocommon.d.c> r5 = com.mbridge.msdk.videocommon.p423d.C8520b.f24371b
            r5.put(r0, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.p423d.C8520b.m28763a(java.lang.String, java.lang.String, boolean):com.mbridge.msdk.videocommon.d.c");
    }

    /* renamed from: c */
    public final C8519a m28771c() {
        C8519a c8519a = new C8519a();
        HashMap hashMap = new HashMap(5);
        hashMap.put("1", 1000);
        hashMap.put("9", 1000);
        hashMap.put("8", 1000);
        HashMap hashMap2 = new HashMap(3);
        hashMap2.put("1", new C8515c("Virtual Item", 1));
        c8519a.m28739a(hashMap);
        c8519a.m28742b(hashMap2);
        c8519a.m28738a(43200L);
        c8519a.m28741b(5400L);
        c8519a.m28744c(3600L);
        c8519a.m28746d(3600L);
        c8519a.m28748e(5L);
        c8519a.m28737a(1);
        return c8519a;
    }

    /* renamed from: a */
    private final boolean m28757a(C8521c c8521c) {
        C8519a m28768b = m28768b();
        if (m28768b == null || c8521c == null) {
            return true;
        }
        return c8521c.m28836x() + m28768b.m28747e() <= System.currentTimeMillis();
    }

    /* renamed from: a */
    public final void m28765a(String str, String str2, String str3) {
        String str4 = "reward_" + str + "_" + str2;
        C7525a.m25066a().m25070a(str4, str3);
        f24371b.put(str4, C8521c.m28774c(str3));
        if (TextUtils.isEmpty(C8521c.f24379a)) {
            return;
        }
        m28761e(C8521c.f24379a, str2);
    }

    /* renamed from: b */
    public final void m28769b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m28756a().m28763a(C7535b.m25216d().m25239h(), str, false);
        String str2 = C8521c.f24379a;
        if (TextUtils.isEmpty(str2) || !TextUtils.isEmpty(C8528g.m28933a().m28939b(str2))) {
            return;
        }
        m28761e(str2, str);
    }

    /* renamed from: e */
    private void m28761e(final String str, final String str2) {
        if (TextUtils.isEmpty(str)) {
            C7701q.m26141a(C7535b.m25216d().m25238g(), str, str2, 2, "alert url is exception ,url:" + str);
            return;
        }
        C8528g.m28933a().m28938a(new HashMap(), str, new C8528g.d() { // from class: com.mbridge.msdk.videocommon.d.b.1
            @Override // com.mbridge.msdk.videocommon.download.C8528g.a
            /* renamed from: a */
            public final void mo24034a(String str3, String str4, boolean z) {
                C7701q.m26141a(C7535b.m25216d().m25238g(), str, str2, 1, "");
            }

            @Override // com.mbridge.msdk.videocommon.download.C8528g.a
            /* renamed from: a */
            public final void mo24033a(String str3, String str4) {
                C7701q.m26141a(C7535b.m25216d().m25238g(), str, str2, 2, str4);
            }
        });
    }

    /* renamed from: b */
    public final void m28770b(String str, String str2) {
        C7525a.m25066a().m25070a("reward_" + str, str2);
        f24370a = C8519a.m28735a(str2);
    }

    /* renamed from: a */
    public final void m28767a(boolean z) {
        this.f24373c = z;
    }

    /* renamed from: c */
    public static boolean m28759c(String str) {
        JSONArray optJSONArray;
        try {
            if (!TextUtils.isEmpty(str) && (optJSONArray = new JSONObject(str).optJSONArray("unitSetting")) != null) {
                String optString = optJSONArray.optJSONObject(0).optString("unitId");
                if (optJSONArray != null && optJSONArray.length() > 0) {
                    if (!TextUtils.isEmpty(optString)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* renamed from: c */
    public final C8521c m28772c(String str, String str2) {
        String str3 = "reward_" + str + "_" + str2;
        if (f24371b.containsKey(str3)) {
            return f24371b.get(str3);
        }
        return C8521c.m28774c(C7525a.m25066a().m25072b(str3));
    }

    /* renamed from: b */
    private static C8521c m28758b(boolean z) {
        C8521c c8521c = new C8521c();
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C8514b(1, 60, null));
            c8521c.m28790a((List<C8514b>) arrayList);
            c8521c.m28815m(1);
            c8521c.m28813l(1);
            c8521c.m28817n(1);
            c8521c.m28823q(1);
            c8521c.m28819o(1);
            c8521c.m28821p(1);
            c8521c.m28805h(3);
            c8521c.m28807i(80);
            c8521c.m28809j(100);
            c8521c.m28811k(0);
            c8521c.m28803g(2);
            c8521c.m28799e(-1);
            c8521c.m28837x(70);
            c8521c.m28797d(2);
            if (z) {
                c8521c.m28795c(5);
            } else {
                c8521c.m28795c(-1);
            }
            c8521c.m28792b(0);
            c8521c.m28787a(0);
            c8521c.m28801f(1);
            c8521c.m28825r(1);
            c8521c.m28829t(3);
            ArrayList<Integer> arrayList2 = new ArrayList<>();
            arrayList2.add(4);
            arrayList2.add(6);
            c8521c.m28789a(arrayList2);
            c8521c.m28831u(1);
            c8521c.m28833v(1);
            c8521c.m28835w(60);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return c8521c;
    }
}

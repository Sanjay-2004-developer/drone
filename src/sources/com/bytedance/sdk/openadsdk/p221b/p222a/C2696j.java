package com.bytedance.sdk.openadsdk.p221b.p222a;

import android.text.TextUtils;
import com.bytedance.sdk.component.p189e.p190a.p195b.InterfaceC2446b;
import com.bytedance.sdk.component.p189e.p190a.p195b.InterfaceC2449c;
import com.bytedance.sdk.component.p189e.p190a.p195b.p198c.C2450a;
import com.bytedance.sdk.component.p189e.p190a.p195b.p198c.C2451b;
import com.bytedance.sdk.component.p189e.p190a.p200d.InterfaceC2459a;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2521e;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.InterfaceC2986p;
import com.bytedance.sdk.openadsdk.core.settings.C3000k;
import com.bytedance.sdk.openadsdk.core.settings.C3004o;
import com.bytedance.sdk.openadsdk.p221b.C2686a;
import com.bytedance.sdk.openadsdk.p221b.C2727e;
import com.bytedance.sdk.openadsdk.p264j.p267c.C3098b;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: OverSeaEventUploadImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.a.j */
/* loaded from: classes2.dex */
public class C2696j implements InterfaceC2449c {

    /* renamed from: a */
    public InterfaceC2986p<C2686a> f9479a;

    /* renamed from: b */
    private final C2689c f9480b = new C2689c();

    @Override // com.bytedance.sdk.component.p189e.p190a.p195b.InterfaceC2449c
    /* renamed from: a */
    public void mo12957a(final List<InterfaceC2459a> list, final InterfaceC2446b interfaceC2446b) {
        InterfaceC2459a interfaceC2459a;
        if (list == null || list.isEmpty() || (interfaceC2459a = list.get(0)) == null) {
            return;
        }
        byte mo13083d = interfaceC2459a.mo13083d();
        final ArrayList arrayList = new ArrayList();
        if (mo13083d == 0) {
            C3162aa.m18256b(new AbstractRunnableC2513h("upload_ad_event") { // from class: com.bytedance.sdk.openadsdk.b.a.j.1
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it;
                    try {
                        it = C2696j.this.m14190d(list).entrySet().iterator();
                    } catch (Throwable th) {
                        C2528l.m13490e("OverSeaEventUploadImp", th.getMessage());
                        it = null;
                    }
                    if (it == null) {
                        InterfaceC2446b interfaceC2446b2 = interfaceC2446b;
                        if (interfaceC2446b2 != null) {
                            interfaceC2446b2.mo12935a(arrayList);
                            return;
                        }
                        return;
                    }
                    while (it.hasNext()) {
                        try {
                            C2687a.m14122a(C2687a.f9427d);
                            List<InterfaceC2459a> list2 = (List) ((Map.Entry) it.next()).getValue();
                            ArrayList arrayList2 = new ArrayList();
                            for (InterfaceC2459a interfaceC2459a2 : list2) {
                                arrayList2.add(new C2686a(interfaceC2459a2.mo13081c(), interfaceC2459a2.mo13086g()));
                            }
                            C2727e m14191a = C2696j.this.m14191a(arrayList2);
                            if (interfaceC2446b != null && m14191a != null) {
                                boolean z = m14191a.f9659d;
                                if (C2696j.this.m14188a(arrayList2, m14191a)) {
                                    z = true;
                                }
                                arrayList.add(new C2450a(new C2451b(m14191a.f9656a, m14191a.f9657b, m14191a.f9658c, z, ""), list2));
                                if (m14191a.f9657b == 200) {
                                    C2687a.m14123a(C2687a.f9427d, true);
                                } else if (z) {
                                    C2687a.m14123a(C2687a.f9427d, false);
                                }
                            }
                        } catch (Throwable th2) {
                            C2528l.m13490e("OverSeaEventUploadImp", th2.getMessage());
                        }
                    }
                    InterfaceC2446b interfaceC2446b3 = interfaceC2446b;
                    if (interfaceC2446b3 != null) {
                        interfaceC2446b3.mo12935a(arrayList);
                    }
                }
            }, 10);
            return;
        }
        if (mo13083d == 1) {
            final ArrayList arrayList2 = new ArrayList();
            for (InterfaceC2459a interfaceC2459a2 : list) {
                arrayList2.add(new C3098b.a(interfaceC2459a2.mo13081c(), interfaceC2459a2.mo13086g()));
            }
            C2687a.m14122a(C2687a.f9428e);
            if (arrayList2.size() > 0) {
                C3162aa.m18256b(new AbstractRunnableC2513h("upload_stats_event") { // from class: com.bytedance.sdk.openadsdk.b.a.j.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C2727e m14192b = C2696j.this.m14192b(arrayList2);
                        if (interfaceC2446b == null || m14192b == null) {
                            return;
                        }
                        arrayList.add(new C2450a(new C2451b(m14192b.f9656a, m14192b.f9657b, m14192b.f9658c, m14192b.f9659d, ""), list));
                        interfaceC2446b.mo12935a(arrayList);
                        if (m14192b.f9657b == 200) {
                            C2687a.m14123a(C2687a.f9428e, true);
                        } else if (m14192b.f9659d) {
                            C2687a.m14123a(C2687a.f9428e, false);
                        }
                    }
                }, 5);
            }
        }
    }

    /* renamed from: c */
    private boolean m14189c(List<C2686a> list) {
        JSONObject mo14118c;
        if (list == null || list.size() == 0 || (mo14118c = list.get(0).mo14118c()) == null) {
            return true;
        }
        return TextUtils.isEmpty(mo14118c.optString("app_log_url"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m14188a(List<C2686a> list, C2727e c2727e) {
        return !m14189c(list) && c2727e.f9657b >= 400 && c2727e.f9657b < 500;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public HashMap<String, List<InterfaceC2459a>> m14190d(List<InterfaceC2459a> list) {
        HashMap<String, List<InterfaceC2459a>> hashMap = new HashMap<>();
        new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            InterfaceC2459a interfaceC2459a = list.get(i2);
            JSONObject mo13086g = interfaceC2459a.mo13086g();
            if (mo13086g != null) {
                String optString = mo13086g.optString("app_log_url");
                List<InterfaceC2459a> list2 = hashMap.get(optString);
                if (list2 == null) {
                    list2 = new ArrayList<>();
                    hashMap.put(optString, list2);
                }
                list2.add(interfaceC2459a);
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public C2727e m14191a(List<C2686a> list) {
        if (this.f9479a == null) {
            this.f9479a = C2985o.m16726c();
        }
        if (this.f9479a == null) {
            return null;
        }
        int mo16872af = C3004o.m16961aj().mo16872af();
        if (3 == mo16872af) {
            return this.f9479a.mo16733a(this.f9480b.m14165a(this.f9480b.m14163a(list, false), System.currentTimeMillis(), this.f9480b.m14164a(), true), this.f9480b.m14162a(list), true);
        }
        if (2 == mo16872af) {
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject m14164a = this.f9480b.m14164a();
            this.f9479a.mo16733a(this.f9480b.m14165a(this.f9480b.m14163a(list, true), currentTimeMillis, m14164a, true), this.f9480b.m14162a(list), true);
            return this.f9479a.mo16733a(this.f9480b.m14165a(this.f9480b.m14166b(list), currentTimeMillis, m14164a, false), this.f9480b.m14162a(list), false);
        }
        return this.f9479a.mo16733a(this.f9480b.m14165a(list, System.currentTimeMillis(), this.f9480b.m14164a(), false), this.f9480b.m14162a(list), false);
    }

    /* renamed from: b */
    public C2727e m14192b(List<C3098b.a> list) {
        if (this.f9479a == null) {
            this.f9479a = C2985o.m16726c();
        }
        if (list == null || list.size() == 0 || !C3000k.m16932a()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator<C3098b.a> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().f12644b);
            }
            jSONObject.put("stats_list", jSONArray);
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject.put("ts", currentTimeMillis);
            jSONObject.put("req_sign", C2521e.m13443a(String.valueOf(currentTimeMillis).concat("stats_list")));
        } catch (Exception unused) {
        }
        return this.f9479a.mo16732a(jSONObject);
    }
}

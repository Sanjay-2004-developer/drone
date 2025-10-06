package com.bytedance.sdk.openadsdk.b.a;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.p;
import com.bytedance.sdk.openadsdk.j.c.b;
import com.bytedance.sdk.openadsdk.utils.aa;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: OverSeaEventUploadImpl.java */
/* loaded from: classes2.dex */
public class j implements com.bytedance.sdk.component.e.a.b.c {

    /* renamed from: a, reason: collision with root package name */
    public p<com.bytedance.sdk.openadsdk.b.a> f4654a;

    /* renamed from: b, reason: collision with root package name */
    private final c f4655b = new c();

    @Override // com.bytedance.sdk.component.e.a.b.c
    public void a(final List<com.bytedance.sdk.component.e.a.d.a> list, final com.bytedance.sdk.component.e.a.b.b bVar) {
        com.bytedance.sdk.component.e.a.d.a aVar;
        if (list == null || list.isEmpty() || (aVar = list.get(0)) == null) {
            return;
        }
        byte d2 = aVar.d();
        final ArrayList arrayList = new ArrayList();
        if (d2 == 0) {
            aa.b(new com.bytedance.sdk.component.g.h("upload_ad_event") { // from class: com.bytedance.sdk.openadsdk.b.a.j.1
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it;
                    try {
                        it = j.this.d(list).entrySet().iterator();
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.l.e("OverSeaEventUploadImp", th.getMessage());
                        it = null;
                    }
                    if (it == null) {
                        com.bytedance.sdk.component.e.a.b.b bVar2 = bVar;
                        if (bVar2 != null) {
                            bVar2.a(arrayList);
                            return;
                        }
                        return;
                    }
                    while (it.hasNext()) {
                        try {
                            a.a(a.f4602d);
                            List<com.bytedance.sdk.component.e.a.d.a> list2 = (List) ((Map.Entry) it.next()).getValue();
                            ArrayList arrayList2 = new ArrayList();
                            for (com.bytedance.sdk.component.e.a.d.a aVar2 : list2) {
                                arrayList2.add(new com.bytedance.sdk.openadsdk.b.a(aVar2.c(), aVar2.g()));
                            }
                            com.bytedance.sdk.openadsdk.b.e a2 = j.this.a(arrayList2);
                            if (bVar != null && a2 != null) {
                                boolean z = a2.f4834d;
                                if (j.this.a(arrayList2, a2)) {
                                    z = true;
                                }
                                arrayList.add(new com.bytedance.sdk.component.e.a.b.c.a(new com.bytedance.sdk.component.e.a.b.c.b(a2.f4831a, a2.f4832b, a2.f4833c, z, ""), list2));
                                if (a2.f4832b == 200) {
                                    a.a(a.f4602d, true);
                                } else if (z) {
                                    a.a(a.f4602d, false);
                                }
                            }
                        } catch (Throwable th2) {
                            com.bytedance.sdk.component.utils.l.e("OverSeaEventUploadImp", th2.getMessage());
                        }
                    }
                    com.bytedance.sdk.component.e.a.b.b bVar3 = bVar;
                    if (bVar3 != null) {
                        bVar3.a(arrayList);
                    }
                }
            }, 10);
            return;
        }
        if (d2 == 1) {
            final ArrayList arrayList2 = new ArrayList();
            for (com.bytedance.sdk.component.e.a.d.a aVar2 : list) {
                arrayList2.add(new b.a(aVar2.c(), aVar2.g()));
            }
            a.a(a.f4603e);
            if (arrayList2.size() > 0) {
                aa.b(new com.bytedance.sdk.component.g.h("upload_stats_event") { // from class: com.bytedance.sdk.openadsdk.b.a.j.2
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.openadsdk.b.e b2 = j.this.b(arrayList2);
                        if (bVar == null || b2 == null) {
                            return;
                        }
                        arrayList.add(new com.bytedance.sdk.component.e.a.b.c.a(new com.bytedance.sdk.component.e.a.b.c.b(b2.f4831a, b2.f4832b, b2.f4833c, b2.f4834d, ""), list));
                        bVar.a(arrayList);
                        if (b2.f4832b == 200) {
                            a.a(a.f4603e, true);
                        } else if (b2.f4834d) {
                            a.a(a.f4603e, false);
                        }
                    }
                }, 5);
            }
        }
    }

    private boolean c(List<com.bytedance.sdk.openadsdk.b.a> list) {
        JSONObject c2;
        if (list == null || list.size() == 0 || (c2 = list.get(0).c()) == null) {
            return true;
        }
        return TextUtils.isEmpty(c2.optString("app_log_url"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(List<com.bytedance.sdk.openadsdk.b.a> list, com.bytedance.sdk.openadsdk.b.e eVar) {
        return !c(list) && eVar.f4832b >= 400 && eVar.f4832b < 500;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, List<com.bytedance.sdk.component.e.a.d.a>> d(List<com.bytedance.sdk.component.e.a.d.a> list) {
        HashMap<String, List<com.bytedance.sdk.component.e.a.d.a>> hashMap = new HashMap<>();
        new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            com.bytedance.sdk.component.e.a.d.a aVar = list.get(i2);
            JSONObject g2 = aVar.g();
            if (g2 != null) {
                String optString = g2.optString("app_log_url");
                List<com.bytedance.sdk.component.e.a.d.a> list2 = hashMap.get(optString);
                if (list2 == null) {
                    list2 = new ArrayList<>();
                    hashMap.put(optString, list2);
                }
                list2.add(aVar);
            }
        }
        return hashMap;
    }

    public com.bytedance.sdk.openadsdk.b.e a(List<com.bytedance.sdk.openadsdk.b.a> list) {
        if (this.f4654a == null) {
            this.f4654a = o.c();
        }
        if (this.f4654a == null) {
            return null;
        }
        int af = com.bytedance.sdk.openadsdk.core.settings.o.aj().af();
        if (3 == af) {
            return this.f4654a.a(this.f4655b.a(this.f4655b.a(list, false), System.currentTimeMillis(), this.f4655b.a(), true), this.f4655b.a(list), true);
        }
        if (2 == af) {
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject a2 = this.f4655b.a();
            this.f4654a.a(this.f4655b.a(this.f4655b.a(list, true), currentTimeMillis, a2, true), this.f4655b.a(list), true);
            return this.f4654a.a(this.f4655b.a(this.f4655b.b(list), currentTimeMillis, a2, false), this.f4655b.a(list), false);
        }
        return this.f4654a.a(this.f4655b.a(list, System.currentTimeMillis(), this.f4655b.a(), false), this.f4655b.a(list), false);
    }

    public com.bytedance.sdk.openadsdk.b.e b(List<b.a> list) {
        if (this.f4654a == null) {
            this.f4654a = o.c();
        }
        if (list == null || list.size() == 0 || !com.bytedance.sdk.openadsdk.core.settings.k.a()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator<b.a> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().f7365b);
            }
            jSONObject.put("stats_list", jSONArray);
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject.put("ts", currentTimeMillis);
            jSONObject.put("req_sign", com.bytedance.sdk.component.utils.e.a(String.valueOf(currentTimeMillis).concat("stats_list")));
        } catch (Exception unused) {
        }
        return this.f4654a.a(jSONObject);
    }
}

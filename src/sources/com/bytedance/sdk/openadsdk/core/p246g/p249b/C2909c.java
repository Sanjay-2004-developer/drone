package com.bytedance.sdk.openadsdk.core.p246g.p249b;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.applovin.sdk.AppLovinEventTypes;
import com.bytedance.sdk.component.p206f.C2483b;
import com.bytedance.sdk.component.p206f.p207a.AbstractC2482a;
import com.bytedance.sdk.component.p206f.p208b.AbstractC2486c;
import com.bytedance.sdk.component.p206f.p208b.C2485b;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2538v;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.p246g.p247a.EnumC2899a;
import com.bytedance.sdk.openadsdk.core.p246g.p249b.C2907a;
import com.bytedance.sdk.openadsdk.core.p246g.p249b.C2908b;
import com.bytedance.sdk.openadsdk.core.p246g.p250c.C2913c;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: VastTracker.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.g.b.c */
/* loaded from: classes2.dex */
public class C2909c {

    /* renamed from: e */
    private static final Map<String, b> f11033e = new ConcurrentHashMap();

    /* renamed from: f */
    private static final AtomicBoolean f11034f = new AtomicBoolean(false);

    /* renamed from: a */
    private final String f11035a;

    /* renamed from: b */
    private c f11036b;

    /* renamed from: c */
    private boolean f11037c;

    /* renamed from: d */
    private boolean f11038d;

    /* compiled from: VastTracker.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.g.b.c$c */
    enum c {
        TRACKING_URL,
        QUARTILE_EVENT
    }

    static {
        C2538v.m13553a(new C2538v.a() { // from class: com.bytedance.sdk.openadsdk.core.g.b.c.1
            @Override // com.bytedance.sdk.component.utils.C2538v.a
            /* renamed from: a */
            public void mo13560a(Context context, Intent intent, boolean z, int i2) {
                if (i2 == 0 || C2909c.f11033e.size() <= 0) {
                    return;
                }
                C2909c.m15760b();
            }
        }, C2985o.m16723a());
    }

    protected C2909c(String str, c cVar, Boolean bool) {
        this.f11035a = str;
        this.f11036b = cVar;
        this.f11037c = bool.booleanValue();
    }

    /* renamed from: c */
    public String m15766c() {
        return this.f11035a;
    }

    /* renamed from: d */
    public boolean m15767d() {
        return this.f11037c;
    }

    /* renamed from: h_ */
    public void mo15749h_() {
        this.f11038d = true;
    }

    /* compiled from: VastTracker.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.g.b.c$a */
    public static class a {

        /* renamed from: a */
        private final String f11048a;

        /* renamed from: b */
        private c f11049b = c.TRACKING_URL;

        /* renamed from: c */
        private boolean f11050c = false;

        public a(String str) {
            this.f11048a = str;
        }

        /* renamed from: a */
        public a m15769a(boolean z) {
            this.f11050c = z;
            return this;
        }

        /* renamed from: a */
        public C2909c m15770a() {
            return new C2909c(this.f11048a, this.f11049b, Boolean.valueOf(this.f11050c));
        }
    }

    /* renamed from: e */
    public boolean m15768e() {
        return this.f11038d;
    }

    /* renamed from: a */
    public static List<String> m15751a(List<C2909c> list, EnumC2899a enumC2899a, long j2, String str) {
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (C2909c c2909c : list) {
            if (c2909c != null && (!c2909c.m15768e() || c2909c.m15767d())) {
                arrayList.add(c2909c.m15766c());
                c2909c.mo15749h_();
            }
        }
        return new C2913c(arrayList).m15787a(enumC2899a).m15786a(j2).m15788a(str).m15789a();
    }

    /* renamed from: a */
    public static void m15756a(List<C2909c> list, EnumC2899a enumC2899a, long j2, String str, b bVar) {
        m15757a(m15751a(list, enumC2899a, j2, str), bVar);
    }

    /* renamed from: b */
    public static void m15761b(List<C2909c> list, EnumC2899a enumC2899a, long j2, String str) {
        m15756a(list, enumC2899a, j2, str, null);
    }

    /* renamed from: a */
    public static void m15757a(List<String> list, b bVar) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            String str = list.get(i2);
            if (!TextUtils.isEmpty(str)) {
                m15755a(str, bVar, false);
            }
        }
    }

    /* renamed from: a */
    private static void m15755a(final String str, final b bVar, final boolean z) {
        C2485b m13207c = C3105c.m17819a().m17824b().m13207c();
        if (m13207c == null) {
            return;
        }
        m13207c.m13246a(true);
        m13207c.m13248a(str);
        m13207c.m13244a(new AbstractC2482a() { // from class: com.bytedance.sdk.openadsdk.core.g.b.c.2
            @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
            /* renamed from: a */
            public void mo13211a(AbstractC2486c abstractC2486c, C2483b c2483b) {
                String str2;
                boolean z2;
                b bVar2 = b.this;
                if (bVar2 == null || bVar2.f11052b == null) {
                    return;
                }
                String str3 = null;
                if (c2483b == null || !c2483b.m13229f()) {
                    if (c2483b != null) {
                        str3 = c2483b.m13221a() + ":" + c2483b.m13225b();
                        if (!z && (c2483b.m13221a() <= 300 || c2483b.m13221a() >= 400)) {
                            C2909c.f11033e.put(str, b.this);
                        }
                    }
                    str2 = str3;
                    z2 = false;
                } else {
                    str2 = null;
                    z2 = true;
                }
                C2909c.m15762b(z2, str2, C3164ac.m18296c(b.this.f11052b.mo16293aS()), b.this, str, z);
                if (c2483b == null || c2483b.m13221a() != 200 || C2909c.f11033e.size() <= 0) {
                    return;
                }
                C2909c.m15760b();
            }

            @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
            /* renamed from: a */
            public void mo13212a(AbstractC2486c abstractC2486c, IOException iOException) {
                b bVar2 = b.this;
                if (bVar2 != null && bVar2.f11052b != null) {
                    C2909c.m15762b(false, iOException != null ? iOException.getMessage() : null, C3164ac.m18296c(b.this.f11052b.mo16293aS()), b.this, str, z);
                }
                if (z || b.this == null) {
                    return;
                }
                C2909c.f11033e.put(str, b.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m15760b() {
        if (f11034f.compareAndSet(false, true)) {
            Map<String, b> map = f11033e;
            HashSet<Map.Entry> hashSet = new HashSet(map.entrySet());
            map.clear();
            for (Map.Entry entry : hashSet) {
                if (entry != null) {
                    m15755a((String) entry.getKey(), (b) entry.getValue(), true);
                }
            }
            f11034f.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m15762b(final boolean z, final String str, final String str2, final b bVar, final String str3, final boolean z2) {
        C2703c.m14204a(new AbstractRunnableC2513h("dsp_track_link_result") { // from class: com.bytedance.sdk.openadsdk.core.g.b.c.3
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("type", bVar.f11051a);
                    jSONObject.put("success", z);
                    if (!TextUtils.isEmpty(str)) {
                        jSONObject.put("description", str);
                    }
                    jSONObject.put("url", str3);
                    if (bVar.f11053c >= 0.0f) {
                        jSONObject.put(NotificationCompat.CATEGORY_PROGRESS, Math.round(bVar.f11053c * 100.0f) / 100.0d);
                    }
                    if (z2) {
                        jSONObject.put("retry", true);
                    }
                } catch (Throwable unused) {
                }
                C2703c.m14240b(bVar.f11052b, str2, "dsp_track_link_result", jSONObject);
            }
        });
    }

    /* renamed from: a */
    public static JSONArray m15754a(List<C2909c> list) {
        JSONArray jSONArray = new JSONArray();
        for (int i2 = 0; i2 < list.size(); i2++) {
            jSONArray.put(list.get(i2).m15766c());
        }
        return jSONArray;
    }

    /* renamed from: a */
    public static List<C2909c> m15752a(JSONArray jSONArray) {
        return m15753a(jSONArray, false);
    }

    /* renamed from: a */
    public static List<C2909c> m15753a(JSONArray jSONArray, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String optString = jSONArray.optString(i2);
                if (!TextUtils.isEmpty(optString)) {
                    arrayList.add(new a(optString).m15769a(z).m15770a());
                }
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static List<C2908b> m15759b(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                if (optJSONObject != null) {
                    arrayList.add(new C2908b.a(optJSONObject.optString(AppLovinEventTypes.USER_VIEWED_CONTENT), (float) optJSONObject.optDouble("trackingFraction", 0.0d)).m15750a());
                }
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public static List<C2907a> m15763c(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                if (optJSONObject != null) {
                    arrayList.add(new C2907a.a(optJSONObject.optString(AppLovinEventTypes.USER_VIEWED_CONTENT), optJSONObject.optLong("trackingMilliseconds", 0L)).m15745a());
                }
            }
        }
        return arrayList;
    }

    /* compiled from: VastTracker.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.g.b.c$b */
    public static class b {

        /* renamed from: a */
        String f11051a;

        /* renamed from: b */
        AbstractC2944q f11052b;

        /* renamed from: c */
        float f11053c;

        public b(String str, AbstractC2944q abstractC2944q) {
            this(str, abstractC2944q, -1.0f);
        }

        public b(String str, AbstractC2944q abstractC2944q, float f2) {
            this.f11051a = str;
            this.f11052b = abstractC2944q;
            this.f11053c = f2;
        }
    }
}

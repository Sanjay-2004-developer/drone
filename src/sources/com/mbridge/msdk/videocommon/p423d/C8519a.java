package com.mbridge.msdk.videocommon.p423d;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.videocommon.p421b.C8515c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: RewardSetting.java */
/* renamed from: com.mbridge.msdk.videocommon.d.a */
/* loaded from: classes4.dex */
public class C8519a {

    /* renamed from: a */
    private Map<String, Integer> f24358a;

    /* renamed from: b */
    private Map<String, C8515c> f24359b;

    /* renamed from: c */
    private long f24360c;

    /* renamed from: d */
    private long f24361d;

    /* renamed from: e */
    private long f24362e;

    /* renamed from: f */
    private long f24363f;

    /* renamed from: g */
    private long f24364g;

    /* renamed from: h */
    private long f24365h;

    /* renamed from: i */
    private String f24366i;

    /* renamed from: j */
    private int f24367j = 0;

    /* renamed from: k */
    private String f24368k = "";

    /* renamed from: l */
    private String f24369l = "";

    /* renamed from: a */
    public final String m28736a() {
        return this.f24368k;
    }

    /* renamed from: b */
    public final String m28740b() {
        return this.f24366i;
    }

    /* renamed from: c */
    public final String m28743c() {
        return this.f24369l;
    }

    /* renamed from: d */
    public final long m28745d() {
        return this.f24360c * 1000;
    }

    /* renamed from: a */
    public final void m28738a(long j2) {
        this.f24360c = j2;
    }

    /* renamed from: e */
    public final long m28747e() {
        return this.f24361d * 1000;
    }

    /* renamed from: b */
    public final void m28741b(long j2) {
        this.f24361d = j2;
    }

    /* renamed from: f */
    public final long m28749f() {
        return this.f24362e * 1000;
    }

    /* renamed from: c */
    public final void m28744c(long j2) {
        this.f24362e = j2;
    }

    /* renamed from: g */
    public final long m28750g() {
        return this.f24363f;
    }

    /* renamed from: d */
    public final void m28746d(long j2) {
        this.f24363f = j2;
    }

    /* renamed from: h */
    public final long m28751h() {
        return this.f24364g;
    }

    /* renamed from: e */
    public final void m28748e(long j2) {
        this.f24364g = j2;
    }

    /* renamed from: a */
    public final void m28737a(int i2) {
        this.f24367j = i2;
    }

    /* renamed from: i */
    public final long m28752i() {
        return this.f24365h;
    }

    /* renamed from: j */
    public final Map<String, Integer> m28753j() {
        if (this.f24358a == null) {
            HashMap hashMap = new HashMap();
            this.f24358a = hashMap;
            hashMap.put("1", 1000);
            this.f24358a.put("9", 1000);
            this.f24358a.put("8", 1000);
        }
        return this.f24358a;
    }

    /* renamed from: a */
    public final void m28739a(Map<String, Integer> map) {
        this.f24358a = map;
    }

    /* renamed from: k */
    public final Map<String, C8515c> m28754k() {
        return this.f24359b;
    }

    /* renamed from: b */
    public final void m28742b(Map<String, C8515c> map) {
        this.f24359b = map;
    }

    /* renamed from: a */
    public static C8519a m28735a(String str) {
        C8519a c8519a;
        C8519a c8519a2 = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                c8519a = new C8519a();
            } catch (Exception e2) {
                e = e2;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject optJSONObject = jSONObject.optJSONObject("caplist");
                c8519a.f24366i = jSONObject.optString("ab_id", "");
                c8519a.f24369l = jSONObject.optString("rid", "");
                if (optJSONObject != null && optJSONObject.length() > 0) {
                    HashMap hashMap = new HashMap();
                    Iterator<String> keys = optJSONObject.keys();
                    while (keys != null && keys.hasNext()) {
                        String next = keys.next();
                        int intValue = Integer.valueOf(optJSONObject.optInt(next, 1000)).intValue();
                        if (!TextUtils.isEmpty(next)) {
                            if (!TextUtils.isEmpty(next) && intValue == 0) {
                                hashMap.put(next, 1000);
                            } else {
                                hashMap.put(next, Integer.valueOf(intValue));
                            }
                        }
                    }
                    c8519a.f24358a = hashMap;
                }
                c8519a.f24359b = C8515c.m28724a(jSONObject.optJSONArray("reward"));
                c8519a.f24360c = jSONObject.optLong("getpf", 43200L);
                c8519a.f24361d = jSONObject.optLong("ruct", 5400L);
                c8519a.f24362e = jSONObject.optLong(CampaignEx.JSON_KEY_PLCT, 3600L);
                c8519a.f24363f = jSONObject.optLong("dlct", 3600L);
                c8519a.f24364g = jSONObject.optLong("vcct", 5L);
                c8519a.f24365h = jSONObject.optLong("current_time");
                c8519a.f24368k = jSONObject.optString("vtag", "");
                return c8519a;
            } catch (Exception e3) {
                e = e3;
                c8519a2 = c8519a;
                e.printStackTrace();
                return c8519a2;
            }
        }
        return c8519a2;
    }

    /* renamed from: l */
    public final JSONObject m28755l() {
        JSONObject jSONObject = new JSONObject();
        try {
            Map<String, Integer> map = this.f24358a;
            if (map != null && map.size() > 0) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    for (Map.Entry<String, Integer> entry : this.f24358a.entrySet()) {
                        jSONObject2.put(entry.getKey(), entry.getValue().intValue());
                    }
                    jSONObject.put("caplist", jSONObject2);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            Map<String, C8515c> map2 = this.f24359b;
            if (map2 != null && map2.size() > 0) {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (Map.Entry<String, C8515c> entry2 : this.f24359b.entrySet()) {
                        JSONObject jSONObject3 = new JSONObject();
                        String key = entry2.getKey();
                        C8515c value = entry2.getValue();
                        if (value != null) {
                            jSONObject3.put("name", value.m28727a());
                            jSONObject3.put("amount", value.m28730b());
                            jSONObject3.put("id", key);
                        }
                        jSONArray.put(jSONObject3);
                    }
                    jSONObject.put("reward", jSONArray);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
            jSONObject.put("getpf", this.f24360c);
            jSONObject.put("ruct", this.f24361d);
            jSONObject.put(CampaignEx.JSON_KEY_PLCT, this.f24362e);
            jSONObject.put("dlct", this.f24363f);
            jSONObject.put("vcct", this.f24364g);
            jSONObject.put("current_time", this.f24365h);
            jSONObject.put("vtag", this.f24368k);
            jSONObject.put("isDefault", this.f24367j);
            return jSONObject;
        } catch (Exception e4) {
            e4.printStackTrace();
            return jSONObject;
        }
    }
}

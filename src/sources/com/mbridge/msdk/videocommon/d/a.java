package com.mbridge.msdk.videocommon.d;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: RewardSetting.java */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private Map<String, Integer> f16852a;

    /* renamed from: b, reason: collision with root package name */
    private Map<String, com.mbridge.msdk.videocommon.b.c> f16853b;

    /* renamed from: c, reason: collision with root package name */
    private long f16854c;

    /* renamed from: d, reason: collision with root package name */
    private long f16855d;

    /* renamed from: e, reason: collision with root package name */
    private long f16856e;

    /* renamed from: f, reason: collision with root package name */
    private long f16857f;

    /* renamed from: g, reason: collision with root package name */
    private long f16858g;

    /* renamed from: h, reason: collision with root package name */
    private long f16859h;

    /* renamed from: i, reason: collision with root package name */
    private String f16860i;

    /* renamed from: j, reason: collision with root package name */
    private int f16861j = 0;

    /* renamed from: k, reason: collision with root package name */
    private String f16862k = "";

    /* renamed from: l, reason: collision with root package name */
    private String f16863l = "";

    public final String a() {
        return this.f16862k;
    }

    public final String b() {
        return this.f16860i;
    }

    public final String c() {
        return this.f16863l;
    }

    public final long d() {
        return this.f16854c * 1000;
    }

    public final void a(long j2) {
        this.f16854c = j2;
    }

    public final long e() {
        return this.f16855d * 1000;
    }

    public final void b(long j2) {
        this.f16855d = j2;
    }

    public final long f() {
        return this.f16856e * 1000;
    }

    public final void c(long j2) {
        this.f16856e = j2;
    }

    public final long g() {
        return this.f16857f;
    }

    public final void d(long j2) {
        this.f16857f = j2;
    }

    public final long h() {
        return this.f16858g;
    }

    public final void e(long j2) {
        this.f16858g = j2;
    }

    public final void a(int i2) {
        this.f16861j = i2;
    }

    public final long i() {
        return this.f16859h;
    }

    public final Map<String, Integer> j() {
        if (this.f16852a == null) {
            HashMap hashMap = new HashMap();
            this.f16852a = hashMap;
            hashMap.put("1", 1000);
            this.f16852a.put("9", 1000);
            this.f16852a.put("8", 1000);
        }
        return this.f16852a;
    }

    public final void a(Map<String, Integer> map) {
        this.f16852a = map;
    }

    public final Map<String, com.mbridge.msdk.videocommon.b.c> k() {
        return this.f16853b;
    }

    public final void b(Map<String, com.mbridge.msdk.videocommon.b.c> map) {
        this.f16853b = map;
    }

    public static a a(String str) {
        a aVar;
        a aVar2 = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                aVar = new a();
            } catch (Exception e2) {
                e = e2;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject optJSONObject = jSONObject.optJSONObject("caplist");
                aVar.f16860i = jSONObject.optString("ab_id", "");
                aVar.f16863l = jSONObject.optString("rid", "");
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
                    aVar.f16852a = hashMap;
                }
                aVar.f16853b = com.mbridge.msdk.videocommon.b.c.a(jSONObject.optJSONArray("reward"));
                aVar.f16854c = jSONObject.optLong("getpf", 43200L);
                aVar.f16855d = jSONObject.optLong("ruct", 5400L);
                aVar.f16856e = jSONObject.optLong(CampaignEx.JSON_KEY_PLCT, 3600L);
                aVar.f16857f = jSONObject.optLong("dlct", 3600L);
                aVar.f16858g = jSONObject.optLong("vcct", 5L);
                aVar.f16859h = jSONObject.optLong("current_time");
                aVar.f16862k = jSONObject.optString("vtag", "");
                return aVar;
            } catch (Exception e3) {
                e = e3;
                aVar2 = aVar;
                e.printStackTrace();
                return aVar2;
            }
        }
        return aVar2;
    }

    public final JSONObject l() {
        JSONObject jSONObject = new JSONObject();
        try {
            Map<String, Integer> map = this.f16852a;
            if (map != null && map.size() > 0) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    for (Map.Entry<String, Integer> entry : this.f16852a.entrySet()) {
                        jSONObject2.put(entry.getKey(), entry.getValue().intValue());
                    }
                    jSONObject.put("caplist", jSONObject2);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            Map<String, com.mbridge.msdk.videocommon.b.c> map2 = this.f16853b;
            if (map2 != null && map2.size() > 0) {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (Map.Entry<String, com.mbridge.msdk.videocommon.b.c> entry2 : this.f16853b.entrySet()) {
                        JSONObject jSONObject3 = new JSONObject();
                        String key = entry2.getKey();
                        com.mbridge.msdk.videocommon.b.c value = entry2.getValue();
                        if (value != null) {
                            jSONObject3.put("name", value.a());
                            jSONObject3.put("amount", value.b());
                            jSONObject3.put("id", key);
                        }
                        jSONArray.put(jSONObject3);
                    }
                    jSONObject.put("reward", jSONArray);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
            jSONObject.put("getpf", this.f16854c);
            jSONObject.put("ruct", this.f16855d);
            jSONObject.put(CampaignEx.JSON_KEY_PLCT, this.f16856e);
            jSONObject.put("dlct", this.f16857f);
            jSONObject.put("vcct", this.f16858g);
            jSONObject.put("current_time", this.f16859h);
            jSONObject.put("vtag", this.f16862k);
            jSONObject.put("isDefault", this.f16861j);
            return jSONObject;
        } catch (Exception e4) {
            e4.printStackTrace();
            return jSONObject;
        }
    }
}

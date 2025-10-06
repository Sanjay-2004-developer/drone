package com.bytedance.sdk.component.p206f.p209c;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.p206f.p210d.C2497c;
import com.bytedance.sdk.component.p206f.p210d.C2498d;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: TNCConfigHandler.java */
/* renamed from: com.bytedance.sdk.component.f.c.d */
/* loaded from: classes2.dex */
public class C2491d {

    /* renamed from: d */
    private static final Object f8606d = new Object();

    /* renamed from: a */
    private Context f8607a;

    /* renamed from: b */
    private C2490c f8608b = new C2490c();

    /* renamed from: c */
    private boolean f8609c;

    /* renamed from: e */
    private int f8610e;

    public C2491d(Context context, boolean z, int i2) {
        this.f8607a = context;
        this.f8609c = z;
        this.f8610e = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0125 A[Catch: all -> 0x015b, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x015b, blocks: (B:8:0x001d, B:11:0x0028, B:15:0x0042, B:16:0x0048, B:18:0x004e, B:20:0x006a, B:22:0x0073, B:25:0x0076, B:27:0x007c, B:28:0x0085, B:30:0x008b, B:31:0x0095, B:33:0x009b, B:36:0x00aa, B:39:0x00b4, B:40:0x00d0, B:43:0x00e9, B:55:0x0125, B:68:0x00e5, B:70:0x00be, B:72:0x00cb), top: B:7:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e5 A[Catch: all -> 0x015b, TryCatch #5 {all -> 0x015b, blocks: (B:8:0x001d, B:11:0x0028, B:15:0x0042, B:16:0x0048, B:18:0x004e, B:20:0x006a, B:22:0x0073, B:25:0x0076, B:27:0x007c, B:28:0x0085, B:30:0x008b, B:31:0x0095, B:33:0x009b, B:36:0x00aa, B:39:0x00b4, B:40:0x00d0, B:43:0x00e9, B:55:0x0125, B:68:0x00e5, B:70:0x00be, B:72:0x00cb), top: B:7:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00be A[Catch: all -> 0x015b, TryCatch #5 {all -> 0x015b, blocks: (B:8:0x001d, B:11:0x0028, B:15:0x0042, B:16:0x0048, B:18:0x004e, B:20:0x006a, B:22:0x0073, B:25:0x0076, B:27:0x007c, B:28:0x0085, B:30:0x008b, B:31:0x0095, B:33:0x009b, B:36:0x00aa, B:39:0x00b4, B:40:0x00d0, B:43:0x00e9, B:55:0x0125, B:68:0x00e5, B:70:0x00be, B:72:0x00cb), top: B:7:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c9  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m13304a(org.json.JSONObject r10) {
        /*
            Method dump skipped, instructions count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.p206f.p209c.C2491d.m13304a(org.json.JSONObject):void");
    }

    /* renamed from: a */
    public void m13303a() {
        if (this.f8609c) {
            String string = this.f8607a.getSharedPreferences(C2494g.m13334a().m13336a(this.f8610e).m13319a(), 0).getString("tnc_config_str", null);
            if (TextUtils.isEmpty(string)) {
                C2497c.m13342b("TNCConfigHandler", "loadLocalConfig: no existed");
                return;
            }
            try {
                C2490c m13302b = m13302b(new JSONObject(string));
                if (m13302b != null) {
                    this.f8608b = m13302b;
                }
                StringBuilder sb = new StringBuilder("loadLocalConfig: ");
                sb.append(m13302b == null ? "null" : m13302b.toString());
                C2497c.m13342b("TNCConfigHandler", sb.toString());
            } catch (Throwable th) {
                th.printStackTrace();
                C2497c.m13342b("TNCConfigHandler", "loadLocalConfig: except: " + th.getMessage());
            }
        }
    }

    /* renamed from: b */
    public void m13305b() {
        try {
            String m13345a = C2498d.m13345a(this.f8607a, 1, this.f8610e);
            if (TextUtils.isEmpty(m13345a)) {
                C2497c.m13342b("TNCConfigHandler", "loadLocalConfigForOtherProcess, data empty");
                return;
            }
            C2490c m13302b = m13302b(new JSONObject(m13345a));
            StringBuilder sb = new StringBuilder("loadLocalConfigForOtherProcess, config: ");
            sb.append(m13302b == null ? "null" : m13302b.toString());
            C2497c.m13342b("TNCConfigHandler", sb.toString());
            if (m13302b != null) {
                this.f8608b = m13302b;
            }
        } catch (Throwable th) {
            C2497c.m13342b("TNCConfigHandler", "loadLocalConfigForOtherProcess, except: " + th.getMessage());
        }
    }

    /* renamed from: c */
    public C2490c m13306c() {
        return this.f8608b;
    }

    /* renamed from: b */
    private C2490c m13302b(JSONObject jSONObject) {
        try {
            C2490c c2490c = new C2490c();
            if (jSONObject.has("local_enable")) {
                c2490c.f8591a = jSONObject.getInt("local_enable") != 0;
            }
            if (jSONObject.has("probe_enable")) {
                c2490c.f8592b = jSONObject.getInt("probe_enable") != 0;
            }
            if (jSONObject.has("local_host_filter")) {
                JSONArray jSONArray = jSONObject.getJSONArray("local_host_filter");
                HashMap hashMap = new HashMap();
                if (jSONArray.length() > 0) {
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        String string = jSONArray.getString(i2);
                        if (!TextUtils.isEmpty(string)) {
                            hashMap.put(string, 0);
                        }
                    }
                }
                c2490c.f8593c = hashMap;
            } else {
                c2490c.f8593c = null;
            }
            if (jSONObject.has("host_replace_map")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("host_replace_map");
                HashMap hashMap2 = new HashMap();
                if (jSONObject2.length() > 0) {
                    Iterator<String> keys = jSONObject2.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        String string2 = jSONObject2.getString(next);
                        if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string2)) {
                            hashMap2.put(next, string2);
                        }
                    }
                }
                c2490c.f8594d = hashMap2;
            } else {
                c2490c.f8594d = null;
            }
            c2490c.f8595e = jSONObject.optInt("req_to_cnt", c2490c.f8595e);
            c2490c.f8596f = jSONObject.optInt("req_to_api_cnt", c2490c.f8596f);
            c2490c.f8597g = jSONObject.optInt("req_to_ip_cnt", c2490c.f8597g);
            c2490c.f8598h = jSONObject.optInt("req_err_cnt", c2490c.f8598h);
            c2490c.f8599i = jSONObject.optInt("req_err_api_cnt", c2490c.f8599i);
            c2490c.f8600j = jSONObject.optInt("req_err_ip_cnt", c2490c.f8600j);
            c2490c.f8601k = jSONObject.optInt("update_interval", c2490c.f8601k);
            c2490c.f8602l = jSONObject.optInt("update_random_range", c2490c.f8602l);
            c2490c.f8603m = jSONObject.optString("http_code_black", c2490c.f8603m);
            return c2490c;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}

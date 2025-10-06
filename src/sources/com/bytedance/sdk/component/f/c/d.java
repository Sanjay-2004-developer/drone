package com.bytedance.sdk.component.f.c;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: TNCConfigHandler.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: d, reason: collision with root package name */
    private static final Object f3908d = new Object();

    /* renamed from: a, reason: collision with root package name */
    private Context f3909a;

    /* renamed from: b, reason: collision with root package name */
    private c f3910b = new c();

    /* renamed from: c, reason: collision with root package name */
    private boolean f3911c;

    /* renamed from: e, reason: collision with root package name */
    private int f3912e;

    public d(Context context, boolean z, int i2) {
        this.f3909a = context;
        this.f3911c = z;
        this.f3912e = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0125 A[Catch: all -> 0x015b, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x015b, blocks: (B:8:0x001d, B:11:0x0028, B:15:0x0042, B:16:0x0048, B:18:0x004e, B:20:0x006a, B:22:0x0073, B:25:0x0076, B:27:0x007c, B:28:0x0085, B:30:0x008b, B:31:0x0095, B:33:0x009b, B:36:0x00aa, B:39:0x00b4, B:40:0x00d0, B:43:0x00e9, B:55:0x0125, B:68:0x00e5, B:70:0x00be, B:72:0x00cb), top: B:7:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e5 A[Catch: all -> 0x015b, TryCatch #5 {all -> 0x015b, blocks: (B:8:0x001d, B:11:0x0028, B:15:0x0042, B:16:0x0048, B:18:0x004e, B:20:0x006a, B:22:0x0073, B:25:0x0076, B:27:0x007c, B:28:0x0085, B:30:0x008b, B:31:0x0095, B:33:0x009b, B:36:0x00aa, B:39:0x00b4, B:40:0x00d0, B:43:0x00e9, B:55:0x0125, B:68:0x00e5, B:70:0x00be, B:72:0x00cb), top: B:7:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00be A[Catch: all -> 0x015b, TryCatch #5 {all -> 0x015b, blocks: (B:8:0x001d, B:11:0x0028, B:15:0x0042, B:16:0x0048, B:18:0x004e, B:20:0x006a, B:22:0x0073, B:25:0x0076, B:27:0x007c, B:28:0x0085, B:30:0x008b, B:31:0x0095, B:33:0x009b, B:36:0x00aa, B:39:0x00b4, B:40:0x00d0, B:43:0x00e9, B:55:0x0125, B:68:0x00e5, B:70:0x00be, B:72:0x00cb), top: B:7:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(org.json.JSONObject r10) {
        /*
            Method dump skipped, instructions count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.f.c.d.a(org.json.JSONObject):void");
    }

    public void a() {
        if (this.f3911c) {
            String string = this.f3909a.getSharedPreferences(g.a().a(this.f3912e).a(), 0).getString("tnc_config_str", null);
            if (TextUtils.isEmpty(string)) {
                com.bytedance.sdk.component.f.d.c.b("TNCConfigHandler", "loadLocalConfig: no existed");
                return;
            }
            try {
                c b2 = b(new JSONObject(string));
                if (b2 != null) {
                    this.f3910b = b2;
                }
                StringBuilder sb = new StringBuilder("loadLocalConfig: ");
                sb.append(b2 == null ? "null" : b2.toString());
                com.bytedance.sdk.component.f.d.c.b("TNCConfigHandler", sb.toString());
            } catch (Throwable th) {
                th.printStackTrace();
                com.bytedance.sdk.component.f.d.c.b("TNCConfigHandler", "loadLocalConfig: except: " + th.getMessage());
            }
        }
    }

    public void b() {
        try {
            String a2 = com.bytedance.sdk.component.f.d.d.a(this.f3909a, 1, this.f3912e);
            if (TextUtils.isEmpty(a2)) {
                com.bytedance.sdk.component.f.d.c.b("TNCConfigHandler", "loadLocalConfigForOtherProcess, data empty");
                return;
            }
            c b2 = b(new JSONObject(a2));
            StringBuilder sb = new StringBuilder("loadLocalConfigForOtherProcess, config: ");
            sb.append(b2 == null ? "null" : b2.toString());
            com.bytedance.sdk.component.f.d.c.b("TNCConfigHandler", sb.toString());
            if (b2 != null) {
                this.f3910b = b2;
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.f.d.c.b("TNCConfigHandler", "loadLocalConfigForOtherProcess, except: " + th.getMessage());
        }
    }

    public c c() {
        return this.f3910b;
    }

    private c b(JSONObject jSONObject) {
        try {
            c cVar = new c();
            if (jSONObject.has("local_enable")) {
                cVar.f3893a = jSONObject.getInt("local_enable") != 0;
            }
            if (jSONObject.has("probe_enable")) {
                cVar.f3894b = jSONObject.getInt("probe_enable") != 0;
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
                cVar.f3895c = hashMap;
            } else {
                cVar.f3895c = null;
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
                cVar.f3896d = hashMap2;
            } else {
                cVar.f3896d = null;
            }
            cVar.f3897e = jSONObject.optInt("req_to_cnt", cVar.f3897e);
            cVar.f3898f = jSONObject.optInt("req_to_api_cnt", cVar.f3898f);
            cVar.f3899g = jSONObject.optInt("req_to_ip_cnt", cVar.f3899g);
            cVar.f3900h = jSONObject.optInt("req_err_cnt", cVar.f3900h);
            cVar.f3901i = jSONObject.optInt("req_err_api_cnt", cVar.f3901i);
            cVar.f3902j = jSONObject.optInt("req_err_ip_cnt", cVar.f3902j);
            cVar.f3903k = jSONObject.optInt("update_interval", cVar.f3903k);
            cVar.f3904l = jSONObject.optInt("update_random_range", cVar.f3904l);
            cVar.f3905m = jSONObject.optString("http_code_black", cVar.f3905m);
            return cVar;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}

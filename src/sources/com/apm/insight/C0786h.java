package com.apm.insight;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.apm.insight.entity.C0773b;
import com.apm.insight.p018j.C0795b;
import com.apm.insight.p019k.C0809k;
import com.apm.insight.p020l.C0823l;
import com.apm.insight.p020l.C0833v;
import com.apm.insight.runtime.C0860d;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.apm.insight.h */
/* loaded from: classes.dex */
public class C0786h {

    /* renamed from: b */
    protected static MonitorCrash f1180b;

    /* renamed from: c */
    protected static volatile ConcurrentHashMap<String, C0786h> f1181c = new ConcurrentHashMap<>();

    /* renamed from: a */
    protected MonitorCrash f1182a;

    private C0786h(MonitorCrash monitorCrash) {
        this.f1182a = monitorCrash;
        C0773b.m1352a(this);
        C0795b.m1510d();
        C0809k.m1615e();
    }

    /* renamed from: a */
    static C0786h m1429a(String str) {
        return f1181c.get(str);
    }

    /* renamed from: a */
    public static Object m1430a() {
        return f1180b;
    }

    /* renamed from: a */
    static void m1432a(Context context, final MonitorCrash monitorCrash) {
        f1180b = monitorCrash;
        C0786h c0786h = new C0786h(monitorCrash);
        final C0860d m1466a = C0790i.m1466a();
        Npth.init(context, new ICommonParams() { // from class: com.apm.insight.h.1
            @Override // com.apm.insight.ICommonParams
            public Map<String, Object> getCommonParams() {
                return C0823l.m1710b(C0786h.this.m1436e());
            }

            @Override // com.apm.insight.ICommonParams
            public String getDeviceId() {
                return TextUtils.isEmpty(monitorCrash.mConfig.mDeviceId) ? m1466a.m2050d() : monitorCrash.mConfig.mDeviceId;
            }

            @Override // com.apm.insight.ICommonParams
            public List<String> getPatchInfo() {
                return null;
            }

            @Override // com.apm.insight.ICommonParams
            public Map<String, Integer> getPluginInfo() {
                return null;
            }

            @Override // com.apm.insight.ICommonParams
            public String getSessionId() {
                return null;
            }

            @Override // com.apm.insight.ICommonParams
            public long getUserId() {
                return 0L;
            }
        });
    }

    /* renamed from: a */
    static void m1433a(MonitorCrash monitorCrash) {
        C0786h c0786h = new C0786h(monitorCrash);
        if (monitorCrash == null || monitorCrash.mConfig == null) {
            return;
        }
        f1181c.put(monitorCrash.mConfig.mAid, c0786h);
    }

    /* renamed from: b */
    private JSONObject m1434b(CrashType crashType) {
        Map<? extends String, ? extends String> userData;
        if (this.f1182a.mCustomData == null || (userData = this.f1182a.mCustomData.getUserData(crashType)) == null) {
            return null;
        }
        return new JSONObject(userData);
    }

    /* renamed from: c */
    private JSONObject m1435c(CrashType crashType) {
        return new JSONObject(this.f1182a.mTagMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public JSONObject m1436e() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f1182a.mConfig.mPackageName == null) {
                Context m1486g = C0790i.m1486g();
                PackageInfo packageInfo = m1486g.getPackageManager().getPackageInfo(m1486g.getPackageName(), 128);
                if (packageInfo != null) {
                    if (this.f1182a.mConfig.mVersionInt == -1) {
                        this.f1182a.mConfig.mVersionInt = packageInfo.versionCode;
                    }
                    if (this.f1182a.mConfig.mVersionStr == null) {
                        this.f1182a.mConfig.mVersionStr = packageInfo.versionName;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(this.f1182a.mConfig.mDeviceId) || "0".equals(this.f1182a.mConfig.mDeviceId)) {
            this.f1182a.mConfig.mDeviceId = C0790i.m1479c().m2185a();
        }
        try {
            jSONObject.put("aid", String.valueOf(this.f1182a.mConfig.mAid));
            jSONObject.put("update_version_code", this.f1182a.mConfig.mVersionInt);
            jSONObject.put("version_code", this.f1182a.mConfig.mVersionInt);
            jSONObject.put("app_version", this.f1182a.mConfig.mVersionStr);
            jSONObject.put("channel", this.f1182a.mConfig.mChannel);
            jSONObject.put("package", C0823l.m1704a(this.f1182a.mConfig.mPackageName));
            jSONObject.put("device_id", this.f1182a.mConfig.mDeviceId);
            jSONObject.put("user_id", this.f1182a.mConfig.mUID);
            jSONObject.put("ssid", this.f1182a.mConfig.mSSID);
            jSONObject.put("os", "Android");
            jSONObject.put("so_list", C0823l.m1704a(this.f1182a.mConfig.mSoList));
            jSONObject.put("thread_list", C0823l.m1704a(this.f1182a.mConfig.mThreadList));
            jSONObject.put("single_upload", m1446d() ? 1 : 0);
        } catch (JSONException unused2) {
        }
        return jSONObject;
    }

    /* renamed from: a */
    public JSONArray m1437a(StackTraceElement[] stackTraceElementArr, Throwable th) {
        return m1438a(stackTraceElementArr, th, null);
    }

    /* renamed from: a */
    public JSONArray m1438a(StackTraceElement[] stackTraceElementArr, Throwable th, String str) {
        if (this.f1182a.mConfig.mPackageName == null) {
            return new JSONArray().put(new C0833v.a(0, stackTraceElementArr.length).m1828a());
        }
        if (th == null || stackTraceElementArr == null) {
            return null;
        }
        JSONArray m1810a = C0833v.m1810a(stackTraceElementArr, this.f1182a.mConfig.mPackageName);
        if (str != null && this.f1182a.mConfig.mThreadList != null && C0823l.m1706a(m1810a)) {
            for (String str2 : this.f1182a.mConfig.mThreadList) {
                if (TextUtils.equals(str2, str)) {
                    m1810a.put(new C0833v.a(0, stackTraceElementArr.length).m1828a());
                }
            }
        }
        return m1810a;
    }

    /* renamed from: a */
    public JSONArray m1439a(String[] strArr) {
        return this.f1182a.config().mPackageName == null ? new JSONArray().put(new C0833v.a(0, strArr.length).m1828a()) : C0833v.m1811a(strArr, this.f1182a.mConfig.mPackageName);
    }

    /* renamed from: a */
    public JSONObject m1440a(CrashType crashType) {
        return m1441a(crashType, (JSONArray) null);
    }

    /* renamed from: a */
    public JSONObject m1441a(CrashType crashType, JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("header", m1436e());
            if (crashType != null) {
                jSONObject.put("custom", m1434b(crashType));
                jSONObject.put("filters", m1435c(crashType));
            }
            jSONObject.put("line_num", jSONArray);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* renamed from: a */
    public boolean m1442a(Object obj) {
        return this.f1182a == obj;
    }

    /* renamed from: a */
    public boolean m1443a(String str, String str2) {
        if (this.f1182a.config().mPackageName == null) {
            return true;
        }
        return C0773b.m1354a(str, C0823l.m1704a(this.f1182a.mConfig.mSoList), str2, C0823l.m1704a(this.f1182a.mConfig.mThreadList));
    }

    /* renamed from: b */
    public String m1444b() {
        return this.f1182a.mConfig.mAid;
    }

    /* renamed from: c */
    public JSONObject m1445c() {
        return m1436e();
    }

    /* renamed from: d */
    public boolean m1446d() {
        return false;
    }
}

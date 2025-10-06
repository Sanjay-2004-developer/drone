package com.apm.insight;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.apm.insight.l.l;
import com.apm.insight.l.v;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class h {

    /* renamed from: b, reason: collision with root package name */
    protected static MonitorCrash f1017b;

    /* renamed from: c, reason: collision with root package name */
    protected static volatile ConcurrentHashMap<String, h> f1018c = new ConcurrentHashMap<>();

    /* renamed from: a, reason: collision with root package name */
    protected MonitorCrash f1019a;

    private h(MonitorCrash monitorCrash) {
        this.f1019a = monitorCrash;
        com.apm.insight.entity.b.a(this);
        com.apm.insight.j.b.d();
        com.apm.insight.k.k.e();
    }

    static h a(String str) {
        return f1018c.get(str);
    }

    public static Object a() {
        return f1017b;
    }

    static void a(Context context, final MonitorCrash monitorCrash) {
        f1017b = monitorCrash;
        h hVar = new h(monitorCrash);
        final com.apm.insight.runtime.d a2 = i.a();
        Npth.init(context, new ICommonParams() { // from class: com.apm.insight.h.1
            @Override // com.apm.insight.ICommonParams
            public Map<String, Object> getCommonParams() {
                return l.b(h.this.e());
            }

            @Override // com.apm.insight.ICommonParams
            public String getDeviceId() {
                return TextUtils.isEmpty(monitorCrash.mConfig.mDeviceId) ? a2.d() : monitorCrash.mConfig.mDeviceId;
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

    static void a(MonitorCrash monitorCrash) {
        h hVar = new h(monitorCrash);
        if (monitorCrash == null || monitorCrash.mConfig == null) {
            return;
        }
        f1018c.put(monitorCrash.mConfig.mAid, hVar);
    }

    private JSONObject b(CrashType crashType) {
        Map<? extends String, ? extends String> userData;
        if (this.f1019a.mCustomData == null || (userData = this.f1019a.mCustomData.getUserData(crashType)) == null) {
            return null;
        }
        return new JSONObject(userData);
    }

    private JSONObject c(CrashType crashType) {
        return new JSONObject(this.f1019a.mTagMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject e() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f1019a.mConfig.mPackageName == null) {
                Context g2 = i.g();
                PackageInfo packageInfo = g2.getPackageManager().getPackageInfo(g2.getPackageName(), 128);
                if (packageInfo != null) {
                    if (this.f1019a.mConfig.mVersionInt == -1) {
                        this.f1019a.mConfig.mVersionInt = packageInfo.versionCode;
                    }
                    if (this.f1019a.mConfig.mVersionStr == null) {
                        this.f1019a.mConfig.mVersionStr = packageInfo.versionName;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(this.f1019a.mConfig.mDeviceId) || "0".equals(this.f1019a.mConfig.mDeviceId)) {
            this.f1019a.mConfig.mDeviceId = i.c().a();
        }
        try {
            jSONObject.put("aid", String.valueOf(this.f1019a.mConfig.mAid));
            jSONObject.put("update_version_code", this.f1019a.mConfig.mVersionInt);
            jSONObject.put("version_code", this.f1019a.mConfig.mVersionInt);
            jSONObject.put("app_version", this.f1019a.mConfig.mVersionStr);
            jSONObject.put("channel", this.f1019a.mConfig.mChannel);
            jSONObject.put("package", l.a(this.f1019a.mConfig.mPackageName));
            jSONObject.put("device_id", this.f1019a.mConfig.mDeviceId);
            jSONObject.put("user_id", this.f1019a.mConfig.mUID);
            jSONObject.put("ssid", this.f1019a.mConfig.mSSID);
            jSONObject.put("os", "Android");
            jSONObject.put("so_list", l.a(this.f1019a.mConfig.mSoList));
            jSONObject.put("thread_list", l.a(this.f1019a.mConfig.mThreadList));
            jSONObject.put("single_upload", d() ? 1 : 0);
        } catch (JSONException unused2) {
        }
        return jSONObject;
    }

    public JSONArray a(StackTraceElement[] stackTraceElementArr, Throwable th) {
        return a(stackTraceElementArr, th, null);
    }

    public JSONArray a(StackTraceElement[] stackTraceElementArr, Throwable th, String str) {
        if (this.f1019a.mConfig.mPackageName == null) {
            return new JSONArray().put(new v.a(0, stackTraceElementArr.length).a());
        }
        if (th == null || stackTraceElementArr == null) {
            return null;
        }
        JSONArray a2 = v.a(stackTraceElementArr, this.f1019a.mConfig.mPackageName);
        if (str != null && this.f1019a.mConfig.mThreadList != null && l.a(a2)) {
            for (String str2 : this.f1019a.mConfig.mThreadList) {
                if (TextUtils.equals(str2, str)) {
                    a2.put(new v.a(0, stackTraceElementArr.length).a());
                }
            }
        }
        return a2;
    }

    public JSONArray a(String[] strArr) {
        return this.f1019a.config().mPackageName == null ? new JSONArray().put(new v.a(0, strArr.length).a()) : v.a(strArr, this.f1019a.mConfig.mPackageName);
    }

    public JSONObject a(CrashType crashType) {
        return a(crashType, (JSONArray) null);
    }

    public JSONObject a(CrashType crashType, JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("header", e());
            if (crashType != null) {
                jSONObject.put("custom", b(crashType));
                jSONObject.put("filters", c(crashType));
            }
            jSONObject.put("line_num", jSONArray);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public boolean a(Object obj) {
        return this.f1019a == obj;
    }

    public boolean a(String str, String str2) {
        if (this.f1019a.config().mPackageName == null) {
            return true;
        }
        return com.apm.insight.entity.b.a(str, l.a(this.f1019a.mConfig.mSoList), str2, l.a(this.f1019a.mConfig.mThreadList));
    }

    public String b() {
        return this.f1019a.mConfig.mAid;
    }

    public JSONObject c() {
        return e();
    }

    public boolean d() {
        return false;
    }
}

package com.bytedance.sdk.openadsdk.p270l;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import androidx.core.app.NotificationCompat;
import com.amazon.device.ads.DtbConstants;
import com.ironsource.sdk.constants.C7198a;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: PlayableJsBridge.java */
/* renamed from: com.bytedance.sdk.openadsdk.l.f */
/* loaded from: classes2.dex */
public class C3111f {

    /* renamed from: a */
    private Context f12694a;

    /* renamed from: b */
    private WeakReference<C3113h> f12695b;

    /* renamed from: c */
    private Map<String, a> f12696c = new HashMap();

    /* renamed from: d */
    private SensorEventListener f12697d = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.l.f.1
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i2) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            C3113h m17876d;
            if (sensorEvent.sensor.getType() != 1 || (m17876d = C3111f.this.m17876d()) == null) {
                return;
            }
            float f2 = sensorEvent.values[0];
            float f3 = sensorEvent.values[1];
            float f4 = sensorEvent.values[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("x", f2);
                jSONObject.put("y", f3);
                jSONObject.put("z", f4);
                m17876d.m17938a("accelerometer_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };

    /* renamed from: e */
    private SensorEventListener f12698e = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.l.f.12
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i2) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            C3113h m17876d;
            if (sensorEvent.sensor.getType() != 4 || (m17876d = C3111f.this.m17876d()) == null) {
                return;
            }
            float degrees = (float) Math.toDegrees(sensorEvent.values[0]);
            float degrees2 = (float) Math.toDegrees(sensorEvent.values[1]);
            float degrees3 = (float) Math.toDegrees(sensorEvent.values[2]);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("x", degrees);
                jSONObject.put("y", degrees2);
                jSONObject.put("z", degrees3);
                m17876d.m17938a("gyro_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };

    /* renamed from: f */
    private SensorEventListener f12699f = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.l.f.23
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i2) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            C3113h m17876d;
            if (sensorEvent.sensor.getType() != 10 || (m17876d = C3111f.this.m17876d()) == null) {
                return;
            }
            float f2 = sensorEvent.values[0];
            float f3 = sensorEvent.values[1];
            float f4 = sensorEvent.values[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("x", f2);
                jSONObject.put("y", f3);
                jSONObject.put("z", f4);
                m17876d.m17938a("accelerometer_grativityless_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };

    /* renamed from: g */
    private SensorEventListener f12700g = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.l.f.34
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i2) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() == 1) {
                System.arraycopy(sensorEvent.values, 0, C3115j.f12890b, 0, C3115j.f12890b.length);
            } else if (sensorEvent.sensor.getType() == 2) {
                System.arraycopy(sensorEvent.values, 0, C3115j.f12891c, 0, C3115j.f12891c.length);
            }
            SensorManager.getRotationMatrix(C3115j.f12892d, null, C3115j.f12890b, C3115j.f12891c);
            SensorManager.getOrientation(C3115j.f12892d, C3115j.f12893e);
            C3113h m17876d = C3111f.this.m17876d();
            if (m17876d == null) {
                return;
            }
            float f2 = C3115j.f12893e[0];
            float f3 = C3115j.f12893e[1];
            float f4 = C3115j.f12893e[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("alpha", f2);
                jSONObject.put("beta", f3);
                jSONObject.put("gamma", f4);
                m17876d.m17938a("rotation_vector_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };

    /* compiled from: PlayableJsBridge.java */
    /* renamed from: com.bytedance.sdk.openadsdk.l.f$a */
    interface a {
        /* renamed from: a */
        JSONObject mo17884a(JSONObject jSONObject) throws Throwable;
    }

    public C3111f(C3113h c3113h) {
        this.f12694a = c3113h.m17930a();
        this.f12695b = new WeakReference<>(c3113h);
        m17874c();
    }

    /* renamed from: a */
    public Set<String> m17881a() {
        return this.f12696c.keySet();
    }

    /* renamed from: c */
    private void m17874c() {
        this.f12696c.put("adInfo", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.45
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                if (m17876d != null) {
                    JSONObject m17991s = m17876d.m17991s();
                    if (m17991s != null) {
                        m17991s.put("code", 1);
                        return m17991s;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", -1);
                return jSONObject3;
            }
        });
        this.f12696c.put("appInfo", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.56
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 1);
                jSONObject2.put("appName", "playable_sdk");
                jSONObject2.put("playableSdkEdition", "6.6.0");
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = C3111f.this.m17881a().iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject2.put("supportList", jSONArray);
                C3113h m17876d = C3111f.this.m17876d();
                if (m17876d != null) {
                    jSONObject2.put("deviceId", m17876d.m17964g());
                    jSONObject2.put("netType", m17876d.m17986p());
                    jSONObject2.put("innerAppName", m17876d.m17955d());
                    jSONObject2.put("appName", m17876d.m17960e());
                    jSONObject2.put("appVersion", m17876d.m17962f());
                    Map<String, String> m17943b = m17876d.m17943b();
                    for (String str : m17943b.keySet()) {
                        jSONObject2.put(str, m17943b.get(str));
                    }
                }
                return jSONObject2;
            }
        });
        this.f12696c.put("playableSDKInfo", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.61
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 1);
                jSONObject2.put("appName", "playable_sdk");
                jSONObject2.put("playableSdkEdition", "6.6.0");
                jSONObject2.put("os", DtbConstants.NATIVE_OS_NAME);
                return jSONObject2;
            }
        });
        this.f12696c.put("subscribe_app_ad", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.62
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                AbstractC3106a m17878e = C3111f.this.m17878e();
                JSONObject jSONObject2 = new JSONObject();
                if (m17878e == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17878e.m17830b(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("download_app_ad", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.63
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                AbstractC3106a m17878e = C3111f.this.m17878e();
                JSONObject jSONObject2 = new JSONObject();
                if (m17878e == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17878e.m17833c(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put(C7198a.h.f17611o, new a() { // from class: com.bytedance.sdk.openadsdk.l.f.2
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                if (m17876d == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", 1);
                jSONObject3.put("viewStatus", m17876d.m17972i());
                return jSONObject3;
            }
        });
        this.f12696c.put("getVolume", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.3
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                if (m17876d == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", 1);
                jSONObject3.put("endcard_mute", m17876d.m17969h());
                return jSONObject3;
            }
        });
        this.f12696c.put("getScreenSize", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.4
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                if (m17876d == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject m17990r = m17876d.m17990r();
                m17990r.put("code", 1);
                return m17990r;
            }
        });
        this.f12696c.put("start_accelerometer_observer", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.5
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int i2 = 2;
                if (jSONObject != null) {
                    try {
                        i2 = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        C3112g.m17887a("PlayableJsBridge", "invoke start_accelerometer_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                C3115j.m18009a(C3111f.this.f12694a, C3111f.this.f12697d, i2);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("close_accelerometer_observer", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.6
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    C3115j.m18008a(C3111f.this.f12694a, C3111f.this.f12697d);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    C3112g.m17887a("PlayableJsBridge", "invoke close_accelerometer_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.f12696c.put("start_gyro_observer", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.7
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int i2 = 2;
                if (jSONObject != null) {
                    try {
                        i2 = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        C3112g.m17887a("PlayableJsBridge", "invoke start_gyro_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                C3115j.m18011b(C3111f.this.f12694a, C3111f.this.f12698e, i2);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("close_gyro_observer", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.8
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    C3115j.m18008a(C3111f.this.f12694a, C3111f.this.f12698e);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    C3112g.m17887a("PlayableJsBridge", "invoke close_gyro_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.f12696c.put("start_accelerometer_grativityless_observer", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.9
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int i2 = 2;
                if (jSONObject != null) {
                    try {
                        i2 = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        C3112g.m17887a("PlayableJsBridge", "invoke start_accelerometer_grativityless_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                C3115j.m18012c(C3111f.this.f12694a, C3111f.this.f12699f, i2);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("close_accelerometer_grativityless_observer", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.10
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    C3115j.m18008a(C3111f.this.f12694a, C3111f.this.f12699f);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    C3112g.m17887a("PlayableJsBridge", "invoke close_accelerometer_grativityless_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.f12696c.put("start_rotation_vector_observer", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.11
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int i2 = 2;
                if (jSONObject != null) {
                    try {
                        i2 = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        C3112g.m17887a("PlayableJsBridge", "invoke start_rotation_vector_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                C3115j.m18013d(C3111f.this.f12694a, C3111f.this.f12700g, i2);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("close_rotation_vector_observer", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.13
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    C3115j.m18008a(C3111f.this.f12694a, C3111f.this.f12700g);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    C3112g.m17887a("PlayableJsBridge", "invoke close_rotation_vector_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.f12696c.put("device_shake", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.14
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    C3115j.m18007a(C3111f.this.f12694a, 300L);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    C3112g.m17887a("PlayableJsBridge", "invoke device_shake error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.f12696c.put("device_shake_short", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.15
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    C3115j.m18007a(C3111f.this.f12694a, 150L);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    C3112g.m17887a("PlayableJsBridge", "invoke device_shake error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.f12696c.put("playable_style", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.16
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d != null) {
                    JSONObject m17950c = m17876d.m17950c();
                    m17950c.put("code", 1);
                    return m17950c;
                }
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
        });
        this.f12696c.put("sendReward", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.17
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d != null) {
                    m17876d.m17993u();
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                }
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
        });
        this.f12696c.put("webview_time_track", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.18
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                return new JSONObject();
            }
        });
        this.f12696c.put("playable_event", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.19
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null || jSONObject == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17876d.m17946b(jSONObject.optString(NotificationCompat.CATEGORY_EVENT, null), jSONObject.optJSONObject("params"));
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("reportAd", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.20
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17876d.m17985o(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("close", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.21
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17876d.m17987p(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("openAdLandPageLinks", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.22
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17876d.m17989q(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("get_viewport", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.24
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject m17992t = m17876d.m17992t();
                m17992t.put("code", 1);
                return m17992t;
            }
        });
        this.f12696c.put("jssdk_load_finish", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.25
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17876d.m17924H();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("playable_material_render_result", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.26
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17876d.m17983n(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("detect_change_playable_click", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.27
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject m17973j = m17876d.m17973j();
                m17973j.put("code", 1);
                return m17973j;
            }
        });
        this.f12696c.put("check_camera_permission", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.28
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject m17980m = m17876d.m17980m();
                m17980m.put("code", 1);
                return m17980m;
            }
        });
        this.f12696c.put("check_external_storage", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.29
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject m17982n = m17876d.m17982n();
                if (m17982n.isNull("result")) {
                    m17982n.put("code", -1);
                } else {
                    m17982n.put("code", 1);
                }
                return m17982n;
            }
        });
        this.f12696c.put("playable_open_camera", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.30
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17876d.m17939a(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("playable_pick_photo", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.31
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17876d.m17947b(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("playable_download_media_in_photos", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.32
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17876d.m17953c(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("playable_preventTouchEvent", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.33
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17876d.m17957d(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("playable_settings_info", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.35
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject m17984o = m17876d.m17984o();
                m17984o.put("code", 1);
                return m17984o;
            }
        });
        this.f12696c.put("playable_load_main_scene", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.36
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17876d.m17994v();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("playable_enter_section", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.37
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17876d.m17963f(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("playable_end", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.38
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17876d.m17995w();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("playable_finish_play_playable", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.39
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17876d.m17996x();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("playable_transfrom_module_show", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.40
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17876d.m17997y();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("playable_transfrom_module_change_color", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.41
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17876d.m17998z();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("playable_set_scroll_rect", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.42
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17876d.m17966g(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("playable_click_area", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.43
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17876d.m17968h(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("playable_real_play_start", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.44
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17876d.m17917A();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("playable_material_first_frame_show", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.46
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17876d.m17918B();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("playable_stuck_check_pong", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.47
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17876d.m17921E();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("playable_material_adnormal_mask", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.48
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17876d.m17971i(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("playable_long_press_panel", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.49
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17876d.m17919C();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("playable_alpha_player_play", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.50
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17876d.m17975j(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("playable_transfrom_module_highlight", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.51
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17876d.m17920D();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("playable_send_click_event", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.52
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17876d.m17977k(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("playable_query_media_permission_declare", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.53
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject m17979l = m17876d.m17979l(jSONObject);
                m17979l.put("code", 1);
                return m17979l;
            }
        });
        this.f12696c.put("playable_query_media_permission_enable", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.54
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                C3113h m17876d = C3111f.this.m17876d();
                JSONObject jSONObject2 = new JSONObject();
                if (m17876d == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject m17981m = m17876d.m17981m(jSONObject);
                m17981m.put("code", 1);
                return m17981m;
            }
        });
        this.f12696c.put("playable_apply_media_permission", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.55
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                AbstractC3106a m17878e = C3111f.this.m17878e();
                JSONObject jSONObject2 = new JSONObject();
                if (m17878e == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17878e.m17852n(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("playable_start_kws", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.57
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                AbstractC3106a m17878e = C3111f.this.m17878e();
                JSONObject jSONObject2 = new JSONObject();
                if (m17878e == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17878e.m17853o(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("playable_close_kws", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.58
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                AbstractC3106a m17878e = C3111f.this.m17878e();
                JSONObject jSONObject2 = new JSONObject();
                if (m17878e == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17878e.m17848k();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("playable_video_preload_task_add", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.59
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                AbstractC3106a m17878e = C3111f.this.m17878e();
                JSONObject jSONObject2 = new JSONObject();
                if (m17878e == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17878e.m17854p(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.f12696c.put("playable_video_preload_task_cancel", new a() { // from class: com.bytedance.sdk.openadsdk.l.f.60
            @Override // com.bytedance.sdk.openadsdk.p270l.C3111f.a
            /* renamed from: a */
            public JSONObject mo17884a(JSONObject jSONObject) throws Throwable {
                AbstractC3106a m17878e = C3111f.this.m17878e();
                JSONObject jSONObject2 = new JSONObject();
                if (m17878e == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                m17878e.m17855q(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public C3113h m17876d() {
        WeakReference<C3113h> weakReference = this.f12695b;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public AbstractC3106a m17878e() {
        C3113h m17876d = m17876d();
        if (m17876d == null) {
            return null;
        }
        return m17876d.m17988q();
    }

    /* renamed from: a */
    public JSONObject m17882a(String str, JSONObject jSONObject) {
        try {
            a aVar = this.f12696c.get(str);
            if (aVar == null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            return aVar.mo17884a(jSONObject);
        } catch (Throwable th) {
            C3112g.m17887a("PlayableJsBridge", "invoke error", th);
            return null;
        }
    }

    /* renamed from: b */
    public void m17883b() {
        C3115j.m18008a(this.f12694a, this.f12697d);
        C3115j.m18008a(this.f12694a, this.f12698e);
        C3115j.m18008a(this.f12694a, this.f12699f);
        C3115j.m18008a(this.f12694a, this.f12700g);
    }
}

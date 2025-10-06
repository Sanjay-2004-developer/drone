package com.apm.insight.p019k;

import android.content.Context;
import com.apm.insight.C0790i;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import com.apm.insight.p016h.C0788b;
import com.apm.insight.p020l.C0812a;
import com.apm.insight.p020l.C0820i;
import com.apm.insight.p020l.C0826o;
import com.apm.insight.p020l.C0828q;
import com.apm.insight.p020l.C0829r;
import com.apm.insight.runtime.C0845a;
import com.apm.insight.runtime.C0872p;
import com.apm.insight.runtime.C0874r;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.apm.insight.k.d */
/* loaded from: classes.dex */
public class C0802d {

    /* renamed from: a */
    private static volatile C0802d f1269a;

    /* renamed from: b */
    private volatile Context f1270b;

    private C0802d(Context context) {
        this.f1270b = context;
    }

    /* renamed from: a */
    public static C0802d m1554a() {
        if (f1269a == null) {
            f1269a = new C0802d(C0790i.m1486g());
        }
        return f1269a;
    }

    /* renamed from: a */
    public void m1555a(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        try {
            String m1583f = C0803e.m1583f();
            File file = new File(C0826o.m1732a(this.f1270b), C0826o.m1744c());
            C0820i.m1668a(file, file.getName(), m1583f, jSONObject, C0803e.m1575b());
            if (C0803e.m1561a(m1583f, jSONObject.toString()).m1618a()) {
                C0820i.m1680a(file);
            }
        } catch (Throwable th) {
            C0828q.m1779b(th);
        }
    }

    /* renamed from: a */
    public void m1556a(JSONObject jSONObject, long j2, boolean z) {
        File[] fileArr;
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        try {
            String m1578c = C0803e.m1578c();
            int i2 = 0;
            File file = new File(C0826o.m1732a(this.f1270b), C0790i.m1467a(j2, CrashType.ANR, false, false));
            C0820i.m1668a(file, file.getName(), m1578c, jSONObject, C0803e.m1575b());
            if (z && !Npth.isStopUpload()) {
                jSONObject.put("upload_scene", "direct");
                jSONObject.put("crash_uuid", file.getName());
                C0829r.m1783a(jSONObject);
                if (C0845a.m1952j()) {
                    HashMap<String, C0874r.a> m2154a = C0874r.m2154a(j2, "anr_trace");
                    fileArr = new File[m2154a.size() + 2];
                    for (Map.Entry<String, C0874r.a> entry : m2154a.entrySet()) {
                        if (!entry.getKey().equals(C0812a.m1632c(this.f1270b))) {
                            fileArr[i2] = C0826o.m1733a(this.f1270b, entry.getValue().f1507b);
                            i2++;
                        }
                    }
                } else {
                    fileArr = new File[2];
                }
                fileArr[fileArr.length - 1] = C0826o.m1733a(this.f1270b, C0790i.m1485f());
                fileArr[fileArr.length - 2] = C0874r.m2153a(j2);
                if (C0803e.m1563a(m1578c, jSONObject.toString(), fileArr).m1618a()) {
                    C0820i.m1680a(file);
                    if (Npth.hasCrash()) {
                        return;
                    }
                    C0820i.m1680a(C0826o.m1748e(C0790i.m1486g()));
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public boolean m1557a(long j2, JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() > 0) {
            try {
                String m1578c = C0803e.m1578c();
                File file = new File(C0826o.m1732a(this.f1270b), C0826o.m1736a(C0790i.m1483e()));
                C0820i.m1668a(file, file.getName(), m1578c, jSONObject, C0803e.m1567a());
                jSONObject.put("upload_scene", "direct");
                C0829r.m1783a(jSONObject);
                if (!C0803e.m1572b(m1578c, jSONObject.toString()).m1618a()) {
                    return false;
                }
                C0820i.m1680a(file);
                return true;
            } catch (Throwable th) {
                C0828q.m1779b(th);
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m1558a(JSONObject jSONObject, File file, File file2) {
        try {
            String m1584g = C0803e.m1584g();
            C0829r.m1783a(jSONObject);
            return C0803e.m1563a(m1584g, jSONObject.toString(), file, file2, C0874r.m2153a(System.currentTimeMillis()), new File(C0788b.m1454a())).m1618a();
        } catch (Throwable th) {
            C0828q.m1779b(th);
            return false;
        }
    }

    /* renamed from: b */
    public void m1559b(final JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        C0872p.m2145b().m2196a(new Runnable() { // from class: com.apm.insight.k.d.1
            @Override // java.lang.Runnable
            public void run() {
                String m1578c = C0803e.m1578c();
                try {
                    jSONObject.put("upload_scene", "direct");
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
                C0803e.m1572b(m1578c, jSONObject.toString());
            }
        });
    }
}

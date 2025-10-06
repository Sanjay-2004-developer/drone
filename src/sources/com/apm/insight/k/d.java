package com.apm.insight.k;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import com.apm.insight.l.o;
import com.apm.insight.l.q;
import com.apm.insight.l.r;
import com.apm.insight.runtime.p;
import com.apm.insight.runtime.r;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static volatile d f1106a;

    /* renamed from: b, reason: collision with root package name */
    private volatile Context f1107b;

    private d(Context context) {
        this.f1107b = context;
    }

    public static d a() {
        if (f1106a == null) {
            f1106a = new d(com.apm.insight.i.g());
        }
        return f1106a;
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        try {
            String f2 = e.f();
            File file = new File(o.a(this.f1107b), o.c());
            com.apm.insight.l.i.a(file, file.getName(), f2, jSONObject, e.b());
            if (e.a(f2, jSONObject.toString()).a()) {
                com.apm.insight.l.i.a(file);
            }
        } catch (Throwable th) {
            q.b(th);
        }
    }

    public void a(JSONObject jSONObject, long j2, boolean z) {
        File[] fileArr;
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        try {
            String c2 = e.c();
            int i2 = 0;
            File file = new File(o.a(this.f1107b), com.apm.insight.i.a(j2, CrashType.ANR, false, false));
            com.apm.insight.l.i.a(file, file.getName(), c2, jSONObject, e.b());
            if (z && !Npth.isStopUpload()) {
                jSONObject.put("upload_scene", "direct");
                jSONObject.put("crash_uuid", file.getName());
                r.a(jSONObject);
                if (com.apm.insight.runtime.a.j()) {
                    HashMap<String, r.a> a2 = com.apm.insight.runtime.r.a(j2, "anr_trace");
                    fileArr = new File[a2.size() + 2];
                    for (Map.Entry<String, r.a> entry : a2.entrySet()) {
                        if (!entry.getKey().equals(com.apm.insight.l.a.c(this.f1107b))) {
                            fileArr[i2] = o.a(this.f1107b, entry.getValue().f1335b);
                            i2++;
                        }
                    }
                } else {
                    fileArr = new File[2];
                }
                fileArr[fileArr.length - 1] = o.a(this.f1107b, com.apm.insight.i.f());
                fileArr[fileArr.length - 2] = com.apm.insight.runtime.r.a(j2);
                if (e.a(c2, jSONObject.toString(), fileArr).a()) {
                    com.apm.insight.l.i.a(file);
                    if (Npth.hasCrash()) {
                        return;
                    }
                    com.apm.insight.l.i.a(o.e(com.apm.insight.i.g()));
                }
            }
        } catch (Throwable unused) {
        }
    }

    public boolean a(long j2, JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() > 0) {
            try {
                String c2 = e.c();
                File file = new File(o.a(this.f1107b), o.a(com.apm.insight.i.e()));
                com.apm.insight.l.i.a(file, file.getName(), c2, jSONObject, e.a());
                jSONObject.put("upload_scene", "direct");
                com.apm.insight.l.r.a(jSONObject);
                if (!e.b(c2, jSONObject.toString()).a()) {
                    return false;
                }
                com.apm.insight.l.i.a(file);
                return true;
            } catch (Throwable th) {
                q.b(th);
            }
        }
        return false;
    }

    public boolean a(JSONObject jSONObject, File file, File file2) {
        try {
            String g2 = e.g();
            com.apm.insight.l.r.a(jSONObject);
            return e.a(g2, jSONObject.toString(), file, file2, com.apm.insight.runtime.r.a(System.currentTimeMillis()), new File(com.apm.insight.h.b.a())).a();
        } catch (Throwable th) {
            q.b(th);
            return false;
        }
    }

    public void b(final JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        p.b().a(new Runnable() { // from class: com.apm.insight.k.d.1
            @Override // java.lang.Runnable
            public void run() {
                String c2 = e.c();
                try {
                    jSONObject.put("upload_scene", "direct");
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
                e.b(c2, jSONObject.toString());
            }
        });
    }
}

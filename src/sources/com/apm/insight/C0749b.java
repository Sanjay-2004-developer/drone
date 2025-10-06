package com.apm.insight;

import android.text.TextUtils;
import com.apm.insight.p020l.C0823l;
import org.json.JSONArray;

/* renamed from: com.apm.insight.b */
/* loaded from: classes.dex */
public class C0749b implements ICrashCallback, IOOMCallback {

    /* renamed from: a */
    private IOOMCallback f961a;

    /* renamed from: b */
    private ICrashCallback f962b;

    /* renamed from: c */
    private String f963c;

    public C0749b(String str, ICrashCallback iCrashCallback) {
        this.f963c = str;
        this.f962b = iCrashCallback;
    }

    public C0749b(String str, IOOMCallback iOOMCallback) {
        this.f963c = str;
        this.f961a = iOOMCallback;
    }

    /* renamed from: a */
    public void m1157a(CrashType crashType, String str, String str2, String str3) {
        C0786h m1429a;
        if (this.f962b == null || (m1429a = C0786h.m1429a(this.f963c)) == null || !m1429a.m1443a(str3, str2)) {
            return;
        }
        this.f962b.onCrash(crashType, str, null);
    }

    /* renamed from: a */
    public void m1158a(CrashType crashType, String str, Thread thread, JSONArray jSONArray) {
        if (this.f962b == null || jSONArray == null) {
            return;
        }
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            if (TextUtils.equals(C0823l.m1709b(jSONArray.optJSONObject(i2), "header", "aid"), this.f963c)) {
                this.f962b.onCrash(crashType, str, thread);
            }
        }
    }

    /* renamed from: a */
    public void m1159a(CrashType crashType, Throwable th, Thread thread, long j2, JSONArray jSONArray) {
        if (this.f961a == null || jSONArray == null) {
            return;
        }
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            if (TextUtils.equals(C0823l.m1709b(jSONArray.optJSONObject(i2), "header", "aid"), this.f963c)) {
                this.f961a.onCrash(crashType, th, thread, j2);
            }
        }
    }

    @Override // com.apm.insight.ICrashCallback
    public void onCrash(CrashType crashType, String str, Thread thread) {
    }

    @Override // com.apm.insight.IOOMCallback
    public void onCrash(CrashType crashType, Throwable th, Thread thread, long j2) {
    }
}

package com.apm.insight;

import android.text.TextUtils;
import com.apm.insight.l.l;
import org.json.JSONArray;

/* loaded from: classes.dex */
public class b implements ICrashCallback, IOOMCallback {

    /* renamed from: a, reason: collision with root package name */
    private IOOMCallback f812a;

    /* renamed from: b, reason: collision with root package name */
    private ICrashCallback f813b;

    /* renamed from: c, reason: collision with root package name */
    private String f814c;

    public b(String str, ICrashCallback iCrashCallback) {
        this.f814c = str;
        this.f813b = iCrashCallback;
    }

    public b(String str, IOOMCallback iOOMCallback) {
        this.f814c = str;
        this.f812a = iOOMCallback;
    }

    public void a(CrashType crashType, String str, String str2, String str3) {
        h a2;
        if (this.f813b == null || (a2 = h.a(this.f814c)) == null || !a2.a(str3, str2)) {
            return;
        }
        this.f813b.onCrash(crashType, str, null);
    }

    public void a(CrashType crashType, String str, Thread thread, JSONArray jSONArray) {
        if (this.f813b == null || jSONArray == null) {
            return;
        }
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            if (TextUtils.equals(l.b(jSONArray.optJSONObject(i2), "header", "aid"), this.f814c)) {
                this.f813b.onCrash(crashType, str, thread);
            }
        }
    }

    public void a(CrashType crashType, Throwable th, Thread thread, long j2, JSONArray jSONArray) {
        if (this.f812a == null || jSONArray == null) {
            return;
        }
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            if (TextUtils.equals(l.b(jSONArray.optJSONObject(i2), "header", "aid"), this.f814c)) {
                this.f812a.onCrash(crashType, th, thread, j2);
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

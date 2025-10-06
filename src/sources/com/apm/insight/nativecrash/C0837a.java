package com.apm.insight.nativecrash;

import android.text.TextUtils;
import com.apm.insight.p020l.C0826o;
import com.ironsource.sdk.constants.C7198a;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.apm.insight.nativecrash.a */
/* loaded from: classes.dex */
public class C0837a {

    /* renamed from: a */
    private Map<String, String> f1359a;

    public C0837a(File file) {
        String m1841a;
        File m1742c = C0826o.m1742c(file);
        if (!m1742c.exists() || m1742c.length() == 0 || (m1841a = NativeImpl.m1841a(m1742c.getAbsolutePath())) == null) {
            return;
        }
        String[] split = m1841a.split("\n");
        this.f1359a = new HashMap();
        for (String str : split) {
            String[] split2 = str.split(C7198a.i.f17663b);
            if (split2.length == 2) {
                this.f1359a.put(split2[0], split2[1]);
            }
        }
    }

    /* renamed from: a */
    public boolean m1872a() {
        Map<String, String> map = this.f1359a;
        return (map == null || map.isEmpty() || TextUtils.isEmpty(this.f1359a.get("process_name")) || TextUtils.isEmpty(this.f1359a.get("crash_thread_name")) || TextUtils.isEmpty(this.f1359a.get("pid")) || TextUtils.isEmpty(this.f1359a.get("tid")) || TextUtils.isEmpty(this.f1359a.get("start_time")) || TextUtils.isEmpty(this.f1359a.get("crash_time")) || TextUtils.isEmpty(this.f1359a.get("signal_line"))) ? false : true;
    }

    /* renamed from: b */
    public String m1873b() {
        return this.f1359a.get("signal_line");
    }

    /* renamed from: c */
    public Map<String, String> m1874c() {
        return this.f1359a;
    }
}

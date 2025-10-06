package com.ironsource.sdk.fileSystem;

import com.ironsource.sdk.utils.IronSourceStorageUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.fileSystem.f */
/* loaded from: classes3.dex */
public class C7257f {

    /* renamed from: a */
    private String f18398a;

    public C7257f(String str) {
        this.f18398a = str;
    }

    /* renamed from: a */
    private C7255d m23564a() throws Exception {
        C7255d c7255d = new C7255d(this.f18398a, "metadata.json");
        if (!c7255d.exists()) {
            m23565a(c7255d);
        }
        return c7255d;
    }

    /* renamed from: a */
    private void m23565a(C7255d c7255d) throws Exception {
        IronSourceStorageUtils.saveFile(new JSONObject().toString().getBytes(), c7255d.getPath());
    }

    /* renamed from: a */
    private boolean m23566a(JSONObject jSONObject) throws Exception {
        return IronSourceStorageUtils.saveFile(jSONObject.toString().getBytes(), m23564a().getPath()) != 0;
    }

    /* renamed from: a */
    synchronized boolean m23567a(String str) throws Exception {
        JSONObject m23570b = m23570b();
        if (!m23570b.has(str)) {
            return true;
        }
        m23570b.remove(str);
        return m23566a(m23570b);
    }

    /* renamed from: a */
    synchronized boolean m23568a(String str, JSONObject jSONObject) throws Exception {
        JSONObject m23570b;
        m23570b = m23570b();
        m23570b.put(str, jSONObject);
        return m23566a(m23570b);
    }

    /* renamed from: a */
    boolean m23569a(ArrayList<C7255d> arrayList) throws Exception {
        Iterator<C7255d> it = arrayList.iterator();
        boolean z = true;
        while (it.hasNext()) {
            if (!m23567a(it.next().getName())) {
                z = false;
            }
        }
        return z;
    }

    /* renamed from: b */
    synchronized JSONObject m23570b() throws Exception {
        return new JSONObject(IronSourceStorageUtils.readFile(m23564a()));
    }

    /* renamed from: b */
    synchronized boolean m23571b(String str, JSONObject jSONObject) throws Exception {
        JSONObject m23570b;
        m23570b = m23570b();
        JSONObject optJSONObject = m23570b.optJSONObject(str);
        if (optJSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                optJSONObject.putOpt(next, jSONObject.opt(next));
            }
        } else {
            m23570b.putOpt(str, jSONObject);
        }
        return m23566a(m23570b);
    }
}

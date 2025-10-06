package com.ironsource.sdk.fileSystem;

import com.ironsource.sdk.utils.IronSourceStorageUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private String f11822a;

    public f(String str) {
        this.f11822a = str;
    }

    private d a() throws Exception {
        d dVar = new d(this.f11822a, "metadata.json");
        if (!dVar.exists()) {
            a(dVar);
        }
        return dVar;
    }

    private void a(d dVar) throws Exception {
        IronSourceStorageUtils.saveFile(new JSONObject().toString().getBytes(), dVar.getPath());
    }

    private boolean a(JSONObject jSONObject) throws Exception {
        return IronSourceStorageUtils.saveFile(jSONObject.toString().getBytes(), a().getPath()) != 0;
    }

    synchronized boolean a(String str) throws Exception {
        JSONObject b2 = b();
        if (!b2.has(str)) {
            return true;
        }
        b2.remove(str);
        return a(b2);
    }

    synchronized boolean a(String str, JSONObject jSONObject) throws Exception {
        JSONObject b2;
        b2 = b();
        b2.put(str, jSONObject);
        return a(b2);
    }

    boolean a(ArrayList<d> arrayList) throws Exception {
        Iterator<d> it = arrayList.iterator();
        boolean z = true;
        while (it.hasNext()) {
            if (!a(it.next().getName())) {
                z = false;
            }
        }
        return z;
    }

    synchronized JSONObject b() throws Exception {
        return new JSONObject(IronSourceStorageUtils.readFile(a()));
    }

    synchronized boolean b(String str, JSONObject jSONObject) throws Exception {
        JSONObject b2;
        b2 = b();
        JSONObject optJSONObject = b2.optJSONObject(str);
        if (optJSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                optJSONObject.putOpt(next, jSONObject.opt(next));
            }
        } else {
            b2.putOpt(str, jSONObject);
        }
        return a(b2);
    }
}

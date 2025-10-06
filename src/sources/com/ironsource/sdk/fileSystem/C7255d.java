package com.ironsource.sdk.fileSystem;

import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.fileSystem.d */
/* loaded from: classes3.dex */
public class C7255d extends File {
    public C7255d(String str) {
        super(str);
    }

    public C7255d(String str, String str2) {
        super(str, str2);
    }

    /* renamed from: a */
    public JSONObject m23563a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", getName());
        jSONObject.put("path", getPath());
        jSONObject.put("lastModified", lastModified());
        if (isFile()) {
            jSONObject.put("size", length());
        }
        return jSONObject;
    }

    @Override // java.io.File
    public String toString() {
        return "ISNFile(name: " + getName() + ", path: " + getPath() + ", isFile: " + isFile() + ", isDirectory: " + isDirectory() + ", lastModified: " + lastModified() + ", length: " + length() + ")";
    }
}

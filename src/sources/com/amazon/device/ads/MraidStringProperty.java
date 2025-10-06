package com.amazon.device.ads;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: MraidProperty.java */
/* loaded from: classes.dex */
class MraidStringProperty extends MraidProperty {
    String value;

    MraidStringProperty(String str) {
        super(str);
    }

    String getValue() {
        return this.value;
    }

    @Override // com.amazon.device.ads.MraidProperty
    void formJSON(JSONObject jSONObject) throws JSONException {
        jSONObject.put(this.name, getValue());
    }
}

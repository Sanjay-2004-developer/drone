package sg.bigo.ads.core.p492a;

import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONObject;
import sg.bigo.ads.common.utils.C9132q;

/* renamed from: sg.bigo.ads.core.a.g */
/* loaded from: classes4.dex */
final class C9226g {

    /* renamed from: a */
    final long f27180a;

    /* renamed from: b */
    final int f27181b;

    /* renamed from: c */
    final String f27182c;

    /* renamed from: d */
    final List<String> f27183d = new ArrayList();

    public C9226g(JSONObject jSONObject) {
        this.f27180a = jSONObject.optLong("timestamp");
        this.f27181b = jSONObject.optInt("next_index");
        this.f27182c = jSONObject.optString("next_key");
        JSONArray optJSONArray = jSONObject.optJSONArray("apps");
        if (optJSONArray != null) {
            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                String optString = optJSONArray.optString(i2);
                if (!C9132q.m30789a((CharSequence) optString)) {
                    this.f27183d.add(optString);
                }
            }
        }
    }

    public final String toString() {
        return "AppListImpl{mTimestamp=" + this.f27180a + ", mNextIndex=" + this.f27181b + ", mNextKey='" + this.f27182c + "', mAppPackageNames=" + this.f27183d + AbstractJsonLexerKt.END_OBJ;
    }
}

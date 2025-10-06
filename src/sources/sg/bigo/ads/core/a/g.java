package sg.bigo.ads.core.a;

import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONObject;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes4.dex */
final class g {

    /* renamed from: a, reason: collision with root package name */
    final long f19316a;

    /* renamed from: b, reason: collision with root package name */
    final int f19317b;

    /* renamed from: c, reason: collision with root package name */
    final String f19318c;

    /* renamed from: d, reason: collision with root package name */
    final List<String> f19319d = new ArrayList();

    public g(JSONObject jSONObject) {
        this.f19316a = jSONObject.optLong("timestamp");
        this.f19317b = jSONObject.optInt("next_index");
        this.f19318c = jSONObject.optString("next_key");
        JSONArray optJSONArray = jSONObject.optJSONArray("apps");
        if (optJSONArray != null) {
            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                String optString = optJSONArray.optString(i2);
                if (!q.a((CharSequence) optString)) {
                    this.f19319d.add(optString);
                }
            }
        }
    }

    public final String toString() {
        return "AppListImpl{mTimestamp=" + this.f19316a + ", mNextIndex=" + this.f19317b + ", mNextKey='" + this.f19318c + "', mAppPackageNames=" + this.f19319d + AbstractJsonLexerKt.END_OBJ;
    }
}

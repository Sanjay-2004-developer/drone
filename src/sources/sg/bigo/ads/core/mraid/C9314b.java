package sg.bigo.ads.core.mraid;

import android.graphics.Rect;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: sg.bigo.ads.core.mraid.b */
/* loaded from: classes4.dex */
final class C9314b {

    /* renamed from: a */
    final float f27635a;

    /* renamed from: b */
    final Rect f27636b;

    /* renamed from: c */
    final List<Rect> f27637c;

    C9314b(float f2, Rect rect, List<Rect> list) {
        this.f27635a = f2;
        this.f27636b = rect;
        this.f27637c = list;
    }

    /* renamed from: a */
    static JSONArray m31390a(List<Rect> list) {
        if (list == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<Rect> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(m31391a(it.next()));
        }
        return jSONArray;
    }

    /* renamed from: a */
    static JSONObject m31391a(Rect rect) {
        if (rect == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", rect.left);
            jSONObject.put("y", rect.top);
            jSONObject.put("width", rect.width());
            jSONObject.put("height", rect.height());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}

package sg.bigo.ads.controller.p484c;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import sg.bigo.ads.api.core.InterfaceC9007c;

/* renamed from: sg.bigo.ads.controller.c.f */
/* loaded from: classes4.dex */
public final class C9172f implements InterfaceC9007c.a {

    /* renamed from: a */
    private final int f26824a;

    /* renamed from: b */
    private final int f26825b;

    /* renamed from: c */
    private final List<Object> f26826c = new ArrayList();

    public C9172f(JSONObject jSONObject) {
        this.f26824a = jSONObject.optInt(CampaignEx.JSON_KEY_CLICK_MODE, 2);
        this.f26825b = jSONObject.optInt("wrong_click_time", 500);
        JSONArray optJSONArray = jSONObject.optJSONArray("reconfirm_click_region");
        if (optJSONArray != null) {
            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                if (optJSONObject != null) {
                    this.f26826c.add(new C9173g(optJSONObject));
                }
            }
        }
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c.a
    /* renamed from: a */
    public final int mo30129a() {
        return this.f26824a;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9007c.a
    /* renamed from: b */
    public final int mo30130b() {
        return this.f26825b;
    }
}

package com.bytedance.sdk.openadsdk.core.g;

import com.bytedance.sdk.openadsdk.core.g.b.c;
import com.bytedance.sdk.openadsdk.core.g.c.a;
import com.bytedance.sdk.openadsdk.core.model.q;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: VastResource.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    protected int f6103a;

    /* renamed from: b, reason: collision with root package name */
    protected int f6104b;

    /* renamed from: c, reason: collision with root package name */
    protected a.EnumC0142a f6105c;

    /* renamed from: d, reason: collision with root package name */
    protected a.b f6106d;

    /* renamed from: e, reason: collision with root package name */
    protected String f6107e;

    /* renamed from: f, reason: collision with root package name */
    protected List<com.bytedance.sdk.openadsdk.core.g.b.c> f6108f;

    /* renamed from: g, reason: collision with root package name */
    protected List<com.bytedance.sdk.openadsdk.core.g.b.c> f6109g;

    /* renamed from: h, reason: collision with root package name */
    protected String f6110h;

    /* renamed from: j, reason: collision with root package name */
    private String f6112j;

    /* renamed from: l, reason: collision with root package name */
    private q f6114l;

    /* renamed from: k, reason: collision with root package name */
    private final AtomicBoolean f6113k = new AtomicBoolean(false);

    /* renamed from: i, reason: collision with root package name */
    protected String f6111i = "endcard_click";

    public c(int i2, int i3, a.EnumC0142a enumC0142a, a.b bVar, String str, List<com.bytedance.sdk.openadsdk.core.g.b.c> list, List<com.bytedance.sdk.openadsdk.core.g.b.c> list2, String str2) {
        this.f6108f = new ArrayList();
        this.f6109g = new ArrayList();
        this.f6103a = i2;
        this.f6104b = i3;
        this.f6105c = enumC0142a;
        this.f6106d = bVar;
        this.f6107e = str;
        this.f6108f = list;
        this.f6109g = list2;
        this.f6110h = str2;
    }

    public int b() {
        return this.f6103a;
    }

    public int c() {
        return this.f6104b;
    }

    public void a(long j2) {
        com.bytedance.sdk.openadsdk.core.g.b.c.a(this.f6108f, null, j2, this.f6112j, new c.b(this.f6111i, this.f6114l));
    }

    public void b(long j2) {
        if (this.f6113k.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.core.g.b.c.b(this.f6109g, null, j2, this.f6112j);
        }
    }

    public static float a(int i2, int i3, int i4, int i5, a.b bVar, a.EnumC0142a enumC0142a) {
        if (i3 == 0 || i5 == 0) {
            return 0.0f;
        }
        float f2 = i2;
        float f3 = i4;
        return a(bVar, enumC0142a) / ((Math.abs((f2 / i3) - (f3 / i5)) + Math.abs((f2 - f3) / f2)) + 1.0f);
    }

    /* compiled from: VastResource.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.g.c$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6115a;

        static {
            int[] iArr = new int[a.b.values().length];
            f6115a = iArr;
            try {
                iArr[a.b.STATIC_RESOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6115a[a.b.HTML_RESOURCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6115a[a.b.IFRAME_RESOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static float a(a.b bVar, a.EnumC0142a enumC0142a) {
        int i2 = AnonymousClass1.f6115a[bVar.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                return i2 != 3 ? 0.0f : 1.0f;
            }
            return 1.2f;
        }
        if (a.EnumC0142a.JAVASCRIPT.equals(enumC0142a)) {
            return 1.0f;
        }
        return a.EnumC0142a.IMAGE.equals(enumC0142a) ? 0.8f : 0.0f;
    }

    public String d() {
        int i2 = AnonymousClass1.f6115a[this.f6106d.ordinal()];
        if (i2 == 1) {
            if (this.f6105c == a.EnumC0142a.IMAGE) {
                return "<html><head></head><body style=\"margin:0;padding:0\"><img src=\"" + this.f6107e + "\" width=\"100%\" style=\"max-width:100%;max-height:100%;\" /></body></html>";
            }
            if (this.f6105c != a.EnumC0142a.JAVASCRIPT) {
                return null;
            }
            return "<script src=\"" + this.f6107e + "\"></script>";
        }
        if (i2 == 2) {
            return this.f6107e;
        }
        if (i2 != 3) {
            return null;
        }
        return "<iframe frameborder=\"0\" scrolling=\"no\" marginheight=\"0\" marginwidth=\"0\" style=\"border: 0px; margin: 0px;\" width=\"" + this.f6103a + "\" height=\"" + this.f6104b + "\" src=\"" + this.f6107e + "\"></iframe>";
    }

    public String e() {
        if (this.f6106d == a.b.STATIC_RESOURCE && this.f6105c == a.EnumC0142a.IMAGE) {
            return this.f6107e;
        }
        return null;
    }

    public String f() {
        return this.f6107e;
    }

    public void a(String str) {
        this.f6112j = str;
    }

    public static c b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int optInt = jSONObject.optInt("width");
        int optInt2 = jSONObject.optInt("height");
        String optString = jSONObject.optString("creativeType", a.EnumC0142a.NONE.toString());
        String optString2 = jSONObject.optString("resourceType", a.b.HTML_RESOURCE.toString());
        String optString3 = jSONObject.optString("contentUrl");
        String optString4 = jSONObject.optString("clickThroughUri");
        JSONArray optJSONArray = jSONObject.optJSONArray("clickTrackers");
        JSONArray optJSONArray2 = jSONObject.optJSONArray("creativeViewTrackers");
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
            arrayList.add(new c.a(optJSONArray.optString(i2)).a());
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
            arrayList2.add(new c.a(optJSONArray2.optString(i3)).a());
        }
        return new c(optInt, optInt2, a.EnumC0142a.valueOf(optString), a.b.valueOf(optString2), optString3, arrayList, arrayList2, optString4);
    }

    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", this.f6103a);
        jSONObject.put("height", this.f6104b);
        jSONObject.put("creativeType", this.f6105c.toString());
        jSONObject.put("resourceType", this.f6106d.toString());
        jSONObject.put("contentUrl", this.f6107e);
        jSONObject.put("clickThroughUri", this.f6110h);
        jSONObject.put("clickTrackers", com.bytedance.sdk.openadsdk.core.g.b.c.a(this.f6108f));
        jSONObject.put("creativeViewTrackers", com.bytedance.sdk.openadsdk.core.g.b.c.a(this.f6109g));
        return jSONObject;
    }

    public void a(q qVar) {
        this.f6114l = qVar;
    }
}

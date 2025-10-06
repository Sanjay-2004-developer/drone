package com.bytedance.sdk.openadsdk.core.p246g;

import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.p246g.p249b.C2909c;
import com.bytedance.sdk.openadsdk.core.p246g.p250c.C2911a;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: VastResource.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.g.c */
/* loaded from: classes2.dex */
public class C2910c {

    /* renamed from: a */
    protected int f11057a;

    /* renamed from: b */
    protected int f11058b;

    /* renamed from: c */
    protected C2911a.a f11059c;

    /* renamed from: d */
    protected C2911a.b f11060d;

    /* renamed from: e */
    protected String f11061e;

    /* renamed from: f */
    protected List<C2909c> f11062f;

    /* renamed from: g */
    protected List<C2909c> f11063g;

    /* renamed from: h */
    protected String f11064h;

    /* renamed from: j */
    private String f11066j;

    /* renamed from: l */
    private AbstractC2944q f11068l;

    /* renamed from: k */
    private final AtomicBoolean f11067k = new AtomicBoolean(false);

    /* renamed from: i */
    protected String f11065i = "endcard_click";

    public C2910c(int i2, int i3, C2911a.a aVar, C2911a.b bVar, String str, List<C2909c> list, List<C2909c> list2, String str2) {
        this.f11062f = new ArrayList();
        this.f11063g = new ArrayList();
        this.f11057a = i2;
        this.f11058b = i3;
        this.f11059c = aVar;
        this.f11060d = bVar;
        this.f11061e = str;
        this.f11062f = list;
        this.f11063g = list2;
        this.f11064h = str2;
    }

    /* renamed from: b */
    public int m15777b() {
        return this.f11057a;
    }

    /* renamed from: c */
    public int m15779c() {
        return this.f11058b;
    }

    /* renamed from: a */
    public void m15774a(long j2) {
        C2909c.m15756a(this.f11062f, null, j2, this.f11066j, new C2909c.b(this.f11065i, this.f11068l));
    }

    /* renamed from: b */
    public void m15778b(long j2) {
        if (this.f11067k.compareAndSet(false, true)) {
            C2909c.m15761b(this.f11063g, null, j2, this.f11066j);
        }
    }

    /* renamed from: a */
    public static float m15771a(int i2, int i3, int i4, int i5, C2911a.b bVar, C2911a.a aVar) {
        if (i3 == 0 || i5 == 0) {
            return 0.0f;
        }
        float f2 = i2;
        float f3 = i4;
        return m15772a(bVar, aVar) / ((Math.abs((f2 / i3) - (f3 / i5)) + Math.abs((f2 - f3) / f2)) + 1.0f);
    }

    /* compiled from: VastResource.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.g.c$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f11069a;

        static {
            int[] iArr = new int[C2911a.b.values().length];
            f11069a = iArr;
            try {
                iArr[C2911a.b.STATIC_RESOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11069a[C2911a.b.HTML_RESOURCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11069a[C2911a.b.IFRAME_RESOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a */
    private static float m15772a(C2911a.b bVar, C2911a.a aVar) {
        int i2 = AnonymousClass1.f11069a[bVar.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                return i2 != 3 ? 0.0f : 1.0f;
            }
            return 1.2f;
        }
        if (C2911a.a.JAVASCRIPT.equals(aVar)) {
            return 1.0f;
        }
        return C2911a.a.IMAGE.equals(aVar) ? 0.8f : 0.0f;
    }

    /* renamed from: d */
    public String m15780d() {
        int i2 = AnonymousClass1.f11069a[this.f11060d.ordinal()];
        if (i2 == 1) {
            if (this.f11059c == C2911a.a.IMAGE) {
                return "<html><head></head><body style=\"margin:0;padding:0\"><img src=\"" + this.f11061e + "\" width=\"100%\" style=\"max-width:100%;max-height:100%;\" /></body></html>";
            }
            if (this.f11059c != C2911a.a.JAVASCRIPT) {
                return null;
            }
            return "<script src=\"" + this.f11061e + "\"></script>";
        }
        if (i2 == 2) {
            return this.f11061e;
        }
        if (i2 != 3) {
            return null;
        }
        return "<iframe frameborder=\"0\" scrolling=\"no\" marginheight=\"0\" marginwidth=\"0\" style=\"border: 0px; margin: 0px;\" width=\"" + this.f11057a + "\" height=\"" + this.f11058b + "\" src=\"" + this.f11061e + "\"></iframe>";
    }

    /* renamed from: e */
    public String m15781e() {
        if (this.f11060d == C2911a.b.STATIC_RESOURCE && this.f11059c == C2911a.a.IMAGE) {
            return this.f11061e;
        }
        return null;
    }

    /* renamed from: f */
    public String m15782f() {
        return this.f11061e;
    }

    /* renamed from: a */
    public void m15776a(String str) {
        this.f11066j = str;
    }

    /* renamed from: b */
    public static C2910c m15773b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int optInt = jSONObject.optInt("width");
        int optInt2 = jSONObject.optInt("height");
        String optString = jSONObject.optString("creativeType", C2911a.a.NONE.toString());
        String optString2 = jSONObject.optString("resourceType", C2911a.b.HTML_RESOURCE.toString());
        String optString3 = jSONObject.optString("contentUrl");
        String optString4 = jSONObject.optString("clickThroughUri");
        JSONArray optJSONArray = jSONObject.optJSONArray("clickTrackers");
        JSONArray optJSONArray2 = jSONObject.optJSONArray("creativeViewTrackers");
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
            arrayList.add(new C2909c.a(optJSONArray.optString(i2)).m15770a());
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
            arrayList2.add(new C2909c.a(optJSONArray2.optString(i3)).m15770a());
        }
        return new C2910c(optInt, optInt2, C2911a.a.valueOf(optString), C2911a.b.valueOf(optString2), optString3, arrayList, arrayList2, optString4);
    }

    /* renamed from: a */
    public JSONObject mo15740a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", this.f11057a);
        jSONObject.put("height", this.f11058b);
        jSONObject.put("creativeType", this.f11059c.toString());
        jSONObject.put("resourceType", this.f11060d.toString());
        jSONObject.put("contentUrl", this.f11061e);
        jSONObject.put("clickThroughUri", this.f11064h);
        jSONObject.put("clickTrackers", C2909c.m15754a(this.f11062f));
        jSONObject.put("creativeViewTrackers", C2909c.m15754a(this.f11063g));
        return jSONObject;
    }

    /* renamed from: a */
    public void m15775a(AbstractC2944q abstractC2944q) {
        this.f11068l = abstractC2944q;
    }
}

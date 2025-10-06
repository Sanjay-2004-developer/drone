package com.bytedance.sdk.openadsdk.core.model;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.core.b.c;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ClickEventModel.java */
/* loaded from: classes2.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private final int[] f6291a;

    /* renamed from: b, reason: collision with root package name */
    private final int[] f6292b;

    /* renamed from: c, reason: collision with root package name */
    private final int[] f6293c;

    /* renamed from: d, reason: collision with root package name */
    private final int[] f6294d;

    /* renamed from: e, reason: collision with root package name */
    private final float f6295e;

    /* renamed from: f, reason: collision with root package name */
    private final float f6296f;

    /* renamed from: g, reason: collision with root package name */
    private final float f6297g;

    /* renamed from: h, reason: collision with root package name */
    private final float f6298h;

    /* renamed from: i, reason: collision with root package name */
    private final long f6299i;

    /* renamed from: j, reason: collision with root package name */
    private final long f6300j;

    /* renamed from: k, reason: collision with root package name */
    private final int f6301k;

    /* renamed from: l, reason: collision with root package name */
    private final int f6302l;

    /* renamed from: m, reason: collision with root package name */
    private final int f6303m;

    /* renamed from: n, reason: collision with root package name */
    private final int f6304n;

    /* renamed from: o, reason: collision with root package name */
    private final SparseArray<c.a> f6305o;

    /* renamed from: p, reason: collision with root package name */
    private final int f6306p;

    /* renamed from: q, reason: collision with root package name */
    private final JSONObject f6307q;

    /* renamed from: r, reason: collision with root package name */
    private final String f6308r;

    private i(a aVar) {
        this.f6291a = aVar.f6319k;
        this.f6292b = aVar.f6320l;
        this.f6294d = aVar.f6321m;
        this.f6293c = aVar.f6318j;
        this.f6295e = aVar.f6317i;
        this.f6296f = aVar.f6316h;
        this.f6297g = aVar.f6315g;
        this.f6298h = aVar.f6314f;
        this.f6299i = aVar.f6313e;
        this.f6300j = aVar.f6312d;
        this.f6301k = aVar.f6322n;
        this.f6302l = aVar.f6323o;
        this.f6303m = aVar.f6324p;
        this.f6304n = aVar.f6326r;
        this.f6305o = aVar.f6325q;
        this.f6308r = aVar.f6327s;
        this.f6306p = aVar.t;
        this.f6307q = aVar.u;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            int[] iArr = this.f6291a;
            if (iArr != null && iArr.length == 2) {
                jSONObject.putOpt("ad_x", Integer.valueOf(iArr[0])).putOpt("ad_y", Integer.valueOf(this.f6291a[1]));
            }
            int[] iArr2 = this.f6292b;
            if (iArr2 != null && iArr2.length == 2) {
                jSONObject.putOpt("width", Integer.valueOf(iArr2[0])).putOpt("height", Integer.valueOf(this.f6292b[1]));
            }
            int[] iArr3 = this.f6293c;
            if (iArr3 != null && iArr3.length == 2) {
                jSONObject.putOpt("button_x", Integer.valueOf(iArr3[0])).putOpt("button_y", Integer.valueOf(this.f6293c[1]));
            }
            int[] iArr4 = this.f6294d;
            if (iArr4 != null && iArr4.length == 2) {
                jSONObject.putOpt("button_width", Integer.valueOf(iArr4[0])).putOpt("button_height", Integer.valueOf(this.f6294d[1]));
            }
            jSONObject.putOpt("down_x", Float.toString(this.f6295e)).putOpt("down_y", Float.toString(this.f6296f)).putOpt("up_x", Float.toString(this.f6297g)).putOpt("up_y", Float.toString(this.f6298h)).putOpt("down_time", Long.valueOf(this.f6299i)).putOpt("up_time", Long.valueOf(this.f6300j)).putOpt("toolType", Integer.valueOf(this.f6301k)).putOpt("deviceId", Integer.valueOf(this.f6302l)).putOpt("source", Integer.valueOf(this.f6303m)).putOpt("ft", a(this.f6305o, this.f6304n)).putOpt("click_area_type", this.f6308r);
            int i2 = this.f6306p;
            if (i2 > 0) {
                jSONObject.putOpt("areaType", Integer.valueOf(i2));
            }
            JSONObject jSONObject2 = this.f6307q;
            if (jSONObject2 != null) {
                jSONObject.putOpt("rectInfo", jSONObject2);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static JSONObject a(SparseArray<c.a> sparseArray, int i2) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            if (sparseArray != null) {
                for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                    c.a valueAt = sparseArray.valueAt(i3);
                    if (valueAt != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.putOpt("force", Double.valueOf(valueAt.f5865c)).putOpt("mr", Double.valueOf(valueAt.f5864b)).putOpt("phase", Integer.valueOf(valueAt.f5863a)).putOpt("ts", Long.valueOf(valueAt.f5866d));
                        jSONArray.put(jSONObject2);
                        jSONObject.putOpt("ftc", Integer.valueOf(i2)).putOpt("info", jSONArray);
                    }
                }
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* compiled from: ClickEventModel.java */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        float f6309a;

        /* renamed from: b, reason: collision with root package name */
        int f6310b;

        /* renamed from: c, reason: collision with root package name */
        float f6311c;

        /* renamed from: d, reason: collision with root package name */
        private long f6312d;

        /* renamed from: e, reason: collision with root package name */
        private long f6313e;

        /* renamed from: f, reason: collision with root package name */
        private float f6314f;

        /* renamed from: g, reason: collision with root package name */
        private float f6315g;

        /* renamed from: h, reason: collision with root package name */
        private float f6316h;

        /* renamed from: i, reason: collision with root package name */
        private float f6317i;

        /* renamed from: j, reason: collision with root package name */
        private int[] f6318j;

        /* renamed from: k, reason: collision with root package name */
        private int[] f6319k;

        /* renamed from: l, reason: collision with root package name */
        private int[] f6320l;

        /* renamed from: m, reason: collision with root package name */
        private int[] f6321m;

        /* renamed from: n, reason: collision with root package name */
        private int f6322n;

        /* renamed from: o, reason: collision with root package name */
        private int f6323o;

        /* renamed from: p, reason: collision with root package name */
        private int f6324p;

        /* renamed from: q, reason: collision with root package name */
        private SparseArray<c.a> f6325q;

        /* renamed from: r, reason: collision with root package name */
        private int f6326r;

        /* renamed from: s, reason: collision with root package name */
        private String f6327s;
        private int t;
        private JSONObject u;

        public a a(int i2) {
            this.t = i2;
            return this;
        }

        public a a(JSONObject jSONObject) {
            this.u = jSONObject;
            return this;
        }

        public a b(int i2) {
            this.f6326r = i2;
            return this;
        }

        public a a(SparseArray<c.a> sparseArray) {
            this.f6325q = sparseArray;
            return this;
        }

        public a a(float f2) {
            this.f6309a = f2;
            return this;
        }

        public a c(int i2) {
            this.f6310b = i2;
            return this;
        }

        public a b(float f2) {
            this.f6311c = f2;
            return this;
        }

        public a a(long j2) {
            this.f6312d = j2;
            return this;
        }

        public a b(long j2) {
            this.f6313e = j2;
            return this;
        }

        public a c(float f2) {
            this.f6314f = f2;
            return this;
        }

        public a d(float f2) {
            this.f6315g = f2;
            return this;
        }

        public a e(float f2) {
            this.f6316h = f2;
            return this;
        }

        public a f(float f2) {
            this.f6317i = f2;
            return this;
        }

        public a a(int[] iArr) {
            this.f6318j = iArr;
            return this;
        }

        public a b(int[] iArr) {
            this.f6319k = iArr;
            return this;
        }

        public a c(int[] iArr) {
            this.f6320l = iArr;
            return this;
        }

        public a d(int[] iArr) {
            this.f6321m = iArr;
            return this;
        }

        public a d(int i2) {
            this.f6322n = i2;
            return this;
        }

        public a e(int i2) {
            this.f6323o = i2;
            return this;
        }

        public a f(int i2) {
            this.f6324p = i2;
            return this;
        }

        public a a(String str) {
            this.f6327s = str;
            return this;
        }

        public i a() {
            return new i(this);
        }
    }
}

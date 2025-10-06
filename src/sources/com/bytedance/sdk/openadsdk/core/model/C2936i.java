package com.bytedance.sdk.openadsdk.core.model;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ClickEventModel.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.model.i */
/* loaded from: classes2.dex */
public class C2936i {

    /* renamed from: a */
    private final int[] f11250a;

    /* renamed from: b */
    private final int[] f11251b;

    /* renamed from: c */
    private final int[] f11252c;

    /* renamed from: d */
    private final int[] f11253d;

    /* renamed from: e */
    private final float f11254e;

    /* renamed from: f */
    private final float f11255f;

    /* renamed from: g */
    private final float f11256g;

    /* renamed from: h */
    private final float f11257h;

    /* renamed from: i */
    private final long f11258i;

    /* renamed from: j */
    private final long f11259j;

    /* renamed from: k */
    private final int f11260k;

    /* renamed from: l */
    private final int f11261l;

    /* renamed from: m */
    private final int f11262m;

    /* renamed from: n */
    private final int f11263n;

    /* renamed from: o */
    private final SparseArray<AbstractViewOnClickListenerC2858c.a> f11264o;

    /* renamed from: p */
    private final int f11265p;

    /* renamed from: q */
    private final JSONObject f11266q;

    /* renamed from: r */
    private final String f11267r;

    private C2936i(a aVar) {
        this.f11250a = aVar.f11278k;
        this.f11251b = aVar.f11279l;
        this.f11253d = aVar.f11280m;
        this.f11252c = aVar.f11277j;
        this.f11254e = aVar.f11276i;
        this.f11255f = aVar.f11275h;
        this.f11256g = aVar.f11274g;
        this.f11257h = aVar.f11273f;
        this.f11258i = aVar.f11272e;
        this.f11259j = aVar.f11271d;
        this.f11260k = aVar.f11281n;
        this.f11261l = aVar.f11282o;
        this.f11262m = aVar.f11283p;
        this.f11263n = aVar.f11285r;
        this.f11264o = aVar.f11284q;
        this.f11267r = aVar.f11286s;
        this.f11265p = aVar.f11287t;
        this.f11266q = aVar.f11288u;
    }

    /* renamed from: a */
    public JSONObject m16045a() {
        JSONObject jSONObject = new JSONObject();
        try {
            int[] iArr = this.f11250a;
            if (iArr != null && iArr.length == 2) {
                jSONObject.putOpt("ad_x", Integer.valueOf(iArr[0])).putOpt("ad_y", Integer.valueOf(this.f11250a[1]));
            }
            int[] iArr2 = this.f11251b;
            if (iArr2 != null && iArr2.length == 2) {
                jSONObject.putOpt("width", Integer.valueOf(iArr2[0])).putOpt("height", Integer.valueOf(this.f11251b[1]));
            }
            int[] iArr3 = this.f11252c;
            if (iArr3 != null && iArr3.length == 2) {
                jSONObject.putOpt("button_x", Integer.valueOf(iArr3[0])).putOpt("button_y", Integer.valueOf(this.f11252c[1]));
            }
            int[] iArr4 = this.f11253d;
            if (iArr4 != null && iArr4.length == 2) {
                jSONObject.putOpt("button_width", Integer.valueOf(iArr4[0])).putOpt("button_height", Integer.valueOf(this.f11253d[1]));
            }
            jSONObject.putOpt("down_x", Float.toString(this.f11254e)).putOpt("down_y", Float.toString(this.f11255f)).putOpt("up_x", Float.toString(this.f11256g)).putOpt("up_y", Float.toString(this.f11257h)).putOpt("down_time", Long.valueOf(this.f11258i)).putOpt("up_time", Long.valueOf(this.f11259j)).putOpt("toolType", Integer.valueOf(this.f11260k)).putOpt("deviceId", Integer.valueOf(this.f11261l)).putOpt("source", Integer.valueOf(this.f11262m)).putOpt("ft", m16044a(this.f11264o, this.f11263n)).putOpt("click_area_type", this.f11267r);
            int i2 = this.f11265p;
            if (i2 > 0) {
                jSONObject.putOpt("areaType", Integer.valueOf(i2));
            }
            JSONObject jSONObject2 = this.f11266q;
            if (jSONObject2 != null) {
                jSONObject.putOpt("rectInfo", jSONObject2);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static JSONObject m16044a(SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray, int i2) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            if (sparseArray != null) {
                for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                    AbstractViewOnClickListenerC2858c.a valueAt = sparseArray.valueAt(i3);
                    if (valueAt != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.putOpt("force", Double.valueOf(valueAt.f10818c)).putOpt("mr", Double.valueOf(valueAt.f10817b)).putOpt("phase", Integer.valueOf(valueAt.f10816a)).putOpt("ts", Long.valueOf(valueAt.f10819d));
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
    /* renamed from: com.bytedance.sdk.openadsdk.core.model.i$a */
    public static class a {

        /* renamed from: a */
        float f11268a;

        /* renamed from: b */
        int f11269b;

        /* renamed from: c */
        float f11270c;

        /* renamed from: d */
        private long f11271d;

        /* renamed from: e */
        private long f11272e;

        /* renamed from: f */
        private float f11273f;

        /* renamed from: g */
        private float f11274g;

        /* renamed from: h */
        private float f11275h;

        /* renamed from: i */
        private float f11276i;

        /* renamed from: j */
        private int[] f11277j;

        /* renamed from: k */
        private int[] f11278k;

        /* renamed from: l */
        private int[] f11279l;

        /* renamed from: m */
        private int[] f11280m;

        /* renamed from: n */
        private int f11281n;

        /* renamed from: o */
        private int f11282o;

        /* renamed from: p */
        private int f11283p;

        /* renamed from: q */
        private SparseArray<AbstractViewOnClickListenerC2858c.a> f11284q;

        /* renamed from: r */
        private int f11285r;

        /* renamed from: s */
        private String f11286s;

        /* renamed from: t */
        private int f11287t;

        /* renamed from: u */
        private JSONObject f11288u;

        /* renamed from: a */
        public a m16065a(int i2) {
            this.f11287t = i2;
            return this;
        }

        /* renamed from: a */
        public a m16069a(JSONObject jSONObject) {
            this.f11288u = jSONObject;
            return this;
        }

        /* renamed from: b */
        public a m16073b(int i2) {
            this.f11285r = i2;
            return this;
        }

        /* renamed from: a */
        public a m16067a(SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray) {
            this.f11284q = sparseArray;
            return this;
        }

        /* renamed from: a */
        public a m16064a(float f2) {
            this.f11268a = f2;
            return this;
        }

        /* renamed from: c */
        public a m16077c(int i2) {
            this.f11269b = i2;
            return this;
        }

        /* renamed from: b */
        public a m16072b(float f2) {
            this.f11270c = f2;
            return this;
        }

        /* renamed from: a */
        public a m16066a(long j2) {
            this.f11271d = j2;
            return this;
        }

        /* renamed from: b */
        public a m16074b(long j2) {
            this.f11272e = j2;
            return this;
        }

        /* renamed from: c */
        public a m16076c(float f2) {
            this.f11273f = f2;
            return this;
        }

        /* renamed from: d */
        public a m16079d(float f2) {
            this.f11274g = f2;
            return this;
        }

        /* renamed from: e */
        public a m16082e(float f2) {
            this.f11275h = f2;
            return this;
        }

        /* renamed from: f */
        public a m16084f(float f2) {
            this.f11276i = f2;
            return this;
        }

        /* renamed from: a */
        public a m16070a(int[] iArr) {
            this.f11277j = iArr;
            return this;
        }

        /* renamed from: b */
        public a m16075b(int[] iArr) {
            this.f11278k = iArr;
            return this;
        }

        /* renamed from: c */
        public a m16078c(int[] iArr) {
            this.f11279l = iArr;
            return this;
        }

        /* renamed from: d */
        public a m16081d(int[] iArr) {
            this.f11280m = iArr;
            return this;
        }

        /* renamed from: d */
        public a m16080d(int i2) {
            this.f11281n = i2;
            return this;
        }

        /* renamed from: e */
        public a m16083e(int i2) {
            this.f11282o = i2;
            return this;
        }

        /* renamed from: f */
        public a m16085f(int i2) {
            this.f11283p = i2;
            return this;
        }

        /* renamed from: a */
        public a m16068a(String str) {
            this.f11286s = str;
            return this;
        }

        /* renamed from: a */
        public C2936i m16071a() {
            return new C2936i(this);
        }
    }
}

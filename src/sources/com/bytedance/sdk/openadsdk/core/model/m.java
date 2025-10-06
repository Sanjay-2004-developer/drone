package com.bytedance.sdk.openadsdk.core.model;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.core.b.c;
import org.json.JSONObject;

/* compiled from: DynamicClickInfo.java */
/* loaded from: classes2.dex */
public class m implements com.bytedance.sdk.component.adexpress.c {

    /* renamed from: a, reason: collision with root package name */
    public final float f6336a;

    /* renamed from: b, reason: collision with root package name */
    public final float f6337b;

    /* renamed from: c, reason: collision with root package name */
    public final float f6338c;

    /* renamed from: d, reason: collision with root package name */
    public final float f6339d;

    /* renamed from: e, reason: collision with root package name */
    public final long f6340e;

    /* renamed from: f, reason: collision with root package name */
    public final long f6341f;

    /* renamed from: g, reason: collision with root package name */
    public final int f6342g;

    /* renamed from: h, reason: collision with root package name */
    public final int f6343h;

    /* renamed from: i, reason: collision with root package name */
    public final int f6344i;

    /* renamed from: j, reason: collision with root package name */
    public final int f6345j;

    /* renamed from: k, reason: collision with root package name */
    public final String f6346k;

    /* renamed from: l, reason: collision with root package name */
    public int f6347l;

    /* renamed from: m, reason: collision with root package name */
    public JSONObject f6348m;

    /* renamed from: n, reason: collision with root package name */
    public SparseArray<c.a> f6349n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f6350o;

    /* renamed from: p, reason: collision with root package name */
    public int f6351p;

    private m(a aVar) {
        this.f6336a = aVar.f6358g;
        this.f6337b = aVar.f6357f;
        this.f6338c = aVar.f6356e;
        this.f6339d = aVar.f6355d;
        this.f6340e = aVar.f6354c;
        this.f6341f = aVar.f6353b;
        this.f6342g = aVar.f6359h;
        this.f6343h = aVar.f6360i;
        this.f6344i = aVar.f6361j;
        this.f6345j = aVar.f6362k;
        this.f6346k = aVar.f6363l;
        this.f6349n = aVar.f6352a;
        this.f6350o = aVar.f6367p;
        this.f6347l = aVar.f6364m;
        this.f6348m = aVar.f6365n;
        this.f6351p = aVar.f6366o;
    }

    /* compiled from: DynamicClickInfo.java */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        protected SparseArray<c.a> f6352a = new SparseArray<>();

        /* renamed from: b, reason: collision with root package name */
        private long f6353b;

        /* renamed from: c, reason: collision with root package name */
        private long f6354c;

        /* renamed from: d, reason: collision with root package name */
        private float f6355d;

        /* renamed from: e, reason: collision with root package name */
        private float f6356e;

        /* renamed from: f, reason: collision with root package name */
        private float f6357f;

        /* renamed from: g, reason: collision with root package name */
        private float f6358g;

        /* renamed from: h, reason: collision with root package name */
        private int f6359h;

        /* renamed from: i, reason: collision with root package name */
        private int f6360i;

        /* renamed from: j, reason: collision with root package name */
        private int f6361j;

        /* renamed from: k, reason: collision with root package name */
        private int f6362k;

        /* renamed from: l, reason: collision with root package name */
        private String f6363l;

        /* renamed from: m, reason: collision with root package name */
        private int f6364m;

        /* renamed from: n, reason: collision with root package name */
        private JSONObject f6365n;

        /* renamed from: o, reason: collision with root package name */
        private int f6366o;

        /* renamed from: p, reason: collision with root package name */
        private boolean f6367p;

        public a a(int i2) {
            this.f6366o = i2;
            return this;
        }

        public a b(int i2) {
            this.f6364m = i2;
            return this;
        }

        public a a(JSONObject jSONObject) {
            this.f6365n = jSONObject;
            return this;
        }

        public a a(boolean z) {
            this.f6367p = z;
            return this;
        }

        public a a(long j2) {
            this.f6353b = j2;
            return this;
        }

        public a b(long j2) {
            this.f6354c = j2;
            return this;
        }

        public a a(float f2) {
            this.f6355d = f2;
            return this;
        }

        public a b(float f2) {
            this.f6356e = f2;
            return this;
        }

        public a c(float f2) {
            this.f6357f = f2;
            return this;
        }

        public a d(float f2) {
            this.f6358g = f2;
            return this;
        }

        public a c(int i2) {
            this.f6359h = i2;
            return this;
        }

        public a d(int i2) {
            this.f6360i = i2;
            return this;
        }

        public a e(int i2) {
            this.f6361j = i2;
            return this;
        }

        public a f(int i2) {
            this.f6362k = i2;
            return this;
        }

        public a a(String str) {
            this.f6363l = str;
            return this;
        }

        public a a(SparseArray<c.a> sparseArray) {
            this.f6352a = sparseArray;
            return this;
        }

        public m a() {
            return new m(this);
        }
    }
}

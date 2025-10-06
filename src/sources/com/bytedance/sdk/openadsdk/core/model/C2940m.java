package com.bytedance.sdk.openadsdk.core.model;

import android.util.SparseArray;
import com.bytedance.sdk.component.adexpress.InterfaceC2165c;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractViewOnClickListenerC2858c;
import org.json.JSONObject;

/* compiled from: DynamicClickInfo.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.model.m */
/* loaded from: classes2.dex */
public class C2940m implements InterfaceC2165c {

    /* renamed from: a */
    public final float f11297a;

    /* renamed from: b */
    public final float f11298b;

    /* renamed from: c */
    public final float f11299c;

    /* renamed from: d */
    public final float f11300d;

    /* renamed from: e */
    public final long f11301e;

    /* renamed from: f */
    public final long f11302f;

    /* renamed from: g */
    public final int f11303g;

    /* renamed from: h */
    public final int f11304h;

    /* renamed from: i */
    public final int f11305i;

    /* renamed from: j */
    public final int f11306j;

    /* renamed from: k */
    public final String f11307k;

    /* renamed from: l */
    public int f11308l;

    /* renamed from: m */
    public JSONObject f11309m;

    /* renamed from: n */
    public SparseArray<AbstractViewOnClickListenerC2858c.a> f11310n;

    /* renamed from: o */
    public final boolean f11311o;

    /* renamed from: p */
    public int f11312p;

    private C2940m(a aVar) {
        this.f11297a = aVar.f11319g;
        this.f11298b = aVar.f11318f;
        this.f11299c = aVar.f11317e;
        this.f11300d = aVar.f11316d;
        this.f11301e = aVar.f11315c;
        this.f11302f = aVar.f11314b;
        this.f11303g = aVar.f11320h;
        this.f11304h = aVar.f11321i;
        this.f11305i = aVar.f11322j;
        this.f11306j = aVar.f11323k;
        this.f11307k = aVar.f11324l;
        this.f11310n = aVar.f11313a;
        this.f11311o = aVar.f11328p;
        this.f11308l = aVar.f11325m;
        this.f11309m = aVar.f11326n;
        this.f11312p = aVar.f11327o;
    }

    /* compiled from: DynamicClickInfo.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.model.m$a */
    public static class a {

        /* renamed from: a */
        protected SparseArray<AbstractViewOnClickListenerC2858c.a> f11313a = new SparseArray<>();

        /* renamed from: b */
        private long f11314b;

        /* renamed from: c */
        private long f11315c;

        /* renamed from: d */
        private float f11316d;

        /* renamed from: e */
        private float f11317e;

        /* renamed from: f */
        private float f11318f;

        /* renamed from: g */
        private float f11319g;

        /* renamed from: h */
        private int f11320h;

        /* renamed from: i */
        private int f11321i;

        /* renamed from: j */
        private int f11322j;

        /* renamed from: k */
        private int f11323k;

        /* renamed from: l */
        private String f11324l;

        /* renamed from: m */
        private int f11325m;

        /* renamed from: n */
        private JSONObject f11326n;

        /* renamed from: o */
        private int f11327o;

        /* renamed from: p */
        private boolean f11328p;

        /* renamed from: a */
        public a m16117a(int i2) {
            this.f11327o = i2;
            return this;
        }

        /* renamed from: b */
        public a m16125b(int i2) {
            this.f11325m = i2;
            return this;
        }

        /* renamed from: a */
        public a m16121a(JSONObject jSONObject) {
            this.f11326n = jSONObject;
            return this;
        }

        /* renamed from: a */
        public a m16122a(boolean z) {
            this.f11328p = z;
            return this;
        }

        /* renamed from: a */
        public a m16118a(long j2) {
            this.f11314b = j2;
            return this;
        }

        /* renamed from: b */
        public a m16126b(long j2) {
            this.f11315c = j2;
            return this;
        }

        /* renamed from: a */
        public a m16116a(float f2) {
            this.f11316d = f2;
            return this;
        }

        /* renamed from: b */
        public a m16124b(float f2) {
            this.f11317e = f2;
            return this;
        }

        /* renamed from: c */
        public a m16127c(float f2) {
            this.f11318f = f2;
            return this;
        }

        /* renamed from: d */
        public a m16129d(float f2) {
            this.f11319g = f2;
            return this;
        }

        /* renamed from: c */
        public a m16128c(int i2) {
            this.f11320h = i2;
            return this;
        }

        /* renamed from: d */
        public a m16130d(int i2) {
            this.f11321i = i2;
            return this;
        }

        /* renamed from: e */
        public a m16131e(int i2) {
            this.f11322j = i2;
            return this;
        }

        /* renamed from: f */
        public a m16132f(int i2) {
            this.f11323k = i2;
            return this;
        }

        /* renamed from: a */
        public a m16120a(String str) {
            this.f11324l = str;
            return this;
        }

        /* renamed from: a */
        public a m16119a(SparseArray<AbstractViewOnClickListenerC2858c.a> sparseArray) {
            this.f11313a = sparseArray;
            return this;
        }

        /* renamed from: a */
        public C2940m m16123a() {
            return new C2940m(this);
        }
    }
}

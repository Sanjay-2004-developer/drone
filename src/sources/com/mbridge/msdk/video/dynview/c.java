package com.mbridge.msdk.video.dynview;

import android.content.Context;
import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;

/* compiled from: ViewOption.java */
/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private Context f16046a;

    /* renamed from: b, reason: collision with root package name */
    private String f16047b;

    /* renamed from: c, reason: collision with root package name */
    private int f16048c;

    /* renamed from: d, reason: collision with root package name */
    private float f16049d;

    /* renamed from: e, reason: collision with root package name */
    private float f16050e;

    /* renamed from: f, reason: collision with root package name */
    private int f16051f;

    /* renamed from: g, reason: collision with root package name */
    private int f16052g;

    /* renamed from: h, reason: collision with root package name */
    private View f16053h;

    /* renamed from: i, reason: collision with root package name */
    private List<CampaignEx> f16054i;

    /* renamed from: j, reason: collision with root package name */
    private int f16055j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f16056k;

    /* renamed from: l, reason: collision with root package name */
    private List<String> f16057l;

    /* renamed from: m, reason: collision with root package name */
    private int f16058m;

    /* renamed from: n, reason: collision with root package name */
    private String f16059n;

    /* compiled from: ViewOption.java */
    public interface b {
        b a(float f2);

        b a(int i2);

        b a(Context context);

        b a(View view);

        b a(String str);

        b a(List<CampaignEx> list);

        b a(boolean z);

        c a();

        b b(float f2);

        b b(int i2);

        b b(String str);

        b b(List<String> list);

        b c(int i2);

        b d(int i2);

        b e(int i2);
    }

    public final Context a() {
        return this.f16046a;
    }

    public final String b() {
        return this.f16047b;
    }

    public final float c() {
        return this.f16049d;
    }

    public final float d() {
        return this.f16050e;
    }

    public final int e() {
        return this.f16051f;
    }

    public final View f() {
        return this.f16053h;
    }

    public final List<CampaignEx> g() {
        return this.f16054i;
    }

    public final int h() {
        return this.f16048c;
    }

    public final int i() {
        return this.f16055j;
    }

    public final int j() {
        return this.f16052g;
    }

    public final boolean k() {
        return this.f16056k;
    }

    public final List<String> l() {
        return this.f16057l;
    }

    private c(a aVar) {
        this.f16050e = aVar.f16064e;
        this.f16049d = aVar.f16063d;
        this.f16051f = aVar.f16065f;
        this.f16052g = aVar.f16066g;
        this.f16046a = aVar.f16060a;
        this.f16047b = aVar.f16061b;
        this.f16048c = aVar.f16062c;
        this.f16053h = aVar.f16067h;
        this.f16054i = aVar.f16068i;
        this.f16055j = aVar.f16069j;
        this.f16056k = aVar.f16070k;
        this.f16057l = aVar.f16071l;
        this.f16058m = aVar.f16072m;
        this.f16059n = aVar.f16073n;
    }

    /* compiled from: ViewOption.java */
    public static class a implements b {

        /* renamed from: a, reason: collision with root package name */
        private Context f16060a;

        /* renamed from: b, reason: collision with root package name */
        private String f16061b;

        /* renamed from: c, reason: collision with root package name */
        private int f16062c;

        /* renamed from: d, reason: collision with root package name */
        private float f16063d;

        /* renamed from: e, reason: collision with root package name */
        private float f16064e;

        /* renamed from: f, reason: collision with root package name */
        private int f16065f;

        /* renamed from: g, reason: collision with root package name */
        private int f16066g;

        /* renamed from: h, reason: collision with root package name */
        private View f16067h;

        /* renamed from: i, reason: collision with root package name */
        private List<CampaignEx> f16068i;

        /* renamed from: j, reason: collision with root package name */
        private int f16069j;

        /* renamed from: k, reason: collision with root package name */
        private boolean f16070k;

        /* renamed from: l, reason: collision with root package name */
        private List<String> f16071l;

        /* renamed from: m, reason: collision with root package name */
        private int f16072m;

        /* renamed from: n, reason: collision with root package name */
        private String f16073n;

        @Override // com.mbridge.msdk.video.dynview.c.b
        public final b a(Context context) {
            this.f16060a = context.getApplicationContext();
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.b
        public final b a(String str) {
            this.f16061b = str;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.b
        public final b a(int i2) {
            this.f16062c = i2;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.b
        public final b a(float f2) {
            this.f16063d = f2;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.b
        public final b b(float f2) {
            this.f16064e = f2;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.b
        public final b b(int i2) {
            this.f16065f = i2;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.b
        public final b c(int i2) {
            this.f16066g = i2;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.b
        public final b a(View view) {
            this.f16067h = view;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.b
        public final b a(List<CampaignEx> list) {
            this.f16068i = list;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.b
        public final b d(int i2) {
            this.f16069j = i2;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.b
        public final b a(boolean z) {
            this.f16070k = z;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.b
        public final b b(List<String> list) {
            this.f16071l = list;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.b
        public final b e(int i2) {
            this.f16072m = i2;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.b
        public final b b(String str) {
            this.f16073n = str;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.c.b
        public final c a() {
            return new c(this);
        }
    }
}

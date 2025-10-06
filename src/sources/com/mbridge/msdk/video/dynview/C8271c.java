package com.mbridge.msdk.video.dynview;

import android.content.Context;
import android.view.View;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;

/* compiled from: ViewOption.java */
/* renamed from: com.mbridge.msdk.video.dynview.c */
/* loaded from: classes4.dex */
public final class C8271c {

    /* renamed from: a */
    private Context f23368a;

    /* renamed from: b */
    private String f23369b;

    /* renamed from: c */
    private int f23370c;

    /* renamed from: d */
    private float f23371d;

    /* renamed from: e */
    private float f23372e;

    /* renamed from: f */
    private int f23373f;

    /* renamed from: g */
    private int f23374g;

    /* renamed from: h */
    private View f23375h;

    /* renamed from: i */
    private List<CampaignEx> f23376i;

    /* renamed from: j */
    private int f23377j;

    /* renamed from: k */
    private boolean f23378k;

    /* renamed from: l */
    private List<String> f23379l;

    /* renamed from: m */
    private int f23380m;

    /* renamed from: n */
    private String f23381n;

    /* compiled from: ViewOption.java */
    /* renamed from: com.mbridge.msdk.video.dynview.c$b */
    public interface b {
        /* renamed from: a */
        b mo28161a(float f2);

        /* renamed from: a */
        b mo28162a(int i2);

        /* renamed from: a */
        b mo28163a(Context context);

        /* renamed from: a */
        b mo28164a(View view);

        /* renamed from: a */
        b mo28165a(String str);

        /* renamed from: a */
        b mo28166a(List<CampaignEx> list);

        /* renamed from: a */
        b mo28167a(boolean z);

        /* renamed from: a */
        C8271c mo28168a();

        /* renamed from: b */
        b mo28169b(float f2);

        /* renamed from: b */
        b mo28170b(int i2);

        /* renamed from: b */
        b mo28171b(String str);

        /* renamed from: b */
        b mo28172b(List<String> list);

        /* renamed from: c */
        b mo28173c(int i2);

        /* renamed from: d */
        b mo28174d(int i2);

        /* renamed from: e */
        b mo28175e(int i2);
    }

    /* renamed from: a */
    public final Context m28135a() {
        return this.f23368a;
    }

    /* renamed from: b */
    public final String m28136b() {
        return this.f23369b;
    }

    /* renamed from: c */
    public final float m28137c() {
        return this.f23371d;
    }

    /* renamed from: d */
    public final float m28138d() {
        return this.f23372e;
    }

    /* renamed from: e */
    public final int m28139e() {
        return this.f23373f;
    }

    /* renamed from: f */
    public final View m28140f() {
        return this.f23375h;
    }

    /* renamed from: g */
    public final List<CampaignEx> m28141g() {
        return this.f23376i;
    }

    /* renamed from: h */
    public final int m28142h() {
        return this.f23370c;
    }

    /* renamed from: i */
    public final int m28143i() {
        return this.f23377j;
    }

    /* renamed from: j */
    public final int m28144j() {
        return this.f23374g;
    }

    /* renamed from: k */
    public final boolean m28145k() {
        return this.f23378k;
    }

    /* renamed from: l */
    public final List<String> m28146l() {
        return this.f23379l;
    }

    private C8271c(a aVar) {
        this.f23372e = aVar.f23386e;
        this.f23371d = aVar.f23385d;
        this.f23373f = aVar.f23387f;
        this.f23374g = aVar.f23388g;
        this.f23368a = aVar.f23382a;
        this.f23369b = aVar.f23383b;
        this.f23370c = aVar.f23384c;
        this.f23375h = aVar.f23389h;
        this.f23376i = aVar.f23390i;
        this.f23377j = aVar.f23391j;
        this.f23378k = aVar.f23392k;
        this.f23379l = aVar.f23393l;
        this.f23380m = aVar.f23394m;
        this.f23381n = aVar.f23395n;
    }

    /* compiled from: ViewOption.java */
    /* renamed from: com.mbridge.msdk.video.dynview.c$a */
    public static class a implements b {

        /* renamed from: a */
        private Context f23382a;

        /* renamed from: b */
        private String f23383b;

        /* renamed from: c */
        private int f23384c;

        /* renamed from: d */
        private float f23385d;

        /* renamed from: e */
        private float f23386e;

        /* renamed from: f */
        private int f23387f;

        /* renamed from: g */
        private int f23388g;

        /* renamed from: h */
        private View f23389h;

        /* renamed from: i */
        private List<CampaignEx> f23390i;

        /* renamed from: j */
        private int f23391j;

        /* renamed from: k */
        private boolean f23392k;

        /* renamed from: l */
        private List<String> f23393l;

        /* renamed from: m */
        private int f23394m;

        /* renamed from: n */
        private String f23395n;

        @Override // com.mbridge.msdk.video.dynview.C8271c.b
        /* renamed from: a */
        public final b mo28163a(Context context) {
            this.f23382a = context.getApplicationContext();
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.C8271c.b
        /* renamed from: a */
        public final b mo28165a(String str) {
            this.f23383b = str;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.C8271c.b
        /* renamed from: a */
        public final b mo28162a(int i2) {
            this.f23384c = i2;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.C8271c.b
        /* renamed from: a */
        public final b mo28161a(float f2) {
            this.f23385d = f2;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.C8271c.b
        /* renamed from: b */
        public final b mo28169b(float f2) {
            this.f23386e = f2;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.C8271c.b
        /* renamed from: b */
        public final b mo28170b(int i2) {
            this.f23387f = i2;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.C8271c.b
        /* renamed from: c */
        public final b mo28173c(int i2) {
            this.f23388g = i2;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.C8271c.b
        /* renamed from: a */
        public final b mo28164a(View view) {
            this.f23389h = view;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.C8271c.b
        /* renamed from: a */
        public final b mo28166a(List<CampaignEx> list) {
            this.f23390i = list;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.C8271c.b
        /* renamed from: d */
        public final b mo28174d(int i2) {
            this.f23391j = i2;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.C8271c.b
        /* renamed from: a */
        public final b mo28167a(boolean z) {
            this.f23392k = z;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.C8271c.b
        /* renamed from: b */
        public final b mo28172b(List<String> list) {
            this.f23393l = list;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.C8271c.b
        /* renamed from: e */
        public final b mo28175e(int i2) {
            this.f23394m = i2;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.C8271c.b
        /* renamed from: b */
        public final b mo28171b(String str) {
            this.f23395n = str;
            return this;
        }

        @Override // com.mbridge.msdk.video.dynview.C8271c.b
        /* renamed from: a */
        public final C8271c mo28168a() {
            return new C8271c(this);
        }
    }
}

package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.p179d.EnumC2414u;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2940m;
import com.bytedance.sdk.openadsdk.core.model.C2941n;
import com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView;
import com.bytedance.sdk.openadsdk.core.p240b.AbstractC2860e;
import com.bytedance.sdk.openadsdk.core.p240b.C2856a;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyle001001Layout;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyle002003HLayout;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyle002003Layout;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyle003002HLayout;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyle003002Layout;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyle009016HLayout;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyle009016VLayout;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyle016009HLayout;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyle016009VLayout;
import com.bytedance.sdk.openadsdk.p259f.C3066c;
import com.bytedance.sdk.openadsdk.p259f.C3067d;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import com.com.bytedance.overseas.sdk.p280a.C3193b;
import com.com.bytedance.overseas.sdk.p280a.InterfaceC3194c;
import java.util.List;

/* loaded from: classes2.dex */
public class FullInteractionStyleView extends BackupView {

    /* renamed from: a */
    private float f10597a;

    /* renamed from: m */
    private boolean f10598m;

    /* renamed from: n */
    private int f10599n;

    /* renamed from: o */
    private int f10600o;

    /* renamed from: p */
    private int f10601p;

    /* renamed from: q */
    private View f10602q;

    /* renamed from: r */
    private View f10603r;

    /* renamed from: s */
    private FrameLayout f10604s;

    /* renamed from: t */
    private AbstractC2860e f10605t;

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView
    /* renamed from: a */
    protected void mo14087a(View view, int i2, C2940m c2940m) {
    }

    public View getInteractionStyleRootView() {
        return this;
    }

    public FullInteractionStyleView(Context context, String str) {
        super(context, str);
        this.f10601p = 1;
        this.f11570b = context;
    }

    /* renamed from: a */
    public void m15291a(AbstractC2944q abstractC2944q, float f2, int i2, int i3, int i4) {
        this.f10597a = f2;
        this.f10601p = i2;
        this.f11571c = abstractC2944q;
        this.f11574f = "fullscreen_interstitial_ad";
        this.f10599n = i3;
        this.f10600o = i4;
        m16538a(this.f11577i);
        m15273b();
    }

    /* renamed from: b */
    private void m15273b() {
        this.f11575g = C3165ad.m18372b(this.f11570b, this.f10599n);
        this.f11576h = C3165ad.m18372b(this.f11570b, this.f10600o);
        int i2 = (int) (this.f10597a * 1000.0f);
        if (this.f10601p == 1) {
            if (i2 == 666) {
                m15281e();
                return;
            }
            if (i2 == 1000) {
                m15276c();
                return;
            }
            if (i2 == 1500) {
                m15288k();
                return;
            } else if (i2 == 1777) {
                m15290m();
                return;
            } else {
                m15269a(0.562f);
                m15289l();
                return;
            }
        }
        if (i2 == 562) {
            m15286i();
            return;
        }
        if (i2 == 666) {
            m15284g();
            return;
        }
        if (i2 == 1000) {
            m15276c();
        } else if (i2 == 1500) {
            m15285h();
        } else {
            m15269a(1.777f);
            m15287j();
        }
    }

    /* renamed from: c */
    private void m15276c() {
        TTInteractionStyle001001Layout tTInteractionStyle001001Layout = new TTInteractionStyle001001Layout(this.f11570b);
        this.f10602q = tTInteractionStyle001001Layout;
        m15274b(tTInteractionStyle001001Layout);
        m15279d();
        m15283f();
    }

    /* renamed from: b */
    private void m15274b(View view) {
        if (view.getParent() == null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            view.setLayoutParams(layoutParams);
            layoutParams.gravity = 17;
            addView(view);
        }
    }

    /* renamed from: d */
    private void m15279d() {
        this.f10604s = (FrameLayout) this.f10602q.findViewById(C3174i.f13112aA);
        ImageView imageView = (ImageView) this.f10602q.findViewById(C3174i.f13163az);
        TTRoundRectImageView tTRoundRectImageView = (TTRoundRectImageView) this.f10602q.findViewById(C3174i.f13156as);
        TextView textView = (TextView) this.f10602q.findViewById(C3174i.f13161ax);
        TextView textView2 = (TextView) this.f10602q.findViewById(C3174i.f13157at);
        View findViewById = this.f10602q.findViewById(520093739);
        if (!TextUtils.isEmpty(this.f11571c.mo16249X())) {
            textView2.setText(this.f11571c.mo16249X());
        }
        m15270a(this.f10604s, imageView);
        if (this.f11571c.mo16239N() != null && !TextUtils.isEmpty(this.f11571c.mo16239N().m16133a())) {
            C3105c.m17819a().m17823a(this.f11571c.mo16239N().m16133a(), this.f11571c.mo16239N().m16137b(), this.f11571c.mo16239N().m16140c(), tTRoundRectImageView, this.f11571c);
        }
        textView.setText(getTitle());
        m15277c(this.f10604s);
        m15277c(imageView);
        m15277c(tTRoundRectImageView);
        m15277c(textView);
        m15277c(textView2);
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.FullInteractionStyleView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.m13959a(FullInteractionStyleView.this.f11570b, FullInteractionStyleView.this.f11571c, FullInteractionStyleView.this.f11574f);
                } catch (Throwable th) {
                    C2528l.m13490e("FullInteractionStyleView", th.getMessage());
                }
            }
        });
    }

    /* renamed from: e */
    private void m15281e() {
        TTInteractionStyle002003Layout tTInteractionStyle002003Layout = new TTInteractionStyle002003Layout(this.f11570b);
        this.f10602q = tTInteractionStyle002003Layout;
        m15274b(tTInteractionStyle002003Layout);
        m15279d();
        m15283f();
    }

    /* renamed from: f */
    private void m15283f() {
        TextView textView = (TextView) this.f10602q.findViewById(C3174i.f13162ay);
        if (textView != null) {
            textView.setText(getDescription());
            m15277c(textView);
        }
    }

    /* renamed from: g */
    private void m15284g() {
        TTInteractionStyle002003HLayout tTInteractionStyle002003HLayout = new TTInteractionStyle002003HLayout(this.f11570b);
        this.f10602q = tTInteractionStyle002003HLayout;
        m15274b(tTInteractionStyle002003HLayout);
        m15279d();
        m15283f();
    }

    /* renamed from: h */
    private void m15285h() {
        TTInteractionStyle003002HLayout tTInteractionStyle003002HLayout = new TTInteractionStyle003002HLayout(this.f11570b);
        this.f10602q = tTInteractionStyle003002HLayout;
        m15274b(tTInteractionStyle003002HLayout);
        m15279d();
    }

    /* renamed from: i */
    private void m15286i() {
        TTInteractionStyle009016HLayout tTInteractionStyle009016HLayout = new TTInteractionStyle009016HLayout(this.f11570b);
        this.f10602q = tTInteractionStyle009016HLayout;
        m15274b(tTInteractionStyle009016HLayout);
        m15279d();
        m15283f();
    }

    /* renamed from: j */
    private void m15287j() {
        TTInteractionStyle016009HLayout tTInteractionStyle016009HLayout = new TTInteractionStyle016009HLayout(this.f11570b);
        this.f10602q = tTInteractionStyle016009HLayout;
        m15274b(tTInteractionStyle016009HLayout);
        m15279d();
    }

    /* renamed from: k */
    private void m15288k() {
        View tTInteractionStyle003002Layout = new TTInteractionStyle003002Layout(this.f11570b);
        this.f10602q = tTInteractionStyle003002Layout;
        m15274b(tTInteractionStyle003002Layout);
        this.f10604s = (FrameLayout) this.f10602q.findViewById(C3174i.f13112aA);
        ImageView imageView = (ImageView) this.f10602q.findViewById(C3174i.f13113aB);
        TextView textView = (TextView) this.f10602q.findViewById(C3174i.f13114aC);
        View findViewById = this.f10602q.findViewById(520093739);
        m15270a(this.f10604s, imageView);
        textView.setText(getDescription());
        m15277c(this.f10604s);
        m15277c(imageView);
        m15277c(textView);
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.FullInteractionStyleView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.m13959a(FullInteractionStyleView.this.f11570b, FullInteractionStyleView.this.f11571c, FullInteractionStyleView.this.f11574f);
                } catch (Throwable th) {
                    C2528l.m13490e("FullInteractionStyleView", th.getMessage());
                }
            }
        });
    }

    /* renamed from: a */
    private void m15270a(FrameLayout frameLayout, ImageView imageView) {
        if (this.f11571c == null) {
            return;
        }
        boolean m16212c = AbstractC2944q.m16212c(this.f11571c);
        if (this.f11571c.mo16236K() != null && m16212c) {
            C3165ad.m18358a((View) imageView, 8);
            C3165ad.m18358a((View) frameLayout, 0);
        } else {
            m15271a(imageView);
            C3165ad.m18358a((View) imageView, 0);
            C3165ad.m18358a((View) frameLayout, 8);
        }
    }

    /* renamed from: a */
    private void m15271a(ImageView imageView) {
        List<C2941n> mo16242Q;
        C2941n c2941n;
        if (this.f11571c == null || (mo16242Q = this.f11571c.mo16242Q()) == null || mo16242Q.size() <= 0 || (c2941n = mo16242Q.get(0)) == null) {
            return;
        }
        C3067d.m17703a(c2941n).mo12675a(EnumC2414u.BITMAP).mo12668a(C3066c.m17702a(this.f11571c, c2941n.m16133a(), imageView));
    }

    /* renamed from: l */
    private void m15289l() {
        TTInteractionStyle009016VLayout tTInteractionStyle009016VLayout = new TTInteractionStyle009016VLayout(this.f11570b);
        this.f10602q = tTInteractionStyle009016VLayout;
        m15274b(tTInteractionStyle009016VLayout);
        m15279d();
    }

    /* renamed from: m */
    private void m15290m() {
        TTInteractionStyle016009VLayout tTInteractionStyle016009VLayout = new TTInteractionStyle016009VLayout(this.f11570b);
        this.f10602q = tTInteractionStyle016009VLayout;
        m15274b(tTInteractionStyle016009VLayout);
        m15279d();
        m15283f();
    }

    /* renamed from: c */
    private void m15277c(View view) {
        if (view == null) {
            return;
        }
        C2856a c2856a = this.f10605t;
        if (c2856a == null) {
            c2856a = new C2856a(this.f11570b, this.f11571c, this.f11574f, C3164ac.m18271a(this.f11574f));
            c2856a.m15485a(m15268a(this.f11571c, this.f11570b));
        }
        view.setOnTouchListener(c2856a);
        view.setOnClickListener(c2856a);
    }

    /* renamed from: a */
    private InterfaceC3194c m15268a(AbstractC2944q abstractC2944q, Context context) {
        if (abstractC2944q != null && abstractC2944q.mo16238M() == 4) {
            return new C3193b(context, abstractC2944q, this.f11574f);
        }
        return null;
    }

    public void setIsMute(boolean z) {
        this.f10598m = z;
        View view = this.f10603r;
        if (view != null && (view instanceof NativeVideoTsView)) {
            ((NativeVideoTsView) view).setIsQuiet(z);
        }
    }

    public FrameLayout getVideoContainer() {
        return this.f10604s;
    }

    public void setDownloadListener(AbstractC2860e abstractC2860e) {
        this.f10605t = abstractC2860e;
    }

    private float getHeightDp() {
        return C3165ad.m18383c(this.f11570b, C3165ad.m18396i(this.f11570b));
    }

    private float getWidthDp() {
        return C3165ad.m18383c(this.f11570b, C3165ad.m18397j(this.f11570b));
    }

    /* renamed from: a */
    private void m15269a(float f2) {
        float min;
        float max;
        int max2;
        int i2;
        int i3;
        float heightDp = getHeightDp();
        float widthDp = getWidthDp();
        if (this.f10601p == 2) {
            min = Math.max(heightDp, widthDp);
            max = Math.min(heightDp, widthDp);
        } else {
            min = Math.min(heightDp, widthDp);
            max = Math.max(heightDp, widthDp);
        }
        if (this.f10601p != 2 && C3165ad.m18385c((Activity) this.f11570b)) {
            max -= C3165ad.m18383c(this.f11570b, C3165ad.m18347a());
        }
        int i4 = 20;
        if (this.f10601p != 2) {
            if (f2 != 0.0f && f2 != 100.0f) {
                float f3 = 20;
                i3 = (int) Math.max((max - (((min - f3) - f3) / f2)) / 2.0f, 0.0f);
                i4 = i3;
                max2 = 20;
                i2 = 20;
            }
            i4 = 0;
            i3 = 0;
            max2 = 0;
            i2 = 0;
        } else {
            if (f2 != 0.0f && f2 != 100.0f) {
                float f4 = 20;
                max2 = (int) Math.max((min - (((max - f4) - f4) * f2)) / 2.0f, 0.0f);
                i2 = max2;
                i3 = 20;
            }
            i4 = 0;
            i3 = 0;
            max2 = 0;
            i2 = 0;
        }
        ((Activity) this.f11570b).getWindow().getDecorView().setPadding(C3165ad.m18372b(this.f11570b, max2), C3165ad.m18372b(this.f11570b, i4), C3165ad.m18372b(this.f11570b, i2), C3165ad.m18372b(this.f11570b, i3));
    }
}

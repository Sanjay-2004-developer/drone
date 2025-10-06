package com.mbridge.msdk.foundation.c.a;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import com.mbridge.msdk.c.e;
import com.mbridge.msdk.c.f;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.t;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.widget.FeedBackButton;
import com.mbridge.msdk.widget.FeedbackRadioGroup;
import com.mbridge.msdk.widget.dialog.MBFeedBackDialog;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* compiled from: FeedBackBtnBean.java */
/* loaded from: classes3.dex */
public final class a {
    private static String B = null;
    private static int u = -1;

    /* renamed from: a, reason: collision with root package name */
    private String f13311a;

    /* renamed from: b, reason: collision with root package name */
    private CampaignEx f13312b;

    /* renamed from: c, reason: collision with root package name */
    private FeedBackButton f13313c;

    /* renamed from: d, reason: collision with root package name */
    private int f13314d;

    /* renamed from: e, reason: collision with root package name */
    private int f13315e;

    /* renamed from: l, reason: collision with root package name */
    private JSONArray f13322l;

    /* renamed from: q, reason: collision with root package name */
    private String f13327q;

    /* renamed from: r, reason: collision with root package name */
    private String f13328r;
    private MBFeedBackDialog w;
    private List<C0260a> x;
    private Dialog z;

    /* renamed from: f, reason: collision with root package name */
    private String f13316f = "";

    /* renamed from: g, reason: collision with root package name */
    private int f13317g = -1;

    /* renamed from: h, reason: collision with root package name */
    private int f13318h = -1;

    /* renamed from: i, reason: collision with root package name */
    private int f13319i = -1;

    /* renamed from: j, reason: collision with root package name */
    private int f13320j = -1;

    /* renamed from: k, reason: collision with root package name */
    private float f13321k = -1.0f;

    /* renamed from: m, reason: collision with root package name */
    private int f13323m = -1;

    /* renamed from: n, reason: collision with root package name */
    private int f13324n = -1;

    /* renamed from: o, reason: collision with root package name */
    private int f13325o = -1;

    /* renamed from: p, reason: collision with root package name */
    private int f13326p = -1;

    /* renamed from: s, reason: collision with root package name */
    private float f13329s = 1.0f;
    private int t = af.b(b.d().g(), 20.0f);
    private int v = u;
    private String y = "";
    private com.mbridge.msdk.widget.dialog.a A = new com.mbridge.msdk.widget.dialog.a() { // from class: com.mbridge.msdk.foundation.c.a.a.1
        @Override // com.mbridge.msdk.widget.dialog.a
        public final void a() {
            a.a(a.this);
        }

        @Override // com.mbridge.msdk.widget.dialog.a
        public final void b() {
            a.b(a.this);
        }

        @Override // com.mbridge.msdk.widget.dialog.a
        public final void c() {
            a.c(a.this);
        }
    };

    public a(String str) {
        this.x = new ArrayList();
        this.f13311a = str;
        if (this.x == null) {
            this.x = new ArrayList();
        }
        i();
        l();
        j();
    }

    private void i() {
        if (this.A == null) {
            this.A = new com.mbridge.msdk.widget.dialog.a() { // from class: com.mbridge.msdk.foundation.c.a.a.2
                @Override // com.mbridge.msdk.widget.dialog.a
                public final void b() {
                    a.b(a.this);
                }

                @Override // com.mbridge.msdk.widget.dialog.a
                public final void c() {
                    a.c(a.this);
                }

                @Override // com.mbridge.msdk.widget.dialog.a
                public final void a() {
                    a.a(a.this);
                }
            };
        }
    }

    public final void a() {
        try {
            com.mbridge.msdk.foundation.c.b.a().a(this.f13311a, 0, 1, B, this.f13316f);
            Activity a2 = com.mbridge.msdk.foundation.c.b.a().a(b.d().g());
            MBFeedBackDialog mBFeedBackDialog = this.w;
            if (mBFeedBackDialog == null || mBFeedBackDialog.getContext() != a2) {
                j();
            }
            Context g2 = b.d().g();
            FeedBackButton feedBackButton = this.f13313c;
            if (feedBackButton != null) {
                g2 = feedBackButton.getContext();
            }
            boolean a3 = com.mbridge.msdk.foundation.c.b.a().a(this.f13311a, g2, this.w);
            int i2 = a3 ? 2 : 3;
            if (i2 == 2) {
                com.mbridge.msdk.foundation.c.b.a().a(this.f13311a, 0, 2, B, this.f13316f);
            } else {
                com.mbridge.msdk.foundation.c.b.a().a(this.f13311a, 0, 3, B, this.f13316f);
            }
            List<C0260a> list = this.x;
            if (list != null) {
                for (C0260a c0260a : list) {
                    if (c0260a != null) {
                        c0260a.a(i2);
                    }
                }
            }
            if (a3) {
                return;
            }
            a(g2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void b() {
        MBFeedBackDialog mBFeedBackDialog = this.w;
        if (mBFeedBackDialog == null || !mBFeedBackDialog.isShowing()) {
            return;
        }
        this.w.cancel();
    }

    private void j() {
        try {
            if (com.mbridge.msdk.foundation.c.b.a().a(b.d().g()) != null) {
                e b2 = f.a().b(b.d().h());
                if (b2 == null) {
                    b2 = f.a().b();
                }
                e.b au = b2.au();
                if (au == null) {
                    aa.b("", "feedback fbk is null");
                    return;
                }
                i();
                this.w = new MBFeedBackDialog(com.mbridge.msdk.foundation.c.b.a().a(b.d().g()), this.A);
                FeedbackRadioGroup a2 = a(au);
                this.w.setCancelText(au.c());
                this.w.setConfirmText(au.b());
                this.w.setPrivacyText(au.e());
                this.y = au.d();
                this.w.setTitle(au.a());
                this.w.setContent(a2);
                this.w.setCancelButtonClickable(!TextUtils.isEmpty(B));
                a(a2, au);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a(int i2) {
        this.v = i2;
        FeedBackButton feedBackButton = this.f13313c;
        if (feedBackButton != null) {
            feedBackButton.setVisibility(i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(com.mbridge.msdk.widget.FeedbackRadioGroup r11, com.mbridge.msdk.c.e.b r12) {
        /*
            r10 = this;
            org.json.JSONArray r12 = r12.f()
            com.mbridge.msdk.foundation.controller.b r0 = com.mbridge.msdk.foundation.controller.b.d()
            android.content.Context r0 = r0.g()
            if (r12 == 0) goto L7e
            int r1 = r12.length()
            if (r1 <= 0) goto L7e
            if (r0 == 0) goto L7e
            java.lang.String r1 = "mbridge_cm_feedback_choice_btn_bg"
            java.lang.String r2 = "drawable"
            com.mbridge.msdk.foundation.tools.t.a(r0, r1, r2)
            android.content.res.Resources r1 = com.mbridge.msdk.foundation.tools.t.a(r0)
            java.lang.String r2 = "mbridge_cm_feedback_rb_text_color_color_list"
            java.lang.String r3 = "color"
            int r2 = com.mbridge.msdk.foundation.tools.t.a(r0, r2, r3)
            if (r1 == 0) goto L34
            android.content.res.ColorStateList r1 = r1.getColorStateList(r2)     // Catch: java.lang.Exception -> L30
            goto L35
        L30:
            r1 = move-exception
            r1.printStackTrace()
        L34:
            r1 = 0
        L35:
            r2 = 1065353216(0x3f800000, float:1.0)
            int r3 = com.mbridge.msdk.foundation.tools.af.b(r0, r2)
            int r4 = com.mbridge.msdk.foundation.tools.af.b(r0, r2)
            int r2 = com.mbridge.msdk.foundation.tools.af.b(r0, r2)
            r5 = 0
        L44:
            int r6 = r12.length()
            if (r5 >= r6) goto L7e
            java.lang.String r6 = r12.optString(r5)
            android.widget.RadioButton r7 = new android.widget.RadioButton
            r7.<init>(r0)
            r7.setButtonTintList(r1)
            r7.setText(r6)
            if (r1 == 0) goto L5e
            r7.setTextColor(r1)
        L5e:
            r7.setCompoundDrawablePadding(r3)
            r7.setPadding(r3, r4, r3, r4)
            android.text.TextUtils$TruncateAt r6 = android.text.TextUtils.TruncateAt.END
            r7.setEllipsize(r6)
            android.widget.RadioGroup$LayoutParams r6 = new android.widget.RadioGroup$LayoutParams
            r8 = -1
            r9 = -2
            r6.<init>(r8, r9)
            int r8 = r2 / 4
            r6.setMargins(r2, r8, r2, r8)
            r10.a(r7)
            r11.addView(r7, r6)
            int r5 = r5 + 1
            goto L44
        L7e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.c.a.a.a(com.mbridge.msdk.widget.FeedbackRadioGroup, com.mbridge.msdk.c.e$b):void");
    }

    private FeedbackRadioGroup a(e.b bVar) {
        JSONArray f2 = bVar.f();
        Context g2 = b.d().g();
        if (f2 == null || f2.length() <= 0 || g2 == null) {
            return null;
        }
        FeedbackRadioGroup feedbackRadioGroup = new FeedbackRadioGroup(g2);
        feedbackRadioGroup.setOrientation(0);
        return feedbackRadioGroup;
    }

    private void a(RadioButton radioButton) {
        if (radioButton != null) {
            radioButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.mbridge.msdk.foundation.c.a.a.3
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    if (z) {
                        String unused = a.B = (String) compoundButton.getText();
                    }
                    if (a.this.w != null) {
                        a.this.w.setCancelButtonClickable(!TextUtils.isEmpty(a.B));
                    }
                }
            });
        }
    }

    public final void a(C0260a c0260a) {
        if (this.x == null) {
            this.x = new ArrayList();
        }
        this.x.add(c0260a);
    }

    private void a(Context context) {
        if (context != null) {
            try {
                com.mbridge.msdk.click.b.b(context, af.c(this.f13312b));
            } catch (Exception unused) {
                com.mbridge.msdk.click.b.a(context, af.c(this.f13312b));
            }
        }
    }

    private void k() {
        FeedBackButton feedBackButton = this.f13313c;
        if (feedBackButton != null) {
            int i2 = this.f13317g;
            if (i2 > -1) {
                feedBackButton.setX(i2);
            }
            int i3 = this.f13318h;
            if (i3 > -1) {
                this.f13313c.setY(i3);
            }
            float f2 = this.f13329s;
            if (f2 >= 0.0f) {
                this.f13313c.setAlpha(f2);
                this.f13313c.setEnabled(this.f13329s != 0.0f);
            }
            ViewGroup.LayoutParams layoutParams = this.f13313c.getLayoutParams();
            int i4 = this.f13319i;
            if (i4 > 0) {
                this.f13313c.setWidth(i4);
                if (layoutParams != null) {
                    layoutParams.width = this.f13319i;
                }
            }
            int i5 = this.f13320j;
            if (i5 > 0) {
                this.f13313c.setHeight(i5);
                if (layoutParams != null) {
                    layoutParams.height = this.f13320j;
                }
            }
            if (layoutParams != null) {
                this.f13313c.setLayoutParams(layoutParams);
            }
            try {
                if (!TextUtils.isEmpty(this.f13327q)) {
                    this.f13313c.setTextColor(Color.parseColor(this.f13327q));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            float f3 = this.f13321k;
            if (f3 > 0.0f) {
                this.f13313c.setTextSize(f3);
            }
            JSONArray jSONArray = this.f13322l;
            if (jSONArray != null && jSONArray.length() == 4) {
                Context g2 = b.d().g();
                this.f13313c.setPadding(af.b(g2, (float) this.f13322l.optDouble(0)), af.b(g2, (float) this.f13322l.optDouble(1)), af.b(g2, (float) this.f13322l.optDouble(2)), af.b(g2, (float) this.f13322l.optDouble(3)));
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            int i6 = this.t;
            if (i6 > 0) {
                gradientDrawable.setCornerRadius(i6);
            }
            if (!TextUtils.isEmpty(this.f13328r)) {
                gradientDrawable.setColor(Color.parseColor(this.f13328r));
            } else {
                gradientDrawable.setColor(Color.parseColor(FeedBackButton.FEEDBACK_BTN_BACKGROUND_COLOR_STR));
            }
            this.f13313c.setBackground(gradientDrawable);
        }
    }

    public final void a(int i2, int i3, int i4, int i5, int i6, float f2, String str, String str2, float f3, JSONArray jSONArray) {
        if (i2 > -1) {
            this.f13317g = i2;
        }
        if (i3 > -1) {
            this.f13318h = i3;
        }
        if (i4 > -1) {
            this.f13319i = i4;
        }
        if (i5 > -1) {
            this.f13320j = i5;
        }
        if (f3 > -1.0f) {
            this.f13321k = f3;
        }
        if (jSONArray != null) {
            this.f13322l = jSONArray;
        }
        this.f13327q = str;
        this.f13328r = str2;
        this.f13329s = f2;
        this.t = i6;
        k();
    }

    private void l() {
        Context g2 = b.d().g();
        if (g2 != null) {
            try {
                FeedBackButton feedBackButton = new FeedBackButton(g2);
                this.f13313c = feedBackButton;
                int i2 = 8;
                if (this.v != 8) {
                    i2 = 0;
                }
                feedBackButton.setVisibility(i2);
                this.f13313c.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.foundation.c.a.a.5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        a.this.a();
                    }
                });
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final FeedBackButton c() {
        if (this.f13313c == null) {
            l();
        }
        return this.f13313c;
    }

    public final void d() {
        FeedBackButton feedBackButton = this.f13313c;
        if (feedBackButton != null) {
            feedBackButton.setOnClickListener(null);
            this.f13313c.setVisibility(8);
            ViewGroup viewGroup = (ViewGroup) this.f13313c.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.f13313c);
            }
        }
        MBFeedBackDialog mBFeedBackDialog = this.w;
        if (mBFeedBackDialog != null) {
            mBFeedBackDialog.cancel();
            this.w.setListener(null);
        }
        this.w = null;
        this.x = null;
        this.f13313c = null;
        this.A = null;
    }

    public final CampaignEx e() {
        return this.f13312b;
    }

    public final void a(CampaignEx campaignEx) {
        this.f13312b = campaignEx;
    }

    public final int f() {
        return this.f13314d;
    }

    public final void b(int i2) {
        this.f13314d = i2;
    }

    public final int g() {
        return this.f13315e;
    }

    public final void c(int i2) {
        this.f13315e = i2;
    }

    public final void a(String str) {
        this.f13316f = str;
    }

    /* compiled from: FeedBackBtnBean.java */
    /* renamed from: com.mbridge.msdk.foundation.c.a.a$a, reason: collision with other inner class name */
    public static class C0260a implements com.mbridge.msdk.widget.dialog.a {

        /* renamed from: a, reason: collision with root package name */
        private com.mbridge.msdk.foundation.c.a f13336a;

        /* renamed from: b, reason: collision with root package name */
        private String f13337b;

        public C0260a(String str, com.mbridge.msdk.foundation.c.a aVar) {
            this.f13336a = aVar;
            this.f13337b = str;
        }

        @Override // com.mbridge.msdk.widget.dialog.a
        public final void a() {
            com.mbridge.msdk.foundation.c.a aVar = this.f13336a;
            if (aVar != null) {
                aVar.b();
            }
        }

        @Override // com.mbridge.msdk.widget.dialog.a
        public final void b() {
            com.mbridge.msdk.foundation.c.b.f13340c = false;
            com.mbridge.msdk.foundation.c.a aVar = this.f13336a;
            if (aVar != null) {
                aVar.a(a.B);
            }
        }

        @Override // com.mbridge.msdk.widget.dialog.a
        public final void c() {
            com.mbridge.msdk.foundation.c.b.f13340c = false;
            com.mbridge.msdk.foundation.c.a aVar = this.f13336a;
            if (aVar != null) {
                aVar.b();
            }
        }

        public final void a(int i2) {
            com.mbridge.msdk.foundation.c.b.f13340c = true;
            com.mbridge.msdk.foundation.c.a aVar = this.f13336a;
            if (aVar == null || i2 != 2) {
                return;
            }
            aVar.a();
        }
    }

    public final void a(FeedBackButton feedBackButton) {
        FeedBackButton feedBackButton2 = this.f13313c;
        if (feedBackButton2 != null) {
            feedBackButton2.setVisibility(8);
        }
        if (feedBackButton != null) {
            feedBackButton.setAlpha(this.f13329s);
            feedBackButton.setEnabled(this.f13329s != 0.0f);
            feedBackButton.setVisibility(this.v != 8 ? 0 : 8);
            this.f13313c = feedBackButton;
            CampaignEx campaignEx = this.f13312b;
            if (campaignEx != null && !campaignEx.isDynamicView()) {
                k();
            }
            feedBackButton.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.foundation.c.a.a.6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.this.a();
                }
            });
        }
    }

    static /* synthetic */ void a(a aVar) {
        com.mbridge.msdk.foundation.c.b.a().a(aVar.f13311a, 0, 4, B, aVar.f13316f);
        Context c2 = b.d().c();
        if (c2 == null) {
            c2 = b.d().g();
        }
        List<C0260a> list = aVar.x;
        if (list != null) {
            for (C0260a c0260a : list) {
                if (c0260a != null) {
                    c0260a.c();
                }
            }
        }
        aVar.a(c2);
        B = "";
    }

    static /* synthetic */ void b(a aVar) {
        com.mbridge.msdk.foundation.c.b.a().a(aVar.f13311a, 1, 4, B, aVar.f13316f);
        List<C0260a> list = aVar.x;
        if (list != null) {
            for (C0260a c0260a : list) {
                if (c0260a != null) {
                    c0260a.b();
                }
            }
        }
        if (!TextUtils.isEmpty(aVar.y)) {
            try {
                Activity a2 = com.mbridge.msdk.foundation.c.b.a().a(b.d().g());
                if (a2 != null) {
                    View inflate = LayoutInflater.from(a2).inflate(t.a(a2, "mbridge_cm_feedback_notice_layout", TtmlNode.TAG_LAYOUT), (ViewGroup) null);
                    Dialog dialog = new Dialog(a2, 3);
                    aVar.z = dialog;
                    dialog.requestWindowFeature(1);
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                    Window window = aVar.z.getWindow();
                    layoutParams.copyFrom(window.getAttributes());
                    layoutParams.width = -2;
                    layoutParams.height = -2;
                    aVar.z.setContentView(inflate);
                    aVar.z.show();
                    window.setAttributes(layoutParams);
                    inflate.postDelayed(new Runnable() { // from class: com.mbridge.msdk.foundation.c.a.a.4
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                if (a.this.z == null || !a.this.z.isShowing()) {
                                    return;
                                }
                                a.this.z.dismiss();
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                    }, 2000L);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        B = "";
    }

    static /* synthetic */ void c(a aVar) {
        com.mbridge.msdk.foundation.c.b.a().a(aVar.f13311a, 0, 4, B, aVar.f13316f);
        List<C0260a> list = aVar.x;
        if (list != null) {
            for (C0260a c0260a : list) {
                if (c0260a != null) {
                    c0260a.c();
                }
            }
        }
        B = "";
    }
}

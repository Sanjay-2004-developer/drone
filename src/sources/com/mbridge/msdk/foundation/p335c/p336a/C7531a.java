package com.mbridge.msdk.foundation.p335c.p336a;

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
import com.mbridge.msdk.click.C7361b;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p335c.C7532b;
import com.mbridge.msdk.foundation.p335c.InterfaceC7530a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7745t;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.widget.FeedBackButton;
import com.mbridge.msdk.widget.FeedbackRadioGroup;
import com.mbridge.msdk.widget.dialog.InterfaceC8547a;
import com.mbridge.msdk.widget.dialog.MBFeedBackDialog;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* compiled from: FeedBackBtnBean.java */
/* renamed from: com.mbridge.msdk.foundation.c.a.a */
/* loaded from: classes3.dex */
public final class C7531a {

    /* renamed from: B */
    private static String f20120B = null;

    /* renamed from: u */
    private static int f20121u = -1;

    /* renamed from: a */
    private String f20123a;

    /* renamed from: b */
    private CampaignEx f20124b;

    /* renamed from: c */
    private FeedBackButton f20125c;

    /* renamed from: d */
    private int f20126d;

    /* renamed from: e */
    private int f20127e;

    /* renamed from: l */
    private JSONArray f20134l;

    /* renamed from: q */
    private String f20139q;

    /* renamed from: r */
    private String f20140r;

    /* renamed from: w */
    private MBFeedBackDialog f20144w;

    /* renamed from: x */
    private List<a> f20145x;

    /* renamed from: z */
    private Dialog f20147z;

    /* renamed from: f */
    private String f20128f = "";

    /* renamed from: g */
    private int f20129g = -1;

    /* renamed from: h */
    private int f20130h = -1;

    /* renamed from: i */
    private int f20131i = -1;

    /* renamed from: j */
    private int f20132j = -1;

    /* renamed from: k */
    private float f20133k = -1.0f;

    /* renamed from: m */
    private int f20135m = -1;

    /* renamed from: n */
    private int f20136n = -1;

    /* renamed from: o */
    private int f20137o = -1;

    /* renamed from: p */
    private int f20138p = -1;

    /* renamed from: s */
    private float f20141s = 1.0f;

    /* renamed from: t */
    private int f20142t = C7717af.m26267b(C7535b.m25216d().m25238g(), 20.0f);

    /* renamed from: v */
    private int f20143v = f20121u;

    /* renamed from: y */
    private String f20146y = "";

    /* renamed from: A */
    private InterfaceC8547a f20122A = new InterfaceC8547a() { // from class: com.mbridge.msdk.foundation.c.a.a.1
        @Override // com.mbridge.msdk.widget.dialog.InterfaceC8547a
        /* renamed from: a */
        public final void mo25157a() {
            C7531a.m25130a(C7531a.this);
        }

        @Override // com.mbridge.msdk.widget.dialog.InterfaceC8547a
        /* renamed from: b */
        public final void mo25158b() {
            C7531a.m25133b(C7531a.this);
        }

        @Override // com.mbridge.msdk.widget.dialog.InterfaceC8547a
        /* renamed from: c */
        public final void mo25159c() {
            C7531a.m25134c(C7531a.this);
        }
    };

    public C7531a(String str) {
        this.f20145x = new ArrayList();
        this.f20123a = str;
        if (this.f20145x == null) {
            this.f20145x = new ArrayList();
        }
        m25138i();
        m25141l();
        m25139j();
    }

    /* renamed from: i */
    private void m25138i() {
        if (this.f20122A == null) {
            this.f20122A = new InterfaceC8547a() { // from class: com.mbridge.msdk.foundation.c.a.a.2
                @Override // com.mbridge.msdk.widget.dialog.InterfaceC8547a
                /* renamed from: b */
                public final void mo25158b() {
                    C7531a.m25133b(C7531a.this);
                }

                @Override // com.mbridge.msdk.widget.dialog.InterfaceC8547a
                /* renamed from: c */
                public final void mo25159c() {
                    C7531a.m25134c(C7531a.this);
                }

                @Override // com.mbridge.msdk.widget.dialog.InterfaceC8547a
                /* renamed from: a */
                public final void mo25157a() {
                    C7531a.m25130a(C7531a.this);
                }
            };
        }
    }

    /* renamed from: a */
    public final void m25142a() {
        try {
            C7532b.m25161a().m25168a(this.f20123a, 0, 1, f20120B, this.f20128f);
            Activity m25164a = C7532b.m25161a().m25164a(C7535b.m25216d().m25238g());
            MBFeedBackDialog mBFeedBackDialog = this.f20144w;
            if (mBFeedBackDialog == null || mBFeedBackDialog.getContext() != m25164a) {
                m25139j();
            }
            Context m25238g = C7535b.m25216d().m25238g();
            FeedBackButton feedBackButton = this.f20125c;
            if (feedBackButton != null) {
                m25238g = feedBackButton.getContext();
            }
            boolean m25176a = C7532b.m25161a().m25176a(this.f20123a, m25238g, this.f20144w);
            int i2 = m25176a ? 2 : 3;
            if (i2 == 2) {
                C7532b.m25161a().m25168a(this.f20123a, 0, 2, f20120B, this.f20128f);
            } else {
                C7532b.m25161a().m25168a(this.f20123a, 0, 3, f20120B, this.f20128f);
            }
            List<a> list = this.f20145x;
            if (list != null) {
                for (a aVar : list) {
                    if (aVar != null) {
                        aVar.m25160a(i2);
                    }
                }
            }
            if (m25176a) {
                return;
            }
            m25128a(m25238g);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    public final void m25149b() {
        MBFeedBackDialog mBFeedBackDialog = this.f20144w;
        if (mBFeedBackDialog == null || !mBFeedBackDialog.isShowing()) {
            return;
        }
        this.f20144w.cancel();
    }

    /* renamed from: j */
    private void m25139j() {
        try {
            if (C7532b.m25161a().m25164a(C7535b.m25216d().m25238g()) != null) {
                C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
                if (m24393b == null) {
                    m24393b = C7354f.m24384a().m24392b();
                }
                C7353e.b m24305au = m24393b.m24305au();
                if (m24305au == null) {
                    C7712aa.m26195b("", "feedback fbk is null");
                    return;
                }
                m25138i();
                this.f20144w = new MBFeedBackDialog(C7532b.m25161a().m25164a(C7535b.m25216d().m25238g()), this.f20122A);
                FeedbackRadioGroup m25127a = m25127a(m24305au);
                this.f20144w.setCancelText(m24305au.m24380c());
                this.f20144w.setConfirmText(m24305au.m24379b());
                this.f20144w.setPrivacyText(m24305au.m24382e());
                this.f20146y = m24305au.m24381d();
                this.f20144w.setTitle(m24305au.m24378a());
                this.f20144w.setContent(m25127a);
                this.f20144w.setCancelButtonClickable(!TextUtils.isEmpty(f20120B));
                m25131a(m25127a, m24305au);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public final void m25143a(int i2) {
        this.f20143v = i2;
        FeedBackButton feedBackButton = this.f20125c;
        if (feedBackButton != null) {
            feedBackButton.setVisibility(i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m25131a(com.mbridge.msdk.widget.FeedbackRadioGroup r11, com.mbridge.msdk.p312c.C7353e.b r12) {
        /*
            r10 = this;
            org.json.JSONArray r12 = r12.m24383f()
            com.mbridge.msdk.foundation.controller.b r0 = com.mbridge.msdk.foundation.controller.C7535b.m25216d()
            android.content.Context r0 = r0.m25238g()
            if (r12 == 0) goto L7e
            int r1 = r12.length()
            if (r1 <= 0) goto L7e
            if (r0 == 0) goto L7e
            java.lang.String r1 = "mbridge_cm_feedback_choice_btn_bg"
            java.lang.String r2 = "drawable"
            com.mbridge.msdk.foundation.tools.C7745t.m26412a(r0, r1, r2)
            android.content.res.Resources r1 = com.mbridge.msdk.foundation.tools.C7745t.m26413a(r0)
            java.lang.String r2 = "mbridge_cm_feedback_rb_text_color_color_list"
            java.lang.String r3 = "color"
            int r2 = com.mbridge.msdk.foundation.tools.C7745t.m26412a(r0, r2, r3)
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
            int r3 = com.mbridge.msdk.foundation.tools.C7717af.m26267b(r0, r2)
            int r4 = com.mbridge.msdk.foundation.tools.C7717af.m26267b(r0, r2)
            int r2 = com.mbridge.msdk.foundation.tools.C7717af.m26267b(r0, r2)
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
            r10.m25129a(r7)
            r11.addView(r7, r6)
            int r5 = r5 + 1
            goto L44
        L7e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.p335c.p336a.C7531a.m25131a(com.mbridge.msdk.widget.FeedbackRadioGroup, com.mbridge.msdk.c.e$b):void");
    }

    /* renamed from: a */
    private FeedbackRadioGroup m25127a(C7353e.b bVar) {
        JSONArray m24383f = bVar.m24383f();
        Context m25238g = C7535b.m25216d().m25238g();
        if (m24383f == null || m24383f.length() <= 0 || m25238g == null) {
            return null;
        }
        FeedbackRadioGroup feedbackRadioGroup = new FeedbackRadioGroup(m25238g);
        feedbackRadioGroup.setOrientation(0);
        return feedbackRadioGroup;
    }

    /* renamed from: a */
    private void m25129a(RadioButton radioButton) {
        if (radioButton != null) {
            radioButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.mbridge.msdk.foundation.c.a.a.3
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    if (z) {
                        String unused = C7531a.f20120B = (String) compoundButton.getText();
                    }
                    if (C7531a.this.f20144w != null) {
                        C7531a.this.f20144w.setCancelButtonClickable(!TextUtils.isEmpty(C7531a.f20120B));
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public final void m25145a(a aVar) {
        if (this.f20145x == null) {
            this.f20145x = new ArrayList();
        }
        this.f20145x.add(aVar);
    }

    /* renamed from: a */
    private void m25128a(Context context) {
        if (context != null) {
            try {
                C7361b.m24534b(context, C7717af.m26280c(this.f20124b));
            } catch (Exception unused) {
                C7361b.m24532a(context, C7717af.m26280c(this.f20124b));
            }
        }
    }

    /* renamed from: k */
    private void m25140k() {
        FeedBackButton feedBackButton = this.f20125c;
        if (feedBackButton != null) {
            int i2 = this.f20129g;
            if (i2 > -1) {
                feedBackButton.setX(i2);
            }
            int i3 = this.f20130h;
            if (i3 > -1) {
                this.f20125c.setY(i3);
            }
            float f2 = this.f20141s;
            if (f2 >= 0.0f) {
                this.f20125c.setAlpha(f2);
                this.f20125c.setEnabled(this.f20141s != 0.0f);
            }
            ViewGroup.LayoutParams layoutParams = this.f20125c.getLayoutParams();
            int i4 = this.f20131i;
            if (i4 > 0) {
                this.f20125c.setWidth(i4);
                if (layoutParams != null) {
                    layoutParams.width = this.f20131i;
                }
            }
            int i5 = this.f20132j;
            if (i5 > 0) {
                this.f20125c.setHeight(i5);
                if (layoutParams != null) {
                    layoutParams.height = this.f20132j;
                }
            }
            if (layoutParams != null) {
                this.f20125c.setLayoutParams(layoutParams);
            }
            try {
                if (!TextUtils.isEmpty(this.f20139q)) {
                    this.f20125c.setTextColor(Color.parseColor(this.f20139q));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            float f3 = this.f20133k;
            if (f3 > 0.0f) {
                this.f20125c.setTextSize(f3);
            }
            JSONArray jSONArray = this.f20134l;
            if (jSONArray != null && jSONArray.length() == 4) {
                Context m25238g = C7535b.m25216d().m25238g();
                this.f20125c.setPadding(C7717af.m26267b(m25238g, (float) this.f20134l.optDouble(0)), C7717af.m26267b(m25238g, (float) this.f20134l.optDouble(1)), C7717af.m26267b(m25238g, (float) this.f20134l.optDouble(2)), C7717af.m26267b(m25238g, (float) this.f20134l.optDouble(3)));
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            int i6 = this.f20142t;
            if (i6 > 0) {
                gradientDrawable.setCornerRadius(i6);
            }
            if (!TextUtils.isEmpty(this.f20140r)) {
                gradientDrawable.setColor(Color.parseColor(this.f20140r));
            } else {
                gradientDrawable.setColor(Color.parseColor(FeedBackButton.FEEDBACK_BTN_BACKGROUND_COLOR_STR));
            }
            this.f20125c.setBackground(gradientDrawable);
        }
    }

    /* renamed from: a */
    public final void m25144a(int i2, int i3, int i4, int i5, int i6, float f2, String str, String str2, float f3, JSONArray jSONArray) {
        if (i2 > -1) {
            this.f20129g = i2;
        }
        if (i3 > -1) {
            this.f20130h = i3;
        }
        if (i4 > -1) {
            this.f20131i = i4;
        }
        if (i5 > -1) {
            this.f20132j = i5;
        }
        if (f3 > -1.0f) {
            this.f20133k = f3;
        }
        if (jSONArray != null) {
            this.f20134l = jSONArray;
        }
        this.f20139q = str;
        this.f20140r = str2;
        this.f20141s = f2;
        this.f20142t = i6;
        m25140k();
    }

    /* renamed from: l */
    private void m25141l() {
        Context m25238g = C7535b.m25216d().m25238g();
        if (m25238g != null) {
            try {
                FeedBackButton feedBackButton = new FeedBackButton(m25238g);
                this.f20125c = feedBackButton;
                int i2 = 8;
                if (this.f20143v != 8) {
                    i2 = 0;
                }
                feedBackButton.setVisibility(i2);
                this.f20125c.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.foundation.c.a.a.5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C7531a.this.m25142a();
                    }
                });
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    public final FeedBackButton m25151c() {
        if (this.f20125c == null) {
            m25141l();
        }
        return this.f20125c;
    }

    /* renamed from: d */
    public final void m25153d() {
        FeedBackButton feedBackButton = this.f20125c;
        if (feedBackButton != null) {
            feedBackButton.setOnClickListener(null);
            this.f20125c.setVisibility(8);
            ViewGroup viewGroup = (ViewGroup) this.f20125c.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.f20125c);
            }
        }
        MBFeedBackDialog mBFeedBackDialog = this.f20144w;
        if (mBFeedBackDialog != null) {
            mBFeedBackDialog.cancel();
            this.f20144w.setListener(null);
        }
        this.f20144w = null;
        this.f20145x = null;
        this.f20125c = null;
        this.f20122A = null;
    }

    /* renamed from: e */
    public final CampaignEx m25154e() {
        return this.f20124b;
    }

    /* renamed from: a */
    public final void m25146a(CampaignEx campaignEx) {
        this.f20124b = campaignEx;
    }

    /* renamed from: f */
    public final int m25155f() {
        return this.f20126d;
    }

    /* renamed from: b */
    public final void m25150b(int i2) {
        this.f20126d = i2;
    }

    /* renamed from: g */
    public final int m25156g() {
        return this.f20127e;
    }

    /* renamed from: c */
    public final void m25152c(int i2) {
        this.f20127e = i2;
    }

    /* renamed from: a */
    public final void m25148a(String str) {
        this.f20128f = str;
    }

    /* compiled from: FeedBackBtnBean.java */
    /* renamed from: com.mbridge.msdk.foundation.c.a.a$a */
    public static class a implements InterfaceC8547a {

        /* renamed from: a */
        private InterfaceC7530a f20154a;

        /* renamed from: b */
        private String f20155b;

        public a(String str, InterfaceC7530a interfaceC7530a) {
            this.f20154a = interfaceC7530a;
            this.f20155b = str;
        }

        @Override // com.mbridge.msdk.widget.dialog.InterfaceC8547a
        /* renamed from: a */
        public final void mo25157a() {
            InterfaceC7530a interfaceC7530a = this.f20154a;
            if (interfaceC7530a != null) {
                interfaceC7530a.mo24074b();
            }
        }

        @Override // com.mbridge.msdk.widget.dialog.InterfaceC8547a
        /* renamed from: b */
        public final void mo25158b() {
            C7532b.f20158c = false;
            InterfaceC7530a interfaceC7530a = this.f20154a;
            if (interfaceC7530a != null) {
                interfaceC7530a.mo24073a(C7531a.f20120B);
            }
        }

        @Override // com.mbridge.msdk.widget.dialog.InterfaceC8547a
        /* renamed from: c */
        public final void mo25159c() {
            C7532b.f20158c = false;
            InterfaceC7530a interfaceC7530a = this.f20154a;
            if (interfaceC7530a != null) {
                interfaceC7530a.mo24074b();
            }
        }

        /* renamed from: a */
        public final void m25160a(int i2) {
            C7532b.f20158c = true;
            InterfaceC7530a interfaceC7530a = this.f20154a;
            if (interfaceC7530a == null || i2 != 2) {
                return;
            }
            interfaceC7530a.mo24072a();
        }
    }

    /* renamed from: a */
    public final void m25147a(FeedBackButton feedBackButton) {
        FeedBackButton feedBackButton2 = this.f20125c;
        if (feedBackButton2 != null) {
            feedBackButton2.setVisibility(8);
        }
        if (feedBackButton != null) {
            feedBackButton.setAlpha(this.f20141s);
            feedBackButton.setEnabled(this.f20141s != 0.0f);
            feedBackButton.setVisibility(this.f20143v != 8 ? 0 : 8);
            this.f20125c = feedBackButton;
            CampaignEx campaignEx = this.f20124b;
            if (campaignEx != null && !campaignEx.isDynamicView()) {
                m25140k();
            }
            feedBackButton.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.foundation.c.a.a.6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C7531a.this.m25142a();
                }
            });
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m25130a(C7531a c7531a) {
        C7532b.m25161a().m25168a(c7531a.f20123a, 0, 4, f20120B, c7531a.f20128f);
        Context m25231c = C7535b.m25216d().m25231c();
        if (m25231c == null) {
            m25231c = C7535b.m25216d().m25238g();
        }
        List<a> list = c7531a.f20145x;
        if (list != null) {
            for (a aVar : list) {
                if (aVar != null) {
                    aVar.mo25159c();
                }
            }
        }
        c7531a.m25128a(m25231c);
        f20120B = "";
    }

    /* renamed from: b */
    static /* synthetic */ void m25133b(C7531a c7531a) {
        C7532b.m25161a().m25168a(c7531a.f20123a, 1, 4, f20120B, c7531a.f20128f);
        List<a> list = c7531a.f20145x;
        if (list != null) {
            for (a aVar : list) {
                if (aVar != null) {
                    aVar.mo25158b();
                }
            }
        }
        if (!TextUtils.isEmpty(c7531a.f20146y)) {
            try {
                Activity m25164a = C7532b.m25161a().m25164a(C7535b.m25216d().m25238g());
                if (m25164a != null) {
                    View inflate = LayoutInflater.from(m25164a).inflate(C7745t.m26412a(m25164a, "mbridge_cm_feedback_notice_layout", TtmlNode.TAG_LAYOUT), (ViewGroup) null);
                    Dialog dialog = new Dialog(m25164a, 3);
                    c7531a.f20147z = dialog;
                    dialog.requestWindowFeature(1);
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                    Window window = c7531a.f20147z.getWindow();
                    layoutParams.copyFrom(window.getAttributes());
                    layoutParams.width = -2;
                    layoutParams.height = -2;
                    c7531a.f20147z.setContentView(inflate);
                    c7531a.f20147z.show();
                    window.setAttributes(layoutParams);
                    inflate.postDelayed(new Runnable() { // from class: com.mbridge.msdk.foundation.c.a.a.4
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                if (C7531a.this.f20147z == null || !C7531a.this.f20147z.isShowing()) {
                                    return;
                                }
                                C7531a.this.f20147z.dismiss();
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
        f20120B = "";
    }

    /* renamed from: c */
    static /* synthetic */ void m25134c(C7531a c7531a) {
        C7532b.m25161a().m25168a(c7531a.f20123a, 0, 4, f20120B, c7531a.f20128f);
        List<a> list = c7531a.f20145x;
        if (list != null) {
            for (a aVar : list) {
                if (aVar != null) {
                    aVar.mo25159c();
                }
            }
        }
        f20120B = "";
    }
}

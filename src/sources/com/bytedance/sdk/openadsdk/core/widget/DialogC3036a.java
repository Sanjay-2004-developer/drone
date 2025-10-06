package com.bytedance.sdk.openadsdk.core.widget;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.customview.PAGButton;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.utils.C3165ad;

/* compiled from: CustomCommonDialog.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.widget.a */
/* loaded from: classes2.dex */
public class DialogC3036a extends Dialog {

    /* renamed from: a */
    public a f12320a;

    /* renamed from: b */
    private PAGImageView f12321b;

    /* renamed from: c */
    private PAGTextView f12322c;

    /* renamed from: d */
    private PAGTextView f12323d;

    /* renamed from: e */
    private PAGButton f12324e;

    /* renamed from: f */
    private PAGButton f12325f;

    /* renamed from: g */
    private View f12326g;

    /* renamed from: h */
    private final Context f12327h;

    /* renamed from: i */
    private String f12328i;

    /* renamed from: j */
    private String f12329j;

    /* renamed from: k */
    private String f12330k;

    /* renamed from: l */
    private String f12331l;

    /* renamed from: m */
    private int f12332m;

    /* renamed from: n */
    private boolean f12333n;

    /* compiled from: CustomCommonDialog.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.widget.a$a */
    public interface a {
        /* renamed from: a */
        void mo13900a();

        /* renamed from: b */
        void mo13901b();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
    }

    public DialogC3036a(Context context) {
        super(context, C2535s.m13531f(context, "tt_custom_dialog"));
        this.f12332m = -1;
        this.f12333n = false;
        this.f12327h = context;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(m17437a(this.f12327h));
        setCanceledOnTouchOutside(false);
        m17439b();
        m17438a();
    }

    /* renamed from: a */
    private void m17438a() {
        this.f12325f.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (DialogC3036a.this.f12320a != null) {
                    DialogC3036a.this.f12320a.mo13900a();
                }
            }
        });
        this.f12324e.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.a.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (DialogC3036a.this.f12320a != null) {
                    DialogC3036a.this.f12320a.mo13901b();
                }
            }
        });
    }

    /* renamed from: b */
    private void m17439b() {
        if (!TextUtils.isEmpty(this.f12329j)) {
            this.f12322c.setText(this.f12329j);
            this.f12322c.setVisibility(0);
        } else {
            this.f12322c.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.f12328i)) {
            this.f12323d.setText(this.f12328i);
        }
        if (!TextUtils.isEmpty(this.f12330k)) {
            this.f12325f.setText(this.f12330k);
        } else {
            this.f12325f.setText(C2535s.m13523a(C2985o.m16723a(), "tt_postive_txt"));
        }
        if (!TextUtils.isEmpty(this.f12331l)) {
            this.f12324e.setText(this.f12331l);
        } else {
            this.f12324e.setText(C2535s.m13523a(C2985o.m16723a(), "tt_negtive_txt"));
        }
        int i2 = this.f12332m;
        if (i2 != -1) {
            this.f12321b.setImageResource(i2);
            this.f12321b.setVisibility(0);
        } else {
            this.f12321b.setVisibility(8);
        }
        if (this.f12333n) {
            this.f12326g.setVisibility(8);
            this.f12324e.setVisibility(8);
        } else {
            this.f12324e.setVisibility(0);
            this.f12326g.setVisibility(0);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        m17439b();
    }

    /* renamed from: a */
    private View m17437a(Context context) {
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        pAGRelativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        pAGLinearLayout.setMinimumWidth(m17436a(260.0f));
        pAGLinearLayout.setPadding(0, m17436a(32.0f), 0, 0);
        pAGLinearLayout.setBackground(C2535s.m13528c(context, "tt_custom_dialog_bg"));
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setLayoutParams(layoutParams);
        this.f12322c = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        layoutParams2.leftMargin = m17436a(16.0f);
        layoutParams2.rightMargin = m17436a(16.0f);
        layoutParams2.bottomMargin = m17436a(16.0f);
        this.f12322c.setGravity(17);
        this.f12322c.setVisibility(0);
        this.f12322c.setTextColor(Color.parseColor("#333333"));
        this.f12322c.setTextSize(18.0f);
        this.f12322c.setLayoutParams(layoutParams2);
        this.f12321b = new PAGImageView(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        layoutParams3.leftMargin = m17436a(16.0f);
        layoutParams3.rightMargin = m17436a(16.0f);
        layoutParams3.bottomMargin = m17436a(10.0f);
        this.f12321b.setMaxHeight(m17436a(150.0f));
        this.f12321b.setMaxWidth(m17436a(150.0f));
        this.f12321b.setVisibility(0);
        this.f12321b.setLayoutParams(layoutParams3);
        this.f12323d = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.leftMargin = m17436a(20.0f);
        layoutParams4.rightMargin = m17436a(20.0f);
        this.f12323d.setGravity(17);
        this.f12323d.setLineSpacing(m17436a(3.0f), 1.2f);
        this.f12323d.setTextSize(18.0f);
        this.f12323d.setTextColor(Color.parseColor("#000000"));
        this.f12323d.setLayoutParams(layoutParams4);
        View view = new View(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, 1);
        layoutParams5.topMargin = m17436a(32.0f);
        view.setBackgroundColor(Color.parseColor("#E4E4E4"));
        view.setLayoutParams(layoutParams5);
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        pAGLinearLayout2.setOrientation(0);
        pAGLinearLayout2.setLayoutParams(layoutParams6);
        PAGButton pAGButton = new PAGButton(context);
        this.f12324e = pAGButton;
        pAGButton.setId(520093718);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(0, -2);
        layoutParams7.leftMargin = m17436a(10.0f);
        layoutParams7.weight = 1.0f;
        this.f12324e.setPadding(0, m17436a(16.0f), 0, m17436a(16.0f));
        this.f12324e.setBackground(null);
        this.f12324e.setGravity(17);
        this.f12324e.setSingleLine(true);
        this.f12324e.setTextColor(Color.parseColor("#999999"));
        this.f12324e.setTextSize(16.0f);
        this.f12324e.setLayoutParams(layoutParams7);
        this.f12326g = new View(context);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(1, -1);
        this.f12326g.setBackgroundColor(Color.parseColor("#E4E4E4"));
        this.f12326g.setLayoutParams(layoutParams8);
        this.f12325f = new PAGButton(context);
        this.f12324e.setId(520093719);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(0, -2);
        layoutParams9.rightMargin = m17436a(10.0f);
        layoutParams9.weight = 1.0f;
        this.f12325f.setPadding(0, m17436a(16.0f), 0, m17436a(16.0f));
        this.f12325f.setBackground(null);
        this.f12325f.setGravity(17);
        this.f12325f.setSingleLine(true);
        this.f12325f.setTextColor(Color.parseColor("#38ADFF"));
        this.f12325f.setTextSize(16.0f);
        this.f12325f.setLayoutParams(layoutParams9);
        pAGRelativeLayout.addView(pAGLinearLayout);
        pAGLinearLayout.addView(this.f12322c);
        pAGLinearLayout.addView(this.f12321b);
        pAGLinearLayout.addView(this.f12323d);
        pAGLinearLayout.addView(view);
        pAGLinearLayout.addView(pAGLinearLayout2);
        pAGLinearLayout2.addView(this.f12324e);
        pAGLinearLayout2.addView(this.f12326g);
        pAGLinearLayout2.addView(this.f12325f);
        return pAGRelativeLayout;
    }

    /* renamed from: a */
    private int m17436a(float f2) {
        return C3165ad.m18372b(getContext(), f2);
    }

    /* renamed from: a */
    public DialogC3036a m17440a(a aVar) {
        this.f12320a = aVar;
        return this;
    }

    /* renamed from: a */
    public DialogC3036a m17441a(String str) {
        this.f12328i = str;
        return this;
    }

    /* renamed from: b */
    public DialogC3036a m17442b(String str) {
        this.f12330k = str;
        return this;
    }

    /* renamed from: c */
    public DialogC3036a m17443c(String str) {
        this.f12331l = str;
        return this;
    }
}

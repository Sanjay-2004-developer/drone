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
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.core.customview.PAGButton;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ad;

/* compiled from: CustomCommonDialog.java */
/* loaded from: classes2.dex */
public class a extends Dialog {

    /* renamed from: a, reason: collision with root package name */
    public InterfaceC0150a f7065a;

    /* renamed from: b, reason: collision with root package name */
    private PAGImageView f7066b;

    /* renamed from: c, reason: collision with root package name */
    private PAGTextView f7067c;

    /* renamed from: d, reason: collision with root package name */
    private PAGTextView f7068d;

    /* renamed from: e, reason: collision with root package name */
    private PAGButton f7069e;

    /* renamed from: f, reason: collision with root package name */
    private PAGButton f7070f;

    /* renamed from: g, reason: collision with root package name */
    private View f7071g;

    /* renamed from: h, reason: collision with root package name */
    private final Context f7072h;

    /* renamed from: i, reason: collision with root package name */
    private String f7073i;

    /* renamed from: j, reason: collision with root package name */
    private String f7074j;

    /* renamed from: k, reason: collision with root package name */
    private String f7075k;

    /* renamed from: l, reason: collision with root package name */
    private String f7076l;

    /* renamed from: m, reason: collision with root package name */
    private int f7077m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f7078n;

    /* compiled from: CustomCommonDialog.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.widget.a$a, reason: collision with other inner class name */
    public interface InterfaceC0150a {
        void a();

        void b();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
    }

    public a(Context context) {
        super(context, s.f(context, "tt_custom_dialog"));
        this.f7077m = -1;
        this.f7078n = false;
        this.f7072h = context;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(a(this.f7072h));
        setCanceledOnTouchOutside(false);
        b();
        a();
    }

    private void a() {
        this.f7070f.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (a.this.f7065a != null) {
                    a.this.f7065a.a();
                }
            }
        });
        this.f7069e.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.a.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (a.this.f7065a != null) {
                    a.this.f7065a.b();
                }
            }
        });
    }

    private void b() {
        if (!TextUtils.isEmpty(this.f7074j)) {
            this.f7067c.setText(this.f7074j);
            this.f7067c.setVisibility(0);
        } else {
            this.f7067c.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.f7073i)) {
            this.f7068d.setText(this.f7073i);
        }
        if (!TextUtils.isEmpty(this.f7075k)) {
            this.f7070f.setText(this.f7075k);
        } else {
            this.f7070f.setText(s.a(o.a(), "tt_postive_txt"));
        }
        if (!TextUtils.isEmpty(this.f7076l)) {
            this.f7069e.setText(this.f7076l);
        } else {
            this.f7069e.setText(s.a(o.a(), "tt_negtive_txt"));
        }
        int i2 = this.f7077m;
        if (i2 != -1) {
            this.f7066b.setImageResource(i2);
            this.f7066b.setVisibility(0);
        } else {
            this.f7066b.setVisibility(8);
        }
        if (this.f7078n) {
            this.f7071g.setVisibility(8);
            this.f7069e.setVisibility(8);
        } else {
            this.f7069e.setVisibility(0);
            this.f7071g.setVisibility(0);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        b();
    }

    private View a(Context context) {
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        pAGRelativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        pAGLinearLayout.setMinimumWidth(a(260.0f));
        pAGLinearLayout.setPadding(0, a(32.0f), 0, 0);
        pAGLinearLayout.setBackground(s.c(context, "tt_custom_dialog_bg"));
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setLayoutParams(layoutParams);
        this.f7067c = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        layoutParams2.leftMargin = a(16.0f);
        layoutParams2.rightMargin = a(16.0f);
        layoutParams2.bottomMargin = a(16.0f);
        this.f7067c.setGravity(17);
        this.f7067c.setVisibility(0);
        this.f7067c.setTextColor(Color.parseColor("#333333"));
        this.f7067c.setTextSize(18.0f);
        this.f7067c.setLayoutParams(layoutParams2);
        this.f7066b = new PAGImageView(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        layoutParams3.leftMargin = a(16.0f);
        layoutParams3.rightMargin = a(16.0f);
        layoutParams3.bottomMargin = a(10.0f);
        this.f7066b.setMaxHeight(a(150.0f));
        this.f7066b.setMaxWidth(a(150.0f));
        this.f7066b.setVisibility(0);
        this.f7066b.setLayoutParams(layoutParams3);
        this.f7068d = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.leftMargin = a(20.0f);
        layoutParams4.rightMargin = a(20.0f);
        this.f7068d.setGravity(17);
        this.f7068d.setLineSpacing(a(3.0f), 1.2f);
        this.f7068d.setTextSize(18.0f);
        this.f7068d.setTextColor(Color.parseColor("#000000"));
        this.f7068d.setLayoutParams(layoutParams4);
        View view = new View(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, 1);
        layoutParams5.topMargin = a(32.0f);
        view.setBackgroundColor(Color.parseColor("#E4E4E4"));
        view.setLayoutParams(layoutParams5);
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        pAGLinearLayout2.setOrientation(0);
        pAGLinearLayout2.setLayoutParams(layoutParams6);
        PAGButton pAGButton = new PAGButton(context);
        this.f7069e = pAGButton;
        pAGButton.setId(520093718);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(0, -2);
        layoutParams7.leftMargin = a(10.0f);
        layoutParams7.weight = 1.0f;
        this.f7069e.setPadding(0, a(16.0f), 0, a(16.0f));
        this.f7069e.setBackground(null);
        this.f7069e.setGravity(17);
        this.f7069e.setSingleLine(true);
        this.f7069e.setTextColor(Color.parseColor("#999999"));
        this.f7069e.setTextSize(16.0f);
        this.f7069e.setLayoutParams(layoutParams7);
        this.f7071g = new View(context);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(1, -1);
        this.f7071g.setBackgroundColor(Color.parseColor("#E4E4E4"));
        this.f7071g.setLayoutParams(layoutParams8);
        this.f7070f = new PAGButton(context);
        this.f7069e.setId(520093719);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(0, -2);
        layoutParams9.rightMargin = a(10.0f);
        layoutParams9.weight = 1.0f;
        this.f7070f.setPadding(0, a(16.0f), 0, a(16.0f));
        this.f7070f.setBackground(null);
        this.f7070f.setGravity(17);
        this.f7070f.setSingleLine(true);
        this.f7070f.setTextColor(Color.parseColor("#38ADFF"));
        this.f7070f.setTextSize(16.0f);
        this.f7070f.setLayoutParams(layoutParams9);
        pAGRelativeLayout.addView(pAGLinearLayout);
        pAGLinearLayout.addView(this.f7067c);
        pAGLinearLayout.addView(this.f7066b);
        pAGLinearLayout.addView(this.f7068d);
        pAGLinearLayout.addView(view);
        pAGLinearLayout.addView(pAGLinearLayout2);
        pAGLinearLayout2.addView(this.f7069e);
        pAGLinearLayout2.addView(this.f7071g);
        pAGLinearLayout2.addView(this.f7070f);
        return pAGRelativeLayout;
    }

    private int a(float f2) {
        return ad.b(getContext(), f2);
    }

    public a a(InterfaceC0150a interfaceC0150a) {
        this.f7065a = interfaceC0150a;
        return this;
    }

    public a a(String str) {
        this.f7073i = str;
        return this;
    }

    public a b(String str) {
        this.f7075k = str;
        return this;
    }

    public a c(String str) {
        this.f7076l = str;
        return this;
    }
}

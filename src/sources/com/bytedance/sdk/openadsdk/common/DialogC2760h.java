package com.bytedance.sdk.openadsdk.common;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.C2517a;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: TTPrivacyAdReportDialog.java */
/* renamed from: com.bytedance.sdk.openadsdk.common.h */
/* loaded from: classes2.dex */
public class DialogC2760h extends Dialog {

    /* renamed from: b */
    private static final String[] f9884b = {"SDK version", "App", "App version", "OS", "Device", "Creative info"};

    /* renamed from: a */
    private final Handler f9885a;

    /* renamed from: c */
    private String f9886c;

    /* renamed from: d */
    private TextView f9887d;

    /* renamed from: e */
    private Button f9888e;

    /* renamed from: f */
    private ImageView f9889f;

    public DialogC2760h(Context context) {
        super(context, C2535s.m13531f(context, "tt_privacy_dialog_theme_ad_report"));
        this.f9885a = new Handler(Looper.getMainLooper());
        this.f9886c = "";
    }

    /* renamed from: a */
    public void m14551a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f9886c = C2517a.m13426a(new JSONObject(str)).toString();
        } catch (JSONException e2) {
            C2528l.m13490e("TTPrivacyAdReportDialog", e2.getMessage());
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(m14545a(getContext()), new ViewGroup.LayoutParams(C3165ad.m18382c(getContext()), (int) (C3165ad.m18387d(getContext()) * 0.9d)));
        m14550b();
        if (getWindow() != null) {
            getWindow().setGravity(80);
        }
    }

    /* renamed from: b */
    private void m14550b() {
        final String m18304e = C3164ac.m18304e();
        final String m18312g = C3164ac.m18312g();
        final String str = "Android " + Build.VERSION.RELEASE;
        final String str2 = Build.BRAND + " " + Build.MODEL;
        this.f9888e.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.h.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ClipboardManager clipboardManager = (ClipboardManager) DialogC2760h.this.getContext().getSystemService("clipboard");
                if (clipboardManager != null) {
                    StringBuilder sb = new StringBuilder();
                    String[] strArr = {BuildConfig.VERSION_NAME, m18304e, m18312g, str, str2, DialogC2760h.this.f9886c};
                    for (int i2 = 0; i2 < DialogC2760h.f9884b.length; i2++) {
                        sb.append(DialogC2760h.f9884b[i2]);
                        sb.append(": ");
                        sb.append(strArr[i2]);
                        sb.append("\n");
                    }
                    try {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText("pangle sdk build info", sb));
                    } catch (Throwable unused) {
                    }
                }
            }
        });
        this.f9889f.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.h.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogC2760h.this.f9887d.setText("loading ...");
                DialogC2760h.this.cancel();
            }
        });
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            super.show();
            this.f9885a.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.h.3
                @Override // java.lang.Runnable
                public void run() {
                    DialogC2760h.this.f9887d.setText(DialogC2760h.this.f9886c);
                }
            }, 1000L);
        } catch (Exception e2) {
            ApmHelper.reportCustomError("showPrivacyAdReportDialogError", "showPrivacyAdReportDialogError", e2);
        }
    }

    /* renamed from: a */
    private View m14545a(Context context) {
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        pAGLinearLayout.setBackground(C2535s.m13528c(context, "tt_ad_report_info_bg"));
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setLayoutParams(layoutParams);
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        pAGRelativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, m14544a(44.0f)));
        PAGTextView pAGTextView = new PAGTextView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(m14544a(191.0f), m14544a(24.0f));
        layoutParams2.addRule(13);
        pAGTextView.setGravity(17);
        pAGTextView.setText("Ad Report");
        pAGTextView.setTextColor(Color.parseColor("#161823"));
        pAGTextView.setTextSize(1, 17.0f);
        pAGTextView.setLayoutParams(layoutParams2);
        this.f9889f = new PAGImageView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(m14544a(40.0f), m14544a(44.0f));
        layoutParams3.addRule(11);
        layoutParams3.addRule(15);
        layoutParams3.rightMargin = m14544a(8.0f);
        this.f9889f.setPadding(m14544a(12.0f), m14544a(14.0f), m14544a(12.0f), m14544a(14.0f));
        this.f9889f.setImageResource(C2535s.m13529d(context, "tt_ad_xmark"));
        this.f9889f.setLayoutParams(layoutParams3);
        View view = new View(context);
        ViewGroup.LayoutParams layoutParams4 = new ViewGroup.LayoutParams(-1, m14544a(0.5f));
        view.setBackgroundColor(Color.parseColor("#1F161823"));
        view.setLayoutParams(layoutParams4);
        ScrollView scrollView = new ScrollView(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams5.leftMargin = m14544a(16.0f);
        layoutParams5.rightMargin = m14544a(16.0f);
        layoutParams5.weight = 1.0f;
        layoutParams5.setMarginStart(m14544a(16.0f));
        layoutParams5.setMarginEnd(m14544a(16.0f));
        scrollView.setLayoutParams(layoutParams5);
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(context);
        ViewGroup.LayoutParams layoutParams6 = new ViewGroup.LayoutParams(-1, -1);
        pAGLinearLayout2.setOrientation(1);
        pAGLinearLayout2.setLayoutParams(layoutParams6);
        String m18304e = C3164ac.m18304e();
        String m18312g = C3164ac.m18312g();
        String str = "Android " + Build.VERSION.RELEASE;
        String str2 = Build.BRAND + " " + Build.MODEL;
        PAGLinearLayout m14546a = m14546a(context, "SDK version", BuildConfig.VERSION_NAME);
        PAGLinearLayout m14546a2 = m14546a(context, "App", m18304e);
        PAGLinearLayout m14546a3 = m14546a(context, "App version", m18312g);
        PAGLinearLayout m14546a4 = m14546a(context, "OS", str);
        PAGLinearLayout m14546a5 = m14546a(context, "Device", str2);
        PAGLinearLayout m14546a6 = m14546a(context, "Creative info", "loading ...");
        PAGLinearLayout pAGLinearLayout3 = new PAGLinearLayout(context);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, m14544a(76.0f));
        pAGLinearLayout3.setBackgroundColor(Color.parseColor("#ffffff"));
        pAGLinearLayout3.setLayoutParams(layoutParams7);
        this.f9888e = new Button(context);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -1);
        int m14544a = m14544a(16.0f);
        layoutParams8.setMargins(m14544a, m14544a, m14544a, m14544a);
        this.f9888e.setBackground(C2535s.m13528c(context, "tt_ad_report_info_button_bg"));
        this.f9888e.setText("copy all");
        this.f9888e.setTextColor(Color.parseColor("#333333"));
        this.f9888e.setTextSize(14.0f);
        this.f9888e.setLayoutParams(layoutParams8);
        pAGLinearLayout.addView(pAGRelativeLayout);
        pAGRelativeLayout.addView(pAGTextView);
        pAGRelativeLayout.addView(this.f9889f);
        pAGLinearLayout.addView(view);
        pAGLinearLayout.addView(scrollView);
        scrollView.addView(pAGLinearLayout2);
        pAGLinearLayout2.addView(m14546a);
        pAGLinearLayout2.addView(m14546a2);
        pAGLinearLayout2.addView(m14546a3);
        pAGLinearLayout2.addView(m14546a4);
        pAGLinearLayout2.addView(m14546a5);
        pAGLinearLayout2.addView(m14546a6);
        pAGLinearLayout.addView(pAGLinearLayout3);
        pAGLinearLayout3.addView(this.f9888e);
        return pAGLinearLayout;
    }

    /* renamed from: a */
    private PAGLinearLayout m14546a(Context context, String str, String str2) {
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, str.equals("Creative info") ? -2 : m14544a(74.0f));
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setPadding(0, m14544a(16.0f), 0, m14544a(16.0f));
        pAGLinearLayout.setLayoutParams(layoutParams);
        PAGTextView pAGTextView = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.bottomMargin = m14544a(7.0f);
        pAGTextView.setIncludeFontPadding(false);
        pAGTextView.setText(str);
        pAGTextView.setTextColor(Color.parseColor("#333333"));
        pAGTextView.setTextSize(16.0f);
        pAGTextView.setTypeface(Typeface.defaultFromStyle(1));
        pAGTextView.setLayoutParams(layoutParams2);
        pAGLinearLayout.addView(pAGTextView);
        PAGTextView pAGTextView2 = new PAGTextView(context);
        if (str.equals("Creative info")) {
            this.f9887d = pAGTextView2;
        }
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        pAGTextView2.setIncludeFontPadding(false);
        pAGTextView2.setTextColor(Color.parseColor("#666666"));
        pAGTextView2.setText(str2);
        pAGTextView2.setTextSize(14.0f);
        pAGTextView2.setLayoutParams(layoutParams3);
        pAGLinearLayout.addView(pAGTextView2);
        return pAGLinearLayout;
    }

    /* renamed from: a */
    private int m14544a(float f2) {
        return C3165ad.m18372b(getContext(), f2);
    }
}

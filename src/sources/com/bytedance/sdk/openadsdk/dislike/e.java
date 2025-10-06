package com.bytedance.sdk.openadsdk.dislike;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.customview.PAGEditText;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ad;
import java.util.ArrayList;

/* compiled from: TTDislikeSuggestionDialog.java */
/* loaded from: classes2.dex */
public class e extends Dialog {

    /* renamed from: a, reason: collision with root package name */
    private PAGLinearLayout f7247a;

    /* renamed from: b, reason: collision with root package name */
    private a f7248b;

    /* renamed from: c, reason: collision with root package name */
    private PAGEditText f7249c;

    /* renamed from: d, reason: collision with root package name */
    private PAGTextView f7250d;

    /* renamed from: e, reason: collision with root package name */
    private PAGTextView f7251e;

    /* renamed from: f, reason: collision with root package name */
    private PAGImageView f7252f;

    /* renamed from: g, reason: collision with root package name */
    private String f7253g;

    /* renamed from: h, reason: collision with root package name */
    private String f7254h;

    /* compiled from: TTDislikeSuggestionDialog.java */
    public interface a {
        void a();

        void a(int i2, FilterWord filterWord);

        void b();

        void c();

        void d();
    }

    public e(Context context) {
        super(context, s.f(context, "tt_quick_option_dialog"));
        setCanceledOnTouchOutside(false);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PAGLinearLayout a2 = a(o.a());
        this.f7247a = a2;
        setContentView(a2);
        a(this.f7247a);
        c();
        a();
        d();
    }

    private void a(View view) {
        a((EditText) this.f7249c);
        this.f7251e.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.dislike.e.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                String obj = e.this.f7249c.getText().toString();
                if (obj.length() <= 0 || obj.isEmpty()) {
                    return;
                }
                FilterWord filterWord = new FilterWord("0:00", obj);
                ArrayList arrayList = new ArrayList();
                arrayList.add(filterWord);
                com.bytedance.sdk.openadsdk.dislike.a.a().a(e.this.f7253g, arrayList, e.this.f7254h, obj);
                if (e.this.f7248b != null) {
                    e.this.f7248b.a(4, filterWord);
                }
                e.this.dismiss();
            }
        });
        this.f7252f.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.dislike.e.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (e.this.f7248b != null) {
                    e.this.f7248b.c();
                }
                e.this.dismiss();
            }
        });
        this.f7249c.addTextChangedListener(new TextWatcher() { // from class: com.bytedance.sdk.openadsdk.dislike.e.3
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                int round = Math.round(charSequence.length());
                e.this.f7250d.setText(round + "");
                if (round > 0) {
                    e.this.f7251e.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                    e.this.f7251e.setClickable(true);
                } else {
                    e.this.f7251e.setTextColor(-7829368);
                    e.this.f7251e.setClickable(false);
                }
            }
        });
    }

    public static void a(EditText editText) {
        editText.setFilters(new InputFilter[]{new InputFilter() { // from class: com.bytedance.sdk.openadsdk.dislike.e.4
            @Override // android.text.InputFilter
            public CharSequence filter(CharSequence charSequence, int i2, int i3, Spanned spanned, int i4, int i5) {
                while (i2 < i3) {
                    int type = Character.getType(charSequence.charAt(i2));
                    if (type == 19 || type == 28) {
                        return "";
                    }
                    i2++;
                }
                return null;
            }
        }, new InputFilter.LengthFilter(500)});
    }

    private void c() {
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        Window window = getWindow();
        if (window != null) {
            if (window.getDecorView() != null) {
                window.getDecorView().setPadding(0, 0, 0, 0);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setGravity(80);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        a aVar = this.f7248b;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        b();
        super.dismiss();
        a aVar = this.f7248b;
        if (aVar != null) {
            aVar.b();
        }
    }

    public void a(a aVar) {
        this.f7248b = aVar;
    }

    public void a() {
        PAGEditText pAGEditText = this.f7249c;
        if (pAGEditText == null) {
            return;
        }
        pAGEditText.requestFocus();
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(5);
        }
    }

    public void b() {
        InputMethodManager inputMethodManager;
        PAGEditText pAGEditText = this.f7249c;
        if (pAGEditText == null || (inputMethodManager = (InputMethodManager) pAGEditText.getContext().getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(this.f7247a.getWindowToken(), 0);
    }

    private void d() {
        setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.bytedance.sdk.openadsdk.dislike.e.5
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                if (e.this.f7248b != null) {
                    e.this.f7248b.d();
                }
            }
        });
    }

    public void a(String str, String str2) {
        this.f7253g = str;
        this.f7254h = str2;
    }

    private PAGLinearLayout a(Context context) {
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setBackground(s.c(context, "tt_dislike_dialog_bg"));
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        pAGRelativeLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, ad.b(context, 48.0f)));
        pAGRelativeLayout.setBackground(s.c(context, "tt_dislike_dialog_bg"));
        this.f7252f = new PAGImageView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(16);
        layoutParams.topMargin = ad.b(context, 12.0f);
        layoutParams.leftMargin = ad.b(context, 12.0f);
        this.f7252f.setLayoutParams(layoutParams);
        this.f7252f.setClickable(true);
        this.f7252f.setFocusable(true);
        this.f7252f.setImageResource(s.d(context, "tt_titlebar_close_seletor"));
        PAGTextView pAGTextView = new PAGTextView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(16);
        layoutParams2.topMargin = ad.b(context, 12.0f);
        pAGTextView.setLayoutParams(layoutParams2);
        pAGTextView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        pAGTextView.setGravity(17);
        pAGTextView.setSingleLine(true);
        pAGTextView.setText(s.a(context, "tt_display_error"));
        pAGTextView.setTextColor(Color.parseColor("#161823"));
        pAGTextView.setTextSize(15.0f);
        pAGTextView.setTypeface(Typeface.defaultFromStyle(0));
        this.f7251e = new PAGTextView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(11);
        layoutParams3.addRule(16);
        layoutParams3.topMargin = ad.b(context, 12.0f);
        layoutParams3.leftMargin = ad.b(context, 5.0f);
        layoutParams3.rightMargin = ad.b(context, 12.0f);
        this.f7251e.setLayoutParams(layoutParams3);
        this.f7251e.setPadding(0, 0, ad.b(context, 12.0f), 0);
        this.f7251e.setTextSize(14.0f);
        this.f7251e.setTextColor(-7829368);
        this.f7251e.setClickable(false);
        this.f7251e.setVisibility(0);
        this.f7251e.setGravity(5);
        this.f7251e.setSingleLine(true);
        this.f7251e.setText(s.a(context, "tt_suggestion_commit"));
        View view = new View(context);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, ad.b(context, 0.5f)));
        view.setBackgroundColor(Color.parseColor("#0F161823"));
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(context);
        pAGLinearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        pAGLinearLayout2.setOrientation(0);
        this.f7249c = new PAGEditText(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 15.0f;
        layoutParams4.leftMargin = ad.b(context, 12.0f);
        layoutParams4.topMargin = ad.b(context, 11.5f);
        this.f7249c.setLayoutParams(layoutParams4);
        this.f7249c.setLines(7);
        this.f7249c.setHint(s.a(context, "tt_suggestion_description"));
        this.f7249c.setGravity(3);
        this.f7249c.setTextSize(15.0f);
        this.f7249c.setTextColor(Color.parseColor("#161823"));
        this.f7249c.setHintTextColor(Color.parseColor("#57161823"));
        this.f7249c.setBackground(null);
        this.f7249c.setImeOptions(268435456);
        this.f7250d = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, -2);
        layoutParams5.weight = 1.0f;
        layoutParams5.rightMargin = ad.b(context, 12.0f);
        layoutParams5.bottomMargin = ad.b(context, 6.0f);
        layoutParams5.gravity = 80;
        this.f7250d.setLayoutParams(layoutParams5);
        this.f7250d.setText("0");
        this.f7250d.setGravity(5);
        this.f7250d.setTextColor(Color.parseColor("#BF161823"));
        this.f7250d.setHintTextColor(Color.parseColor("#57161823"));
        this.f7250d.setTextSize(12.0f);
        pAGLinearLayout.addView(pAGRelativeLayout);
        pAGLinearLayout.addView(view);
        pAGLinearLayout.addView(pAGLinearLayout2);
        pAGRelativeLayout.addView(this.f7252f);
        pAGRelativeLayout.addView(pAGTextView);
        pAGRelativeLayout.addView(this.f7251e);
        pAGLinearLayout2.addView(this.f7249c);
        pAGLinearLayout2.addView(this.f7250d);
        return pAGLinearLayout;
    }
}

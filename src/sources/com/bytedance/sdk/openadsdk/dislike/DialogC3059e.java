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
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.customview.PAGEditText;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import java.util.ArrayList;

/* compiled from: TTDislikeSuggestionDialog.java */
/* renamed from: com.bytedance.sdk.openadsdk.dislike.e */
/* loaded from: classes2.dex */
public class DialogC3059e extends Dialog {

    /* renamed from: a */
    private PAGLinearLayout f12526a;

    /* renamed from: b */
    private a f12527b;

    /* renamed from: c */
    private PAGEditText f12528c;

    /* renamed from: d */
    private PAGTextView f12529d;

    /* renamed from: e */
    private PAGTextView f12530e;

    /* renamed from: f */
    private PAGImageView f12531f;

    /* renamed from: g */
    private String f12532g;

    /* renamed from: h */
    private String f12533h;

    /* compiled from: TTDislikeSuggestionDialog.java */
    /* renamed from: com.bytedance.sdk.openadsdk.dislike.e$a */
    public interface a {
        /* renamed from: a */
        void mo14487a();

        /* renamed from: a */
        void mo14488a(int i2, FilterWord filterWord);

        /* renamed from: b */
        void mo14489b();

        /* renamed from: c */
        void mo14490c();

        /* renamed from: d */
        void mo14491d();
    }

    public DialogC3059e(Context context) {
        super(context, C2535s.m13531f(context, "tt_quick_option_dialog"));
        setCanceledOnTouchOutside(false);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PAGLinearLayout m17683a = m17683a(C2985o.m16723a());
        this.f12526a = m17683a;
        setContentView(m17683a);
        m17684a(this.f12526a);
        m17688c();
        m17693a();
        m17690d();
    }

    /* renamed from: a */
    private void m17684a(View view) {
        m17685a((EditText) this.f12528c);
        this.f12530e.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.dislike.e.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                String obj = DialogC3059e.this.f12528c.getText().toString();
                if (obj.length() <= 0 || obj.isEmpty()) {
                    return;
                }
                FilterWord filterWord = new FilterWord("0:00", obj);
                ArrayList arrayList = new ArrayList();
                arrayList.add(filterWord);
                C3055a.m17648a().m17650a(DialogC3059e.this.f12532g, arrayList, DialogC3059e.this.f12533h, obj);
                if (DialogC3059e.this.f12527b != null) {
                    DialogC3059e.this.f12527b.mo14488a(4, filterWord);
                }
                DialogC3059e.this.dismiss();
            }
        });
        this.f12531f.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.dislike.e.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (DialogC3059e.this.f12527b != null) {
                    DialogC3059e.this.f12527b.mo14490c();
                }
                DialogC3059e.this.dismiss();
            }
        });
        this.f12528c.addTextChangedListener(new TextWatcher() { // from class: com.bytedance.sdk.openadsdk.dislike.e.3
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                int round = Math.round(charSequence.length());
                DialogC3059e.this.f12529d.setText(round + "");
                if (round > 0) {
                    DialogC3059e.this.f12530e.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                    DialogC3059e.this.f12530e.setClickable(true);
                } else {
                    DialogC3059e.this.f12530e.setTextColor(-7829368);
                    DialogC3059e.this.f12530e.setClickable(false);
                }
            }
        });
    }

    /* renamed from: a */
    public static void m17685a(EditText editText) {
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

    /* renamed from: c */
    private void m17688c() {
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
        a aVar = this.f12527b;
        if (aVar != null) {
            aVar.mo14487a();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        m17696b();
        super.dismiss();
        a aVar = this.f12527b;
        if (aVar != null) {
            aVar.mo14489b();
        }
    }

    /* renamed from: a */
    public void m17694a(a aVar) {
        this.f12527b = aVar;
    }

    /* renamed from: a */
    public void m17693a() {
        PAGEditText pAGEditText = this.f12528c;
        if (pAGEditText == null) {
            return;
        }
        pAGEditText.requestFocus();
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(5);
        }
    }

    /* renamed from: b */
    public void m17696b() {
        InputMethodManager inputMethodManager;
        PAGEditText pAGEditText = this.f12528c;
        if (pAGEditText == null || (inputMethodManager = (InputMethodManager) pAGEditText.getContext().getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(this.f12526a.getWindowToken(), 0);
    }

    /* renamed from: d */
    private void m17690d() {
        setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.bytedance.sdk.openadsdk.dislike.e.5
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                if (DialogC3059e.this.f12527b != null) {
                    DialogC3059e.this.f12527b.mo14491d();
                }
            }
        });
    }

    /* renamed from: a */
    public void m17695a(String str, String str2) {
        this.f12532g = str;
        this.f12533h = str2;
    }

    /* renamed from: a */
    private PAGLinearLayout m17683a(Context context) {
        PAGLinearLayout pAGLinearLayout = new PAGLinearLayout(context);
        pAGLinearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        pAGLinearLayout.setOrientation(1);
        pAGLinearLayout.setBackground(C2535s.m13528c(context, "tt_dislike_dialog_bg"));
        PAGRelativeLayout pAGRelativeLayout = new PAGRelativeLayout(context);
        pAGRelativeLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, C3165ad.m18372b(context, 48.0f)));
        pAGRelativeLayout.setBackground(C2535s.m13528c(context, "tt_dislike_dialog_bg"));
        this.f12531f = new PAGImageView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(16);
        layoutParams.topMargin = C3165ad.m18372b(context, 12.0f);
        layoutParams.leftMargin = C3165ad.m18372b(context, 12.0f);
        this.f12531f.setLayoutParams(layoutParams);
        this.f12531f.setClickable(true);
        this.f12531f.setFocusable(true);
        this.f12531f.setImageResource(C2535s.m13529d(context, "tt_titlebar_close_seletor"));
        PAGTextView pAGTextView = new PAGTextView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(16);
        layoutParams2.topMargin = C3165ad.m18372b(context, 12.0f);
        pAGTextView.setLayoutParams(layoutParams2);
        pAGTextView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        pAGTextView.setGravity(17);
        pAGTextView.setSingleLine(true);
        pAGTextView.setText(C2535s.m13523a(context, "tt_display_error"));
        pAGTextView.setTextColor(Color.parseColor("#161823"));
        pAGTextView.setTextSize(15.0f);
        pAGTextView.setTypeface(Typeface.defaultFromStyle(0));
        this.f12530e = new PAGTextView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(11);
        layoutParams3.addRule(16);
        layoutParams3.topMargin = C3165ad.m18372b(context, 12.0f);
        layoutParams3.leftMargin = C3165ad.m18372b(context, 5.0f);
        layoutParams3.rightMargin = C3165ad.m18372b(context, 12.0f);
        this.f12530e.setLayoutParams(layoutParams3);
        this.f12530e.setPadding(0, 0, C3165ad.m18372b(context, 12.0f), 0);
        this.f12530e.setTextSize(14.0f);
        this.f12530e.setTextColor(-7829368);
        this.f12530e.setClickable(false);
        this.f12530e.setVisibility(0);
        this.f12530e.setGravity(5);
        this.f12530e.setSingleLine(true);
        this.f12530e.setText(C2535s.m13523a(context, "tt_suggestion_commit"));
        View view = new View(context);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, C3165ad.m18372b(context, 0.5f)));
        view.setBackgroundColor(Color.parseColor("#0F161823"));
        PAGLinearLayout pAGLinearLayout2 = new PAGLinearLayout(context);
        pAGLinearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        pAGLinearLayout2.setOrientation(0);
        this.f12528c = new PAGEditText(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 15.0f;
        layoutParams4.leftMargin = C3165ad.m18372b(context, 12.0f);
        layoutParams4.topMargin = C3165ad.m18372b(context, 11.5f);
        this.f12528c.setLayoutParams(layoutParams4);
        this.f12528c.setLines(7);
        this.f12528c.setHint(C2535s.m13523a(context, "tt_suggestion_description"));
        this.f12528c.setGravity(3);
        this.f12528c.setTextSize(15.0f);
        this.f12528c.setTextColor(Color.parseColor("#161823"));
        this.f12528c.setHintTextColor(Color.parseColor("#57161823"));
        this.f12528c.setBackground(null);
        this.f12528c.setImeOptions(268435456);
        this.f12529d = new PAGTextView(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, -2);
        layoutParams5.weight = 1.0f;
        layoutParams5.rightMargin = C3165ad.m18372b(context, 12.0f);
        layoutParams5.bottomMargin = C3165ad.m18372b(context, 6.0f);
        layoutParams5.gravity = 80;
        this.f12529d.setLayoutParams(layoutParams5);
        this.f12529d.setText("0");
        this.f12529d.setGravity(5);
        this.f12529d.setTextColor(Color.parseColor("#BF161823"));
        this.f12529d.setHintTextColor(Color.parseColor("#57161823"));
        this.f12529d.setTextSize(12.0f);
        pAGLinearLayout.addView(pAGRelativeLayout);
        pAGLinearLayout.addView(view);
        pAGLinearLayout.addView(pAGLinearLayout2);
        pAGRelativeLayout.addView(this.f12531f);
        pAGRelativeLayout.addView(pAGTextView);
        pAGRelativeLayout.addView(this.f12530e);
        pAGLinearLayout2.addView(this.f12528c);
        pAGLinearLayout2.addView(this.f12529d);
        return pAGLinearLayout;
    }
}

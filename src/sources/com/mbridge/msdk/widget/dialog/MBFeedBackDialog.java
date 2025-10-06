package com.mbridge.msdk.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.InputDeviceCompat;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7745t;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* loaded from: classes4.dex */
public class MBFeedBackDialog extends Dialog {

    /* renamed from: a */
    private InterfaceC8547a f24590a;

    /* renamed from: b */
    private TextView f24591b;

    /* renamed from: c */
    private LinearLayout f24592c;

    /* renamed from: d */
    private Button f24593d;

    /* renamed from: e */
    private Button f24594e;

    /* renamed from: f */
    private Button f24595f;

    /* renamed from: g */
    private int f24596g;

    /* renamed from: h */
    private int f24597h;

    public void setConfirmText(String str) {
    }

    public MBFeedBackDialog(Context context, InterfaceC8547a interfaceC8547a) {
        super(context);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        requestWindowFeature(1);
        View inflate = LayoutInflater.from(context).inflate(C7745t.m26412a(context, "mbridge_cm_feedbackview", TtmlNode.TAG_LAYOUT), (ViewGroup) null);
        setDialogWidthAndHeight(0.5f, 0.8f);
        this.f24590a = interfaceC8547a;
        if (inflate != null) {
            setContentView(inflate);
            try {
                this.f24591b = (TextView) inflate.findViewById(C7745t.m26412a(context, "mbridge_video_common_alertview_titleview", "id"));
            } catch (Exception e2) {
                C7712aa.m26192a("MBAlertDialog", e2.getMessage());
            }
            try {
                this.f24592c = (LinearLayout) inflate.findViewById(C7745t.m26412a(context, "mbridge_video_common_alertview_contentview", "id"));
                this.f24593d = (Button) inflate.findViewById(C7745t.m26412a(context, "mbridge_video_common_alertview_confirm_button", "id"));
                this.f24594e = (Button) inflate.findViewById(C7745t.m26412a(context, "mbridge_video_common_alertview_cancel_button", "id"));
                this.f24595f = (Button) inflate.findViewById(C7745t.m26412a(context, "mbridge_video_common_alertview_private_action_button", "id"));
            } catch (Exception e3) {
                C7712aa.m26192a("MBAlertDialog", e3.getMessage());
            }
        }
        setCanceledOnTouchOutside(false);
        setCancelable(false);
        Button button = this.f24594e;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.widget.dialog.MBFeedBackDialog.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (MBFeedBackDialog.this.f24590a != null) {
                        MBFeedBackDialog.this.f24590a.mo25158b();
                    }
                    MBFeedBackDialog.this.dismiss();
                }
            });
        }
        Button button2 = this.f24593d;
        if (button2 != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.widget.dialog.MBFeedBackDialog.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (MBFeedBackDialog.this.f24590a != null) {
                        MBFeedBackDialog.this.f24590a.mo25159c();
                    }
                    MBFeedBackDialog.this.dismiss();
                }
            });
        }
        Button button3 = this.f24595f;
        if (button3 != null) {
            button3.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.widget.dialog.MBFeedBackDialog.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MBFeedBackDialog.this.dismiss();
                    if (MBFeedBackDialog.this.f24590a != null) {
                        MBFeedBackDialog.this.f24590a.mo25157a();
                    }
                }
            });
        }
        setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.mbridge.msdk.widget.dialog.MBFeedBackDialog.4
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                if (MBFeedBackDialog.this.f24590a != null) {
                    MBFeedBackDialog.this.f24590a.mo25159c();
                }
            }
        });
    }

    public void setCancelButtonClickable(boolean z) {
        Button button = this.f24594e;
        if (button != null) {
            button.setClickable(z);
            if (z) {
                this.f24594e.setBackgroundResource(getContext().getResources().getIdentifier("mbridge_cm_feedback_choice_btn_bg_pressed", "drawable", C7535b.m25216d().m25227b()));
                this.f24594e.setAlpha(1.0f);
            } else {
                this.f24594e.setBackgroundResource(getContext().getResources().getIdentifier("mbridge_cm_feedback_choice_btn_bg_pressed", "drawable", C7535b.m25216d().m25227b()));
                this.f24594e.setAlpha(0.4f);
            }
        }
    }

    public void clear() {
        if (this.f24590a != null) {
            this.f24590a = null;
        }
    }

    public InterfaceC8547a getListener() {
        return this.f24590a;
    }

    public void setListener(InterfaceC8547a interfaceC8547a) {
        this.f24590a = interfaceC8547a;
    }

    public void setTitle(String str) {
        TextView textView = this.f24591b;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setContent(ViewGroup viewGroup) {
        LinearLayout linearLayout = this.f24592c;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(viewGroup);
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
            layoutParams.leftMargin = C7717af.m26267b(C7535b.m25216d().m25238g(), 16.0f);
            layoutParams.rightMargin = C7717af.m26267b(C7535b.m25216d().m25238g(), 16.0f);
            layoutParams.topMargin = C7717af.m26267b(C7535b.m25216d().m25238g(), 3.0f);
            layoutParams.bottomMargin = C7717af.m26267b(C7535b.m25216d().m25238g(), 3.0f);
            this.f24592c.addView(viewGroup, layoutParams);
        }
    }

    public void setPrivacyText(String str) {
        Button button = this.f24595f;
        if (button != null) {
            button.setText(str);
        }
    }

    public void setCancelText(String str) {
        Button button = this.f24594e;
        if (button != null) {
            button.setText(str);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        try {
            getWindow().setFlags(8, 8);
            super.show();
            hideNavigationBar(getWindow());
            getWindow().clearFlags(8);
        } catch (Exception e2) {
            C7712aa.m26198d("MBAlertDialog", e2.getMessage());
            super.show();
        }
    }

    public void hideNavigationBar(Window window) {
        if (window != null) {
            window.setFlags(1024, 1024);
            window.addFlags(67108864);
            window.getDecorView().setSystemUiVisibility(InputDeviceCompat.SOURCE_TOUCHSCREEN);
            if (Build.VERSION.SDK_INT >= 28) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.layoutInDisplayCutoutMode = 1;
                window.setAttributes(attributes);
            }
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setLayout(-1, -1);
            window.setGravity(17);
        }
    }

    public void setDialogWidthAndHeight(float f2, float f3) {
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        if (isScreenOrientationPortrait(getContext())) {
            this.f24597h = displayMetrics.widthPixels;
            this.f24596g = displayMetrics.heightPixels;
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.width = -1;
            attributes.height = (int) (this.f24596g * f3);
            attributes.gravity = 80;
            getWindow().setAttributes(attributes);
            return;
        }
        this.f24597h = displayMetrics.heightPixels;
        this.f24596g = displayMetrics.widthPixels;
        WindowManager.LayoutParams attributes2 = getWindow().getAttributes();
        attributes2.width = (int) (this.f24596g * f2);
        attributes2.height = -1;
        attributes2.gravity = 17;
        getWindow().setAttributes(attributes2);
    }

    public static boolean isScreenOrientationPortrait(Context context) {
        return context.getResources().getConfiguration().orientation == 1;
    }
}

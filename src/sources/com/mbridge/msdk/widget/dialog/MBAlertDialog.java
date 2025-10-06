package com.mbridge.msdk.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.view.InputDeviceCompat;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7720ai;
import com.mbridge.msdk.foundation.tools.C7745t;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Locale;

/* loaded from: classes4.dex */
public class MBAlertDialog extends Dialog {

    /* renamed from: a */
    private InterfaceC8547a f24581a;

    /* renamed from: b */
    private TextView f24582b;

    /* renamed from: c */
    private TextView f24583c;

    /* renamed from: d */
    private Button f24584d;

    /* renamed from: e */
    private Button f24585e;

    public MBAlertDialog(Context context, final InterfaceC8547a interfaceC8547a) {
        super(context);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        requestWindowFeature(1);
        View inflate = LayoutInflater.from(context).inflate(C7745t.m26412a(context, "mbridge_cm_alertview", TtmlNode.TAG_LAYOUT), (ViewGroup) null);
        this.f24581a = interfaceC8547a;
        if (inflate != null) {
            setContentView(inflate);
            try {
                this.f24582b = (TextView) inflate.findViewById(C7745t.m26412a(context, "mbridge_video_common_alertview_titleview", "id"));
            } catch (Exception e2) {
                C7712aa.m26192a("MBAlertDialog", e2.getMessage());
            }
            try {
                this.f24583c = (TextView) inflate.findViewById(C7745t.m26412a(context, "mbridge_video_common_alertview_contentview", "id"));
                this.f24584d = (Button) inflate.findViewById(C7745t.m26412a(context, "mbridge_video_common_alertview_confirm_button", "id"));
                this.f24585e = (Button) inflate.findViewById(C7745t.m26412a(context, "mbridge_video_common_alertview_cancel_button", "id"));
            } catch (Exception e3) {
                C7712aa.m26192a("MBAlertDialog", e3.getMessage());
            }
        }
        Button button = this.f24585e;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.widget.dialog.MBAlertDialog.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    InterfaceC8547a interfaceC8547a2 = interfaceC8547a;
                    if (interfaceC8547a2 != null) {
                        interfaceC8547a2.mo25158b();
                    }
                    MBAlertDialog.this.cancel();
                    MBAlertDialog.this.clear();
                }
            });
        }
        Button button2 = this.f24584d;
        if (button2 != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.widget.dialog.MBAlertDialog.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    InterfaceC8547a interfaceC8547a2 = interfaceC8547a;
                    if (interfaceC8547a2 != null) {
                        interfaceC8547a2.mo25159c();
                    }
                    MBAlertDialog.this.cancel();
                    MBAlertDialog.this.clear();
                }
            });
        }
        setCanceledOnTouchOutside(false);
        setCancelable(false);
    }

    public void clear() {
        if (this.f24581a != null) {
            this.f24581a = null;
        }
    }

    public void setTitle(String str) {
        TextView textView = this.f24582b;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setContent(String str) {
        TextView textView = this.f24583c;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setConfirmText(String str) {
        Button button = this.f24584d;
        if (button != null) {
            button.setText(str);
        }
    }

    public void setCancelText(String str) {
        Button button = this.f24585e;
        if (button != null) {
            button.setText(str);
        }
    }

    /* renamed from: a */
    private void m29020a(String str, String str2, String str3, String str4) {
        setTitle(str);
        setContent(str2);
        setConfirmText(str3);
        setCancelText(str4);
    }

    public void makeRVAlertView(String str) {
        try {
            String obj = C7720ai.m26316b(getContext(), "MBridge_ConfirmTitle" + str, "").toString();
            String obj2 = C7720ai.m26316b(getContext(), "MBridge_ConfirmContent" + str, "").toString();
            String obj3 = C7720ai.m26316b(getContext(), "MBridge_CancelText" + str, "").toString();
            String obj4 = C7720ai.m26316b(getContext(), "MBridge_ConfirmText" + str, "").toString();
            C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
            if (TextUtils.isEmpty(obj) && TextUtils.isEmpty(obj2) && TextUtils.isEmpty(obj3) && TextUtils.isEmpty(obj4)) {
                if (m24393b != null) {
                    m29020a(m24393b.m24288ad(), m24393b.m24289ae(), m24393b.m24290af(), m24393b.m24291ag());
                    return;
                }
                String language = Locale.getDefault().getLanguage();
                if (!TextUtils.isEmpty(language) && language.equals("zh")) {
                    setTitle("确认关闭？");
                    setContent("关闭后您将不会获得任何奖励噢~ ");
                    setConfirmText("确认关闭");
                    setCancelText("继续观看");
                    return;
                }
                setTitle("Confirm to close? ");
                setContent("You will not be rewarded after closing the window");
                setConfirmText("Close it");
                setCancelText("Continue");
                return;
            }
            String language2 = Locale.getDefault().getLanguage();
            if (TextUtils.isEmpty(obj)) {
                if (m24393b != null) {
                    obj = m24393b.m24288ad();
                } else if (!TextUtils.isEmpty(language2) && language2.equals("zh")) {
                    setTitle("确认关闭？");
                } else {
                    setTitle("Confirm to close? ");
                }
            }
            if (TextUtils.isEmpty(obj2)) {
                if (m24393b != null) {
                    obj2 = m24393b.m24289ae();
                } else if (!TextUtils.isEmpty(language2) && language2.equals("zh")) {
                    setContent("关闭后您将不会获得任何奖励噢~ ");
                } else {
                    setContent("You will not be rewarded after closing the window");
                }
            }
            if (TextUtils.isEmpty(obj4)) {
                if (m24393b != null) {
                    obj4 = m24393b.m24290af();
                } else if (!TextUtils.isEmpty(language2) && language2.equals("zh")) {
                    setConfirmText("确认关闭");
                } else {
                    setConfirmText("Close it");
                }
            }
            if (TextUtils.isEmpty(obj3)) {
                if (m24393b != null) {
                    obj3 = m24393b.m24291ag();
                } else if (!TextUtils.isEmpty(language2) && language2.equals("zh")) {
                    setCancelText("继续观看");
                } else {
                    setCancelText("Continue");
                }
            }
            m29020a(obj, obj2, obj4, obj3);
        } catch (Exception e2) {
            C7712aa.m26192a("MBAlertDialog", e2.getMessage());
        }
    }

    public void makePlayableAlertView() {
        C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
        if (m24393b != null) {
            m29020a(m24393b.m24288ad(), m24393b.m24289ae(), m24393b.m24290af(), m24393b.m24292ah());
            return;
        }
        String language = Locale.getDefault().getLanguage();
        if (!TextUtils.isEmpty(language) && language.equals("zh")) {
            setTitle("确认关闭？");
            setContent("关闭后您将不会获得任何奖励噢~ ");
            setConfirmText("确认关闭");
            setCancelText("继续试玩");
            return;
        }
        setTitle("Confirm to close? ");
        setContent("You will not be rewarded after closing the window");
        setConfirmText("Close it");
        setCancelText("Continue");
    }

    public void makeIVAlertView(int i2, String str) {
        try {
            String obj = C7720ai.m26316b(getContext(), "MBridge_ConfirmTitle" + str, "").toString();
            String obj2 = C7720ai.m26316b(getContext(), "MBridge_ConfirmContent" + str, "").toString();
            String obj3 = C7720ai.m26316b(getContext(), "MBridge_CancelText" + str, "").toString();
            String obj4 = C7720ai.m26316b(getContext(), "MBridge_ConfirmText" + str, "").toString();
            if (!TextUtils.isEmpty(obj) || !TextUtils.isEmpty(obj2) || !TextUtils.isEmpty(obj3) || !TextUtils.isEmpty(obj4)) {
                m29020a(obj, obj2, obj3, obj4);
            } else {
                String language = Locale.getDefault().getLanguage();
                if (!TextUtils.isEmpty(language) && language.equals("zh")) {
                    setTitle(i2 == C7604a.f20491o ? "确认关闭？" : "提示");
                    setContent(i2 == C7604a.f20491o ? "如果你选择继续，结束后将会获得奖励。确认关闭吗？" : "如果你选择继续，结束后将会获得奖励。是否继续？");
                    setConfirmText(i2 == C7604a.f20491o ? "确认关闭" : "取消");
                    setCancelText("继续");
                } else {
                    setTitle(i2 == C7604a.f20491o ? "Confirm" : "Tips");
                    setContent(i2 == C7604a.f20491o ? "If you choose to continue, you will receive a reward after the end. Confirm closed?" : "If you choose to continue, you will receive a reward after the end. Whether to continue?");
                    setConfirmText(i2 == C7604a.f20491o ? "Close" : "Cancel");
                    setCancelText("Continue");
                }
            }
        } catch (Exception e2) {
            C7712aa.m26192a("MBAlertDialog", e2.getMessage());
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
}

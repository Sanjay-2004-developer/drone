package com.bytedance.sdk.openadsdk.core.widget;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import java.util.Locale;

/* loaded from: classes2.dex */
public class PlayableLoadingView extends PAGFrameLayout {

    /* renamed from: a */
    private PAGProgressBar f12257a;

    /* renamed from: b */
    private TextView f12258b;

    /* renamed from: c */
    private TextView f12259c;

    /* renamed from: d */
    private boolean f12260d;

    public PlayableLoadingView(Context context) {
        super(context);
        setVisibility(8);
    }

    /* renamed from: c */
    private void m17419c() {
        if (this.f12260d) {
            return;
        }
        this.f12260d = true;
        setBackgroundColor(Color.parseColor("#0D1833"));
        setClickable(true);
        Context context = getContext();
        int m18372b = C3165ad.m18372b(context, 80.0f);
        int m18372b2 = C3165ad.m18372b(context, 10.0f);
        LinearLayout linearLayout = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        ImageView imageView = new ImageView(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(m18372b, C3165ad.m18372b(context, 53.0f));
        layoutParams2.gravity = 17;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setBackgroundResource(C2535s.m13529d(context, "tt_pangle_logo_white"));
        linearLayout.addView(imageView, layoutParams2);
        LinearLayout linearLayout2 = new LinearLayout(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = m18372b2;
        layoutParams3.gravity = 17;
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(layoutParams3);
        linearLayout.addView(linearLayout2);
        this.f12257a = new PAGProgressBar(context, null, R.attr.progressBarStyleHorizontal);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(m18372b, C3165ad.m18372b(context, 3.0f));
        layoutParams4.gravity = 17;
        this.f12257a.setProgress(1);
        this.f12257a.setProgressDrawable(C2535s.m13528c(context, "tt_playable_progress_style"));
        this.f12257a.setLayoutParams(layoutParams4);
        linearLayout2.addView(this.f12257a);
        this.f12258b = new TextView(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.leftMargin = m18372b2;
        this.f12258b.setGravity(16);
        int parseColor = Color.parseColor("#EEEEEE");
        this.f12258b.setTextColor(parseColor);
        this.f12258b.setTextSize(12.0f);
        this.f12258b.setLayoutParams(layoutParams5);
        linearLayout2.addView(this.f12258b);
        int m18372b3 = C3165ad.m18372b(context, 24.0f);
        int m18372b4 = C3165ad.m18372b(context, 8.0f);
        TextView textView = new TextView(context);
        this.f12259c = textView;
        textView.setId(C3174i.f13170bf);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.topMargin = C3165ad.m18372b(context, 72.0f);
        layoutParams6.gravity = 17;
        this.f12259c.setBackgroundResource(C2535s.m13529d(context, "tt_playable_btn_bk"));
        this.f12259c.setClickable(true);
        this.f12259c.setPadding(m18372b3, m18372b4, m18372b3, m18372b4);
        this.f12259c.setMaxLines(1);
        this.f12259c.setEllipsize(TextUtils.TruncateAt.END);
        this.f12259c.setTextColor(parseColor);
        this.f12259c.setTextSize(14.0f);
        this.f12259c.setText(C2535s.m13523a(context, "tt_try_now"));
        this.f12259c.setLayoutParams(layoutParams6);
        linearLayout.addView(this.f12259c);
        addView(linearLayout);
    }

    public void setProgress(int i2) {
        if (i2 < 0) {
            i2 = 0;
        }
        if (i2 > 100) {
            i2 = 100;
        }
        PAGProgressBar pAGProgressBar = this.f12257a;
        if (pAGProgressBar != null) {
            pAGProgressBar.setProgress(i2);
        }
        TextView textView = this.f12258b;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), "%d%%", Integer.valueOf(i2)));
        }
    }

    /* renamed from: a */
    public void m17420a() {
        setVisibility(8);
    }

    /* renamed from: b */
    public void m17421b() {
        m17419c();
        setVisibility(0);
    }

    public TextView getPlayView() {
        return this.f12259c;
    }
}

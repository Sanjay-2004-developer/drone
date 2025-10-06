package com.mbridge.msdk.foundation.webview;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.tools.C7717af;

/* loaded from: classes3.dex */
public class ToolBar extends LinearLayout {
    public ToolBar(Context context) {
        super(context);
        m26501a();
    }

    public ToolBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m26501a();
    }

    public void setOnItemClickListener(View.OnClickListener onClickListener) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            getChildAt(i2).setOnClickListener(onClickListener);
        }
    }

    public View getItem(String str) {
        return findViewWithTag(str);
    }

    /* renamed from: a */
    private void m26501a() {
        setOrientation(0);
        try {
            int m26267b = C7717af.m26267b(getContext(), 10.0f);
            setPadding(0, m26267b, 0, m26267b);
        } catch (Exception unused) {
        }
        try {
            ImageView imageView = (ImageView) m26502b();
            imageView.setTag("backward");
            imageView.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_cm_backward", "drawable", C7535b.m25216d().m25227b())));
            addView(imageView);
        } catch (Resources.NotFoundException unused2) {
        }
        try {
            ImageView imageView2 = (ImageView) m26502b();
            imageView2.setTag("forward");
            imageView2.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_cm_forward", "drawable", C7535b.m25216d().m25227b())));
            addView(imageView2);
        } catch (Resources.NotFoundException unused3) {
        }
        try {
            ImageView imageView3 = (ImageView) m26502b();
            imageView3.setTag("refresh");
            imageView3.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_cm_refresh", "drawable", C7535b.m25216d().m25227b())));
            addView(imageView3);
        } catch (Resources.NotFoundException unused4) {
        }
        try {
            ImageView imageView4 = (ImageView) m26502b();
            imageView4.setTag("exits");
            imageView4.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_cm_exits", "drawable", C7535b.m25216d().m25227b())));
            addView(imageView4);
        } catch (Resources.NotFoundException unused5) {
        }
    }

    /* renamed from: b */
    private View m26502b() {
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.weight = 1.0f;
        imageView.setLayoutParams(layoutParams);
        imageView.setClickable(true);
        return imageView;
    }
}

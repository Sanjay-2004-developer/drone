package com.mbridge.msdk.mbsignalcommon.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* loaded from: classes3.dex */
public class ActionBar extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    private WebView f21853a;

    /* renamed from: com.mbridge.msdk.mbsignalcommon.base.ActionBar$a */
    public interface InterfaceC7859a {
        /* renamed from: a */
        View m27013a();

        /* renamed from: a */
        void m27014a(View view, WebView webView);
    }

    public ActionBar(Context context) {
        super(context);
    }

    public ActionBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof InterfaceC7859a) {
            ((InterfaceC7859a) tag).m27014a(view, this.f21853a);
        }
    }

    public WebView getWebView() {
        return this.f21853a;
    }

    public void setWebView(WebView webView) {
        this.f21853a = webView;
    }

    public void addAction(InterfaceC7859a interfaceC7859a) {
        addAction(interfaceC7859a, getChildCount());
    }

    public void removeAllActions() {
        removeAllViews();
    }

    public void removeActionAt(int i2) {
        if (i2 < 0 || i2 >= getChildCount()) {
            return;
        }
        removeViewAt(i2);
    }

    public boolean removeAction(InterfaceC7859a interfaceC7859a) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt != null) {
                Object tag = childAt.getTag();
                if ((tag instanceof InterfaceC7859a) && tag.equals(interfaceC7859a)) {
                    removeView(childAt);
                    return true;
                }
            }
        }
        return false;
    }

    public int getActionCount() {
        return getChildCount();
    }

    public View newActionItem() {
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        layoutParams.weight = 1.0f;
        linearLayout.setLayoutParams(layoutParams);
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        frameLayout.setLayoutParams(layoutParams2);
        linearLayout.addView(frameLayout);
        return linearLayout;
    }

    public void addAction(InterfaceC7859a interfaceC7859a, int i2) {
        View view;
        View m27013a = interfaceC7859a.m27013a();
        if (m27013a != null) {
            view = newActionItem();
            ((ViewGroup) ((ViewGroup) view).getChildAt(0)).addView(m27013a);
            m27013a.setTag(interfaceC7859a);
            m27013a.setOnClickListener(this);
        } else {
            view = null;
        }
        addView(view, i2);
    }
}

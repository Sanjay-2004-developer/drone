package com.mbridge.msdk.video.bt.module;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.a;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.t;
import com.mbridge.msdk.mbsignalcommon.windvane.g;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.videocommon.d.c;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class BTBaseView extends FrameLayout {
    public static final String TAG = "BTBaseView";

    /* renamed from: n, reason: collision with root package name */
    protected static int f15917n = 0;

    /* renamed from: o, reason: collision with root package name */
    protected static int f15918o = 1;

    /* renamed from: a, reason: collision with root package name */
    protected Context f15919a;

    /* renamed from: b, reason: collision with root package name */
    protected CampaignEx f15920b;

    /* renamed from: c, reason: collision with root package name */
    protected String f15921c;

    /* renamed from: d, reason: collision with root package name */
    protected String f15922d;

    /* renamed from: e, reason: collision with root package name */
    protected c f15923e;

    /* renamed from: f, reason: collision with root package name */
    protected LayoutInflater f15924f;

    /* renamed from: g, reason: collision with root package name */
    protected int f15925g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f15926h;

    /* renamed from: i, reason: collision with root package name */
    protected float f15927i;

    /* renamed from: j, reason: collision with root package name */
    protected float f15928j;

    /* renamed from: k, reason: collision with root package name */
    protected Rect f15929k;

    /* renamed from: l, reason: collision with root package name */
    protected int f15930l;

    /* renamed from: m, reason: collision with root package name */
    protected int f15931m;

    protected void a() {
    }

    public abstract void init(Context context);

    public abstract void onDestory();

    public String getUnitId() {
        return this.f15921c;
    }

    public void setUnitId(String str) {
        this.f15921c = str;
    }

    public String getInstanceId() {
        return this.f15922d;
    }

    public void setInstanceId(String str) {
        this.f15922d = str;
    }

    public BTBaseView(Context context) {
        this(context, null);
    }

    public BTBaseView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15922d = "";
        this.f15925g = 1;
        this.f15926h = false;
        this.f15919a = context;
        this.f15924f = LayoutInflater.from(context);
        init(context);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        this.f15925g = configuration.orientation;
        super.onConfigurationChanged(configuration);
    }

    public void onSelfConfigurationChanged(Configuration configuration) {
        this.f15925g = configuration.orientation;
    }

    public void setCampaign(CampaignEx campaignEx) {
        this.f15920b = campaignEx;
    }

    public void setRewardUnitSetting(c cVar) {
        this.f15923e = cVar;
    }

    public int findID(String str) {
        return t.a(this.f15919a.getApplicationContext(), str, "id");
    }

    public int findLayout(String str) {
        return t.a(this.f15919a.getApplicationContext(), str, TtmlNode.TAG_LAYOUT);
    }

    public int findColor(String str) {
        return t.a(this.f15919a.getApplicationContext(), str, "color");
    }

    public int findDrawable(String str) {
        return t.a(this.f15919a.getApplicationContext(), str, "drawable");
    }

    public boolean isNotNULL(View... viewArr) {
        if (viewArr == null) {
            return false;
        }
        int length = viewArr.length;
        int i2 = 0;
        boolean z = false;
        while (i2 < length) {
            if (viewArr[i2] == null) {
                return false;
            }
            i2++;
            z = true;
        }
        return z;
    }

    public void setMatchParent() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        } else {
            layoutParams.height = -1;
            layoutParams.width = -1;
        }
    }

    public void setWrapContent() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        } else {
            layoutParams.height = -2;
            layoutParams.width = -2;
        }
    }

    public void defaultShow() {
        aa.a(TAG, "defaultShow");
    }

    public boolean isLandscape() {
        return this.f15919a.getResources().getConfiguration().orientation == 2;
    }

    public void setLayoutCenter(int i2, int i3) {
        FrameLayout.LayoutParams parentFrameLayoutParams = getParentFrameLayoutParams();
        RelativeLayout.LayoutParams parentRelativeLayoutParams = getParentRelativeLayoutParams();
        LinearLayout.LayoutParams parentLinearLayoutParams = getParentLinearLayoutParams();
        if (parentRelativeLayoutParams != null) {
            parentRelativeLayoutParams.addRule(13);
            if (i2 != -999) {
                parentRelativeLayoutParams.width = i2;
            }
            if (i3 != -999) {
                parentRelativeLayoutParams.height = i3;
            }
            setLayoutParams(parentRelativeLayoutParams);
            return;
        }
        if (parentLinearLayoutParams != null) {
            parentLinearLayoutParams.gravity = 17;
            if (i2 != -999) {
                parentLinearLayoutParams.width = i2;
            }
            if (i3 != -999) {
                parentLinearLayoutParams.height = i3;
            }
            setLayoutParams(parentLinearLayoutParams);
            return;
        }
        if (parentFrameLayoutParams != null) {
            parentFrameLayoutParams.gravity = 17;
            if (i2 != -999) {
                parentFrameLayoutParams.width = i2;
            }
            if (i3 != -999) {
                parentFrameLayoutParams.height = i3;
            }
            setLayoutParams(parentFrameLayoutParams);
        }
    }

    public void setLayoutParam(int i2, int i3, int i4, int i5) {
        FrameLayout.LayoutParams parentFrameLayoutParams = getParentFrameLayoutParams();
        RelativeLayout.LayoutParams parentRelativeLayoutParams = getParentRelativeLayoutParams();
        LinearLayout.LayoutParams parentLinearLayoutParams = getParentLinearLayoutParams();
        if (parentRelativeLayoutParams != null) {
            parentRelativeLayoutParams.topMargin = i3;
            parentRelativeLayoutParams.leftMargin = i2;
            if (i4 != -999) {
                parentRelativeLayoutParams.width = i4;
            }
            if (i5 != -999) {
                parentRelativeLayoutParams.height = i5;
            }
            setLayoutParams(parentRelativeLayoutParams);
            return;
        }
        if (parentLinearLayoutParams != null) {
            parentLinearLayoutParams.topMargin = i3;
            parentLinearLayoutParams.leftMargin = i2;
            if (i4 != -999) {
                parentLinearLayoutParams.width = i4;
            }
            if (i5 != -999) {
                parentLinearLayoutParams.height = i5;
            }
            setLayoutParams(parentLinearLayoutParams);
            return;
        }
        if (parentFrameLayoutParams != null) {
            parentFrameLayoutParams.topMargin = i3;
            parentFrameLayoutParams.leftMargin = i2;
            if (i4 != -999) {
                parentFrameLayoutParams.width = i4;
            }
            if (i5 != -999) {
                parentFrameLayoutParams.height = i5;
            }
            setLayoutParams(parentFrameLayoutParams);
        }
    }

    public RelativeLayout.LayoutParams getParentRelativeLayoutParams() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            return (RelativeLayout.LayoutParams) layoutParams;
        }
        return null;
    }

    public LinearLayout.LayoutParams getParentLinearLayoutParams() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            return (LinearLayout.LayoutParams) layoutParams;
        }
        return null;
    }

    public FrameLayout.LayoutParams getParentFrameLayoutParams() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            return (FrameLayout.LayoutParams) layoutParams;
        }
        return null;
    }

    public CampaignEx getCampaign() {
        return this.f15920b;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.f15927i = motionEvent.getRawX();
        this.f15928j = motionEvent.getRawY();
        return super.onInterceptTouchEvent(motionEvent);
    }

    protected final JSONObject a(int i2) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject = new JSONObject();
        } catch (JSONException e2) {
            e = e2;
        }
        try {
            jSONObject.put(a.f13626f, af.a(b.d().g(), this.f15927i));
            jSONObject.put(a.f13627g, af.a(b.d().g(), this.f15928j));
            jSONObject.put(a.f13629i, i2);
            try {
                this.f15925g = getContext().getResources().getConfiguration().orientation;
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            jSONObject.put(a.f13630j, this.f15925g);
            jSONObject.put(a.f13631k, af.e(getContext()));
            return jSONObject;
        } catch (JSONException e4) {
            e = e4;
            jSONObject2 = jSONObject;
            e.printStackTrace();
            return jSONObject2;
        }
    }

    public Rect getRect() {
        return this.f15929k;
    }

    public void setRect(Rect rect) {
        this.f15929k = rect;
    }

    public void setLayout(int i2, int i3) {
        this.f15930l = i2;
        this.f15931m = i3;
    }

    public int getViewWidth() {
        return this.f15930l;
    }

    public int getViewHeight() {
        return this.f15931m;
    }

    protected static void a(WebView webView, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", f15917n);
            jSONObject.put("id", str2);
            jSONObject.put("data", new JSONObject());
            g.a().a(webView, str, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            com.mbridge.msdk.video.bt.a.c.a().a(webView, e2.getMessage());
            aa.a(TAG, e2.getMessage());
        }
    }
}
